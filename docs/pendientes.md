# Pendientes, errores conocidos y mejoras

<!-- LAB 05: reunid aquí los TODO de Eclipse (vista Tasks), lo que falta en la
     base de datos y los errores del validador web. Las filas son ejemplos. -->

**Tipos:** *Pendiente* = falta por hacer · *Error conocido* = existe y falla · *Mejora* = funciona, pero podría ir mejor.

| ID | Tipo | Módulo | Ubicación | Descripción | Prioridad |
| --- | --- | --- | --- | --- | --- |
| E-01 | Error conocido | Web / BBDD | `entradas.html`, tabla `compradores` | El registro no pide `dni` (clave primaria de `compradores`) | Alta |
| E-02 | Error conocido | Web / BBDD | `entradas.html`, tabla `compradores` | Las contraseñas del registro y del inicio de sesión no tienen columna en la base de datos | Alta |
| E-03 | Error conocido | Web | `entradas.html` | Los tres formularios no tienen `action` ni `method`: no envían los datos a ninguna parte | Alta |
| P-01 | Pendiente | Web / BBDD | `entradas.html`, tabla `compradores` | El campo opcional `telefono` no aparece en el formulario de registro | Baja |
| E-04 | Error conocido | Web | Pie de las tres páginas | «Aviso legal», «Contacto» y «Preguntas frecuentes» apuntan a `#` | Media |
| M-01 | Mejora | Web | Portada | Los `alt` de los carteles son genéricos («Cartel de la película 1») | Baja |
| M-02 | Mejora | Web | `web/css/EstiloWeb.css` | Pasar los colores a variables en `:root` para cambiarlos en un solo sitio | Baja |
| M-03 | Mejora | Web | `web/HTML/`, `web/css/`, `web/img/` | Renombrar archivos con espacios y mayúsculas (`Conoce Donosti.html`, `EstiloWeb.css`...) y actualizar los enlaces | Baja |
| P-02 | Pendiente | Web | Las 3 páginas | Pasar el validador W3C y anotar los resultados | Media |
| P-03 | Pendiente | Web | Las 3 páginas | Pasar Lighthouse (accesibilidad) y anotar la puntuación | Media |
| P-04 | Pendiente | Web | `docs/web/estilos.md` | Que Mikel pruebe a cambiar el color siguiendo solo esa guía | Media |
| M-04 | Mejora | BBDD | Columna `peliculas.añolanzamiento` | La `ñ` en el nombre de la columna puede dar problemas de codificación | Baja |
| P-05 | Pendiente | BBDD | Columna `peliculas.duracion` | Confirmar la unidad (¿minutos?) y escribirla en el diccionario | Baja |
| E-05 | Error conocido | Programación / BBDD | `programacion/src/com/reto/` | El código Java es el del polideportivo (`Usuario`, `Reserva`, `Pista`) y no usa las tablas de Zinemaldi (`compradores`, `peliculas`...) | Alta |
| P-06 | Pendiente | Programación | `GestorReservas()` (línea 20) | Las pistas están escritas en el código; cargarlas desde la base de datos | Media |
| P-07 | Pendiente | Programación | `GestorReservas.gastoTotal` (línea 107) | Revisar el cálculo del gasto total: el TODO no indica qué falla y hay que concretarlo | Media |
| P-08 | Pendiente | Programación | `GestorUsuarios.usuarios` (línea 12) | Los usuarios solo se guardan en memoria; guardarlos en la base de datos | Alta |
| P-09 | Pendiente | Programación | `GestorUsuarios.registrarUsuario` (línea 24) | Decidir si el límite `MAX_USUARIOS = 50` es correcto y qué mensaje se muestra al alcanzarlo | Baja |
| E-06 | Error conocido | Programación | `programacion/src/` y `programacion/src/src/` | El código Java está duplicado en dos carpetas | Media |