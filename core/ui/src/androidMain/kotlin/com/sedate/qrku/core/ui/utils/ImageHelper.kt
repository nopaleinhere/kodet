package com.sedate.qrku.core.ui.utils

import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import androidx.core.content.FileProvider
import androidx.core.graphics.createBitmap
import androidx.core.graphics.toColorInt
import com.sedate.qrku.core.common.constants.SeConst.ONE_HUNDRED
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.io.OutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun buildKodetFileName(
	contentType: String,
	action: String,
	timestampMillis: Long? = null
): String {
	val safeContent = contentType
		.trim()
		.lowercase(Locale.ROOT)
		.replace(Regex("[^a-z0-9]+"), "_")
		.trim('_')
		.ifEmpty { "qr" }

	val safeAction = action
		.trim()
		.lowercase(Locale.ROOT)
		.replace(Regex("[^a-z0-9]+"), "_")
		.trim('_')
		.ifEmpty { "create" }

	val dateStr = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.ROOT)
		.format(Date(timestampMillis ?: System.currentTimeMillis()))

	return "${safeContent}_${safeAction}_kodet_${dateStr}.png"
}

fun saveBitmapToGallery(
	context: Context,
	bitmap: Bitmap,
	filename: String = buildKodetFileName("qr", "create")
): Uri? {
	val resolver = context.contentResolver
	val finalName = if (filename.endsWith(".png", ignoreCase = true)) filename else "$filename.png"
	val mimeType = "image/png"

	val values = ContentValues().apply {
		put(
			MediaStore.MediaColumns.DISPLAY_NAME,
			finalName
		)
		put(
			MediaStore.MediaColumns.MIME_TYPE,
			mimeType
		)
		if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
			put(
				MediaStore.MediaColumns.RELATIVE_PATH,
				Environment.DIRECTORY_PICTURES
			)
		}
	}

	var uri: Uri? = null
	try {
		uri = resolver.insert(
			MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
			values
		)
		uri?.let {
			val outputStream: OutputStream? = resolver.openOutputStream(it)
			outputStream?.use { stream ->
				bitmap.compress(
					Bitmap.CompressFormat.PNG,
					100,
					stream
				)
			}
		} ?: throw IOException("Failed to create new MediaStore record.")
		return uri
	} catch (e: IOException) {
		e.printStackTrace()
		if (uri != null) {
			resolver.delete(
				uri,
				null,
				null
			)
		}
		return null
	}
}

fun shareBitmap(
	context: Context,
	bitmap: Bitmap,
	filename: String = buildKodetFileName("qr", "create")
) {
	val watermarkedBitmap = bitmap.withQrkuWatermark()
	val finalName = if (filename.endsWith(".png", ignoreCase = true)) filename else "$filename.png"

	val cachePath = File(
		context.cacheDir,
		"images"
	)
	cachePath.mkdirs()

	val file = File(
		cachePath,
		finalName
	)

	FileOutputStream(file).use {
		watermarkedBitmap.compress(
			Bitmap.CompressFormat.PNG,
			Int.ONE_HUNDRED,
			it
		)
	}

	val uri: Uri = FileProvider.getUriForFile(
		context,
		"${context.packageName}.provider",
		file
	)

	val intent = Intent(Intent.ACTION_SEND).apply {
		type = "image/png"
		putExtra(Intent.EXTRA_STREAM, uri)
		addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
	}

	context.startActivity(
		Intent.createChooser(
			intent,
			"Share Kodet"
		)
	)
}

fun Bitmap.withQrkuWatermark(): Bitmap {
	val extraBottomSpace = 76

	val result = createBitmap(width, height + extraBottomSpace)

	val canvas = Canvas(result)

	canvas.drawColor(Color.WHITE)

	canvas.drawBitmap(
		this,
		0f,
		0f,
		null
	)

	val qrkuPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
		color = "#0284C7".toColorInt()
		textSize = 52f
		typeface = Typeface.create(
			Typeface.DEFAULT,
			Typeface.BOLD
		)
	}

	val sedatePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
		color = Color.BLACK
		textSize = 18f
		typeface = Typeface.create(
			Typeface.DEFAULT,
			Typeface.NORMAL
		)
	}

	val qrkuText = "Kodet"
	val sedateText = "with Sedate"

	val qrkuWidth = qrkuPaint.measureText(qrkuText)
	val sedateWidth = sedatePaint.measureText(sedateText)

	val totalWidth = maxOf(
		qrkuWidth,
		sedateWidth
	)

	val qrkuX = width - totalWidth - 32f
	val sedateX = width - totalWidth - 16f

	val qrkuY = height + 34f
	val sedateY = qrkuY + 12f

	canvas.drawText(
		qrkuText,
		qrkuX,
		qrkuY,
		qrkuPaint
	)

	canvas.drawText(
		sedateText,
		sedateX,
		sedateY,
		sedatePaint
	)

	return result
}
