package lesson_22

import lesson_22.MainScreenViewModel.MainScreenState

class MainScreenViewModel(
    var mainScreenState: MainScreenState
) {
    data class MainScreenState(
        val data: String? = null,
        val isLoading: Boolean = false,
    )

    fun loadData() {
        mainScreenState = mainScreenState.copy(data = null, isLoading = false)
        println(mainScreenState)
        mainScreenState = mainScreenState.copy(isLoading = true)
        println(mainScreenState)
        mainScreenState = mainScreenState.copy(data = "Данные...", isLoading = false)
        println(mainScreenState)
    }

}

fun main() {
    val test1 = MainScreenViewModel(MainScreenState())
    test1.loadData()
}