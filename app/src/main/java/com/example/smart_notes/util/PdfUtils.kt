package com.example.smart_notes.util // UPDATED PACKAGE

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import android.text.StaticLayout
import android.text.TextPaint
import java.io.OutputStream

object PdfUtils {
    fun createPdf(outputStream: OutputStream, title: String, content: String) {
        val document = PdfDocument()
        val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create()
        val page = document.startPage(pageInfo)
        val canvas: Canvas = page.canvas
        val width = pageInfo.pageWidth
        val margin = 40f

        val titlePaint = TextPaint().apply {
            color = Color.BLACK
            textSize = 24f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        }

        val contentPaint = TextPaint().apply {
            color = Color.DKGRAY
            textSize = 14f
            typeface = Typeface.DEFAULT
        }

        canvas.drawText(title, margin, margin + 40f, titlePaint)

        val textWidth = (width - (2 * margin)).toInt()
        val textLayout = StaticLayout.Builder.obtain(
            content, 0, content.length, contentPaint, textWidth
        )
            .setAlignment(android.text.Layout.Alignment.ALIGN_NORMAL)
            .setLineSpacing(1.0f, 1.0f)
            .setIncludePad(false)
            .build()

        canvas.save()
        canvas.translate(margin, margin + 80f)
        textLayout.draw(canvas)
        canvas.restore()

        document.finishPage(page)
        try {
            document.writeTo(outputStream)
        } finally {
            document.close()
            outputStream.close()
        }
    }
}