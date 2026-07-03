# CSE_310_Sprint_5

I plan on learning about Kotlin and how I can use it in programming. I want to make a way to log the notes you have taken, by class and semester. I want to learn more about the language and how I could implement trees or heaps. I plan on doing 2-hour increments when I work on my project to help me be more effective. 

# Note Logger

A command-line application written in Kotlin that lets you log and organize your class notes by semester and class. Notes are saved to a local `notes.json` file so they persist between sessions.

## Features

- Add notes with a semester, class name, title, and content
- View all notes or filter by semester or class
- List all semesters and classes you have notes for
- Delete notes by ID
- Notes saved automatically to `notes.json`

## Instructions for Build and Use

**Prerequisites:** Install [IntelliJ IDEA Community Edition](https://www.jetbrains.com/idea/download/) (free). It includes Kotlin and Gradle.

Steps to build and run:

1. Open IntelliJ IDEA and choose **Open** → select the `CSE_310_Sprint_5` folder
2. IntelliJ will automatically detect the Gradle project and download dependencies
3. Once synced, open `src/main/kotlin/Main.kt` and click the green Run arrow next to `fun main()`
4. Use the menu in the terminal panel at the bottom to add and view notes

**Alternative (command line, requires Gradle installed):**
```
gradlew.bat run --console=plain
```

## Development Environment

* Kotlin 1.9.23
* Gradle 8.7
* JDK 17 (Java 17)
* kotlinx-serialization-json 1.6.3 (for saving notes to JSON)

## Useful Websites to Learn More

* [Kotlin Official Docs](https://kotlinlang.org/docs/home.html)
* [Kotlin data classes](https://kotlinlang.org/docs/data-classes.html)
* [kotlinx.serialization guide](https://github.com/Kotlin/kotlinx.serialization/blob/master/docs/serialization-guide.md)

## Future Work

The following items I plan to fix, improve, and/or add to this project in the future:

* [ ] Add search/keyword filtering across note content
* [ ] Organize notes in a tree structure by semester → class → note
* [ ] Add tags to notes for better organization