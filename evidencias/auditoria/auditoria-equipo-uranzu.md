# Auditoría de la documentación · Equipo Uranzu

- **Auditado por:** Equipo 2 (Grupo 2, Reto Zinemaldi)
- **Repositorio y commit revisado:** https://github.com/ikocw-dam/entornos_documentacion @ 6cdb0d9
- **Fecha:** 2026-12-18

## Checklist

| # | Comprobación | Sí / Parcial / No | Tiempo | Evidencia u observación |
| --- | --- | --- | --- | --- |
| 1 | El README indica abrir `web/index.html`, pero ese archivo no existe: la portada está en `web/html/index.html`. Quien siga la guía no encuentra la web | `README.md`, «Orden de puesta en marcha», paso 3 | 5min | |
| 2 | Desde el README llego a toda la documentación sin enlaces rotos | Sí | 6min | Los 7 enlaces del índice del `README.md` abren en la web de GitHub (`docs/programacion/README.md`, `docs/bbdd/README.md`, `docs/web/README.md`, `docs/decisiones-tecnicas.md`, `docs/pendientes.md`, `docs/trazabilidad.md`, `evidencias/git/proceso.md`). Ninguno da 404. |
| 3 | Identifico las clases Java principales y su responsabilidad | | | |
| 4 | El Javadoc existe o se explica cómo generarlo, y se genera | | | |
| 5 | Entiendo el modelo de datos: entidades, relaciones y cardinalidades | | | |
| 6 | El diccionario de datos coincide con los scripts SQL | | | |
| 7 | Puedo reconstruir la base de datos con la guía | | | |
| 8 | Encuentro el mapa de la web y la finalidad de cada página | Sí | 12min| `docs/web/estructura.md`: sección «Mapa de navegación» con las 5 páginas y tabla «Páginas» con finalidad y origen de cada una. Coincide con los 5 HTML de `web/html/`. El mapa es una lista sin enlaces entre páginas, pero todas cuelgan del menú principal. |
| 9 | Sé dónde cambiar los estilos principales | Sí | 11 min | `docs/web/estilos.md`, «Cómo modificar los estilos»: archivo `web/css/estilos.css`, color corporativo `#d32f2f` (y `#9a0007`) a sustituir en todo el archivo. Declara que no hay variables `:root`. |
| 10 | Entiendo al menos una decisión técnica y su alternativa | | | |
| 11 | Los pendientes están clasificados y localizados | Sí | 12 min | `docs/pendientes.md`: 7 filas con tipo, módulo, ubicación exacta y prioridad (ej. P-01 `GestorUsuarios` / `GestorReservas`). `docs/web/pendientes.md` añade mejoras de web y CSS por archivo. Matiz: E-01 dice que los `<label>` de `contacto.html` están corregidos en `fd64fb3`, pero `docs/web/pendientes.md` y `estructura.md` siguen diciendo que faltan. |
| 12 | El historial Git muestra ramas, revisiones y tags de entrega | Parcial | 15 min | `git tag`: existen `lab-01` a `lab-05`, pero los cinco apuntan al mismo commit (`6e32d71`) y hay dos commits posteriores. `git branch -a`: solo `main`, sin ramas de trabajo. `git log --graph`: solo merges de `main` con `main`, sin revisiones visibles. Commits con mensajes descriptivos (`docs(bbdd): ...`). |

## Deficiencias detectadas (de más a menos grave)

| 1 | El README indica `web/index.html`, pero la portada está en `web/html/index.html` | `README.md`, paso 3 de «Orden de puesta en marcha» | Media | |
| 2 | Los campos de los formularios apuntan a tablas (`cliente`, `pedido`, `consulta`) que no he confirmado en su diccionario (PENDIENTE: lo confirma Mikel; si no existen, pasa a Grave) | `docs/web/estructura.md`, «Formularios» | Media | |
| 3 | `contacto.html` sin `<label>`: solo `placeholder` | `web/html/contacto.html` | Media | |
| 4 | Lighthouse sin ejecutar | `docs/web/estructura.md`, tabla de accesibilidad | Leve | |
| 5 | Resto de comando pegado al final del README | `README.md`, última línea | Leve | |

## Lo mejor de esta documentación

Los nombres de archivo cumplen la convención (minúsculas y guiones), y `estilos.md` explica con honestidad que no hay variables CSS y cómo cambiar el color corporativo de todos modos.