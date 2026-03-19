import java.util.Scanner
import kotlin.collections.filter
import kotlin.collections.forEach
import kotlin.text.toIntOrNull

data class Programas(
    val nombre: String,
    val fecha: Int
)

class Computadora() {
    var ram: Int = 8
    val cpu: String = "Intel i7"
    var almacenamiento: Int = 512
    var sistemaOperativo: String = "Windows 10"

    fun encenderComputadora() {
        println("La computadora se ha encendido")
    }

    fun apagarComputadora() {
        println("La computadora se ha apagado")
    }

    fun actualizarRam() {
        println("Ingrese la nueva cantidad de RAM (en GB): ")
        val nuevaRam = readLine()?.toIntOrNull()
        if (nuevaRam != null) {
            ram = nuevaRam
            println("RAM actualizada a $ram GB")
        } else {
            println("Entrada no válida. La RAM no se ha actualizado.")
        }
    }

    fun actualizarAlmacenamiento() {
        println("Ingrese la nueva cantidad de Almacenamiento (en GB): ")
        val nuevoAlm = readLine()?.toIntOrNull()
        if (nuevoAlm != null) {
            almacenamiento = nuevoAlm
            println("Alacenamiento actualizado a $almacenamiento GB")
        } else {
            println("Entrada no válida. La RAM no se ha actualizado.")
        }

    }

    fun actualizarSO() {
        println("Ingrese el nuevo Sistema Operativo: ")
        val nuevoSo = readLine()?.toString()
        if (nuevoSo != null) {
            sistemaOperativo = nuevoSo
            println("Sistema Operativo actualizado a $sistemaOperativo")
        } else {
            println("Entrada no válida. La RAM no se ha actualizado.")
        }

    }
}

fun main() {
    //Inicializar scanner
    val scanner = Scanner(System.`in`)
    val computadora = Computadora()

    //Programas instalados
    val programasInstalados = listOf(
        Programas("Notion 2026", 2026),
        Programas("Facebook 2024", 2024),
        Programas("Instagram 2023", 2023),
        Programas("Twitter 2026", 2026),
    )

    val programasActuales = programasInstalados.filter { it.fecha == 2026 }

    do {
        println("Seleccione una opción: ")
        println("1. Encender PC")
        println("2. Mostrar componentes de la PC")
        println("3. Programas instalados")
        println("4. Actualizar PC")
        println("5. Apagar PC")
        print("Opción: ")

        //Entrada de datos
        val opcion = scanner.nextInt()

        when (opcion) {
            1 -> computadora.encenderComputadora()
            2 -> println(
                "RAM: ${computadora.ram} GB," +
                        " CPU: ${computadora.cpu}, " +
                        "Almacenamiento: ${computadora.almacenamiento} GB, " +
                        "Sistema Operativo: ${computadora.sistemaOperativo}"
            )

            3 -> programasActuales.forEach {
                println(it.nombre)
            }

            4 -> {
                println("Ingrese una opción para actualizar: ")
                println("1. RAM")
                println("2. Almacenamiento")
                println("3. Sistema Operativo")
                val opcionActualizar = scanner.nextInt()
                when (opcionActualizar) {
                    1 -> computadora.actualizarRam()
                    2 -> computadora.actualizarAlmacenamiento()
                    3 -> computadora.actualizarSO()
                    else -> println("Opción no válida")
                }
            }

            5 -> computadora.apagarComputadora()
            else -> println("Opción no válida")


        }
    } while (opcion != 5)

}