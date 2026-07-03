package storage

import models.Note
import java.io.File

class NoteStorage(private val filePath: String = "notes.json") {

    fun loadNotes(): MutableList<Note> {
        val file = File(filePath)
        if (!file.exists()) return mutableListOf()
        val notes = mutableListOf<Note>()
        try {
            var id = 0; var semester = ""; var className = ""; var title = ""
            var dateCreated = ""; val contentLines = mutableListOf<String>()
            var inContent = false

            for (line in file.readLines()) {
                when {
                    line == "---NOTE---" -> {
                        id = 0; semester = ""; className = ""; title = ""
                        dateCreated = ""; contentLines.clear(); inContent = false
                    }
                    line == "---END---" -> {
                        notes.add(Note(id, semester, className, title, contentLines.joinToString("\n"), dateCreated))
                    }
                    line == "CONTENT:" -> inContent = true
                    inContent -> contentLines.add(line)
                    line.startsWith("ID:") -> id = line.removePrefix("ID:").trim().toIntOrNull() ?: 0
                    line.startsWith("SEMESTER:") -> semester = line.removePrefix("SEMESTER:").trim()
                    line.startsWith("CLASS:") -> className = line.removePrefix("CLASS:").trim()
                    line.startsWith("TITLE:") -> title = line.removePrefix("TITLE:").trim()
                    line.startsWith("DATE:") -> dateCreated = line.removePrefix("DATE:").trim()
                }
            }
        } catch (e: Exception) {
            println("Warning: could not read notes file. Starting fresh.")
        }
        return notes
    }

    fun saveNotes(notes: List<Note>) {
        val sb = StringBuilder()
        for (note in notes) {
            sb.appendLine("---NOTE---")
            sb.appendLine("ID:${note.id}")
            sb.appendLine("SEMESTER:${note.semester}")
            sb.appendLine("CLASS:${note.className}")
            sb.appendLine("TITLE:${note.title}")
            sb.appendLine("DATE:${note.dateCreated}")
            sb.appendLine("CONTENT:")
            sb.appendLine(note.content)
            sb.appendLine("---END---")
        }
        File(filePath).writeText(sb.toString())
    }
}
