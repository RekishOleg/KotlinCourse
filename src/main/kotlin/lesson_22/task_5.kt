package lesson_22

data class GalacticGuide(
    val name: String,
    val description: String,
    val date: String,
    val distance: Double,
)

fun main() {
    val galacticGuide = GalacticGuide(
        "Alpha Centauri",
        "Danger place",
        "11.11.1111",
        1000.0
    )

    val (name, description, date, distance) = galacticGuide
    println("$name, $description, $date, $distance")
}