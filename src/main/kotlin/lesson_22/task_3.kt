package lesson_22

data class Book(
    val title: String,
    val author: String,
    val Year: Int,
)

fun main() {
    val book = Book("Думай и богатей", "Наполеон Хилл", 1937)
    val (title, author, year) = book
    println("$title, $author, $year")
}