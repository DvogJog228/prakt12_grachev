import kotlinx.coroutines.*
import kotlin.system.measureTimeMillis

suspend fun main() = coroutineScope {
    println("=== ПРОГРАММА ПАРАЛЛЕЛЬНЫХ ВЫЧИСЛЕНИЙ ПЕРИМЕТРА ===\n")

    try {
        val calculator = PerimeterCalculator()


        val n = calculator.inputN()

        println("\n--- Запуск $n параллельных вычислений ---")
        println("Каждое вычисление будет выполняться в отдельной корутине")
        println("Все вычисления будут выполняться ОДНОВРЕМЕННО\n")

        val time = measureTimeMillis {

            val jobs = mutableListOf<Job>()
            val results = mutableListOf<String>()


            for (index in 1..n) {
                val job = launch {

                    val result = calculator.calculatePerimeter(index)

                    synchronized(results) {
                        results.add(result)
                    }
                }
                jobs.add(job)
            }


            jobs.forEach { it.join() }


            val combinedResult = calculator.combineResults(results.sortedBy {
                it.substringAfter("#").substringBefore(":").toIntOrNull() ?: 0
            })

            println("\n$combinedResult")
        }

        println("\n️ Общее время выполнения: $time мс")
        println(" Среднее время на одно вычисление: ${time / n} мс")

    } catch (e: Exception) {
        println(" Критическая ошибка: ${e.message}")
        println("Пожалуйста, перезапустите программу")
    }

    println("\n Программа завершена!")
}