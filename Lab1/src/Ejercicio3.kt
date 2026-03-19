import kotlin.collections.filter
import kotlin.collections.forEach

data class Estudiante (
    val nombre: String,
    val carnet: Int,
    val asignatura: String,
)

fun main () {
    val estudiante = listOf(
        Estudiante("Diego", 1234, "Programacion de Dispositivos Móviles"),
        Estudiante("Juan", 5678, "Programacion de Dispositivos Móviles"),
        Estudiante("Marcos", 1547, "Programacion de Dispositivos Móviles"),
        Estudiante("Maria", 9876, "Análisis Numérico"),
        Estudiante("Daniela", 8362, "Análisis Numérico"),
        Estudiante("Gilberto", 9873, "Análisis Numérico"),
        Estudiante("Javier", 1235, "Análisis Numérico")
    )

    //Mostrando solamente los estudiantes de PDM

    val estudiantesPDM =estudiante.filter {it.asignatura == "Programacion de Dispositivos Móviles"}

    println("Estudiantes de Programacion de Dispositivos Móviles: ")
    estudiantesPDM.forEach {
        println("Nombre: " + it.nombre + " - Carnet: " + it.carnet)
    }
}