-- Inicializacion base para entorno academico de microservicios
-- Ejecutar en phpMyAdmin (SQL) con un usuario con permisos de administracion.

CREATE DATABASE IF NOT EXISTS usuarios_db
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

CREATE DATABASE IF NOT EXISTS descuentos_db
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

CREATE DATABASE IF NOT EXISTS ubicaciones_db
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

CREATE DATABASE IF NOT EXISTS catalogos_db
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

CREATE USER IF NOT EXISTS 'ms_user'@'localhost' IDENTIFIED BY 'ms_pass_123';

GRANT ALL PRIVILEGES ON usuarios_db.* TO 'ms_user'@'localhost';
GRANT ALL PRIVILEGES ON descuentos_db.* TO 'ms_user'@'localhost';
GRANT ALL PRIVILEGES ON ubicaciones_db.* TO 'ms_user'@'localhost';
GRANT ALL PRIVILEGES ON catalogos_db.* TO 'ms_user'@'localhost';

FLUSH PRIVILEGES;
