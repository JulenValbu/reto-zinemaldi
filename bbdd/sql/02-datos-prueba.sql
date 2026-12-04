-- =============================================================
-- 02-datos-prueba.sql · Datos de prueba
-- Proyecto: RETO · GRUPO 2
-- Ejecución: mysql -u root -p zinemaldi < 02-datos-prueba.sql
-- Requisito: haber ejecutado antes 01-esquema.sql
-- =============================================================

USE `zinemaldi`;

-- Opcional: vaciar las tablas para poder relanzar el script
-- (se borran primero las tablas hijas por las claves foráneas)
DELETE FROM `salas_entradas`;
DELETE FROM `entradas_compradores`;
DELETE FROM `sala`;
DELETE FROM `entradas`;
DELETE FROM `compradores`;
DELETE FROM `peliculas`;

-- -------------------------------------------------------------
-- 1) peliculas (no depende de ninguna otra tabla)
-- -------------------------------------------------------------
INSERT INTO `peliculas` (`titulo`, `director`, `duracion`, `añolanzamiento`, `genero`, `paisorigen`, `sinopsis`) VALUES
('Handia',                 'Aitor Arregi y Jon Garaño', 114, 2017, 'Drama',    'España',         'Un gigante guipuzcoano recorre Europa como atracción de feria en el siglo XIX.'),
('Loreak',                 'Jon Garaño y José Mari Goenaga', 99, 2014, 'Drama', 'España',        'Tres mujeres reciben flores anónimas cada semana y sus vidas cambian.'),
('Verano 1993',            'Carla Simón',                97, 2017, 'Drama',    'España',         'Una niña de seis años afronta su primer verano tras la muerte de su madre.'),
('Anatomía de una caída',  'Justine Triet',             151, 2023, 'Thriller', 'Francia',        'Una escritora es sospechosa de la muerte de su marido.'),
('Parásitos',              'Bong Joon-ho',              132, 2019, 'Thriller', 'Corea del Sur',  'Una familia humilde se infiltra poco a poco en el hogar de una familia rica.'),
('La Chimera',             'Alice Rohrwacher',          130, 2023, 'Comedia',  'Italia',         NULL);

-- -------------------------------------------------------------
-- 2) compradores (independiente)
-- -------------------------------------------------------------
INSERT INTO `compradores` (`dni`, `correo`, `nombre`, `apellido`, `telefono`) VALUES
('12345678Z', 'ane.etxeberria@correo.test',  'Ane',    'Etxeberria', '600111222'),
('23456789D', 'mikel.garmendia@correo.test', 'Mikel',  'Garmendia',  '600333444'),
('34567890V', 'leire.urrutia@correo.test',   'Leire',  'Urrutia',    NULL),
('45678901G', 'julen.aranburu@correo.test',  'Julen',  'Aranburu',   '600555666'),
('56789012B', 'maria.lopez@correo.test',     'María',  'López',      '600777888');

-- -------------------------------------------------------------
-- 3) entradas (depende de peliculas)
--    stock omitido en la última fila para probar el DEFAULT 0
-- -------------------------------------------------------------
INSERT INTO `entradas` (`identradas`, `precio`, `stock`, `titulo`) VALUES
(101,  8.50, 120, 'Handia'),
(102,  8.50,  90, 'Loreak'),
(103,  7.00,  60, 'Verano 1993'),
(104, 10.00, 150, 'Anatomía de una caída'),
(105, 12.00,  30, 'Parásitos');
INSERT INTO `entradas` (`identradas`, `precio`, `titulo`) VALUES
(106,  9.00, 'La Chimera');

-- -------------------------------------------------------------
-- 4) sala (depende de peliculas)
-- -------------------------------------------------------------
INSERT INTO `sala` (`numsala`, `capacidad`, `titulo`) VALUES
(1, 200, 'Handia'),
(2, 120, 'Loreak'),
(3,  80, 'Verano 1993'),
(4, 250, 'Anatomía de una caída'),
(5,  60, 'Parásitos');

-- -------------------------------------------------------------
-- 5) entradas_compradores (depende de entradas y compradores)
--    cantidad omitida en la última fila para probar el DEFAULT 1
-- -------------------------------------------------------------
INSERT INTO `entradas_compradores` (`identradas`, `dni`, `cantidad`) VALUES
(101, '12345678Z', 2),
(101, '23456789D', 4),
(102, '12345678Z', 1),
(104, '34567890V', 3),
(104, '45678901G', 2),
(105, '56789012B', 2);
INSERT INTO `entradas_compradores` (`identradas`, `dni`) VALUES
(103, '56789012B');

-- -------------------------------------------------------------
-- 6) salas_entradas (depende de sala y entradas)
-- -------------------------------------------------------------
INSERT INTO `salas_entradas` (`numsala`, `identradas`, `dia`, `hora`) VALUES
(1, 101, '2026-09-18', '17:00:00'),
(2, 102, '2026-09-18', '19:30:00'),
(3, 103, '2026-09-19', '16:00:00'),
(4, 104, '2026-09-19', '20:00:00'),
(5, 105, '2026-09-20', '22:00:00');

-- =============================================================
-- Consultas de comprobación
-- =============================================================

-- Recuento de filas por tabla
SELECT 'peliculas' AS tabla, COUNT(*) AS filas FROM peliculas
UNION ALL SELECT 'compradores',          COUNT(*) FROM compradores
UNION ALL SELECT 'entradas',             COUNT(*) FROM entradas
UNION ALL SELECT 'sala',                 COUNT(*) FROM sala
UNION ALL SELECT 'entradas_compradores', COUNT(*) FROM entradas_compradores
UNION ALL SELECT 'salas_entradas',       COUNT(*) FROM salas_entradas;

-- Sesiones: película, sala, día, hora y precio
SELECT p.titulo, s.numsala, se.dia, se.hora, e.precio
FROM salas_entradas se
JOIN sala s     ON s.numsala = se.numsala
JOIN entradas e ON e.identradas = se.identradas
JOIN peliculas p ON p.titulo = e.titulo
ORDER BY se.dia, se.hora;

-- Compras: quién ha comprado qué y cuánto ha pagado
SELECT c.nombre, c.apellido, e.titulo, ec.cantidad, ec.cantidad * e.precio AS total
FROM entradas_compradores ec
JOIN compradores c ON c.dni = ec.dni
JOIN entradas e    ON e.identradas = ec.identradas
ORDER BY c.apellido;

-- =============================================================
-- Pruebas de integridad (descomentar de una en una)
-- =============================================================

-- Debe FALLAR: la película no existe (clave foránea)
-- INSERT INTO entradas (identradas, precio, stock, titulo) VALUES (999, 5.00, 10, 'Película inexistente');

-- Debe FALLAR: clave primaria duplicada
-- INSERT INTO compradores (dni, correo, nombre, apellido) VALUES ('12345678Z', 'x@x.test', 'X', 'Y');

-- Prueba de ON DELETE CASCADE: al borrar "Handia" desaparecen su entrada, su sala y sus compras
-- DELETE FROM peliculas WHERE titulo = 'Handia';
-- SELECT * FROM entradas; SELECT * FROM sala; SELECT * FROM entradas_compradores;