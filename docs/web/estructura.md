# Estructura de la web

## Guía rápida

- **Ver la web:** abrir `web/HTML/Pagina web zinemaldi.html` en el navegador, o usar la extensión Live Server de VS Code.
- **Cambiar colores y tipografía:** el CSS (`web/css/EstiloWeb.css`) no usa variables. Para cambiar un color, abre el archivo, pulsa `Ctrl + H`, escribe el color actual y el nuevo y pulsa «Reemplazar todo». La tipografía está en la línea 6 (`font-family`). Detalles en [estilos.md](estilos.md).
- **Añadir una página:** crear el archivo en `web/HTML/`, enlazar `../css/EstiloWeb.css` en el `<head>` y añadir su enlace al menú de las tres páginas existentes.

## Mapa de navegación

```mermaid
flowchart LR
    index["Pagina web zinemaldi.html (portada)"] --> entradas[entradas.html]
    index --> donosti["Conoce Donosti.html"]
    entradas --> index
    entradas --> donosti
    donosti --> index
    donosti --> entradas
```

La portada tiene además dos enlaces internos del menú: `#noticias` y `#peliculas`.

## Páginas

| Archivo | Finalidad | Se llega desde |
| --- | --- | --- |
| `Pagina web zinemaldi.html` | Portada del festival: noticias y películas | Menú «Inicio» de las tres páginas |
| `entradas.html` | «Mi cuenta»: registro, inicio de sesión y recuperación de contraseña, necesarios para comprar entradas | Menú «Entradas» de las tres páginas y botón «Ir a mi cuenta» de la portada |
| `Conoce Donosti.html` | Información sobre Donostia con galería de imágenes | Menú «Conoce Donosti» de las tres páginas |

## Bloques comunes

- **Cabecera:** título `h1` y menú `nav` con los enlaces a las otras páginas. La portada añade `#noticias` y `#peliculas`.
- **Pie:** «2026 Zinemaldia Donostia» y los enlaces «Aviso legal», «Contacto» y «Preguntas frecuentes». Los tres apuntan a `#`, es decir, todavía no llevan a ninguna página.

## Componentes importantes por página

- **Portada:** carteles de tres películas y un botón «Ir a mi cuenta» que lleva a `entradas.html`.
- **entradas.html:** tres formularios (ver la sección siguiente).
- **Conoce Donosti.html:** dos grupos de imágenes con su `alt` (Playa de Ondarreta, parte vieja, Hondarribi, sidrería, entre otras).

## Formularios

Los tres formularios están en `entradas.html`. Ninguno tiene `action` ni `method` todavía, así que no envían los datos a ninguna parte.

| Página | Formulario | Campo | Tipo HTML | Dato del RETO (tabla.columna) |
| --- | --- | --- | --- | --- |
| entradas.html | Registro | nombre | text, required | `compradores.nombre` |
| entradas.html | Registro | apellidos | text, required | `compradores.apellido` |
| entradas.html | Registro | email | email, required | `compradores.correo` |
| entradas.html | Registro | email2 | email, required | Ninguno: solo confirma el correo |
| entradas.html | Registro | contrasena | password, minlength 8, required | Sin columna en la base de datos (pendiente) |
| entradas.html | Registro | contrasena2 | password, minlength 8, required | Ninguno: solo confirma la contraseña |
| entradas.html | Iniciar sesión | email | email, required | `compradores.correo` |
| entradas.html | Iniciar sesión | contrasena | password, required | Sin columna en la base de datos (pendiente) |
| entradas.html | Recuperar contraseña | email | email, required | `compradores.correo` |

Desajustes con la base de datos (anotados en `pendientes.md`):

- `compradores.dni` es clave primaria y no se pide en el registro.
- `compradores.telefono` es opcional y no aparece en el formulario.
- No existe columna para la contraseña.

## Accesibilidad y validación

| Comprobación | Estado | Observaciones |
| --- | --- | --- |
| `lang` en `<html>` | Sí | `lang="es"` en las tres páginas |
| `alt` en todas las imágenes | Sí | Los carteles de la portada tienen un `alt` genérico («Cartel de la película 1») |
| `<label>` en todos los campos | Sí | Todos los campos de `entradas.html` tienen `<label for>` |
| Un solo `<h1>` por página | Sí | Comprobado con `grep`: uno por página |
| | Validador W3C sin errores | No comprobado | No se ha pasado el validador en las tres páginas. Pendiente → [pendientes.md](../pendientes.md) |
| Lighthouse, accesibilidad | No comprobado | No se ha ejecutado. Pendiente → [pendientes.md](../pendientes.md) |
