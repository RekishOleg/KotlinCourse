package lesson_21


fun Map<String, Int>.maxCategory(): String {

    return this.entries.maxByOrNull { it.value }?.key ?: "Навыков нет"

}

fun main() {
    val skills = mapOf("strength" to 12, "agility" to 30, "intellect" to 7)
    val nullSkills = mapOf<String, Int>()
    println(skills.maxCategory())
    println(nullSkills.maxCategory())
}