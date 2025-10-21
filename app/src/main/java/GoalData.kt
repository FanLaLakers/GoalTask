import java.io.Serializable

data class GoalData(
    var goal: String = "",
    var date: String = "",
    var time: String = ""
) : Serializable
