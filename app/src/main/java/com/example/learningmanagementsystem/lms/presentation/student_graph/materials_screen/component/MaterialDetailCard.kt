import android.content.Intent
import android.net.Uri
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.PostAdd
import androidx.compose.material.icons.filled.Slideshow
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.learningmanagementsystem.lms.domain.model.student.GetMaterialsRequestModel


fun getMaterialIntent(fileUrl: String, type: Int): Intent {
    return when (type) {
        4 -> Intent(Intent.ACTION_VIEW, Uri.parse(fileUrl)) // LINK
        1 -> Intent(Intent.ACTION_VIEW).apply { // VIDEO
            setDataAndType(Uri.parse(fileUrl), "video/*")
        }

        5 -> Intent(Intent.ACTION_VIEW).apply { // IMAGE
            setDataAndType(Uri.parse(fileUrl), "image/*")
        }

        6 -> Intent(Intent.ACTION_VIEW).apply { // PDF
            setDataAndType(Uri.parse(fileUrl), "application/pdf")
        }

        2 -> Intent(Intent.ACTION_VIEW).apply { // DOCUMENT
            setDataAndType(Uri.parse(fileUrl), "application/msword")
        }

        3 -> Intent(Intent.ACTION_VIEW).apply { // PRESENTATION
            setDataAndType(Uri.parse(fileUrl), "application/vnd.ms-powerpoint")
        }

        else -> Intent(Intent.ACTION_VIEW, Uri.parse(fileUrl)) // DEFAULT
    }
}


fun GetMaterialsRequestModel.getMaterialIcon(): ImageVector {
    return when (this.type) {
        0 -> Icons.Default.MenuBook        // LECTURE
        1 -> Icons.Default.PlayArrow       // VIDEO
        2 -> Icons.Default.Description     // DOCUMENT
        3 -> Icons.Default.Slideshow       // PRESENTATION
        4 -> Icons.Default.Link            // LINK
        5 -> Icons.Default.Image           // IMAGE (fallback icon)
        6 -> Icons.Default.PictureAsPdf    // PDF
        7 -> Icons.Default.PostAdd         // POST
        else -> Icons.Default.Info         // Default
    }
}

fun GetMaterialsRequestModel.getButtonText(): String {
    return when (this.type) {
        0 -> "Open Lecture"
        1 -> "Play Video"
        2 -> "Open Document"
        3 -> "Open Presentation"
        4 -> "Open Link"
        5 -> "View Image"
        6 -> "Open PDF"
        7 -> "View Post"
        else -> "Open"
    }
}

fun GetMaterialsRequestModel.getMaterialTypeName(): String {
    return when (this.type) {
        0 -> "Lecture"
        1 -> "Video"
        2 -> "Document"
        3 -> "Presentation"
        4 -> "Link"
        5 -> "Image"
        6 -> "PDF"
        7 -> "Post"
        else -> "Unknown"
    }
}