package com.example.gods_cleaning_crew.data

object FakeJobRepository {

    private val jobs = listOf(
        Job("j123", "City of Toronto", "123 Main St, Toronto", JobType.BIOHAZARD, JobStatus.NEW),
        Job("j124", "Private Residence", "456 Oak Ave, Richmond Hill", JobType.UNATTENDED_DEATH, JobStatus.IN_PROGRESS),
        Job("j125", "TD Insurance", "789 King St W, Toronto", JobType.HOARDING, JobStatus.COMPLETED)
    )

    fun getJobs(): List<Job> = jobs

    fun getJobDetails(jobId: String): JobDetails? {
        val job = jobs.find { it.id == jobId } ?: return null

        // This is the 5-step process from their website
        val steps = listOf(
            RemediationStep("1. Access & Analyze", "Complete assessment, walk-through, and documentation.", false),
            RemediationStep("2. Process Setup", "Isolate contaminated area with cross-contamination protocol.", false),
            RemediationStep("3. Remove & Remediate", "Remove all visible and invisible traces of bio-hazardous materials.", false),
            RemediationStep("4. Disinfect & Clean", "Deodorize and disinfect the area using EPA-rated disinfectants.", false),
            RemediationStep("5. Final Verifications", "Post-cleanup check to ensure the area is sanitized and habitable.", false)
        )

        return JobDetails(
            job = job,
            steps = steps,
            beforePhotos = emptyList(),
            afterPhotos = emptyList()
        )
    }
}
