# Dnevnik projekta

## Faza 0 – Setup

- Kreiran GitHub repozitorijum `food-delivery`.
- Napravljena osnovna struktura foldera: `db`, `backend`, `frontend` i `docs`.
- Kreirana grana `faza-0/setup`.
- Pripremljena početna dokumentacija projekta.

## Faza 1

### categories

**Predstavlja:** kategoriju na jelovniku jednog restorana (npr. „Pice“, „Salate“). Grupiše jela da bi jelovnik bio pregledan.

**Ključne kolone:**

- `id` – UUID, primarni ključ; baza ga sama generiše (`gen_random_uuid()`) ako se ne navede.
- `restaurant_id` – UUID, NOT NULL, strani ključ ka `restaurants.id`; kategorija ne može postojati bez restorana.
- `name` – naziv, obavezan.
- `display_order` – redosled prikaza na jelovniku (podrazumevano 0).

**Veze:**

- `restaurants` 1:N `categories` – restoran ima više kategorija, kategorija pripada tačno jednom restoranu.
- `categories` 1:N `menu_items` – kategorija sadrži više jela.

**Pravila:** `UNIQUE (restaurant_id, name)` – isti restoran ne može imati dve kategorije istog imena, ali dva različita restorana mogu (zato i „Kod Mike“ i „Burger Garaža“ imaju „Prilozi“).

### customers

**Predstavlja:** kupca, odnosno korisnika aplikacije koji naručuje hranu. Kupac ne pripada nijednom restoranu (nema `restaurant_id`), pa može naručiti iz bilo kog.

**Ključne kolone:**

- `id` – UUID, primarni ključ; baza ga sama generiše ako se ne navede.
- `full_name` – ime i prezime, obavezno.
- `email` – obavezan i jedinstven; služi da se kupac pouzdano identifikuje (kasnije i za prijavu).
- `phone` – nije obavezan (NULL je dozvoljen); u seed-u dva kupca nemaju telefon.
- `address` – obavezna, jer bez adrese dostava nije moguća.

**Veze:** trenutno nije povezana ni sa jednom tabelom. Biće povezana sa narudžbinama (`orders`), gde će jedan kupac imati više narudžbina (1:N).

**Pravila:** `UNIQUE (email)` – dva kupca ne mogu imati isti mejl. Ime ne može biti jedinstveno jer mogu postojati dve osobe istog imena, a mejl je lična stvar svakog korisnika.

### menu_items

**Predstavlja:** jelo ili piće na jelovniku, sa cenom, opisom i informacijom da li se trenutno može naručiti.

**Ključne kolone:**

- `id` – UUID, primarni ključ; baza ga generiše ako se ne navede.
- `category_id` – UUID, NOT NULL, strani ključ ka `categories.id`; jelo ne može postojati bez kategorije.
- `name` – naziv jela, obavezan.
- `description` – opis, nije obavezan (NULL dozvoljen).
- `price` – `NUMERIC(10, 2)`: ukupno do 10 cifara, od toga 2 posle zareza (najviše 99.999.999,99). NUMERIC čuva tačnu vrednost, za razliku od FLOAT-a koji pravi greške zaokruživanja (0.1 + 0.2 ≠ 0.3), zato se za novac uvek koristi NUMERIC.
- `is_available` – da li se jelo trenutno može naručiti; podrazumevano TRUE. Jelo se privremeno „isključi“ umesto da se briše.

**Veze:**

- `categories` 1:N `menu_items` – kategorija sadrži više jela, jelo pripada tačno jednoj kategoriji.
- Sa `restaurants` je povezana **indirektno**: jelo → `category_id` → kategorija → `restaurant_id` → restoran. Zato upit „jela jednog restorana“ zahteva JOIN preko `categories`.

**Pravila:** `ck_menu_items_price_positive: CHECK (price > 0)` – baza odbija svaki unos ili izmenu gde je cena 0 ili negativna.

### restaurants

**Predstavlja:** restoran koji je registrovan u aplikaciji i prima narudžbine. Centralna tabela, od koje zavise jelovnik i (kasnije) narudžbine.

**Ključne kolone:**

- `id` – UUID, primarni ključ; baza ga generiše ako se ne navede.
- `name` – naziv restorana, obavezan.
- `address` – adresa, obavezna (odatle kreće dostava).
- `phone` – kontakt telefon, nije obavezan (NULL dozvoljen).
- `is_open` – BOOLEAN, obavezan, podrazumevano TRUE; restoran se privremeno zatvara umesto da se briše, pa njegovi podaci ostaju.
- `created_at` – TIMESTAMPTZ, obavezan, podrazumevano `now()`; trenutak upisa restorana u bazu, sa vremenskom zonom.

**Veze:**

- `restaurants` 1:N `categories` – restoran je strana „1“; strani ključ je `categories.restaurant_id`.
- Sa `menu_items` je povezan indirektno, preko `categories`.

**Pravila:**

- NOT NULL: `name`, `address`, `is_open`, `created_at`.
- DEFAULT: `is_open = TRUE`, `created_at = now()`, `id = gen_random_uuid()`.
- `name` namerno nema UNIQUE: restorane identifikujemo po `id`, a dva lokala mogu imati isto ime.

## Eksperimenti sa ograničenjima

### 1. Brisanje restorana koji ima kategorije

**Komanda:**

```sql
DELETE FROM restaurants WHERE name = 'Kod Mike';
```

**Rezultat:** baza je odbila brisanje, greška `23503` (foreign key violation).

**Zašto:** `categories.restaurant_id` ima `REFERENCES restaurants(id)` bez `ON DELETE`, pa važi podrazumevano ponašanje: restoran ne može da se obriše dok na njega pokazuje bar jedna kategorija. Inače bi kategorije ostale da pokazuju na restoran koji ne postoji.

**Zašto je to dobro:** sprečava da se jednim brisanjem izgubi ceo jelovnik. Restoran koji treba privremeno isključiti zatvaramo sa `is_open = FALSE`, a podaci ostaju.

### 2. Jelo sa negativnom cenom

**Komanda:**

```sql
INSERT INTO menu_items (category_id, name, price)
VALUES ('b0000000-0000-0000-0000-000000000001', 'Test jelo', -100);
```

**Rezultat:** baza je odbila unos, greška `23514` (check violation) za ograničenje `ck_menu_items_price_positive`.

**Zašto:** kolona `price` ima ograničenje `CHECK (price > 0)`. Baza proverava uslov pri svakom upisu i izmeni, pa odbija i negativnu cenu i nulu.

**Zašto je to dobro:** pogrešna cena ne može da uđe u bazu, čak ni kad aplikacija ima grešku. Negativna cena bi kasnije pokvarila ukupan iznos narudžbine.

### 3. Kupac sa postojećim mejlom

**Komanda:**

```sql
INSERT INTO customers (full_name, email, address)
VALUES ('Test Kupac', 'marko.petrovic@example.com', 'Novi Sad');
```

**Rezultat:** baza je odbila unos, greška `23505` (unique violation) za ograničenje `uq_customers_email`.

**Zašto:** kolona `email` ima ograničenje `UNIQUE`, pa dva kupca ne mogu imati isti mejl. Mejl `marko.petrovic@example.com` već pripada postojećem kupcu.

**Zašto je to dobro:** mejl služi kupcu za prijavu, pa mora jednoznačno da odredi jedan nalog. Usput sprečava i pravljenje duplih naloga, npr. radi zloupotrebe promocija.

## Faza 2

### Korak 19: smanjenje broja SQL upita

**Problem:** Endpoint `GET /api/restaurants/{id}/menu` je pravio 3 SQL upita: za restoran, za kategoriju i za jelovnik.

**Kako sam izmerio:** Uključio sam `spring.jpa.show-sql=true` i u konzoli prebrojao redove koji počinju sa `Hibernate: select`.

**Rešenje:** Spojio sam upite za restoran i kategoriju u jedan, pomoću `join fetch`. join fetch u istom upitu učita kategorije i odmah u memoriju učita i povezani entitet, njihov restoran. Zato za restoran nije potreban poseban upit.

**Poseban slučaj:** Upit `findWithRestaurant` vraća praznu listu i kad restoran nema kategorija i kad restoran ne postoji. Zato se tada poziva `findEntity`: ako restoran postoji, klijent dobija 200 i prazan meni, a ako ne postoji, 404.

**Rezultat:** Sada su najviše 2 upita, a JSON koji klijent dobija je ostao isti.
