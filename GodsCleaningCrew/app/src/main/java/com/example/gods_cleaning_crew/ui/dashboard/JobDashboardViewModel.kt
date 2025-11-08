package com.example.gods_cleaning_crew.ui.dashboard

import androidx.lifecycle.ViewModel
import com.example.gods_cleaning_crew.data.FakeJobRepository
import com.example.gods_cleaning_crew.data.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class JobDashboardViewModel : ViewModel() {

    private val _jobs = MutableStateFlow(FakeJobRepository.getJobs())
    val jobs: StateFlow<List<Job>> = _jobs.asStateFlow()
}
