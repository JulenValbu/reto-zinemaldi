# RETO · Reto Zinemaldi

En este reto tenemos que organizar el zinemaldi, todo lo que es la venta de entradas, horarios de las peliculas, horarios de rueda de prensas,
inicio y registro de usuarios en la aplicacion que tendremos, con su pagina web, base de datos y aplicacion de java conectados entre ellos.

## Equipo

| Integrante | Usuario Git | Responsabilidad principal |
| --- | --- | --- |
| Mikel Echeveste | @Echeveste97 | Programación |
| Julen Valbuena | @JulenValbu | Web / Entrega de archivos |
| Aritz Perez | @Aritz05 | BBDD |

## Índice de la documentación

- [Programación (Java)](docs/programacion/README.md)
- [Base de datos](docs/bbdd/README.md)
- [Web (HTML y CSS)](docs/web/README.md)
- [Decisiones técnicas](docs/decisiones-tecnicas.md)
- [Pendientes, errores conocidos y mejoras](docs/pendientes.md)
- [Trazabilidad entre módulos](docs/trazabilidad.md)
- [Evidencias de Git](evidencias/git/proceso.md)

## Estructura del repositorio

| Carpeta | Contenido |
| --- | --- |
| `programacion/` | Código fuente Java |
| `bbdd/sql/` | Scripts SQL, numerados por orden de ejecución |
| `web/` | Páginas HTML y hojas de estilo |
| `docs/` | Documentación técnica |
| `evidencias/` | Historiales Git, revisiones y auditoría |

## Cómo empezar

### Requisitos

| Herramienta | Versión | Para qué |
| --- | --- | --- |
| JDK | 25 | Compilar y ejecutar la aplicación Java |
| Eclipse IDE | Reciente, con soporte para JDK 25 | Abrir y ejecutar el proyecto Java |
| MySQL Server | 8.0 o superior | Base de datos `zinemaldi` |
| MySQL Connector/J (`mysql-connector-j-X.Y.Z.jar`) | 8.x o superior, compatible con MySQL 8.0 | Conexión de Java con la base de datos |
| Navegador web | Actual | Ver la web |

### Orden de puesta en marcha

1. Clonar el repositorio: `git clone https://github.com/JulenValbu/reto-zinemaldi`.
2. Crear la base de datos: ejecutar en MySQL los scripts de `bbdd/sql/` por orden de numeración (empezando por `01-esquema.sql`). Más detalle en la [guía de reconstrucción](docs/bbdd/README.md).
3. Abrir el proyecto Java en Eclipse (File > Import > Existing Projects into Workspace, y seleccionar la carpeta `programacion/`).
4. Añadir el conector JDBC al proyecto (clic derecho en el proyecto > Build Path > Add External Archives, y elegir el `.jar` del conector).
5. Configurar la conexión con la base de datos en el código Java: URL `jdbc:mysql://localhost:3306/zinemaldi` y el usuario y la contraseña de vuestro MySQL.
6. Ejecutar la aplicación Java desde Eclipse (Run As > Java Application).
7. Abrir `web/HTML/Pagina web zinemaldi.html` en el navegador.

### Dependencias entre partes

| Parte | Necesita | Consecuencia si falta |
| --- | --- | --- |
| Aplicación Java (`programacion/`) | JDK 25, MySQL con la base de datos `zinemaldi` creada y el conector JDBC | No arranca la parte que usa datos: sin la base de datos creada, la conexión falla |
| Base de datos (`bbdd/sql/`) | MySQL Server 8.0 o superior | No se pueden crear las tablas ni cargar los datos |
| Web (`web/`) | Solo un navegador (HTML y CSS estáticos) | Las páginas necesitan `estilos.css` para verse correctamente; no dependen de Java ni de MySQL para abrirse |
