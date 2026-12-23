package com.yochanan.pushup

import kotlin.math.acos
import kotlin.math.sqrt

class PushUpCounter(
    private val downAngle: Float = 90f,
    private val upAngle: Float = 160f,
    private val bodyMinAngle: Float = 150f,
    private val onRep: () -> Unit
) {
    private var isDown = false
    var count: Int = 0
        private set

    fun update(elbow: Float, body: Float): Boolean {
        if (!elbow.isFinite() || !body.isFinite() || body < bodyMinAngle) return false
        if (!isDown && elbow < downAngle) isDown = true
        else if (isDown && elbow > upAngle) {
            isDown = false
            count++
            onRep()
            return true
        }
        return false
    }
    fun reset() { count = 0; isDown = false }
    fun restore(saved: Int) { count = saved.coerceAtLeast(0); isDown = false }

    companion object {
        fun angle(ax: Float, ay: Float, bx: Float, by: Float, cx: Float, cy: Float): Float {
            val ux = ax - bx; val uy = ay - by
            val vx = cx - bx; val vy = cy - by
            val denominator = sqrt(ux*ux + uy*uy) * sqrt(vx*vx + vy*vy)
            if (denominator <= 0f) return 180f
            val cosine = ((ux*vx + uy*vy) / denominator).coerceIn(-1f, 1f)
            return Math.toDegrees(acos(cosine.toDouble())).toFloat()
        }
    }
}
