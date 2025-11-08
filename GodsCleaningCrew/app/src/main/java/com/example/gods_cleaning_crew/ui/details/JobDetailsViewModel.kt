package com.example.gods_cleaning_crew.ui.details

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.gods_cleaning_crew.data.FakeJobRepository
import com.example.gods_cleaning_crew.data.JobDetails
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class JobDetailsViewModel(private val jobId: String) : ViewModel() {

    private val _jobDetails = MutableStateFlow<JobDetails?>(null)
    val jobDetails: StateFlow<JobDetails?> = _jobDetails.asStateFlow()

    private val _beforePhotos = MutableStateFlow<List<Uri>>(emptyList())
    val beforePhotos: StateFlow<List<Uri>> = _beforePhotos.asStateFlow()

    private val _afterPhotos = MutableStateFlow<List<Uri>>(emptyList())
    val afterPhotos: StateFlow<List<Uri>> = _afterPhotos.asStateFlow()

    init {
        FakeJobRepository.getJobDetails(jobId)?.let { details ->
            _jobDetails.value = details
            _beforePhotos.value = details.beforePhotos
            _afterPhotos.value = details.afterPhotos
        }
    }

    fun toggleStep(index: Int) {
        val current = _jobDetails.value ?: return
        val updatedSteps = current.steps.mapIndexed { idx, step ->
            if (idx == index) {
                step.copy(isComplete = !step.isComplete)
            } else {
                step
            }
        }
        _jobDetails.value = current.copy(steps = updatedSteps)
    }

    fun addBeforePhoto(uri: Uri) {
        _beforePhotos.value = _beforePhotos.value + uri
    }

    fun addAfterPhoto(uri: Uri) {
        _afterPhotos.value = _afterPhotos.value + uri
    }

    companion object {
        fun provideFactory(jobId: String): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return JobDetailsViewModel(jobId) as T
                }
            }
    }
}
