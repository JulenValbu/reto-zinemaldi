# Diccionario de datos

<!-- LAB 03: una sección por cada tabla de la base de datos, con TODAS sus
     columnas. El ejemplo es genérico: sustituidlo por vuestras tablas. -->

## Tabla `peliculas`

Guarda las películas del festival.

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| titulo | VARCHAR(150) | No | PK | | Título de la película; la identifica |
| director | VARCHAR(100) | No | | | Director de la película |
| duracion | INT | No | | | Duración de la película (unidad no indicada en el script) |
| añolanzamiento | INT | No | | | Año de estreno |
| genero | VARCHAR(50) | Sí | | | Género de la película |
| paisorigen | VARCHAR(50) | Sí | | | País de origen |
| sinopsis | TEXT | Sí | | | Resumen del argumento |

## Tabla `sala`

Guarda las salas de proyección y la película asignada a cada una.

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| numsala | INT | No | PK | | Número de la sala; la identifica |
| capacidad | INT | No | | | Número de asientos de la sala |
| titulo | VARCHAR(150) | No | FK → peliculas.titulo | ON DELETE CASCADE, ON UPDATE CASCADE | Película que se proyecta en la sala |

## Tabla `entradas`

Guarda las entrada que se venden para cada película.

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| identradas | INT | No | PK | | Identificador de la entrada |
| precio | DECIMAL(8,2) | No | | | Precio de la entrada |
| stock | INT | No | | DEFAULT 0 | Entradas disponibles para la venta |
| titulo | VARCHAR(150) | No | FK → peliculas.titulo | ON DELETE CASCADE, ON UPDATE CASCADE | Película a la que da acceso |

## Tabla `compradores`

Guarda las personas que compran entradas.

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| dni | VARCHAR(15) | No | PK | | DNI del comprador; lo identifica |
| correo | VARCHAR(100) | No | | | Correo electrónico (no es UNIQUE en el script) |
| nombre | VARCHAR(50) | No | | | Nombre del comprador |
| apellido | VARCHAR(50) | No | | | Apellido del comprador |
| telefono | VARCHAR(20) | Sí | | | Teléfono de contacto |

## Tabla `salas_entradas`

Indica en qué sala, día y hora se usa cada entrada.

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| numsala | INT | No | PK, FK → sala.numsala | ON DELETE CASCADE, ON UPDATE CASCADE | Sala de la sesión |
| identradas | INT | No | PK, FK → entradas.identradas | ON DELETE CASCADE, ON UPDATE CASCADE | Entrada asociada a la sesión |
| dia | DATE | No | | | Día de la sesión |
| hora | TIME | No | | | Hora de la sesión |

## Tabla `entradas_compradores`

Registra qué entradas ha comprado cada comprador y cuántas.

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| identradas | INT | No | PK, FK → entradas.identradas | ON DELETE CASCADE, ON UPDATE CASCADE | Entrada comprada |
| dni | VARCHAR(15) | No | PK, FK → compradores.dni | ON DELETE CASCADE, ON UPDATE CASCADE | Comprador |
| cantidad | INT | No | | DEFAULT 1 | Número de entradas compradas |
