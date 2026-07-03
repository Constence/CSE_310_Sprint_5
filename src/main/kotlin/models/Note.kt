package models

data class Note(
    val id: Int,
    val semester: String,
    val className: String,
    val title: String,
    val content: String,
    val dateCreated: String
)
