package com.example.pam_tema20_resep_anak_kos

import androidx.compose.runtime.Composable
import kotlinx.cinterop.addressOf
import kotlinx.cinterop.usePinned
import platform.AVFoundation.AVCaptureDevice
import platform.AVFoundation.AVAuthorizationStatusAuthorized
import platform.AVFoundation.AVAuthorizationStatusDenied
import platform.AVFoundation.AVAuthorizationStatusNotDetermined
import platform.AVFoundation.AVAuthorizationStatusRestricted
import platform.AVFoundation.AVMediaTypeVideo
import platform.Foundation.NSData
import platform.UIKit.UIApplication
import platform.UIKit.UIApplicationOpenSettingsURLString
import platform.UIKit.UIImage
import platform.UIKit.UIImageJPEGRepresentation
import platform.UIKit.UIImagePickerController
import platform.UIKit.UIImagePickerControllerDelegateProtocol
import platform.UIKit.UIImagePickerControllerOriginalImage
import platform.UIKit.UIImagePickerControllerSourceTypeCamera
import platform.UIKit.UINavigationControllerDelegateProtocol
import platform.darwin.dispatch_async
import platform.darwin.dispatch_get_main_queue
import platform.Foundation.NSURL
import platform.darwin.NSObject

private class PhotoPickerDelegate(
    val onPhoto: (ByteArray) -> Unit
) : NSObject(), UIImagePickerControllerDelegateProtocol, UINavigationControllerDelegateProtocol {
    override fun imagePickerController(picker: UIImagePickerController, didFinishPickingMediaWithInfo: Map<Any?, *>) {
        val image = didFinishPickingMediaWithInfo[UIImagePickerControllerOriginalImage] as? UIImage
        image?.let { UIImageJPEGRepresentation(it, 0.9)?.toByteArray()?.let(onPhoto) }
        picker.dismissViewControllerAnimated(true, completion = null)
    }

    override fun imagePickerControllerDidCancel(picker: UIImagePickerController) {
        picker.dismissViewControllerAnimated(true, completion = null)
    }
}

private fun NSData.toByteArray(): ByteArray {
    val result = ByteArray(length.toInt())
    result.usePinned { pinned ->
        platform.posix.memcpy(pinned.addressOf(0), bytes, length)
    }
    return result
}

private var photoDelegate: PhotoPickerDelegate? = null

@Composable
actual fun rememberPemilihFoto(
    onFotoDipilih: (ByteArray) -> Unit,
    onIzinDitolak: (permanen: Boolean) -> Unit
): () -> Unit = {
    val status = AVCaptureDevice.authorizationStatusForMediaType(AVMediaTypeVideo)
    when (status) {
        AVAuthorizationStatusAuthorized -> tampilkanKamera(onFotoDipilih) { onIzinDitolak(false) }
        AVAuthorizationStatusNotDetermined -> AVCaptureDevice.requestAccessForMediaType(AVMediaTypeVideo) { diberikan ->
            dispatch_async(dispatch_get_main_queue()) {
                if (diberikan) tampilkanKamera(onFotoDipilih) { onIzinDitolak(false) } else onIzinDitolak(false)
            }
        }
        AVAuthorizationStatusDenied, AVAuthorizationStatusRestricted -> onIzinDitolak(true)
        else -> onIzinDitolak(false)
    }
}

private fun tampilkanKamera(onFotoDipilih: (ByteArray) -> Unit, onTidakTersedia: () -> Unit) {
    val controller = UIApplication.sharedApplication.keyWindow?.rootViewController
    if (controller == null || !UIImagePickerController.isSourceTypeAvailable(UIImagePickerControllerSourceTypeCamera)) {
        onTidakTersedia()
        return
    }
    photoDelegate = PhotoPickerDelegate(onFotoDipilih)
    val picker = UIImagePickerController()
    picker.sourceType = UIImagePickerControllerSourceTypeCamera
    picker.delegate = photoDelegate
    controller.presentViewController(picker, animated = true, completion = null)
}

actual fun bukaPengaturanAplikasi() {
    NSURL.URLWithString(UIApplicationOpenSettingsURLString)?.let {
        UIApplication.sharedApplication.openURL(it, options = emptyMap<Any?, Any>(), completionHandler = null)
    }
}