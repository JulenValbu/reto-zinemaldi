# Auditoría de la documentación · Equipo Uranzu

- **Auditado por:** Equipo 2 (Grupo 2, Reto Zinemaldi)
- **Repositorio y commit revisado:** https://github.com/ikocw-dam/entornos_documentacion @ 6cdb0d9
- **Fecha:** 2026-12-18

## Checklist

| # | Comprobación | Sí / Parcial / No | Tiempo | Evidencia u observación |
| --- | --- | --- | --- | --- |
| 1 | Entiendo qué es el proyecto leyendo solo el README | Sí | 5 min | `README.md`, párrafo inicial: explica el problema (gestión logística de Grupo Uranzu), los destinatarios (personal interno y clientes) y las tres partes (BBDD, aplicación Java y portal web). Sin textos de plantilla. |
| 2 | Desde el README llego a toda la documentación sin enlaces rotos | Sí | 6 min | Los 7 enlaces del índice del `README.md` abren en la web de GitHub (`docs/programacion/README.md`, `docs/bbdd/README.md`, `docs/web/README.md`, `docs/decisiones-tecnicas.md`, `docs/pendientes.md`, `docs/trazabilidad.md`, `evidencias/git/proceso.md`). Ninguno da 404. |
| 3 | Identifico las clases Java principales y su responsabilidad | Sí | 12 min | Los archivos de README y sus respectivos archivos .java están en la ubicación correcta, y en los .java todo el código tiene comentarios que explican qué hace. |
| 4 | El Javadoc existe o se explica cómo generarlo, y se genera | Sí | 9 min | `docs/programacion/javadoc/index.html` existe y tiene todas las funciones bien rellenadas y explicadas. |
| 5 | Entiendo el modelo de datos: entidades, relaciones y cardinalidades | Sí | 16 min | Todos los archivos están en sus ubicaciones correctas (`docs/bbdd/modelo-er.png`, `modelo-relacional.md`); se entienden bien el modelo relacional y el E-R. |
| 6 | El diccionario de datos coincide con los scripts SQL | Sí | 9 min | Todas las PK y FK coinciden y `docs/bbdd/diccionario-datos.md` está bien explicado. |
| 7 | Puedo reconstruir la base de datos con la guía | Sí | 15 min | Seguida la guía de `docs/bbdd/README.md` en un MySQL limpio: los scripts de `bbdd/sql/` se ejecutaron en el orden indicado sin errores y `SHOW TABLES` muestra todas las tablas. |
| 8 | Encuentro el mapa de la web y la finalidad de cada página | Sí | 12 min | `docs/web/estructura.md`: sección «Mapa de navegación» con las 5 páginas y tabla «Páginas» con finalidad y origen de cada una. Coincide con los 5 HTML de `web/html/`. El mapa es una lista sin enlaces entre páginas, pero todas cuelgan del menú principal. |
| 9 | Sé dónde cambiar los estilos principales | Sí | 11 min | `docs/web/estilos.md`, «Cómo modificar los estilos»: archivo `web/css/estilos.css`, color corporativo `#d32f2f` (y `#9a0007`) a sustituir en todo el archivo. Declara que no hay variables `:root`. |
| 10 | Entiendo al menos una decisión técnica y su alternativa | Parcial | 5 min | En el diagrama E-R se entiende que la relación «asociados» lleve el atributo fecha, para saber qué camionero usó qué camión y cuándo. Se entiende la decisión, pero no queda escrita la alternativa descartada. |
| 11 | Los pendientes están clasificados y localizados | Sí | 12 min | `docs/pendientes.md`: 7 filas con tipo, módulo, ubicación exacta y prioridad. `docs/web/pendientes.md` añade mejoras de web y CSS por archivo. Matiz: E-01 dice que los `label` de `contacto.html` están corregidos en `fd64fb3`, pero `docs/web/pendientes.md` y `estructura.md` siguen diciendo que faltan. |
| 12 | El historial Git muestra ramas, revisiones y tags de entrega | Parcial | 15 min | `git tag`: existen `lab-01` a `lab-05`, pero los cinco apuntan al mismo commit (`6e32d71`) y hay dos commits posteriores. `git branch -a`: solo `main`, sin ramas de trabajo. `git log --graph`: solo merges de `main` con `main`, sin revisiones visibles. Commits con mensajes descriptivos. |

## Deficiencias detectadas (de más a menos grave)

| # | Deficiencia | Dónde | Gravedad | Corregida en (lo rellena el equipo auditado) |
| --- | --- | --- | --- | --- |
| 1 | El README indica abrir `web/index.html`, pero ese archivo no existe: la portada está en `web/html/index.html`. Hay que buscar el archivo y suponer la ruta | `README.md`, paso 3 de «Orden de puesta en marcha» | Media | |
| 2 | Quedan textos de plantilla sin rellenar del laboratorio 03 | `docs/bbdd/README.md` | Media | |
| 3 | Los 5 tags `lab-01` a `lab-05` apuntan al mismo commit y no a la entrega de cada laboratorio; hay commits posteriores | Tags de Git | Media | |
| 4 | `contacto.html` sin `label`: solo `placeholder`, y la documentación se contradice sobre si está corregido | `web/html/contacto.html` | Media | |
| 5 | La decisión técnica del punto 10 no documenta la alternativa descartada | `docs/decisiones-tecnicas.md` | Media | |
| 6 | Lighthouse sin ejecutar | `docs/web/estructura.md`, tabla de accesibilidad | Leve | |
| 7 | Resto de comando pegado al final del README | `README.md`, última línea | Leve | |
| 8 | E-01 desfasado respecto a `docs/web/pendientes.md` y `estructura.md` sobre los `label` | `docs/pendientes.md`, fila E-01 | Leve | |

## Lo mejor de esta documentación

Los nombres de archivo cumplen la convención (minúsculas y guiones) y `estilos.md` explica con honestidad que no hay variables CSS y cómo cambiar igualmente el color corporativo.