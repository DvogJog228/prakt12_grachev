import kotlinx.coroutines.*
class A {
    private fun readName(): String {
        while (true) {
            print("Имя: ")
            val name = readLine().toString()
            if (name.isNotEmpty() && !name.all { it.isDigit() }) {
                return name
            }
            println("Ошибка! Имя не может быть пустым или состоять только из цифр")
        }
    }

    private fun readNumber(prompt: String): Int {
        while (true) {
            print(prompt)
            val input = readLine()!!.toInt()
            try {
                val num = input
                if (num > 0) return num
                println("Ошибка! Число должно быть больше 0")
            } catch (e: NumberFormatException) {
                println("Ошибка! Введите целое число")
            }
        }
    }

    private fun input(): MutableList<U> {
        println("Организация: ${readLine()}")
        val count = readNumber("Сколько участников? ")

        val users = mutableListOf<U>()
        repeat(count) { i ->
            println("\nУчастник ${i+1}")
            val name = readName()
            val repos = readNumber("Репозиториев: ")
            users.add(U(name, repos))
        }
        return users
    }

    fun run() {
        val users = input()

        println("\n1 - поток (блокировка), 2 - корутины")
        when (readLine()) {
            "1" -> {
                println("\nБлокировка...")
                val sorted = users.map {
                    Thread.sleep(1000)
                    it
                }.sortedByDescending { it.repos }

                println("\n" +
                        " РЕЗУЛЬТАТ:")
                sorted.forEachIndexed { i, u ->
                    println("${i+1}. ${u.name} - ${u.repos} реп.")
                }
            }
            "2" -> runBlocking {
                println("\nАсинхронно...")
                val sorted = users.map {
                    async {
                        delay(1000)
                        it
                    }
                }.awaitAll().sortedByDescending { it.repos }

                println("\n РЕЗУЛЬТАТ:")
                sorted.forEachIndexed { i, u ->
                    println("${i+1}. ${u.name} - ${u.repos} реп.")
                }
            }
            else -> println("Неверный выбор!")
        }
    }
}
