# Estilos de la web

## Archivos CSS y orden de carga

1. `web/css/EstiloWeb.css`: único archivo de estilos. Lo cargan las tres páginas con `<link rel="stylesheet" href="../css/EstiloWeb.css">` en el `<head>`.

## Variables

El CSS no usa variables (`:root` / `--nombre`). Los colores están escritos directamente en cada regla y se repiten.

| Color | Líneas | Uso |
| --- | --- | --- |
| `#28150C` (marrón oscuro) | 18, 47, 106, 132, 156, 170 | Fondo de `.cabecera`, `.boton`, botones de `.formulario` y `.pie`; color de `.formulario h3`; texto de la línea 18 |
| `#CAA378` (beige) | 15, 69, 177 | Color del `h1`, fondo de los enlaces del menú al pasar el ratón y color de los enlaces del `.pie` |
| `#b8412f` (rojo) | 23, 88, 113, 164, 196 | Enlaces (`a`), títulos de `.pelicula h3` y `.tarjeta h4`, y fondo de `.boton` y de los botones de formulario al pasar el ratón |
| `#e2ded8` (gris cálido) | 10 | Fondo de la página |
| `#f4f4f4` (gris claro) | 98, 126, 189 | Fondo de `.lateral`, `.formulario` y `.tarjeta` |
| `#222222` | 9 | Texto general |

Tipografía: `Arial, sans-serif` (línea 6).

## Clases reutilizables

| Clase | Dónde se usa | Qué hace |
| --- | --- | --- |
| `.pagina` | Todas las páginas | Contenedor general (rejilla CSS Grid, ancho máximo 1100px) |
| `.sin-lateral` | `entradas.html` y `Conoce Donosti.html` | Variante de `.pagina` sin columna lateral |
| `.cabecera` | Todas las páginas | Cabecera con el título y el menú `nav` |
| `.contenido` | Todas las páginas | Zona principal (`main`) |
| `.lateral` | Portada | Columna lateral (`aside`) |
| `.pie` | Todas las páginas | Pie con enlaces legales |
| `.boton` | Portada | Enlace con aspecto de botón |
| `.peliculas`, `.pelicula` | Portada | Lista de carteles y cada tarjeta de película |
| `.formularios`, `.formulario` | `entradas.html` | Contenedor y bloque de cada formulario |
| `.tarjetas`, `.tarjeta` | `Conoce Donosti.html` | Galería de imágenes con texto |

## Diseño adaptable

El CSS parte del diseño de móvil (una columna) y lo amplía con dos media queries (`min-width`):

| Media query | Qué cambia |
| --- | --- |
| `min-width: 768px` | La cabecera pasa a fila: título a un lado y menú al otro |
| `min-width: 1024px` | La página pasa a dos columnas (contenido y lateral); cabecera y pie ocupan todo el ancho. `.sin-lateral` se mantiene en una columna |

## Cómo modificar los estilos sin romper la web

Para cambiar un color:

1. Abre `web/css/EstiloWeb.css`.
2. Pulsa `Ctrl + H` (buscar y reemplazar).
3. Escribe el color actual (por ejemplo `#b8412f`) y el nuevo.
4. Pulsa «Reemplazar todo» y guarda.
5. Abre las tres páginas en el navegador y comprueba que se ven bien.

Para cambiar la tipografía, edita `font-family` (línea 6).

Mejora pendiente: pasar los colores a variables en `:root` para cambiarlos en un solo sitio.