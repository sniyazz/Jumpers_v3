package ru.sniyaz.jumpers_v3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import ru.sniyaz.jumpers_v3.ui.theme.Jumpers_v3Theme
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val spinner = findViewById<Spinner>(R.id.spinner)
        val editWidth = findViewById<EditText>(R.id.editWidth)
        val btnCalc = findViewById<Button>(R.id.btnCalc)
        val result = findViewById<TextView>(R.id.result)

        val options = arrayOf(
            "0,5 кирпича ПЕРЕГОРОДКИ",
            "1 кирпич НЕ НЕСУЩИЕ перегородки",
            "1 кирпич НЕСУЩИЕ перегородки",
            "1,5 кирпича НЕСУЩИЕ перегородки",
            "0,25 с облицовкой НЕ НЕСУЩАЯ",
            "0,25 с облицовкой НЕСУЩАЯ"
        )
        spinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, options)

        btnCalc.setOnClickListener {
            val selected = spinner.selectedItemPosition
            val widthText = editWidth.text.toString()
            val width = widthText.toIntOrNull()
            if (width == null) {
                result.text = "Введите корректную ширину проёма!"
                return@setOnClickListener
            }

            val calcResult = when(selected) {
                0 -> pencilJumpers(width)
                1 -> oneBrickPartitionJumpers(width)
                2 -> oneBrickLoadBearingWalls(width)
                3 -> oneAndHalfBrickLoadBearingWalls(width)
                4 -> fasingMansoryWithBackfillMansory(width)
                5 -> facingMansoryWithLoadBearingWalls(width)
                else -> "неверная категория"
            }
            result.text = calcResult
        }
    }

    // Все функции преобразованы для возврата строки, а не вывода в консоль
    private fun pencilJumpers(windowSize: Int): String {
        return when(windowSize) {
            in 0..630 -> "1ПБ 10-1п или 8ПБ 10-1п"
            in 631..890 -> "1ПБ 13-1п или 8ПБ 13-1п"
            in 891..1150 -> "1ПБ 16-2п или 8ПБ 16-2п"
            in 1151..1280 -> "8ПБ 17-2п или 2ПБ 17-2п"
            in 1281..1540 -> "8ПБ 19-3п или 2ПБ 19-3п"
            in 1541..1800 -> "2ПБ 22-3п"
            in 1801..2060 -> "2ПБ 25-3п"
            else -> "ОШИБКА, попробуйте выбрать перемычку вручную"
        }
    }
    private fun oneBrickPartitionJumpers(windowSize: Int): String {
        return when(windowSize) {
            in 0..630 -> "2ПБ 10-1 * 2 шт"
            in 631..890 -> "2ПБ 13-1п * 2 шт"
            in 891..1150 -> "2ПБ 16-2п * 2 шт"
            in 1151..1280 -> "2ПБ 17-2п * 2 шт"
            in 1281..1410 -> "9ПБ 18-8 * 2 шт"
            in 1411..1540 -> "2ПБ 19-3п * 2 шт"
            in 1541..1670 -> "9ПБ 21-8п * 2 шт"
            in 1671..1800 -> "2ПБ 22-3п или 9ПБ 22-3п * 2 шт"
            in 1801..2060 -> "2ПБ 25-3п или 9ПБ 25-8п * 2 шт"
            in 2061..2190 -> "2ПБ 26-4п или 9ПБ 26-4п * 2 шт"
            in 2191..2320 -> "9ПБ 27-8п * 2 шт"
            in 2321..2450 -> "2ПБ 29-4п или 9ПБ 29-4п * 2 шт"
            in 2451..2600 -> "2ПБ 30-4п или 9ПБ 30-4п * 2 шт"
            else -> "ОШИБКА, попробуйте выбрать перемычку вручную"
        }
    }
    private fun oneBrickLoadBearingWalls(windowSize: Int): String {
        return when(windowSize) {
            in 0..790 -> "9ПБ(3ПБ) 13-37п по 2 шт"
            in 791..1000 -> "9ПБ(3ПБ) 16-37п по 2 шт"
            in 1001..1310 -> "9ПБ(3ПБ) 18-37п по 2 шт или 10ПБ(5ПБ) 18-27п - 1шт"
            in 1311..1570 -> "10ПБ(5ПБ) 21-27п"
            in 1571..1960 -> "10ПБ(5ПБ) 25-37п"
            in 1961..2220 -> "10ПБ(5ПБ) 27-37п"
            in 2221..2480 -> "5ПБ 30-37п"
            in 2481..2610 -> "5ПБ 31-27п"
            in 2611..2870 -> "5ПБ 34-20п"
            in 2871..3130 -> "5ПБ 36-20п"
            else -> "ОШИБКА, для этого проема подберите ПРОГОНЫ вручную"
        }
    }
    private fun oneAndHalfBrickLoadBearingWalls(windowSize: Int): String {
        return when(windowSize) {
            in 0..790 -> "9ПБ(3ПБ) 13-37п по 2 шт и 2ПБ 13-1п"
            in 791..1000 -> "9ПБ(3ПБ) 16-37п по 2 шт и 2ПБ 16-2п"
            in 1001..1310 -> "9ПБ(3ПБ) 18-37п по 2 шт и 2ПБ 17-2п или 1 перемычку 3ПП 18-71п"
            in 1311..1570 -> "3ПП 21-71п"
            in 1571..2220 -> "3ПП 27-71п или 2 прогона ПРГ28.1,3-4т с перемычкой 9ПБ 27-8п"
            in 2221..2480 -> "3ПП 30-71п или 2 прогона ПРГ30.1,4-4т с перемычкой 9ПБ 30-4п"
            in 2481..2580 -> "2 прогона ПРГ31.1,4-4т с перемычкой 9ПБ 30-4п"
            in 2581..2680 -> "2 прогона ПРГ32.1,4-4т с перемычкой 3ПБ 34-4п"
            in 2681..2780 -> "2 прогона ПРГ33.1,4-4т с перемычкой 3ПБ 34-4п"
            in 2781..2880 -> "2 прогона ПРГ34.1,4-4т с перемычкой 3ПБ 34-4п"
            in 2881..2980 -> "2 прогона ПРГ35.1,4-4т с перемычкой 3ПБ 34-4п"
            in 2981..3080 -> "2 прогона ПРГ36.1,4-4т с перемычкой 3ПБ 36-4п"
            in 3081..3180 -> "2 прогона ПРГ37.2,5-4т с перемычкой 3ПБ 36-4п"
            in 3181..3280 -> "2 прогона ПРГ38.2,5-4т с перемычкой 3ПБ 36-4п"
            in 3281..3380 -> "2 прогона ПРГ39.2,5-4т с перемычкой 3ПБ 39-8п"
            in 3381..3480 -> "2 прогона ПРГ40.2,5-4т с перемычкой 3ПБ 39-8п"
            in 3481..3580 -> "2 прогона ПРГ41.2,5-4т с перемычкой 3ПБ 39-8п"
            else -> "ОШИБКА, для этого проема подберите ПРОГОНЫ вручную"
        }
    }
    private fun fasingMansoryWithBackfillMansory(windowSize: Int): String {
        val corner = windowSize + 400
        return when(windowSize) {
            in 0..510 -> "Уголок $corner и две перемычки 2ПБ 10-1 * 2 шт"
            in 511..770 -> "Уголок $corner и две перемычки 2ПБ 13-1п * 2 шт"
            in 771..1030 -> "Уголок $corner и две перемычки 2ПБ 16-2п * 2 шт"
            in 1031..1160 -> "Уголок $corner и две перемычки 2ПБ 17-2п * 2 шт"
            in 1161..1290 -> "Уголок $corner и две перемычки 9ПБ 18-8 * 2 шт"
            in 1291..1420 -> "Уголок $corner и две перемычки 2ПБ 19-3п * 2 шт"
            in 1421..1550 -> "Уголок $corner и две перемычки 9ПБ 21-8п * 2 шт"
            in 1551..1680 -> "Уголок $corner и две перемычки 2ПБ 22-3п или 9ПБ 22-3п * 2 шт"
            in 1681..1940 -> "Уголок $corner и две перемычки 2ПБ 25-3п или 9ПБ 25-8п * 2 шт"
            in 1941..2070 -> "Уголок $corner и две перемычки 2ПБ 26-4п или 9ПБ 26-4п * 2 шт"
            in 2071..2200 -> "Уголок $corner и две перемычки 9ПБ 27-8п * 2 шт"
            in 2201..2330 -> "Уголок $corner и две перемычки 2ПБ 29-4п или 9ПБ 29-4п * 2 шт"
            in 2331..2480 -> "Уголок $corner и две перемычки 2ПБ 30-4п или 9ПБ 30-4п * 2 шт"
            else -> "ОШИБКА, попробуйте выбрать перемычку вручную"
        }
    }
    private fun facingMansoryWithLoadBearingWalls(windowSize: Int): String {
        val corner = windowSize + 400
        return when(windowSize) {
            in 0..670 -> "Уголок $corner и перемычки 9ПБ(3ПБ) 13-37п и 2ПБ 13-1п"
            in 671..880 -> "Уголок $corner и перемычки 9ПБ(3ПБ) 16-37п и 2ПБ 16-2п"
            in 881..1190 -> "Уголок $corner и перемычки 9ПБ(3ПБ) 18-37п и 2ПБ 17-2п или 1 перемычка 5ПБ(10ПБ) 18-27п"
            in 1191..1450 -> "Уголок $corner и перемычка 5ПБ(10ПБ) 21-27п"
            in 1451..1840 -> "Уголок $corner и перемычка 5ПБ(10ПБ) 25-27(37)п"
            in 1841..2140 -> "Уголок $corner и перемычка 5ПБ(10ПБ) 27-37п или прогон ПРГ28.1,3-4т с перемычкой 9ПБ 27-8п"
            in 2141..2360 -> "Уголок $corner и перемычка 5ПБ 30-37п или прогон ПРГ30.1,4-4т с перемычкой 9ПБ 30-4п"
            in 2361..2490 -> "Уголок $corner и перемычка 5ПБ 31-27п или прогон ПРГ31.1,4-4т (перепроверь!) с перемычкой 9ПБ 30-4п"
            in 2491..2750 -> "Уголок $corner и перемычка 5ПБ 34-20п или прогон ПРГ34.1,4-4т с перемычкой 3ПБ 34-4п"
            in 2751..3010 -> "Уголок $corner и перемычка 5ПБ 36-20п или прогон ПРГ36.1,4-4т (перепроверь!) с перемычкой 3ПБ 36-4п"
            else -> "ОШИБКА, для этого проема подберите ПРОГОНЫ вручную"
        }
    }
}
