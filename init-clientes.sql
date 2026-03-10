CREATE TABLE IF NOT EXISTS clientes (
    id UUID PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    genero VARCHAR(20),
    edad INT,
    direccion VARCHAR(200),
    telefono VARCHAR(20),
    contrasena VARCHAR(100) NOT NULL,
    estado BOOLEAN NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS domain_events (
  id UUID NOT NULL,
  aggregate_id UUID NOT NULL,
  name VARCHAR(255) NOT NULL,
  body LONGTEXT CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL CHECK (json_valid(body)),
  occurred_on TIMESTAMP NOT NULL,
  PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ─────────────────────────────────────────────────────────────────────────────
--  DATOS DE PRUEBA CLUSTER CLIENTES
-- ─────────────────────────────────────────────────────────────────────────────
INSERT IGNORE INTO clientes
    (id, nombre, genero, edad, direccion, telefono, contrasena, estado)
VALUES
    ('c0eebc99-9c0b-4ef8-bb6d-6bb9bd380a01', 'Jose Lema',          'Masculino', 30, 'Otavalo sn y principal', '098254785', '1234', TRUE),
    ('c0eebc99-9c0b-4ef8-bb6d-6bb9bd380a02', 'Marianela Montalvo', 'Femenino',  28, 'Amazonas y NNUU',        '097548965', '5678', TRUE),
    ('c0eebc99-9c0b-4ef8-bb6d-6bb9bd380a03', 'Juan Osorio',        'Masculino', 35, '13 junio y Equinoccial', '098874587', '1245', TRUE);
