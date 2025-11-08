package com.example.gods_cleaning_crew.data

import android.net.Uri

// Represents a single cleanup job
data class Job(
    val id: String,
    val clientName: String,
    val address: String,
    val type: JobType,
    val status: JobStatus
)

// Enum for the different types of jobs
enum class JobType {
    UNATTENDED_DEATH,
    HOMICIDE,
    HOARDING,
    BIOHAZARD
}

// Enum for the job status
enum class JobStatus {
    NEW,
    IN_PROGRESS,
    COMPLETED
}

// Represents one step in their 5-step process
data class RemediationStep(
    val title: String,
    val description: String,
    var isComplete: Boolean = false
)

// Represents the full job details with documentation
data class JobDetails(
    val job: Job,
    val steps: List<RemediationStep>,
    val beforePhotos: List<Uri>,
    val afterPhotos: List<Uri>
)
