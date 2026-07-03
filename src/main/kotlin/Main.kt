import models.Note
import storage.NoteStorage
import java.time.LocalDate

fun main() {
    val storage = NoteStorage()
    val notes = storage.loadNotes()
    var nextId = if (notes.isEmpty()) 1 else notes.maxOf { it.id } + 1

    println("Welcome to the Note Logger!")

    while (true) {
        println("\n=== Note Logger ===")
        println("1. Add a note")
        println("2. View all notes")
        println("3. View notes by semester")
        println("4. View notes by class")
        println("5. List all semesters")
        println("6. List all classes")
        println("7. Delete a note")
        println("0. Exit")
        print("Choose: ")

        when (readLine()?.trim()) {
            "1" -> {
                print("Semester (e.g. Fall 2026): ")
                val semester = readLine()?.trim() ?: ""
                if (semester.isBlank()) { println("Semester cannot be empty."); continue }

                print("Class name (e.g. CSE 310): ")
                val className = readLine()?.trim() ?: ""
                if (className.isBlank()) { println("Class name cannot be empty."); continue }

                print("Note title: ")
                val title = readLine()?.trim() ?: ""
                if (title.isBlank()) { println("Title cannot be empty."); continue }

                println("Note content (press Enter twice when done):")
                val contentLines = mutableListOf<String>()
                var consecutiveEmpties = 0
                while (consecutiveEmpties < 2) {
                    val line = readLine() ?: break
                    if (line.isEmpty()) consecutiveEmpties++ else consecutiveEmpties = 0
                    contentLines.add(line)
                }
                val content = contentLines.dropLastWhile { it.isEmpty() }.joinToString("\n")

                val note = Note(
                    id = nextId++,
                    semester = semester,
                    className = className,
                    title = title,
                    content = content,
                    dateCreated = LocalDate.now().toString()
                )
                notes.add(note)
                storage.saveNotes(notes)
                println("Note #${note.id} saved!")
            }

            "2" -> displayNotes(notes)

            "3" -> {
                val semesters = notes.map { it.semester }.distinct().sorted()
                if (semesters.isEmpty()) { println("No notes yet."); continue }
                println("Available semesters:")
                semesters.forEachIndexed { i, s -> println("  ${i + 1}. $s") }
                print("Enter semester name: ")
                val input = readLine()?.trim() ?: continue
                val filtered = notes.filter { it.semester.equals(input, ignoreCase = true) }
                if (filtered.isEmpty()) println("No notes found for \"$input\".") else displayNotes(filtered)
            }

            "4" -> {
                val classes = notes.map { it.className }.distinct().sorted()
                if (classes.isEmpty()) { println("No notes yet."); continue }
                println("Available classes:")
                classes.forEachIndexed { i, c -> println("  ${i + 1}. $c") }
                print("Enter class name: ")
                val input = readLine()?.trim() ?: continue
                val filtered = notes.filter { it.className.equals(input, ignoreCase = true) }
                if (filtered.isEmpty()) println("No notes found for \"$input\".") else displayNotes(filtered)
            }

            "5" -> {
                val semesters = notes.map { it.semester }.distinct().sorted()
                if (semesters.isEmpty()) println("No semesters logged yet.")
                else { println("Semesters:"); semesters.forEach { println("  - $it") } }
            }

            "6" -> {
                val classes = notes.map { it.className }.distinct().sorted()
                if (classes.isEmpty()) println("No classes logged yet.")
                else { println("Classes:"); classes.forEach { println("  - $it") } }
            }

            "7" -> {
                print("Enter note ID to delete: ")
                val id = readLine()?.trim()?.toIntOrNull()
                if (id == null) { println("Please enter a valid number."); continue }
                val removed = notes.removeIf { it.id == id }
                if (removed) { storage.saveNotes(notes); println("Note #$id deleted.") }
                else println("No note found with ID $id.")
            }

            "0" -> { println("Goodbye!"); break }

            else -> println("Invalid option. Please choose 0-7.")
        }
    }
}

fun displayNotes(notes: List<Note>) {
    if (notes.isEmpty()) { println("No notes found."); return }
    println("\n${"-".repeat(40)}")
    notes.forEach { note ->
        println("Note #${note.id}  |  ${note.semester}  |  ${note.className}")
        println("Title   : ${note.title}")
        println("Date    : ${note.dateCreated}")
        println("Content :\n${note.content}")
        println("-".repeat(40))
    }
    println("(${notes.size} note${if (notes.size == 1) "" else "s"} shown)")
}
