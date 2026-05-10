-- ============================================
-- SISTEMA DE BIBLIOTECA ESCOLAR
-- Estructura de base de datos
-- ============================================

-- Tabla base para personas
CREATE TABLE personas (
    id VARCHAR(20) PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL
);

-- Tabla para estudiantes (hereda de personas)
CREATE TABLE estudiantes (
    id VARCHAR(20) PRIMARY KEY REFERENCES personas(id),
    curso VARCHAR(20) NOT NULL
);

-- Tabla para docentes (hereda de personas)
CREATE TABLE docentes (
    id VARCHAR(20) PRIMARY KEY REFERENCES personas(id),
    materia VARCHAR(50) NOT NULL
);

-- Tabla para libros
CREATE TABLE libros (
    isbn VARCHAR(20) PRIMARY KEY,
    titulo VARCHAR(100) NOT NULL,
    autor VARCHAR(100) NOT NULL,
    disponible BOOLEAN DEFAULT TRUE
);

-- Tabla para prestamos
CREATE TABLE prestamos (
    id SERIAL PRIMARY KEY,
    libro_isbn VARCHAR(20) REFERENCES libros(isbn),
    persona_id VARCHAR(20) REFERENCES personas(id),
    fecha_prestamo VARCHAR(10) NOT NULL,
    fecha_devolucion VARCHAR(10)
);
