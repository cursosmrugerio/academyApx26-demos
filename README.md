# Academia APX 2026 — Demos de clase (Java)

Códigos que vemos en clase. Cada carpeta es un proyecto de Eclipse (Java 21).

| Proyecto | Temas |
|---|---|
| `Inicio` | Primeros ejemplos: paso de parámetros (inmutables vs mutables), herencia y `@Override`, primitivos y wrappers |
| `academyInicio` | Ejemplos por semana y día (`com.curso.dia3`…`dia5`, `com.semana2.dia1`…`dia3`): `String`/`StringBuilder`, interfaces funcionales y streams, ordenamiento, excepciones, arreglos |
| `generics` | Genéricos y comodines (`?`, `extends`, `super`) |
| `tryWithResource` | `try`-with-resources y `AutoCloseable` |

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
