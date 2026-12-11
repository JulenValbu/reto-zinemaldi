# Trazabilidad

**Funcionalidad:** compra de una entrada para una película del festival.

| Capa | Elemento | Detalle |
|------|----------|---------|
| Web | `index.html` | Información de la película y horarios que ve el usuario antes de comprar |
| Java | `Reto1Grupo2` (opción «Comprar entrada» del menú) | Pide película, hora y número de entradas, calcula el coste (`String.format("%.2f", coste)`) y lo muestra |
| BBDD | tablas `entradas`, `compradores`, `entradas_compradores`, `peliculas`, `sala`, `salas_entradas` | Relacionan la entrada con la película, la sala y el comprador |

**Recorrido:** el usuario consulta la película y los horarios en la web, inicia sesión en la aplicación Java y elige «Comprar entrada» en el menú. La clase `Reto1Grupo2` recoge los datos, calcula el coste y lo muestra. En el modelo de datos, la compra se representa con una fila en `entradas` unida al comprador mediante `entradas_compradores` y a su sala mediante `salas_entradas`. Actualmente el código Java no persiste la compra en la base de datos (ver `P-03` en `pendientes.md`).
