package com.example.gymbooking.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.workDataOf
import com.example.gymbooking.GymApplication
import com.example.gymbooking.data.GymClass
import com.example.gymbooking.notifications.ReminderWorker
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.TimeUnit

enum class SortMode { BY_TIME, BY_NAME, BY_FREE_SPOTS }

class ClassesViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = (application as GymApplication).repository

    val classes = repository.classes
    val sortMode = MutableStateFlow(SortMode.BY_TIME)

    fun setSortMode(mode: SortMode) {
        sortMode.value = mode
    }

    fun classById(id: Long) = repository.classById(id)

    fun book(gymClass: GymClass, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            if (gymClass.spotsLeft > 0) {
                repository.book(gymClass)
                scheduleReminder(gymClass)
                onResult(true)
            } else {
                onResult(false)
            }
        }
    }

    private fun scheduleReminder(gymClass: GymClass) {
        val delayMs = gymClass.startTime - System.currentTimeMillis() - TimeUnit.HOURS.toMillis(1)
        val effectiveDelay = if (delayMs > 0) delayMs else 15_000L

        val formatter = SimpleDateFormat("EEE, dd MMM HH:mm", Locale.getDefault())
        val request = OneTimeWorkRequestBuilder<ReminderWorker>()
            .setInitialDelay(effectiveDelay, TimeUnit.MILLISECONDS)
            .setInputData(
                workDataOf(
                    ReminderWorker.KEY_CLASS_NAME to gymClass.name,
                    ReminderWorker.KEY_CLASS_TIME to formatter.format(Date(gymClass.startTime))
                )
            )
            .build()

        WorkManager.getInstance(getApplication()).enqueue(request)
    }
}
