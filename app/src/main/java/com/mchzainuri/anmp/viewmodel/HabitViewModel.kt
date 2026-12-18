package com.mchzainuri.anmp.viewmodel

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.mchzainuri.anmp.model.Habit
import com.mchzainuri.anmp.model.HabitDatabase
import com.mchzainuri.anmp.model.User
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class HabitViewModel(application: Application) : AndroidViewModel(application) {
    private val db = HabitDatabase.getDatabase(application)
    private val habitDao = db.habitDao()
    private val userDao = db.userDao()

    private val sharedPrefs = application.getSharedPreferences("habit_tracker_prefs", Context.MODE_PRIVATE)

    private val _habits = MutableLiveData<List<Habit>>()
    val habits: LiveData<List<Habit>> get() = _habits

    val selectedHabit = MutableLiveData<Habit>()

    init {
        // Seed akun default ke tabel User (Room) jika belum ada
        viewModelScope.launch(Dispatchers.IO) {
            if (userDao.getUserByUsername("student") == null) {
                userDao.insertUser(User(username = "student", password = "123"))
            }
        }
    }

    fun getActiveUser(): String {
        return sharedPrefs.getString("active_user", "") ?: ""
    }

    fun logout() {
        sharedPrefs.edit().remove("active_user").apply()
    }

    fun login(username: String, password: String, onResult: (Boolean) -> Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            val user = userDao.login(username, password)
            if (user != null) {
                sharedPrefs.edit().putString("active_user", user.username).apply()
                withContext(Dispatchers.Main) { onResult(true) }
            } else {
                withContext(Dispatchers.Main) { onResult(false) }
            }
        }
    }

    fun fetchHabits() {
        val currentUser = getActiveUser()
        if (currentUser.isEmpty()) return

        viewModelScope.launch(Dispatchers.IO) {
            val list = habitDao.getHabitsByUser(currentUser)
            _habits.postValue(list)
        }
    }

    fun fetchHabitById(id: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            val habit = habitDao.getHabitById(id)
            habit?.let {
                selectedHabit.postValue(it)
            }
        }
    }

    fun addHabit(name: String, desc: String, goal: Int, unit: String, iconResId: Int) {
        val currentUser = getActiveUser()
        if (currentUser.isEmpty()) return

        viewModelScope.launch(Dispatchers.IO) {
            val habit = Habit(
                name = name,
                description = desc,
                currentProgress = 0,
                goal = goal,
                unit = unit,
                iconResId = iconResId,
                username = currentUser
            )
            habitDao.insertHabit(habit)
            fetchHabits()
        }
    }

    fun updateProgress(id: Int, delta: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            val habit = habitDao.getHabitById(id)
            if (habit != null) {
                val newProgress = (habit.currentProgress + delta).coerceIn(0, habit.goal)
                habit.currentProgress = newProgress
                habitDao.updateHabit(habit)
                fetchHabits()
            }
        }
    }

    fun updateHabit(habit: Habit, onComplete: () -> Unit = {}) {
        viewModelScope.launch(Dispatchers.IO) {
            // Pastikan progress tidak melebihi goal baru jika goal diperkecil
            if (habit.currentProgress > habit.goal) {
                habit.currentProgress = habit.goal
            }
            habitDao.updateHabit(habit)
            fetchHabits()
            withContext(Dispatchers.Main) { onComplete() }
        }
    }
}