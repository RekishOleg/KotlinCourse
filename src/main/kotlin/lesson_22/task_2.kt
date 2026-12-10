package lesson_22

class RegularBook1(
    val title: String,
    val author: String,
)

data class DataBook1(
    val title: String,
    val author: String,
)

fun main() {
    val regularBook1 = RegularBook1("Трансерфинг реальности", "Вадим Зеланд")
    val dataBook1 = DataBook1("Трансерфинг реальности", "Вадим Зеланд")

    println(dataBook1) // выводятся данные в читаемом формате так как у классов данных есть переопределенный метод toString
    println(regularBook1) //Выводит ссылку в памяти
}