# Sistema de Gestión de Biblioteca

Aplicación de consola en Java para gestionar el préstamo de materiales (libros y revistas) en una biblioteca. Proyecto desarrollado aplicando Programación Orientada a Objetos (herencia, interfaces, polimorfismo) y arquitectura en capas (`model`, `service`, `controller`).

## Funcionalidades

- Registrar libros y revistas
- Listar todos los materiales registrados
- Prestar un material (valida que esté disponible)
- Devolver un material (valida que estuviera prestado)
- Eliminar un material (no permite eliminar si está prestado)
- Validación de códigos duplicados al registrar

## Estructura del proyecto

```
plataforma/
├── model/
│   ├── Material.java       # Clase abstracta base
│   ├── Prestable.java      # Interfaz de préstamo
│   ├── Libro.java          # Hereda de Material
│   └── Revista.java        # Hereda de Material
├── service/
│   └── BibliotecaService.java   # Lógica de negocio
└── controller/
    └── App.java             # Punto de entrada (menú por consola)
```

## Requisitos previos

- Tener instalado el **JDK (Java Development Kit)**, versión 17 o superior.
- Verifica que esté instalado ejecutando en la terminal:

```bash
java -version
javac -version
```

## Cómo ejecutar el programa

### 1. Clonar el repositorio

```bash
git clone https://github.com/tu-usuario/nombre-del-repositorio.git
cd nombre-del-repositorio
```

### 2. Compilar el proyecto

Desde la carpeta raíz del proyecto (donde está la carpeta `Model`, `Service` y `Controller`), ejecuta:

```bash
javac Controller/App.java Model/*.java Service/*.java -d bin
```

Esto compila todas las clases y guarda los `.class` generados dentro de una carpeta `bin`.

### 3. Ejecutar el programa

```bash
java -cp bin Controller.App
```

### 4. Usar el menú

Al ejecutarlo verás un menú interactivo en consola:

```
--- MENÚ BIBLIOTECA ---
1. Agregar libro
2. Agregar revista
3. Listar materiales
4. Prestar material
5. Devolver material
6. Eliminar
7. Salir
Elige una opción:
```

Escribe el número de la opción deseada y sigue las instrucciones en pantalla.

## Uso con un IDE (alternativa)

Si prefieres usar **Eclipse**, **IntelliJ IDEA** o **VS Code** (con extensión de Java):

1. Importa la carpeta del proyecto como un proyecto Java existente.
2. Ubica el archivo `Controller/App.java`.
3. Ejecuta el método `main` (botón "Run" o clic derecho → Run As → Java Application).

## Tecnologías

- Java (JDK 17+)
- Sin dependencias externas ni frameworks.


