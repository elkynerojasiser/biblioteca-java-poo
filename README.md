# Sistema de Biblioteca Escolar

Sistema de gestión de biblioteca escolar desarrollado en Java con interfaz de consola y gráfica (Swing), utilizando PostgreSQL como base de datos.

## Tabla de contenidos

- [Descripción](#descripción)
- [Características](#características)
- [Requisitos](#requisitos)
- [Estructura del proyecto](#estructura-del-proyecto)
- [Instalación y configuración](#instalación-y-configuración)
  - [1. Requisitos previos](#1-requisitos-previos)
  - [2. Crear la base de datos](#2-crear-la-base-de-datos)
  - [3. Configurar la conexión](#3-configurar-la-conexión)
  - [4. Compilar el proyecto](#4-compilar-el-proyecto)
  - [5. Ejecutar la aplicación](#5-ejecutar-la-aplicación)
- [Uso de la aplicación](#uso-de-la-aplicación)
  - [Modo consola](#modo-consola)
  - [Modo gráfico](#modo-gráfico)
- [Arquitectura](#arquitectura)
- [Modelo de datos](#modelo-de-datos)
- [Licencia](#licencia)

---

## Descripción

Sistema de información para gestionar una biblioteca escolar que permite administrar personas (estudiantes y docentes), libros y préstamos de manera eficiente.

La aplicación ofrece dos interfaces de usuario:
- **Interfaz de consola**: Menú interactivo basado en texto
- **Interfaz gráfica**: Aplicación Swing con ventanas y diálogos

## Características

### Gestión de Personas
- Registrar estudiantes (ID, nombre, curso)
- Registrar docentes (ID, nombre, materia)
- Listar todas las personas
- Buscar personas por ID
- Actualizar información de personas
- Eliminar personas

### Gestión de Libros
- Registrar libros (ISBN, título, autor)
- Listar todos los libros
- Listar libros disponibles
- Buscar libros por ISBN
- Actualizar información de libros
- Eliminar libros

### Gestión de Préstamos
- Registrar préstamo de libro a una persona
- Registrar devolución de libro
- Listar préstamos activos
- Control de disponibilidad de libros

---

## Requisitos

| Componente | Versión mínima |
|------------|---------------|
| Java JDK | 8 o superior |
| PostgreSQL | 9.6 o superior |
| Sistema operativo | Windows, macOS, Linux |

---

## Estructura del proyecto

```
pruebaoc/
├── src/                          # Código fuente Java
│   ├── Main.java                 # Punto de entrada (consola)
│   ├── model/                    # Modelos de datos
│   │   ├── Persona.java
│   │   ├── Estudiante.java
│   │   ├── Docente.java
│   │   ├── Libro.java
│   │   └── Prestamo.java
│   ├── dao/                      # Objetos de acceso a datos
│   │   ├── ConexionDB.java
│   │   ├── PersonaDAO.java
│   │   ├── LibroDAO.java
│   │   └── PrestamoDAO.java
│   ├── service/                  # Lógica de negocio
│   │   └── Biblioteca.java
│   └── view/                     # Interfaces gráficas (Swing)
│       ├── MainFrame.java
│       ├── PersonaView.java
│       ├── LibroView.java
│       └── PrestamoView.java
├── db/                           # Scripts de base de datos
│   ├── biblioteca.sql            # Esquema de la BD
│   └── datos.sql                 # Datos de prueba
├── lib/                          # Librerías externas
│   └── postgresql-42.7.4.jar     # Driver JDBC PostgreSQL
├── build/                        # Archivos de construcción
│   └── MANIFEST.MF
├── out/                          # Archivos .class compilados
├── config.properties             # Configuración de conexión
└── biblioteca.jar                # JAR ejecutable
```

---

## Instalación y configuración

### 1. Requisitos previos

Instala Java JDK y PostgreSQL en tu sistema. Verifica la instalación ejecutando:

```bash
java -version
psql --version
```

### 2. Crear la base de datos

Accede a PostgreSQL y crea la base de datos y las tablas:

```bash
psql -U postgres -h localhost
```

Ejecuta los siguientes comandos:

```sql
-- Crear base de datos
CREATE DATABASE biblioteca;

-- Conectarse a la base de datos
\c biblioteca

-- Ejecutar el script de estructura
\i db/biblioteca.sql

-- Insertar datos de prueba (opcional)
\i db/datos.sql
```

### 3. Configurar la conexión

Edita el archivo `config.properties` con los datos de tu conexión:

```properties
db.host=localhost
db.puerto=5432
db.nombre=biblioteca
db.usuario=postgres
db.contrasena=postgres
```

Ajusta los valores según tu configuración de PostgreSQL.

### 4. Compilar el proyecto

Desde el directorio raíz del proyecto:

```bash
javac -d out -cp "lib/*" src/**/*.java
```

O puedes compilar archivo por archivo:

```bash
mkdir -p out
javac -d out -cp "lib/*" src/model/*.java src/dao/*.java src/service/*.java src/view/*.java src/Main.java
```

### 5. Ejecutar la aplicación

**Modo consola:**

```bash
java -cp "out:lib/*" Main
```

**Modo gráfico:**

```bash
java -cp "out:lib/*" view.MainFrame
```

**Desde JAR (si está construido):**

```bash
java -jar biblioteca.jar
```

---

## Uso de la aplicación

### Modo consola

Al ejecutar `Main`, se muestra un menú principal con las siguientes opciones:

```
========== BIBLIOTECA ESCOLAR ==========

1. Gestionar Personas
2. Gestionar Libros
3. Gestionar Préstamos
4. Salir

Seleccione una opción:
```

#### Submenú de Personas

```
=== GESTION DE PERSONAS ===

1. Registrar Estudiante
2. Registrar Docente
3. Listar Personas
4. Buscar Persona
5. Actualizar Persona
6. Eliminar Persona
7. Volver al menú principal
```

#### Submenú de Libros

```
=== GESTION DE LIBROS ===

1. Registrar Libro
2. Listar Todos los Libros
3. Listar Libros Disponibles
4. Buscar Libro
5. Actualizar Libro
6. Eliminar Libro
7. Volver al menú principal
```

#### Submenú de Préstamos

```
=== GESTION DE PRESTAMOS ===

1. Prestar Libro
2. Devolver Libro
3. Listar Préstamos Activos
4. Volver al menú principal
```

### Modo gráfico

La interfaz gráfica Swing proporciona las mismas funcionalidades a través de:
- Ventanas con formularios para registro
- Tablas para visualización de datos
- Diálogos de confirmación para acciones destructivas
- Barra de menú para navegación

---

## Arquitectura

El proyecto sigue el patrón **MVC (Model-View-Controller)** simplificado:

```
┌─────────────┐     ┌─────────────┐     ┌─────────────┐
│    View     │────▶│   Service   │────▶│    DAO      │
│             │     │ Biblioteca  │     │             │
│ - Main.java │     │             │     │ - PersonaDAO│
│ - view/*    │     │             │     │ - LibroDAO  │
│             │     │             │     │ - PrestamoDAO│
└─────────────┘     └─────────────┘     └─────────────┘
                                              │
                                              ▼
                                        ┌─────────────┐
                                        │   PostgreSQL │
                                        │  (database)  │
                                        └─────────────┘
```

| Capa | Descripción |
|------|-------------|
| **Model** | Clases del dominio (`model/`) que representan las entidades del negocio |
| **View** | Interfaces de usuario (`Main.java`, `view/`) que interactúan con el usuario |
| **DAO** | Acceso a datos (`dao/`) que gestionan la comunicación con la base de datos |
| **Service** | Lógica de negocio (`service/`) que coordina las operaciones |

---

## Modelo de datos

```
┌─────────────┐       ┌─────────────┐
│  personas  │       │  estudiantes│
│─────────────│       │─────────────│
│ id (PK)    │◀──────│ id (FK)    │
│ nombre     │       │ curso       │
└─────────────┘       └─────────────┘
       ▲
       │ 1:1
       │
┌─────────────┐       ┌─────────────┐
│   libros    │       │  prestamos  │
│─────────────│       │─────────────│
│ isbn (PK)   │◀──────│ libro_isbn  │
│ titulo      │       │ persona_id  │
│ autor       │       │ fecha_prestamo│
│ disponible  │       │ fecha_devolucion│
└─────────────┘       └─────────────┘

┌─────────────┐
│   docentes  │
│─────────────│
│ id (FK)    │◀──────┘
│ materia    │
└─────────────┘
```

### Tablas

| Tabla | Descripción |
|-------|-------------|
| `personas` | Base para estudiantes y docentes (id, nombre) |
| `estudiantes` | Extensión de personas con curso |
| `docentes` | Extensión de personas con materia |
| `libros` | Catálogo de libros (isbn, título, autor, disponible) |
| `prestamos` | Registro de préstamos (libro, persona, fechas) |

---

## Licencia

Este proyecto fue desarrollado con fines académicos para la asignatura de Programación Orientada a Objetos (POO).
