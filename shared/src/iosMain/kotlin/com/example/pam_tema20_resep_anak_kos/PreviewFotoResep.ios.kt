package com.example.pam_tema20_resep_anak_kos

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.UIKitView
import kotlinx.cinterop.addressOf
import kotlinx.cinterop.usePinned
import platform.Foundation.NSData
import platform.UIKit.UIImage
import platform.UIKit.UIImageView
import platform.UIKit.UIViewContentModeScaleAspectFill

@Composable
actual fun PreviewFotoResep(bytes: ByteArray, modifier: Modifier) {
    val imageData = bytes.usePinned { pinned ->
        NSData.create(bytes = pinned.addressOf(0), length = bytes.size.toULong())
    }
    val image = UIImage.imageWithData(imageData)
    UIKitView(
        factory = {
            UIImageView().apply {
                contentMode = UIViewContentModeScaleAspectFill
                clipsToBounds = true
                this.image = image
            }
        },
        modifier = modifier
    )
}
