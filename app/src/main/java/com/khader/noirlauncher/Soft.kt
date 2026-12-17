package com.khader.noirlauncher

import android.graphics.*
import android.graphics.drawable.Drawable
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.LayerDrawable

/** Raised lavender surface: soft shadow below, light edge above. */
fun softSurface(radius: Float, d: Float, face: Int = 0xFFD8D4FF.toInt()): LayerDrawable {
    fun s(c: Int) = GradientDrawable().apply { setColor(c); cornerRadius = radius }
    val o = (3 * d).toInt()
    return LayerDrawable(arrayOf(s(0x558A7FD6), s(0xF2FFFFFF.toInt()), s(face))).apply {
        setLayerInset(0, o, o, 0, 0); setLayerInset(1, 0, 0, o, o); setLayerInset(2, o / 2, o / 2, o / 2, o / 2)
    }
}

/** Original dusk seascape for the greeting card. */
class DuskDrawable(private val radius: Float) : Drawable() {
    private val p = Paint(Paint.ANTI_ALIAS_FLAG)
    override fun draw(cv: Canvas) {
        val r = RectF(bounds); val w = r.width(); val h = r.height()
        cv.save(); cv.clipPath(Path().apply { addRoundRect(r, radius, radius, Path.Direction.CW) })
        p.shader = LinearGradient(0f, 0f, 0f, h, intArrayOf(0xFFCFC4FF.toInt(), 0xFFF2C9E8.toInt(), 0xFF9C90DD.toInt()), null, Shader.TileMode.CLAMP)
        cv.drawRect(r, p); p.shader = null
        p.color = 0xFF6F63B4.toInt()
        cv.drawPath(Path().apply { moveTo(0f, h * .66f); quadTo(w * .18f, h * .42f, w * .42f, h * .66f); lineTo(0f, h * .66f) }, p)
        p.color = 0xFF3F3578.toInt()
        cv.drawPath(Path().apply { moveTo(0f, h); lineTo(0f, h * .66f); cubicTo(w * .2f, h * .7f, w * .3f, h * .9f, w * .5f, h) }, p)
        cv.restore()
    }
    override fun setAlpha(a: Int) {}
    override fun setColorFilter(f: ColorFilter?) {}
    @Deprecated("Deprecated in Java") override fun getOpacity() = PixelFormat.TRANSLUCENT
}

class SunDrawable : Drawable() {
    private val p = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = 0xFF8A72D8.toInt() }
    override fun draw(cv: Canvas) {
        val x = bounds.exactCenterX(); val y = bounds.exactCenterY(); val r = bounds.width() / 2f
        cv.drawCircle(x, y, r * .55f, p)
        p.strokeWidth = r * .07f
        repeat(16) { i ->
            val a = i * Math.PI / 8
            val c = Math.cos(a).toFloat(); val s = Math.sin(a).toFloat()
            cv.drawLine(x + c * r * .7f, y + s * r * .7f, x + c * r, y + s * r, p)
        }
    }
    override fun setAlpha(a: Int) {}
    override fun setColorFilter(f: ColorFilter?) {}
    @Deprecated("Deprecated in Java") override fun getOpacity() = PixelFormat.TRANSLUCENT
}
