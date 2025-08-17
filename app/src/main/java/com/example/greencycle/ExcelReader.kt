package com.example.greencycle

import android.content.Context
import org.apache.poi.ss.usermodel.Cell
import org.apache.poi.ss.usermodel.FormulaEvaluator
import org.apache.poi.ss.usermodel.WorkbookFactory

// Data model
data class BarangayRecord(
    val barangay: String,
    val cleanlinessScore: Float,
    val complianceScore: Float
)

class ExcelReader(private val context: Context) {

    fun readBarangayData(fileName: String): List<BarangayRecord> {
        val list = mutableListOf<BarangayRecord>()

        context.assets.open(fileName).use { input ->
            WorkbookFactory.create(input).use { wb ->
                val evaluator: FormulaEvaluator = wb.creationHelper.createFormulaEvaluator()
                val sheet = wb.getSheetAt(0)
                val rows = sheet.rowIterator()

                if (rows.hasNext()) rows.next() // skip header

                while (rows.hasNext()) {
                    val row = rows.next()

                    val barangay = row.getCell(0)?.toString()?.trim().orEmpty()
                    if (barangay.isEmpty()) continue

                    val cleanliness = getNumericValue(row.getCell(1), evaluator)
                    val compliance  = getNumericValue(row.getCell(2), evaluator)

                    list += BarangayRecord(barangay, cleanliness, compliance)
                }
            }
        }
        return list
    }

    private fun getNumericValue(cell: Cell?, evaluator: FormulaEvaluator): Float {
        if (cell == null) return 0f
        return try {
            when (cell.cellType) {
                Cell.CELL_TYPE_NUMERIC -> cell.numericCellValue.toFloat()
                Cell.CELL_TYPE_STRING  -> cell.stringCellValue.trim().toFloatOrNull() ?: 0f
                Cell.CELL_TYPE_FORMULA -> {
                    val cv = evaluator.evaluate(cell)
                    when (cv.cellType) {
                        Cell.CELL_TYPE_NUMERIC -> cv.numberValue.toFloat()
                        Cell.CELL_TYPE_STRING  -> cv.stringValue.trim().toFloatOrNull() ?: 0f
                        else -> 0f
                    }
                }
                else -> cell.toString().trim().toFloatOrNull() ?: 0f
            }
        } catch (_: Exception) {
            0f
        }
    }

    fun getTop5Cleanest(list: List<BarangayRecord>): List<BarangayRecord> =
        list.sortedByDescending { it.cleanlinessScore }.take(5)

    fun getTop5Compliant(list: List<BarangayRecord>): List<BarangayRecord> =
        list.sortedByDescending { it.complianceScore }.take(5)
}
