package lesson_22

class RegularBook(
    val title: String,
    val author: String,
)

data class DataBook(
    val title: String,
    val author: String,
)

fun main() {
    val regularBook1 = RegularBook("Трансерфинг реальности", "Вадим Зеланд")
    val regularBook2 = RegularBook("Трансерфинг реальности", "Вадим Зеланд")
    val dataBook1 = DataBook("Трансерфинг реальности", "Вадим Зеланд")
    val dataBook2 = DataBook("Трансерфинг реальности", "Вадим Зеланд")

    println(regularBook1 == dataBook1) //False так как сравнивается адрес в памяти и сами свойства
    println(regularBook2 == dataBook2) //False аналогично
    println(dataBook1 == dataBook2) // True сравниваются сами значения, а не адреса в памяти
    println(regularBook1 == regularBook2) //False так как сравниваются два адреса в памяти, а они разные
}