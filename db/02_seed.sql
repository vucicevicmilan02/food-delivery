-- 02_seed.sql
-- Puni cetiri tabele pocetnim podacima.
-- Pokrece se posle 01_schema.sql. Moze da se pokrene vise puta:
-- prvo prazni tabele.
-- Restorani, kategorije i kupci imaju unapred zadate UUID-jeve (a..., b..., c...),
-- da bi veze izmedju tabela bile citljive. Jela dobijaju nasumican UUID od baze.
-- Svi restorani, kupci i adrese su izmisljeni. Cene su u dinarima.

TRUNCATE TABLE menu_items, categories, customers, restaurants;

-- Restorani (6). "Wok Stanica" namerno nema jelovnik.
INSERT INTO restaurants (id, name, address, phone, is_open) VALUES
    ('a0000000-0000-0000-0000-000000000001', 'Kod Mike',        'Bulevar kralja Aleksandra 120, Beograd', '011/555-0101', TRUE),
    ('a0000000-0000-0000-0000-000000000002', 'Pizzeria Vulkan', 'Cara Dusana 45, Beograd',                '011/555-0102', TRUE),
    ('a0000000-0000-0000-0000-000000000003', 'Zelena Basta',    'Njegoseva 18, Beograd',                  '011/555-0103', TRUE),
    ('a0000000-0000-0000-0000-000000000004', 'Burger Garaza',   'Cetinjska 15, Beograd',                  NULL,           TRUE),
    ('a0000000-0000-0000-0000-000000000005', 'Slatki Ugao',     'Makenzijeva 33, Beograd',                '011/555-0105', FALSE),
    ('a0000000-0000-0000-0000-000000000006', 'Wok Stanica',     'Bulevar Mihajla Pupina 10, Beograd',     '011/555-0106', TRUE);

-- Kategorije (15), po tri za svaki od prvih pet restorana.
INSERT INTO categories (id, restaurant_id, name, display_order) VALUES
    ('b0000000-0000-0000-0000-000000000001', 'a0000000-0000-0000-0000-000000000001', 'Rostilj',        1),
    ('b0000000-0000-0000-0000-000000000002', 'a0000000-0000-0000-0000-000000000001', 'Prilozi',        2),
    ('b0000000-0000-0000-0000-000000000003', 'a0000000-0000-0000-0000-000000000001', 'Pica',           3),
    ('b0000000-0000-0000-0000-000000000004', 'a0000000-0000-0000-0000-000000000002', 'Pice',           1),
    ('b0000000-0000-0000-0000-000000000005', 'a0000000-0000-0000-0000-000000000002', 'Paste',          2),
    ('b0000000-0000-0000-0000-000000000006', 'a0000000-0000-0000-0000-000000000002', 'Deserti',        3),
    ('b0000000-0000-0000-0000-000000000007', 'a0000000-0000-0000-0000-000000000003', 'Salate',         1),
    ('b0000000-0000-0000-0000-000000000008', 'a0000000-0000-0000-0000-000000000003', 'Obroci',         2),
    ('b0000000-0000-0000-0000-000000000009', 'a0000000-0000-0000-0000-000000000003', 'Sokovi',         3),
    ('b0000000-0000-0000-0000-000000000010', 'a0000000-0000-0000-0000-000000000004', 'Burgeri',        1),
    ('b0000000-0000-0000-0000-000000000011', 'a0000000-0000-0000-0000-000000000004', 'Prilozi',        2),
    ('b0000000-0000-0000-0000-000000000012', 'a0000000-0000-0000-0000-000000000004', 'Pica',           3),
    ('b0000000-0000-0000-0000-000000000013', 'a0000000-0000-0000-0000-000000000005', 'Torte',          1),
    ('b0000000-0000-0000-0000-000000000014', 'a0000000-0000-0000-0000-000000000005', 'Kolaci',         2),
    ('b0000000-0000-0000-0000-000000000015', 'a0000000-0000-0000-0000-000000000005', 'Topli napici',   3);

-- Jela (45 komada). Dva jela trenutno nisu dostupna.
INSERT INTO menu_items (category_id, name, description, price, is_available) VALUES
    ('b0000000-0000-0000-0000-000000000001', 'Cevapi 10 komada',     'Sa lukom i lepinjom',                 890.00, TRUE),
    ('b0000000-0000-0000-0000-000000000001', 'Pljeskavica',          'Punjena kackavaljem',                 790.00, TRUE),
    ('b0000000-0000-0000-0000-000000000001', 'Pileci raznjici',      'Dva raznjica sa povrcem',             850.00, TRUE),
    ('b0000000-0000-0000-0000-000000000002', 'Pomfrit',              NULL,                                  290.00, TRUE),
    ('b0000000-0000-0000-0000-000000000002', 'Kajmak',               'Domaci, 100 g',                       250.00, TRUE),
    ('b0000000-0000-0000-0000-000000000002', 'Sopska salata',        NULL,                                  390.00, TRUE),
    ('b0000000-0000-0000-0000-000000000003', 'Kisela voda 0.5 l',    NULL,                                  180.00, TRUE),
    ('b0000000-0000-0000-0000-000000000003', 'Limunada',             'Sveze cedjena',                       260.00, TRUE),
    ('b0000000-0000-0000-0000-000000000003', 'Jogurt',               NULL,                                  150.00, TRUE),
    ('b0000000-0000-0000-0000-000000000004', 'Margarita',            'Pelat, mocarela, bosiljak',           950.00, TRUE),
    ('b0000000-0000-0000-0000-000000000004', 'Kapricoza',            'Sunka, sampinjoni, sir',             1150.00, TRUE),
    ('b0000000-0000-0000-0000-000000000004', 'Vulkan ljuta',         'Kulen, feferoni, ljuti sos',         1290.00, TRUE),
    ('b0000000-0000-0000-0000-000000000005', 'Spagete karbonara',    NULL,                                  990.00, TRUE),
    ('b0000000-0000-0000-0000-000000000005', 'Pene arabijata',       'Ljuti paradajz sos',                  890.00, TRUE),
    ('b0000000-0000-0000-0000-000000000005', 'Lazanje',              'Sa mesom i besamel sosom',           1090.00, FALSE),
    ('b0000000-0000-0000-0000-000000000006', 'Tiramisu',             NULL,                                  490.00, TRUE),
    ('b0000000-0000-0000-0000-000000000006', 'Panakota',             'Sa sumskim vocem',                    450.00, TRUE),
    ('b0000000-0000-0000-0000-000000000006', 'Cokoladni sufle',      'Priprema traje 15 minuta',            520.00, TRUE),
    ('b0000000-0000-0000-0000-000000000007', 'Cezar salata',         'Piletina, parmezan, krutoni',         790.00, TRUE),
    ('b0000000-0000-0000-0000-000000000007', 'Grcka salata',         NULL,                                  690.00, TRUE),
    ('b0000000-0000-0000-0000-000000000007', 'Salata sa tunjevinom', NULL,                                  820.00, TRUE),
    ('b0000000-0000-0000-0000-000000000008', 'Kinoa sa povrcem',     'Veganski obrok',                      850.00, TRUE),
    ('b0000000-0000-0000-0000-000000000008', 'Piletina sa integralnim pirincem', NULL,                      920.00, TRUE),
    ('b0000000-0000-0000-0000-000000000008', 'Falafel tortilja',     'Sa humusom',                          740.00, TRUE),
    ('b0000000-0000-0000-0000-000000000009', 'Cedjena pomorandza',    '0.3 l',                               350.00, TRUE),
    ('b0000000-0000-0000-0000-000000000009', 'Zeleni smuti',         'Spanac, jabuka, banana',              420.00, TRUE),
    ('b0000000-0000-0000-0000-000000000009', 'Sok od cvekle',        NULL,                                  380.00, FALSE),
    ('b0000000-0000-0000-0000-000000000010', 'Klasik burger',        'Junetina 150 g',                      890.00, TRUE),
    ('b0000000-0000-0000-0000-000000000010', 'Cizburger',            'Dupli cedar',                         990.00, TRUE),
    ('b0000000-0000-0000-0000-000000000010', 'Garaza burger',        'Slanina, jaje, karamelizovani luk',  1190.00, TRUE),
    ('b0000000-0000-0000-0000-000000000011', 'Pomfrit',              NULL,                                  320.00, TRUE),
    ('b0000000-0000-0000-0000-000000000011', 'Kolutovi luka',        '8 komada',                            390.00, TRUE),
    ('b0000000-0000-0000-0000-000000000011', 'Pileci stapici',       '6 komada sa sosom',                   590.00, TRUE),
    ('b0000000-0000-0000-0000-000000000012', 'Koka-kola 0.33 l',     NULL,                                  220.00, TRUE),
    ('b0000000-0000-0000-0000-000000000012', 'Zanatsko pivo',        '0.33 l',                              420.00, TRUE),
    ('b0000000-0000-0000-0000-000000000012', 'Milksejk vanila',      NULL,                                  450.00, TRUE),
    ('b0000000-0000-0000-0000-000000000013', 'Reforma torta',        'Parce',                               420.00, TRUE),
    ('b0000000-0000-0000-0000-000000000013', 'Plazma torta',         'Parce',                               390.00, TRUE),
    ('b0000000-0000-0000-0000-000000000013', 'Cizkejk',              'Sa malinama',                         450.00, TRUE),
    ('b0000000-0000-0000-0000-000000000014', 'Baklava',              '2 komada',                            320.00, TRUE),
    ('b0000000-0000-0000-0000-000000000014', 'Krempita',             NULL,                                  280.00, TRUE),
    ('b0000000-0000-0000-0000-000000000014', 'Tulumbe',              '3 komada',                            260.00, TRUE),
    ('b0000000-0000-0000-0000-000000000015', 'Espreso',              NULL,                                  190.00, TRUE),
    ('b0000000-0000-0000-0000-000000000015', 'Kapucino',             NULL,                                  250.00, TRUE),
    ('b0000000-0000-0000-0000-000000000015', 'Topla cokolada',       NULL,                                  330.00, TRUE);

-- Kupci (10). Dva kupca nemaju upisan telefon.
INSERT INTO customers (id, full_name, email, phone, address) VALUES
    ('c0000000-0000-0000-0000-000000000001', 'Marko Petrovic',     'marko.petrovic@example.com',     '064/555-0201', 'Vojvode Stepe 210, Beograd'),
    ('c0000000-0000-0000-0000-000000000002', 'Jelena Jovanovic',   'jelena.jovanovic@example.com',   '063/555-0202', 'Gandijeva 76, Beograd'),
    ('c0000000-0000-0000-0000-000000000003', 'Nikola Ilic',        'nikola.ilic@example.com',        NULL,           'Ustanicka 125, Beograd'),
    ('c0000000-0000-0000-0000-000000000004', 'Ana Stankovic',      'ana.stankovic@example.com',      '065/555-0204', 'Pozeska 88, Beograd'),
    ('c0000000-0000-0000-0000-000000000005', 'Stefan Nikolic',     'stefan.nikolic@example.com',     '060/555-0205', 'Bulevar oslobodjenja 54, Beograd'),
    ('c0000000-0000-0000-0000-000000000006', 'Milica Djordjevic',  'milica.djordjevic@example.com',  '062/555-0206', 'Dzona Kenedija 12, Beograd'),
    ('c0000000-0000-0000-0000-000000000007', 'Luka Pavlovic',      'luka.pavlovic@example.com',      NULL,           'Mirijevski venac 30, Beograd'),
    ('c0000000-0000-0000-0000-000000000008', 'Sara Kostic',        'sara.kostic@example.com',        '064/555-0208', 'Kraljice Marije 61, Beograd'),
    ('c0000000-0000-0000-0000-000000000009', 'Filip Markovic',     'filip.markovic@example.com',     '069/555-0209', 'Jurija Gagarina 140, Beograd'),
    ('c0000000-0000-0000-0000-000000000010', 'Teodora Simic',      'teodora.simic@example.com',      '061/555-0210', 'Vidikovacki venac 9, Beograd');
