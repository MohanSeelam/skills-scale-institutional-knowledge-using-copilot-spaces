package docs.kotlinexamples

data class DashboardItem(
    val title: String,
    val value: String,
)

fun dashboardItems(): List<DashboardItem> = listOf(
    DashboardItem("Active projects", "12"),
    DashboardItem("Completed milestones", "34"),
    DashboardItem("Open risks", "5"),
)

fun main() {
    dashboardItems().forEach { item ->
        println("${item.title}: ${item.value}")
    }
}
