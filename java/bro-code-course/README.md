# Bro Code Java course

Working through Bro Code's Java course on YouTube, with [Exercism's Java track](https://exercism.org/tracks/java) for practice and [dev.java](https://dev.java/learn/) for newer Java features.

## Layout

One file per lesson in `src/lessons/`, each with its own `main`:

```
src/lessons/
  L01_IntroductionToJava.java
  L02_Variables.java
  L03_UserInput.java
  ...
```

Every file starts with `package lessons;`, and its class name matches the file name exactly
(`public class L02_Variables` in `L02_Variables.java`). Numbers come after `L` (for "lesson")
because a class name can't start with a digit; two digits keep lesson 10 after lesson 9.

A lesson that needs several classes working together (e.g. `Car` + `Main`) gets its own folder
and package instead, e.g. `src/lessons/l39_oop/`, so its class names can't clash with other lessons.

## Run

Open **this folder** in VS Code, then click **Run** above `main` in the lesson's file.

From the terminal:

```bash
javac -d bin $(find src -name '*.java')
java -cp bin lessons.L02_Variables
java -cp bin lessons.l39_oop.L39_ObjectOrientedProgramming
```

Compiled classes go to `bin/` (ignored by git). Put any `.jar` libraries the course uses in `lib/`.
