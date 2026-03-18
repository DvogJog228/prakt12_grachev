import kotlinx.coroutines.delay
import kotlinx.coroutines.yield

class PerimeterCalculator {

    fun inputN(): Int {
        while (true) {
            try {
                println("Введите количество параллельных вычислений периметра (n):")
                val input = readLine()
                if (input.isNullOrBlank()) {
                    println("Ошибка: ввод не может быть пустым")
                    continue
                }
                val n = input.toInt()
                if (n > 0) {
                    return n
                } else {
                    println("Ошибка: количество должно быть больше 0")
                }
            } catch (e: NumberFormatException) {
                println("Ошибка: введите целое число")
            }
        }
    }

    suspend fun calculatePerimeter(index: Int): String {
        delay(500L) // Имитация времени вычисления

        println("\n--- Вычисление #$index ---")

        // Ввод первой стороны
        val a = readDouble("Введите первую сторону:")

        // Ввод второй стороны
        val b = readDouble("Введите вторую сторону:")

        // Ввод третьей стороны
        val c = readDouble("Введите третью сторону:")

        // Выбор типа фигуры
        val choice = readIntWithRange(
            message = "\nВыберите тип фигуры:\n1 - Прямоугольник\n2 - Квадрат\n3 - Треугольник\nВаш выбор:",
            min = 1,
            max = 3
        )

        return when (choice) {
            1 -> {
                val perimeter = (a + b) * 2
                "Фигура #$index: Прямоугольник со сторонами $a и $b → P = $perimeter"
            }
            2 -> {
                val perimeter = a * 4
                "Фигура #$index: Квадрат со стороной $a → P = $perimeter"
            }
            3 -> {
                val perimeter = a + b + c
                "Фигура #$index: Треугольник со сторонами $a, $b, $c → P = $perimeter"
            }
            else -> "Фигура #$index: Неверный выбор типа фигуры"
        }
    }

    private fun readDouble(message: String): Double {
        while (true) {
            try {
                println(message)
                val input = readLine()
                if (input.isNullOrBlank()) {
                    println("Ошибка: ввод не может быть пустым")
                    continue
                }
                val value = input.toDouble()
                if (value > 0) {
                    return value
                } else {
                    println("Ошибка: число должно быть положительным")
                }
            } catch (e: NumberFormatException) {
                println("Ошибка: введите корректное число")
            }
        }
    }

    private fun readIntWithRange(message: String, min: Int, max: Int): Int {
        while (true) {
            try {
                println(message)
                val input = readLine()
                if (input.isNullOrBlank()) {
                    println("Ошибка: ввод не может быть пустым")
                    continue
                }
                val value = input.toInt()
                if (value in min..max) {
                    return value
                } else {
                    println("Ошибка: введите число от $min до $max")
                }
            } catch (e: NumberFormatException) {
                println("Ошибка: введите целое число")
            }
        }
    }

    suspend fun combineResults(results: List<String>): String {
        delay(300L) // Имитация времени объединения

        val sb = StringBuilder()
        sb.append("=== ОБЪЕДИНЕННЫЕ РЕЗУЛЬТАТЫ ===\n")
        sb.append("Всего вычислений: ${results.size}\n")
        sb.append("-".repeat(50) + "\n")

        results.forEachIndexed { index, result ->
            sb.append("${index + 1}. $result\n")
        }

        sb.append("-".repeat(50) + "\n")
        return sb.toString()
    }

    // Функция для демонстрации без реального ввода (для тестирования)
    suspend fun calculatePerimeterWithMockData(index: Int, a: Double, b: Double, c: Double, choice: Int): String {
        delay(500L) // Имитация времени вычисления

        return when (choice) {
            1 -> {
                val perimeter = (a + b) * 2
                "Фигура #$index: Прямоугольник со сторонами $a и $b → P = $perimeter"
            }
            2 -> {
                val perimeter = a * 4
                "Фигура #$index: Квадрат со стороной $a → P = $perimeter"
            }
            3 -> {
                val perimeter = a + b + c
                "Фигура #$index: Треугольник со сторонами $a, $b, $c → P = $perimeter"
            }
            else -> "Фигура #$index: Неверный выбор типа фигуры"
        }
    }
}