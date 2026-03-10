CREATE TABLE IF NOT EXISTS cuentas (
    numero_cuenta VARCHAR(50) PRIMARY KEY,
    tipo_cuenta VARCHAR(20) NOT NULL,
    saldo_inicial DECIMAL(15,2) NOT NULL,
    estado BOOLEAN NOT NULL,
    cliente_id UUID NOT NULL                        -- FK Eliminada: Clientes ahora vive en otra Database aislada.
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS movimientos (
    id UUID PRIMARY KEY,                             -- UUID nativo
    fecha DATETIME NOT NULL,
    tipo_movimiento VARCHAR(20) NOT NULL,
    valor DECIMAL(15,2) NOT NULL,
    saldo DECIMAL(15,2) NOT NULL,
    numero_cuenta VARCHAR(50) NOT NULL,
    CONSTRAINT fk_cuenta_movimiento FOREIGN KEY (numero_cuenta) REFERENCES cuentas(numero_cuenta) ON DELETE CASCADE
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
--  DATOS DE PRUEBA CLUSTER CUENTAS
-- ─────────────────────────────────────────────────────────────────────────────

INSERT IGNORE INTO cuentas
    (numero_cuenta, tipo_cuenta, saldo_inicial, estado, cliente_id)
VALUES
    ('478758', 'Ahorro',    2000.00, TRUE, 'c0eebc99-9c0b-4ef8-bb6d-6bb9bd380a01'),  -- Jose Lema
    ('225487', 'Corriente',  100.00, TRUE, 'c0eebc99-9c0b-4ef8-bb6d-6bb9bd380a02'),  -- Marianela Montalvo
    ('495878', 'Ahorros',      0.00, TRUE, 'c0eebc99-9c0b-4ef8-bb6d-6bb9bd380a03'),  -- Juan Osorio
    ('496825', 'Ahorros',    540.00, TRUE, 'c0eebc99-9c0b-4ef8-bb6d-6bb9bd380a02'); -- Marianela Montalvo

INSERT IGNORE INTO cuentas
    (numero_cuenta, tipo_cuenta, saldo_inicial, estado, cliente_id)
VALUES
    ('585545', 'Corriente', 1000.00, TRUE, 'c0eebc99-9c0b-4ef8-bb6d-6bb9bd380a01');  -- Jose Lema

INSERT IGNORE INTO movimientos
    (id, fecha, tipo_movimiento, valor, saldo, numero_cuenta)
VALUES
    ('d0eebc99-9c0b-4ef8-bb6d-6bb9bd380b01', '2022-02-08 10:00:00', 'Retiro',   -575.00, 1425.00, '478758'),
    ('d0eebc99-9c0b-4ef8-bb6d-6bb9bd380b02', '2022-02-10 10:00:00', 'Depósito',  600.00,  700.00, '225487'),
    ('d0eebc99-9c0b-4ef8-bb6d-6bb9bd380b03', '2022-02-08 11:00:00', 'Depósito',  150.00,  150.00, '495878'),
    ('d0eebc99-9c0b-4ef8-bb6d-6bb9bd380b04', '2022-02-08 12:00:00', 'Retiro',   -540.00,    0.00, '496825');
