import java.io.Serializable

data class GoalData(
    var goal: String = "",          // Цель
    var date: String = "",          // Дата в формате "yyyy-MM-dd"
    var time: String = ""           // Время в формате "HH:mm"
) : Serializable