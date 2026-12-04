# Modelo relacional



```text
PELICULAS (Título PK, Director, Durción, AñoLanzamiento, Género, PaisOrigen, Sinopsis)
SALAS (NumSala PK, Capacidad, Título FK → PELICULAS.Título)
SALAS_ENTRADAS (NumSala PK FK → SALA.NumSala, IdEntradas PK FK → ENTRADAS.IdEntradas, Dia, Hora)
ENTRADAS (IdEntradas PK , Precio, Stock, Título FK → PELICULAS.Título)
ENTRADAS_COMPRADORES (IdEntradas PK FK → ENTRADAS.IdEntradas, Dni PK FK → COMPRADORES.Dni, Cantidad)
COMPRADORES (Dni PK, Correo Nombre, Apellido, Telefono)
```

## Relaciones

| PELICULAS - SALAS | 1:N | Una pelicula se emite en una o mas salas; cada sala emite una pelicula en una hora y dia en específico | `ON DELETE CASCADE` : La pelicula no se puede borrar si tiene una o mas emisiones, `ON UPDATE CASCADE` : Cuando hay un cambio en la peliculas se propaga a las salas |
| PELICULAS - ENTRADAS | 1:N | Una pelicula puede tener 0 o muchas entradas para una sesion; cada entrada sirve solo para una pelicula en una hora y dia en específico | `ON DELETE CASCADE` : La pelicula no se puede borrar si tiene una o mas emisiones, `ON UPDATE CASCADE` : Cuando hay un cambio en la peliculas se propaga a las entradas |
| SALAS - ENTRADAS | N:M | Una sala puede tener 0 o mas entradas para una sesion; cada entrada sirve para solo una sala en una hora y dia especifico | `ON DELETE CASCADE` : La sala no se puede borrar si tiene una o mas emisiones, `ON UPDATE CASCADE` : Cuando hay un cambio en la sala se propaga a las entradas |
| ENTRADAS - COMPRADORES | N:M | El comprador puede comprar 0 o mas entradas; cada entrada es vendida para solo uno o mas compradores | `ON DELETE CASCADE` : El comprador no se puede borrar si tiene una o mas entradas, `ON UPDATE CASCADE` : Cuando hay un cambio en la entrada se propaga al comprador |

## Transformación desde el modelo E-R

La entidad "PELICULAS" pasa a ser una tabla llamada PELICULAS.
La entidad "SALAS" pasa a ser una tabla llamada SALAS.
La entidad "ENTRADAS" pasa a ser una tabla llamada ENTRADAS.
La relacion N:M entre "SALAS - ENTRADAS" pasa a ser la tabla SALAS_ENTRADAS.
La relacion N:M entre "ENTRADAS - COMPRADORES" pasa a ser la tabla ENTRADAS_COMPRADORES.
