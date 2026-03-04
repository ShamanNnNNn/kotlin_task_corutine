package org.example
import kotlinx.coroutines.*
import kotlin.system.measureTimeMillis

suspend fun start_cook_coffe(coffeName: String){
    val time = 500L
    println("Начали готовить $coffeName")
    delay(time)
    println("$coffeName готово")
}

suspend fun start_cook_snak(snakName: String){
    val time = 500L
    println("Начали готовить блюдо $snakName")
    delay(time)
    println("$snakName готов")
}

suspend fun takeOrder(orderNum: Int){
    println("$orderNum взят в работу")
    val coffee = listOf("Капучино", "Латте", "Американо", "Эспрессо").random()
    val snack = listOf("Бутер", "Круассан", "Печенье", "Сэндвич").random()

    coroutineScope {
        val coffeeJob = async { start_cook_coffe(coffee) }
        val snackJob = async { start_cook_snak(snack) }

        coffeeJob.await()
        snackJob.await()
    }

    println("Заказ $orderNum готов")
}

fun main() = runBlocking{

    val totalTime = measureTimeMillis {
        val jobs = List(3) { orderNum ->
            launch {
                takeOrder(orderNum + 1)
            }
        }

        jobs.forEach { it.join() }
    }
    println("Все выполнено за ${totalTime}мс")

}