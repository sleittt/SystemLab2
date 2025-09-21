package org.example

fun main() {
    val threads = List(10) { index ->
        Thread {
            println("Поток ${index + 1} запущен. ID: ${Thread.currentThread().id}")
            Thread.sleep(2500) // Имитация работы
            println("Поток ${index + 1} завершен.")
        }.apply { start()
        Thread.sleep(200)}
    }

    threads.forEach { it.join() } // Ожидание завершения всех потоков
}