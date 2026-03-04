-- ============================================================
-- Productos (mismos del sitio web / seed del proyecto)
-- Nota: si ya tienes productos insertados, puedes limpiar:
-- TRUNCATE TABLE products RESTART IDENTITY;
-- ============================================================

INSERT INTO products (name, category, price, active, image_path) VALUES
('Bolso Cuero Café',      'Carteras', 49900, TRUE, '/assets/img/producto1.JPG'),
('Urbana Mujer',          'Zapatos',  35900, TRUE, '/assets/img/producto2.JPG'),
('Bolso Negro Clásico',   'Carteras', 45900, TRUE, '/assets/img/producto3.JPG'),
('Zapato Casual Hombre',  'Zapatos',  39900, TRUE, '/assets/img/producto4.JPG'),
('Bolso Rojo Elegante',   'Carteras', 52900, TRUE, '/assets/img/producto5.JPG'),
('Zapatilla Sport',       'Zapatos',  42900, TRUE, '/assets/img/producto6.JPG'),
('Cartera Beige',         'Carteras', 38900, TRUE, '/assets/img/producto7.JPG'),
('Bota Negra',            'Zapatos',  59900, TRUE, '/assets/img/producto8.JPG');
