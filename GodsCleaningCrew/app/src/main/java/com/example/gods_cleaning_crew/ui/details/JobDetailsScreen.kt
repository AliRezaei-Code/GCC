package com.example.gods_cleaning_crew.ui.details

import android.content.Context
import android.net.Uri
import android.widget.ImageView
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.viewinterop.AndroidView
import com.example.gods_cleaning_crew.data.RemediationStep
import java.io.File

@Composable
fun JobDetailsScreen(
    jobId: String,
    onBack: () -> Unit,
    viewModel: JobDetailsViewModel = viewModel(factory = JobDetailsViewModel.provideFactory(jobId))
) {
    val jobDetails by viewModel.jobDetails.collectAsState()
    val beforePhotos by viewModel.beforePhotos.collectAsState()
    val afterPhotos by viewModel.afterPhotos.collectAsState()
    val context = LocalContext.current

    var pendingBeforeUri by remember { mutableStateOf<Uri?>(null) }
    var pendingAfterUri by remember { mutableStateOf<Uri?>(null) }

    val beforePhotoLauncher = rememberLauncherForActivityResult(ActivityResultContracts.TakePicture()) { success ->
        if (success) {
            pendingBeforeUri?.let { viewModel.addBeforePhoto(it) }
        }
        pendingBeforeUri = null
    }

    val afterPhotoLauncher = rememberLauncherForActivityResult(ActivityResultContracts.TakePicture()) { success ->
        if (success) {
            pendingAfterUri?.let { viewModel.addAfterPhoto(it) }
        }
        pendingAfterUri = null
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(jobDetails?.job?.clientName ?: "Job Details") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            jobDetails?.let { details ->
                item {
                    Column {
                        Text(details.job.clientName, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                        Text(details.job.address, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(top = 4.dp))
                        Text(
                            "${details.job.type.name.replace('_', ' ')} • ${details.job.status.name.replace('_', ' ')}",
                            style = MaterialTheme.typography.labelMedium,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }
                }
                item {
                    Text("Remediation Checklist", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                }
                itemsIndexed(details.steps) { index, step ->
                    StepRow(
                        step = step,
                        onToggle = { viewModel.toggleStep(index) }
                    )
                }
            }
            item {
                PhotoSection(
                    title = "Before Photos",
                    photos = beforePhotos,
                    onAddPhotoClick = {
                        createTempImageUri(context)?.let { uri ->
                            pendingBeforeUri = uri
                            beforePhotoLauncher.launch(uri)
                        }
                    }
                )
            }
            item {
                PhotoSection(
                    title = "After Photos",
                    photos = afterPhotos,
                    onAddPhotoClick = {
                        createTempImageUri(context)?.let { uri ->
                            pendingAfterUri = uri
                            afterPhotoLauncher.launch(uri)
                        }
                    }
                )
            }
        }
    }
}

@Composable
private fun StepRow(step: RemediationStep, onToggle: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            RowWithCheckbox(step = step, onToggle = onToggle)
            Text(step.description, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(top = 4.dp))
        }
    }
}

@Composable
private fun RowWithCheckbox(step: RemediationStep, onToggle: () -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
    ) {
        Checkbox(checked = step.isComplete, onCheckedChange = { onToggle() })
        Column(modifier = Modifier.padding(start = 8.dp)) {
            Text(step.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
private fun PhotoSection(
    title: String,
    photos: List<Uri>,
    onAddPhotoClick: () -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
        Button(
            onClick = onAddPhotoClick,
            modifier = Modifier.padding(top = 8.dp)
        ) {
            Text("Add ${title.substringBefore(' ')} Photo")
        }
        if (photos.isNotEmpty()) {
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(photos) { photo ->
                    Card {
                        AndroidView(
                            factory = { context ->
                                ImageView(context).apply {
                                    scaleType = ImageView.ScaleType.CENTER_CROP
                                }
                            },
                            modifier = Modifier
                                .height(120.dp)
                                .width(120.dp),
                            update = { imageView ->
                                imageView.setImageURI(photo)
                            }
                        )
                    }
                }
            }
        } else {
            Text(
                "No photos yet.",
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}

private fun createTempImageUri(context: Context): Uri? {
    return runCatching {
        val imagesDir = File(context.cacheDir, "images").apply { mkdirs() }
        val image = File.createTempFile("gcc_photo_", ".jpg", imagesDir)
        FileProvider.getUriForFile(context, "${context.packageName}.provider", image)
    }.getOrNull()
}
