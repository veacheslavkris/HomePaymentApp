package com.example.homepaymentapp.uiApp


import android.content.Context
import android.net.Uri
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import java.io.File



@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun CameraGallTest()
{
    val ctx = LocalContext.current

    var imageUri by remember { mutableStateOf<Uri?>(null) }
    val cameraPermission = rememberPermissionState(android.Manifest.permission.CAMERA)


    val galleryLauncher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let { Log.d("TestGallery", it.toString()) }
    }

    if (!cameraPermission.status.isGranted) {
        LaunchedEffect(cameraPermission) {
            cameraPermission.launchPermissionRequest()
        }
    }

    val cameraLauncher = rememberLauncherForActivityResult(ActivityResultContracts.TakePicture()) { success ->
        if (success) {
            imageUri?.let { Log.d("TestCamera", it.toString()) }
        }
    }


    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center, modifier = Modifier.fillMaxSize())
    {
        Button(onClick = {
                            if (cameraPermission.status.isGranted)
                            {
                                imageUri = createImageFile(ctx)
                                cameraLauncher.launch(imageUri!!)
                            }
                         },
            modifier = Modifier.padding(top = 50.dp, bottom = 10.dp) ) { Text(text = "----- Camera -----") }


        Button(onClick = {
                            galleryLauncher.launch("image/*")
                        },
            modifier = Modifier.padding(bottom = 10.dp) ) { Text(text = "----- Gallery -----") }
    }

}

private fun createImageFile(context: Context): Uri {

    var lockObj = Any()
    synchronized(lockObj)
    {
        // Critical section
    // Only one thread can execute this block at a time
    }

    val storageDir: File? = context.getExternalFilesDir(null)
    val imageFile = File.createTempFile("JPEG_${System.currentTimeMillis()}_", ".jpg", storageDir)
    return FileProvider.getUriForFile(context, "${context.packageName}.provider", imageFile)
}



