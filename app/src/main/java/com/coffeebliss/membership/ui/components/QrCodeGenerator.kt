package com.coffeebliss.membership.ui.components

import android.graphics.Bitmap
import android.graphics.Color
import com.google.zxing.BarcodeFormat
import com.google.zxing.qrcode.QRCodeWriter

fun generateQrCode(content: String, size: Int = 512): Bitmap {
    val writer = QRCodeWriter()
    val bitMatrix = writer.encode(content, BarcodeFormat.QR_CODE, size, size)
    val bitmap = Bitmap.createBitmap(size, size, Bitmap.Config.RGB_565)
    for (x in 0 until size) {
        for (y in 0 until size) {
            bitmap.setPixel(
                x, y,
                if (bitMatrix[x, y]) Color.BLACK else Color.WHITE
            )
        }
    }
    return bitmap
}

// Helper: menentukan status member berdasarkan total poin
fun memberStatus(points: Int): String = when {
    points >= 300 -> "Platinum"
    points >= 100 -> "Gold"
    else -> "Silver"
}

// Helper: memformat ID member, contoh -> MBR00123
fun formatMemberId(id: Int): String = "MBR%05d".format(id)