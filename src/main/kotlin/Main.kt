package org.example
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main()= runBlocking {
    println("Inicio del programa")
    launch{
        println("Iniciando descarga")
        delay(3000)
        println("Descarga terminada")
    }
    println("El programa sigue ejecutandose")
}