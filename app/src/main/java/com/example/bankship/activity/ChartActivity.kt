package com.example.bankship.activity

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.bankship.databinding.ActivityChartBinding
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.formatter.ValueFormatter
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class ChartActivity : AppCompatActivity() {

    private lateinit var binding: ActivityChartBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChartBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initBottomNav()
        initChart()
    }

    private fun initChart() {
        // 1. Create sample data for weekly expenses
        val entries = ArrayList<BarEntry>().apply {
            add(BarEntry(0f, 30f)) // Sun
            add(BarEntry(1f, 80f)) // Mon
            add(BarEntry(2f, 60f)) // Tue
            add(BarEntry(3f, 50f)) // Wed
            add(BarEntry(4f, 70f)) // Thu
            add(BarEntry(5f, 90f)) // Fri
            add(BarEntry(6f, 110f)) // Sat
        }

        // 2. Create a DataSet and style the bars
        val barDataSet = BarDataSet(entries, "Weekly Expenses").apply {
            color = Color.parseColor("#FF6D00") // An accent color that fits the theme
            valueTextColor = Color.WHITE
            valueTextSize = 12f
        }

        // 3. Create BarData and configure the chart
        val barData = BarData(barDataSet)
        binding.barChart.data = barData

        // --- Style the Chart ---
        binding.barChart.description.isEnabled = false
        binding.barChart.legend.isEnabled = false
        binding.barChart.setDrawGridBackground(false)
        binding.barChart.setDrawBorders(false)

        // Style the X-Axis (Day labels)
        val xAxis = binding.barChart.xAxis
        xAxis.position = XAxis.XAxisPosition.BOTTOM
        xAxis.granularity = 1f
        xAxis.textColor = Color.WHITE
        xAxis.setDrawGridLines(false)
        xAxis.valueFormatter = MyXAxisFormatter()

        // Style the Y-Axis
        binding.barChart.axisLeft.textColor = Color.WHITE
        binding.barChart.axisLeft.setDrawGridLines(true)
        binding.barChart.axisLeft.gridColor = Color.parseColor("#3A3F4B")
        binding.barChart.axisRight.isEnabled = false

        // Animate and refresh the chart
        binding.barChart.animateY(1000)
        binding.barChart.invalidate()
    }

    // Custom formatter for X-Axis to show day names
    inner class MyXAxisFormatter : ValueFormatter() {
        private val days = arrayOf("Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat")
        override fun getAxisLabel(value: Float, axis: com.github.mikephil.charting.components.AxisBase?): String {
            return days.getOrNull(value.toInt()) ?: value.toString()
        }
    }

    private fun initBottomNav() {
        binding.homeBtn.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            overridePendingTransition(0, 0)
            finish()
        }

        binding.marketBtn.setOnClickListener {
            startActivity(Intent(this, MarketActivity::class.java))
            overridePendingTransition(0, 0)
            finish()
        }

        binding.tradeBtn.setOnClickListener {
            startActivity(Intent(this, TradeActivity::class.java))
            overridePendingTransition(0, 0)
            finish()
        }

        binding.chartBtn.setOnClickListener {
            // Already on the chart screen
        }

        binding.profileBtn.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
            overridePendingTransition(0, 0)
            finish()
        }
    }
}
