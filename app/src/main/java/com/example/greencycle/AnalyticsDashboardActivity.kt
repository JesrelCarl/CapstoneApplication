package com.example.greencycle

import android.graphics.Color
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.greencycle.databinding.ActivityDashboardBinding
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.*
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import java.io.InputStream

class AnalyticsDashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDashboardBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val barangayData = readExcelData()

        setupCleanestBarangayChart(binding.barChartCleanest, barangayData)
        setupComplianceBarangayChart(binding.pieChartCompliance, barangayData)
    }

    private fun readExcelData(): List<BarangayInfo> {
        val barangays = mutableListOf<BarangayInfo>()
        try {
            val inputStream: InputStream = assets.open("barangay_data.xlsx")
            val workbook = XSSFWorkbook(inputStream)
            val sheet = workbook.getSheetAt(0)

            for (i in 1 until sheet.physicalNumberOfRows) {
                val row = sheet.getRow(i)
                val name = row.getCell(0).stringCellValue ?: "unknown"
                val cleanliness = row.getCell(1).numericCellValue.toFloat()
                val compliance = row.getCell(2).numericCellValue.toFloat()
                barangays.add(BarangayInfo(name, cleanliness, compliance))
            }

            workbook.close()
            inputStream.close()
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return barangays
    }

    private fun setupCleanestBarangayChart(barChart: BarChart, data: List<BarangayInfo>) {
        val top5 = data.sortedByDescending { it.cleanlinessScore }.take(5)
        val entries = top5.mapIndexed { index, barangay ->
            BarEntry(index.toFloat(), barangay.cleanlinessScore)
        }
        val dataSet = BarDataSet(entries, "Cleanliness Score").apply {
            colors = listOf(Color.parseColor("#4CAF50"))
            valueTextColor = Color.BLACK
            valueTextSize = 12f
        }

        barChart.data = BarData(dataSet)
        barChart.xAxis.apply {
            valueFormatter = IndexAxisValueFormatter(top5.map { it.name })
            position = XAxis.XAxisPosition.BOTTOM
            granularity = 1f
            setDrawGridLines(false)
        }
        barChart.axisLeft.axisMinimum = 0f
        barChart.axisRight.isEnabled = false
        barChart.description.isEnabled = false
        barChart.animateY(1000)
    }

    private fun setupComplianceBarangayChart(pieChart: PieChart, data: List<BarangayInfo>) {
        val top3 = data.sortedByDescending { it.complianceScore }.take(3)
        val entries = top3.map { PieEntry(it.complianceScore, it.name) }

        val dataSet = PieDataSet(entries, "Compliance Score").apply {
            colors = listOf(
                Color.parseColor("#2196F3"),
                Color.parseColor("#FFC107"),
                Color.parseColor("#E91E63")
            )
            valueTextColor = Color.WHITE
            valueTextSize = 12f
        }

        pieChart.data = PieData(dataSet)
        pieChart.description.isEnabled = false
        pieChart.isDrawHoleEnabled = true
        pieChart.setHoleColor(Color.TRANSPARENT)
        pieChart.animateY(1000)
    }

    data class BarangayInfo(
        val name: String,
        val cleanlinessScore: Float,
        val complianceScore: Float
    )
}
