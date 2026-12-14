# Documentación de Programación

Documentación de la aplicación Java del reto: un programa de consola para el festival de cine de Donosti (74 edición) con inicio de sesión, consulta de películas y horarios, compra de entradas y un apartado exclusivo para prensa.

## Clases principales

| Clase | Paquete | Responsabilidad |
| --- | --- | --- |
| `Reto1Grupo2` | `reto1.plaiaundi` | Programa completo en el método `main`: inicio de sesión, menú principal, consulta de películas y horarios, compra de entradas y apartado prensa |

Por ahora el proyecto tiene una única clase. Separar la lógica en clases y métodos es una mejora prevista (ver [pendientes](../pendientes.md)).

## Resumen

| Dato | Valor |
| --- | --- |
| Archivo | `programacion/src/reto1/plaiaundi/Reto1Grupo2.java` |
| Paquete | `reto1.plaiaundi` |
| Clase principal | `Reto1Grupo2` (todo el programa está en el método `main`) |
| Entrada y salida | Consola (`Scanner` sobre `System.in`) |
| JDK | 25 |
| Base de datos | No se usa todavía (los datos están en el propio código) |

## Cómo ejecutarlo

1. Seguid el apartado [Cómo empezar](../../README.md#cómo-empezar) del README principal para instalar lo necesario e importar el proyecto en Eclipse.
2. Abrid `Reto1Grupo2.java` y ejecutadlo con *Run As > Java Application*.
3. Cuando aparezca el mensaje de bienvenida, iniciad sesión con un usuario de prueba definido en el código.

## Flujo del programa

```mermaid
flowchart TD
    A[Inicio de sesión] -->|Usuario o contraseña incorrectos| A
    A -->|Acceso correcto| B[Menú principal]
    B --> C[1. Ver películas]
    B --> D[2. Horarios]
    B --> E[3. Comprar entrada]
    B --> F[4. Apartado prensa]
    B --> G[5. Salir]
    F -->|Usuario sin acreditación| B
    F -->|Usuario con acreditación| H[Menú prensa]
    G --> I[Fin del programa]
```

### Inicio de sesión

- Pide un usuario y una contraseña numérica y los busca en los arrays de usuarios y contraseñas (la posición del usuario se guarda en `posUsu`).
- Si el usuario no existe, muestra «El usuario es incorrecto»; si existe pero la contraseña no coincide, «La contraseña es incorrecta». En ambos casos pide pulsar 0 y vuelve a empezar.
- El bucle exterior se repite mientras `accesoOk` sea falso. No hay límite de intentos ni opción de salir desde esta pantalla.

### Menú principal

| Opción | Qué hace |
| --- | --- |
| 1. Ver películas disponibles | Lista las películas del array `Peliculas`. Se vuelve al menú con 0. |
| 2. Horario de las películas | Lista las horas del array `Horas`. Se vuelve al menú con 0. |
| 3. Comprar entrada | Flujo de compra (ver siguiente apartado). |
| 4. Apartado prensa | Submenú exclusivo para usuarios acreditados. |
| 5. Salir | Muestra «Saliendo del programa...» y termina la aplicación. |
| Otro valor | Muestra un error y pide pulsar 0 para continuar. |

### Compra de entrada (opción 3)

1. Se elige película (1 a 4) o 0 para volver. Un valor fuera de rango muestra un error y se repite la pregunta.
2. Se elige la hora de la sesión. Mismo control de rango.
3. Se indica el número de entradas, que debe ser al menos 1.
4. Se calcula el coste: `entradas × 12,95 €`, formateado a dos decimales con `String.format("%.2f", coste)`.
5. Se muestra un resumen, con «entrada» o «entradas» según la cantidad.
6. Se pregunta si se vuelve al menú (0) o se compran más entradas (1).

### Apartado prensa (opción 4)

Solo entran los usuarios cuyo valor en el array `Prensa` es `true`. Los demás ven «No tienes acceso al apartado prensa» y vuelven al menú.

| Opción | Contenido |
| --- | --- |
| 1. Ruedas de prensa | Fechas, horas y sala |
| 2. Photocall | Fechas, horas y lugar |
| 3. Alfombra roja | Franjas horarias por días de la semana |
| 4. Más info | Normas de acceso y publicación de fotos |
| 5. Volver al menú inicial | Regresa al menú principal |

Cada pantalla informativa ofrece volver al menú de prensa (1) o al menú inicial (2).

## Datos que maneja el programa

Los datos están en **arrays paralelos**: la posición `i` de un array se corresponde con la posición `i` de su pareja.

| Array | Tipo | Contenido |
| --- | --- | --- |
| `Peliculas` | `String[]` | Títulos de las películas |
| `Horas` | `String[]` | Horas de las sesiones en formato 24 h |
| `Usuarios` | `String[]` | Nombres de usuario |
| `Contras` | `int[]` | Contraseñas (misma posición que su usuario) |
| `Prensa` | `boolean[]` | Si el usuario tiene acreditación de prensa (misma posición que su usuario) |

Las horas se muestran en formato 24 h, por lo que no se usan franjas de mañana, tarde o noche. Los usuarios y contraseñas del código son datos de prueba.

## Reglas y constantes

- Precio de la entrada: 12,95 €, fijo para todas las películas y sesiones.
- Acceso a prensa: depende solo del usuario, no de la contraseña ni de otros datos.
- Todas las sesiones usan la misma lista de horas, sin distinguir entre películas.

## Relación con el resto del proyecto

- **Base de datos:** el modelo `zinemaldi` ya tiene tablas de compradores, entradas, películas y salas, pero este programa todavía no se conecta a ella. La relación prevista se describe en la [trazabilidad](../trazabilidad.md).
- **Decisiones:** por qué se usan arrays paralelos y qué alternativas se descartaron, en [decisiones técnicas](../decisiones-tecnicas.md).
- **Web:** la información de películas y horarios también aparece en la web del proyecto.

## Cómo generar el Javadoc

1. En Eclipse: *Project → Generate Javadoc…*
2. Javadoc command: `javadoc` de la carpeta `bin` del JDK 25 instalado (por ejemplo, `<ruta-del-JDK>/bin/javadoc`).
3. Visibilidad: *Protected*.
4. Destination: `docs/programacion/javadoc`
5. *Extra Javadoc options*: `-encoding UTF-8 -charset UTF-8 -docencoding UTF-8`
6. Abrir `docs/programacion/javadoc/index.html` en el navegador.

Alternativa desde terminal, en la raíz del repositorio:

```bash
javadoc -d docs/programacion/javadoc -sourcepath programacion/src -subpackages reto1 -encoding UTF-8 -charset UTF-8 -docencoding UTF-8
```

## Tareas pendientes en el código

Los TODO se ven en la vista *Tasks* de Eclipse (*Window → Show View → Tasks*). La lista consolidada y clasificada está en [pendientes.md](../pendientes.md).

Limitaciones conocidas del programa actual (recogidas también en ese documento):

- Las compras no se guardan: el programa solo muestra el resumen por pantalla.
- Los usuarios, contraseñas, películas y horas están fijos en el código; no se leen de la base de datos.
- Las contraseñas están en claro y son numéricas.
- No se controla que la entrada sea un número: si se escribe texto donde se espera un número, el programa se detiene con una excepción (`InputMismatchException`).
- Todo el código está en el método `main`, lo que dificulta leerlo y reutilizarlo; una mejora natural es separarlo en métodos.
- No hay límite de intentos en el inicio de sesión.
