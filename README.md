# 📚 LiterAlura - Catálogo de Libros

<p align="left">
   <img src="https://img.shields.io/badge/STATUS-EN%20DESAROLLO-green">
   <img src="https://img.shields.io/badge/JAVA-21-orange">
   <img src="https://img.shields.io/badge/SPRING%20BOOT-3-green">
</p>

## 📝 Descripción

LiterAlura es una aplicación de consola (Backend) que permite a los usuarios buscar libros, ver información detallada y guardarlos en una base de datos local. Utiliza la API de **Gutendex** para obtener los datos y **PostgreSQL** para la persistencia.

Proyecto realizado como parte del desafío del programa ONE (Oracle Next Education) + Alura.

## 🔨 Funcionalidades del Proyecto

- [x] **Búsqueda de libros:** Consulta la API externa por título.
- [x] **Catálogo local:** Guarda automáticamente los libros y autores buscados en una base de datos PostgreSQL.
- [x] **Listado de libros:** Muestra todos los libros registrados con sus detalles.
- [x] **Listado de autores:** Muestra los autores guardados.
- [x] **Autores vivos:** Permite buscar qué autores estaban vivos en un año específico.
- [x] **Filtro por idioma:** Lista los libros según el idioma (ES, EN, FR, PT).
- [x] **Estadísticas:** Genera reportes de cantidad de libros por idioma.

## 🛠️ Tecnologías Utilizadas

* **Java 21**: Lenguaje de programación.
* **Spring Boot 3**: Framework para el desarrollo de aplicaciones.
* **Spring Data JPA**: Para la persistencia de datos y mapeo objeto-relacional (ORM).
* **PostgreSQL**: Base de datos relacional.
* **Jackson**: Para la deserialización de datos JSON (consumo de API).
* **Maven**: Gestor de dependencias.

## ⚙️ Configuración de la Base de Datos

Para que el proyecto funcione en tu máquina:

1. Crea una base de datos en PostgreSQL llamada `literalura`.
2. Abre el archivo `src/main/resources/application.properties`.
3. Cambia las líneas `username` y `password` con las credenciales de tu base de datos local.