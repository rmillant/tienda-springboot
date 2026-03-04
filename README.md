# Tienda Spring Boot (Portafolio)

Proyecto migrado a **Spring Boot + Spring Security + JPA + Thymeleaf**.

## Requisitos
- Java 17
- Maven (o usar el wrapper de Eclipse)
- Eclipse IDE for Enterprise Java and Web Developers (recomendado)

## Cómo abrir en Eclipse
1. `File > Import > Existing Maven Projects`
2. Selecciona la carpeta del proyecto `M6_MVP_TiendaSpringBoot`
3. Espera que Maven descargue dependencias
4. Ejecuta: `TiendaApplication.java` (Run As > Java Application)

## Accesos
- **Admin demo** (se crea automáticamente si no existe):
  - Email: `admin@demo.cl`
  - Password: `Admin1234`

## URLs
- Login: `/login`
- Registro: `/register`
- Catálogo: `/catalog`
- Carrito: `/cart`
- Admin productos: `/admin/products` (solo ADMIN)

## Base de datos (PostgreSQL por defecto)

Este proyecto está configurado para correr **por defecto con PostgreSQL**.

### 1) Crear la base de datos
En psql o PgAdmin ejecuta:

```sql
CREATE DATABASE productocartera;
```

### 2) Configurar credenciales
Revisa el archivo:

- `src/main/resources/application-postgres.properties`

Por defecto viene así:
- DB: `productocartera`
- user: `postgres`
- pass: `taulala23`

### 3) Crear tablas
**Opción recomendada:** NO necesitas crear tablas manualmente, porque JPA las crea/actualiza al iniciar (`spring.jpa.hibernate.ddl-auto=update`).

Si tu profesor te pide **DDL**, revisa la sección “SQL DDL” en la respuesta del chat (te dejé el script completo).

### 4) Ejecutar
- Ejecuta `TiendaApplication.java`
- Login: `/login`

### Perfil H2 (opcional)
Si quieres correr sin PostgreSQL:
1. Cambia `spring.profiles.active=h2` en `application.properties`
2. Ejecuta la app


## Tests (sin H2, usando PostgreSQL)
Los tests están configurados para usar PostgreSQL en la base `productocartera_test` con `ddl-auto=create-drop`.

1) Crea la BD de tests:
- Ejecuta el archivo `db/postgresql_create_test_db.sql` en PostgreSQL

2) Corre tests:
- `mvn test` (o desde Eclipse)
