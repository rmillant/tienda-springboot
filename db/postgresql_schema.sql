-- ============================================================
-- Tienda Spring Boot - PostgreSQL
-- Base de datos: productocartera
-- Tablas: users, products
-- ============================================================

-- (Opcional) Si quieres borrar y recrear todo:
-- DROP TABLE IF EXISTS products;
-- DROP TABLE IF EXISTS users;

CREATE TABLE IF NOT EXISTS users (
  id BIGSERIAL PRIMARY KEY,
  first_name VARCHAR(100) NOT NULL,
  last_name  VARCHAR(100) NOT NULL,
  email      VARCHAR(200) NOT NULL UNIQUE,
  password_hash VARCHAR(200) NOT NULL,
  role VARCHAR(20) NOT NULL CHECK (role IN ('CLIENT','ADMIN'))
);

CREATE TABLE IF NOT EXISTS products (
  id BIGSERIAL PRIMARY KEY,
  name VARCHAR(150) NOT NULL,
  category VARCHAR(80) NOT NULL,
  price INTEGER NOT NULL CHECK (price > 0),
  active BOOLEAN NOT NULL DEFAULT TRUE,
  image_path VARCHAR(255) NOT NULL
);
