import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import com.google.gson.Gson
import android.content.Context
import java.text.SimpleDateFormat
import java.util.*

class GoalViewModel(application: Application) : AndroidViewModel(application) {

    val goalDataLiveData = MutableLiveData<GoalData>()
    private val PREFS_KEY = "goal_prefs"
    private val gson = Gson()


    fun loadData() {
        val sharedPreferences = getApplication<Application>().getSharedPreferences(PREFS_KEY, Context.MODE_PRIVATE)
        val json = sharedPreferences.getString("goalData", null)
        if (json != null) {
            val data = gson.fromJson(json, GoalData::class.java)
            goalDataLiveData.postValue(data)
        } else {
            goalDataLiveData.postValue(GoalData()) // пустые данные
        }
    }


    fun saveData(goal: String, date: String, time: String) {
        val data = GoalData(goal, date, time)
        val sharedPreferences = getApplication<Application>().getSharedPreferences(PREFS_KEY, Context.MODE_PRIVATE)
        sharedPreferences.edit().putString("goalData", gson.toJson(data)).apply()
        goalDataLiveData.postValue(data)
    }


    fun clearData() {
        val sharedPreferences = getApplication<Application>().getSharedPreferences(PREFS_KEY, Context.MODE_PRIVATE)
        sharedPreferences.edit().remove("goalData").apply()
        goalDataLiveData.postValue(GoalData())
    }


    fun isTimeExpired(dateStr: String, timeStr: String): Boolean {
        try {
            val sdfDate = SimpleDateFormat("ДД-ММ-ГГГГ", Locale.getDefault())
            val sdfTime = SimpleDateFormat("ЧЧ:мм", Locale.getDefault())

            val date = sdfDate.parse(dateStr)
            val time = sdfTime.parse(timeStr)


            val calendar = Calendar.getInstance()
            calendar.time = date!!
            val timeParts = timeStr.split(":")
            calendar.set(Calendar.HOUR_OF_DAY, timeParts[0].toInt())
            calendar.set(Calendar.MINUTE, timeParts[1].toInt())

            val targetTime = calendar.time
            val now = Date()

            return now.after(targetTime)
        } catch (e: Exception) {
            return false
        }
    }
}