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

| Relación | Cardinalidad | Lectura en los dos sentidos | Al borrar |
| --- | --- | --- | --- |

| PELICULAS - SALAS | 1:N | Una pelicula se emite en una o mas salas; cada sala emite una pelicula en una hora y dia en específico | `ON DELETE CASCADE` : La pelicula no se puede borrar si tiene una o mas emisiones, `ON UPDATE CASCADE` : Cuando hay un cambio en la peliculas se propaga a las salas |
| PELICULAS - ENTRADAS | 1:N | Una pelicula puede tener 0 o muchas entradas para una sesion; cada entrada sirve solo para una pelicula en una hora y dia en específico | `ON DELETE CASCADE` : La pelicula no se puede borrar si tiene una o mas emisiones, `ON UPDATE CASCADE` : Cuando hay un cambio en la peliculas se propaga a las entradas |
| <...> | <...> | <...> | <...> |

## Transformación desde el modelo E-R

<Qué entidades o relaciones del DER han cambiado al pasar a tablas. Por ejemplo: la relación N:M entre USUARIO y ACTIVIDAD se convierte en la tabla INSCRIPCION.>

## Diagrama (opcional, Mermaid)

<!-- GitHub y GitLab dibujan este bloque. Sustituid el ejemplo o borradlo. -->

```mermaid
erDiagram
    USUARIO ||--o{ RESERVA : realiza
    USUARIO {
        int id_usuario PK
        varchar nombre
        varchar email UK
        date fecha_alta
    }
    RESERVA {
        int id_reserva PK
        date fecha
        int id_usuario FK
    }
```
