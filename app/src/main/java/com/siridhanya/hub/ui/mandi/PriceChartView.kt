package com.siridhanya.hub.ui.mandi

import android.content.Context
import android.graphics.*
import android.util.AttributeSet
import android.view.View

/**
 * Custom view that draws a simple 7-day price line chart with earthy styling.
 */
class PriceChartView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private var prices: List<Double> = emptyList()

    private val linePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#8B6914")
        strokeWidth = 4f
        style = Paint.Style.STROKE
        strokeJoin = Paint.Join.ROUND
        strokeCap = Paint.Cap.ROUND
    }

    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
    }

    private val dotPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#CD853F")
        style = Paint.Style.FILL
    }

    private val labelPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#5D4037")
        textSize = 28f
        textAlign = Paint.Align.CENTER
    }

    private val dayLabels = listOf("Day 1", "Day 2", "Day 3", "Day 4", "Day 5", "Day 6", "Today")

    fun setPrices(prices: List<Double>) {
        this.prices = prices
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        if (prices.size < 2) return

        val paddingLeft = 60f
        val paddingRight = 40f
        val paddingTop = 30f
        val paddingBottom = 50f

        val chartWidth = width - paddingLeft - paddingRight
        val chartHeight = height - paddingTop - paddingBottom

        val minPrice = prices.min()
        val maxPrice = prices.max()
        val priceRange = maxPrice - minPrice

        fun xFor(index: Int) = paddingLeft + (index.toFloat() / (prices.size - 1)) * chartWidth
        fun yFor(price: Double): Float {
            return if (priceRange == 0.0) paddingTop + chartHeight / 2
            else paddingTop + chartHeight - ((price - minPrice) / priceRange * chartHeight).toFloat()
        }

        // Draw gradient fill under the line
        val path = Path()
        path.moveTo(xFor(0), yFor(prices[0]))
        for (i in 1 until prices.size) {
            path.lineTo(xFor(i), yFor(prices[i]))
        }
        path.lineTo(xFor(prices.size - 1), paddingTop + chartHeight)
        path.lineTo(xFor(0), paddingTop + chartHeight)
        path.close()

        val gradient = LinearGradient(
            0f, paddingTop, 0f, paddingTop + chartHeight,
            Color.parseColor("#80CD853F"), Color.parseColor("#10CD853F"),
            Shader.TileMode.CLAMP
        )
        fillPaint.shader = gradient
        canvas.drawPath(path, fillPaint)

        // Draw line
        val linePath = Path()
        linePath.moveTo(xFor(0), yFor(prices[0]))
        for (i in 1 until prices.size) {
            linePath.lineTo(xFor(i), yFor(prices[i]))
        }
        canvas.drawPath(linePath, linePaint)

        // Draw dots and labels
        for (i in prices.indices) {
            val x = xFor(i)
            val y = yFor(prices[i])
            canvas.drawCircle(x, y, 8f, dotPaint)

            // Day label
            if (i < dayLabels.size) {
                canvas.drawText(dayLabels[i], x, paddingTop + chartHeight + 40f, labelPaint)
            }
        }
    }
}
