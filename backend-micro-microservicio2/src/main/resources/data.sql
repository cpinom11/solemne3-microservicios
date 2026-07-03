INSERT INTO producto (id, nombre, descripcion, precio, stock, id_categoria)
VALUES (1, 'Comida perro adulto', 'Alimento seco para perro adulto', 12990, 20, 1)
ON CONFLICT (id) DO NOTHING;

INSERT INTO producto (id, nombre, descripcion, precio, stock, id_categoria)
VALUES (2, 'Cojin mascota', 'Cojin para perro o gato', 8990, 15, 2)
ON CONFLICT (id) DO NOTHING;

SELECT setval(pg_get_serial_sequence('producto','id'), COALESCE((SELECT MAX(id) FROM producto), 1), true);