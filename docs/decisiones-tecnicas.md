# Decisiones técnicas

## DT-01. Un único CSS compartido con CSS Grid

- **Módulo:** Lenguajes de Marcas
- **Fecha:** 2026-12-11
- **Contexto:** las tres páginas comparten cabecera, menú y pie, y tenían que verse igual.
- **Alternativas consideradas:**
  1. Una hoja de estilos por página. Descartada: habría que repetir los estilos de cabecera, menú y pie en tres archivos y cambiar cada color tres veces.
  2. Un único `EstiloWeb.css` con CSS Grid, compartido por todas las páginas.
- **Decisión:** opción 2. Es lo que se pidió en el módulo y lo trabajado en clase, y nos pareció funcional y fácil de mantener.
- **Consecuencias:** cualquier cambio afecta a las tres páginas. Las páginas sin columna lateral usan la variante `.sin-lateral`. Los colores están repetidos en el archivo (ver M-02 en `pendientes.md`).

## DT-02. Tablas intermedias para las relaciones muchos a muchos

- **Módulo:** Bases de Datos
- **Fecha:** 2026-12-11
- **Contexto:** una entrada se usa en varias sesiones (sala, día y hora) y un comprador puede comprar varias entradas, y cada entrada la compran varios compradores.
- **Alternativas consideradas:**
  1. Guardar los DNI de los compradores en una columna de texto de `entradas`. Descartada: no permite claves foráneas ni consultar por comprador.
  2. Tablas intermedias `salas_entradas` y `entradas_compradores`, con clave primaria compuesta.
- **Decisión:** opción 2.
- **Consecuencias:** las claves foráneas llevan `ON DELETE CASCADE` y `ON UPDATE CASCADE`, así que borrar una película arrastra sus salas, entradas y compras. La aplicación necesita gestionar estas dos tablas.

## DT-03. Código Java separado en paquetes app, modelo y servicio

- **Módulo:** Programación
- **Fecha:** 2026-12-11
- **Contexto:** la aplicación de consola tiene menús, datos y lógica, y había que organizar el código para que fuera fácil de entender y mantener.
- **Alternativas consideradas:**
  1. Todo el código en una sola clase `Main`. Descartada: mezclaría el menú, los datos y las reglas, y sería difícil de leer y de repartir entre dos personas.
  2. Tres paquetes: `app` (menú y entrada por teclado), `modelo` (`Pista`, `Reserva`, `Usuario`) y `servicio` (`GestorReservas`, `GestorUsuarios`).
- **Decisión:** opción 2. Es la estructura del proyecto de ejemplo del polideportivo, que usamos como base del módulo de Programación.
- **Consecuencias:** cada clase tiene una sola responsabilidad. El código Java no corresponde todavía a las tablas de Zinemaldi (`compradores`, `peliculas`...), como se anota en `pendientes.md`.