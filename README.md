# Academia APX 2026 — Demos de clase (Java)

Códigos que vemos en clase. Cada carpeta es un proyecto de Eclipse (Java 21).

| Proyecto | Temas |
|---|---|
| `Inicio` | Primeros ejemplos: paso de parámetros (inmutables vs mutables), herencia y `@Override`, primitivos y wrappers |
| `academyInicio` | Ejemplos por semana y día (`com.curso.dia3`…`dia5`, `com.semana2.dia1`…`dia3`): `String`/`StringBuilder`, interfaces funcionales y streams, ordenamiento, excepciones, arreglos |
| `generics` | Clases y métodos genéricos, tipos acotados y comodines (`?`, `? extends`, `? super`); detalle abajo |
| `tryWithResource` | `try`-with-resources y `AutoCloseable` |
| `bigDecimal` | `BigDecimal` para cálculos exactos con decimales |
| `collections` | `equals`/`hashCode` y su efecto en `HashMap` |
| `dates` | API `java.time`: `LocalDate`, `LocalTime`, `LocalDateTime`, `ZonedDateTime`, `Period`; las fechas son inmutables |
| `optional` | `Optional` desde `findAny()`: `get`, `orElse`, `orElseGet`, `orElseThrow`, `filter`/`map` y `.stream()`; comparado con `Stream` y `peek` |
| `primitivos` | `char` con un valor numérico |
| `varargs` | Sobrecarga con `int...` (qué método elige el compilador) y el vararg solo puede ir al final |

## `generics`: recorrido v0 → v10

Están en `generics/src/com/curso/`. Cada versión cambia una sola cosa respecto a la anterior, así que se recomienda leerlos en orden.

**Contenedores: de la clase concreta a la clase genérica**

| Paquete | Qué muestra |
|---|---|
| `v1` | El problema: una clase contenedora por cada tipo (`ContenedorBici`, `ContenedorMoto`…) |
| `v2` | Un solo `Contenedor` que guarda `Object`: sirve para todo, pero se pierde el tipo |
| `v3` | `Contenedor<T>`: clase genérica y operador diamante `<>` (acepta cualquier tipo, hasta `Double`) |
| `v4` | `Contenedor<T extends Transporte>`: tipo acotado; `Contenedor<Double>` ya no compila |
| `v5` | Dos parámetros de tipo: `Contenedor<T extends Transporte, U>` y un método que usa `U` |
| `v6` | Métodos genéricos `<Z> void getPrice(Z z)`, incluido uno `static`, y la llamada explícita `cont2.<Double>getPrice(...)` |
| `v7` | Un método `<U>` que **oculta** el `U` de la clase: dentro del método, `U` es otro tipo |

**Listas y comodines (jerarquía `Figura` → `Circulo`, `Cuadrado`, `Triangulo`)**

| Paquete | Qué muestra |
|---|---|
| `v0` | `List<Figura>` no es un `List<Object>`, aunque `Figura` sí sea un `Object`; primer uso de `List<?>` |
| `v8` | Comodín sin límite `List<?>`: acepta cualquier lista, pero solo para leer |
| `v9` | Comodín con límite superior `List<? extends Figura>`: acepta `List<Figura>` y `List<Circulo>`, no `List<Object>`; solo lectura |
| `v10` | Comodín con límite inferior `List<? super Figura>`: acepta `List<Figura>` y `List<Object>`, no `List<Circulo>`; **sí permite agregar** una `Figura` o subclase |

Las líneas comentadas (`//`) son casos que **no compilan**: quita el comentario para ver el error en Eclipse.

## Cómo abrirlos en Eclipse

1. Clona el repositorio:
   ```bash
   git clone https://github.com/cursosmrugerio/academyApx26-demos.git
   ```
   (o descarga el ZIP desde el botón **Code → Download ZIP**).
2. En Eclipse: **File → Import → General → Existing Projects into Workspace**.
3. En *Select root directory* elige la carpeta `academyApx26-demos` y marca los proyectos.
4. Asegúrate de tener configurado un JDK 21.

## Mantenerse al día

Los iré actualizando conforme avance el curso. Para traer los cambios:

```bash
git pull
```
