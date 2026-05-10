-- ============================================
-- SISTEMA DE BIBLIOTECA ESCOLAR
-- Datos de prueba
-- ============================================

-- Personas
INSERT INTO personas (id, nombre) VALUES ('E001', 'Juan Perez');
INSERT INTO personas (id, nombre) VALUES ('E002', 'Maria Lopez');
INSERT INTO personas (id, nombre) VALUES ('E003', 'Carlos Garcia');
INSERT INTO personas (id, nombre) VALUES ('D001', 'Prof. Ana Rodriguez');
INSERT INTO personas (id, nombre) VALUES ('D002', 'Prof. Luis Martinez');

-- Estudiantes
INSERT INTO estudiantes (id, curso) VALUES ('E001', '10A');
INSERT INTO estudiantes (id, curso) VALUES ('E002', '10A');
INSERT INTO estudiantes (id, curso) VALUES ('E003', '11B');

-- Docentes
INSERT INTO docentes (id, materia) VALUES ('D001', 'Matematicas');
INSERT INTO docentes (id, materia) VALUES ('D002', 'Lenguaje');

-- Libros
INSERT INTO libros (isbn, titulo, autor, disponible) VALUES ('ISBN001', 'Don Quijote de la Mancha', 'Miguel de Cervantes', TRUE);
INSERT INTO libros (isbn, titulo, autor, disponible) VALUES ('ISBN002', 'Cien Anos de Soledad', 'Gabriel Garcia Marquez', TRUE);
INSERT INTO libros (isbn, titulo, autor, disponible) VALUES ('ISBN003', 'La Odisea', 'Homero', TRUE);
INSERT INTO libros (isbn, titulo, autor, disponible) VALUES ('ISBN004', 'El Principito', 'Antoine de Saint-Exupery', TRUE);
INSERT INTO libros (isbn, titulo, autor, disponible) VALUES ('ISBN005', '1984', 'George Orwell', FALSE);

-- Prestamos
INSERT INTO prestamos (libro_isbn, persona_id, fecha_prestamo, fecha_devolucion) VALUES ('ISBN005', 'E001', '01/05/2026', NULL);
