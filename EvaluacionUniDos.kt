package com.example.prueba2

/**
 * Project: Prueba2
 * From: com.example.prueba2
 * Created by: dinod
 * On: 23/06/2026
 * All rights reserved: 2026
 */

val participante = HashMap<String, Int>()

fun main (){
    mostraMenu()
}

fun mostraMenu(){
    while (true){
        println("=======Resgistro de participante para el torneo de videojuegos=======")
        println("1. Registro de participante")
        println("2. Registrar puntos de un participante")
        println("3. Consulta datos de un participante")
        println("4. Mostrar estadisticas del torneo")
        println("5. Finalizar programa")
        println("\n Elige una opcion:")

        val opcion = readlnOrNull()?.toIntOrNull() ?: 0

        when(opcion){
            1 ->{
                registroParticipante()
            }
            2 ->{
                registroDePuntos()
            }
            3 ->{
                consultaParticipante()
            }
            4 ->{
                mostrarEstadisticasTorneo()
            }
            5 ->{
                println("Desea terminar el torneo (S/N)")

            }
        }
    }
}

fun registroParticipante(){
   println("Escribe el nombre del participante")
    val nombre = readlnOrNull()?.trim() ?:""

    if (nombre.isEmpty()){
        println("No se permiten datos vacios")
        return
    }
    if (participante.containsKey(nombre.lowercase())) {
        println("El participante $nombre ya esta registrado")
        return
    }

    participante[nombre.lowercase()] = 0
    println("Participante $nombre registrado")
}

fun registroDePuntos(){
    if (participante.isEmpty()){
        println("El participante no existe. Debes de registrar un participante primero")
        return
    }

    println("Ingresa el nombre del participante:")
    val nombre = readln().trim()

    if (!participante.containsKey(nombre.lowercase())){
        println("El participante $nombre no existe")
        return
    }

    println("Ingrese los puntos de $nombre")
    val puntos = readlnOrNull()?.toIntOrNull() ?: 0

    if (puntos <= 0){
        println("Los puntos no pueden ser menor a cero")
        return
    }
    var puntosActuales = participante[nombre.lowercase()] ?:0
    participante[nombre.lowercase()] = puntosActuales + puntos
    println("Se agregaron $puntos puntos a $nombre Total: ${puntosActuales + puntos}")
}

fun consultaParticipante(){
    if (participante.isEmpty()){
        println("No hay participantes registrados. Debes de registrar un participante primero")
        return
    }

    println("Ingresa el nombre del participante:")
    val nombre = readln().trim()

    if (!participante.containsKey(nombre.lowercase())){
        println("El participante $nombre no existe")
        return
    }

    val puntos = participante[nombre.lowercase()] ?:0
    val categorias = obtenerCategorias(puntos)

    println("""
        Datos de participante
        Nombre:$nombre
        Puntos:$puntos
        Categoria:$categorias
    """.trimIndent())
}

fun mostrarEstadisticasTorneo(){
    if (participante.isEmpty()){
        println("No hay participantes registrados. Debes de registrar un participante primero")
        return
    }
    val totalParticipantes = participante.size
    val totalPuntos = 0

    val mayorParticipantePuntos = ""
    var maxPuntos = Int.MIN_VALUE
    var minParticipante = ""
    var minPuntos = Int.MAX_VALUE
    var novatos = 0
    var competidores = 0
    var expertos = 0
    var leyendas = 0
    


    println("""
        Estadisticas generales del torneo
        Participantes totales:$totalParticipantes
        Total de puntos acumulados en el torneo:$totalPuntos
        Promedio de puntos por participante:
        
        Participante con mayor cantidad de puntos:
        
        Participante con menor cantidad de puntos: 
    """.trimIndent())
}

fun obtenerCategorias(puntos: Int): String {
    return when {
        puntos >= 1000 -> "Leyenda"
        puntos in 500..999 -> "Experto"
        puntos in 200..499 -> "Competidor"
        else -> "Novato"
    }
}