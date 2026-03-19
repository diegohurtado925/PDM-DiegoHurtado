import java.util.Scanner

class Calculadora (){
    val marca: String = "Texas Instruments"
    val aniosVida: Int = 10
    var precio: Double = 80.45

    fun sumar(a: Float, b: Float): Float {
        return a + b
    }

    fun restar(a: Float, b: Float): Float {
        return a - b
    }

    fun multiplicar(a: Float, b: Float): Float {
        return a * b
    }

    fun dividir(a: Float, b: Float): Float {
        //Verificación que no se divida por 0
        if (b == 0f) {
            println("Error: No se puede dividir por cero.")
            return Float.NaN
        }
        return a / b
    }

}

fun main () {
    //Inicializar scanner
    val scanner = Scanner(System.`in`)
    val calculadora = Calculadora()

    println("Marca: ${calculadora.marca}")
    println("Años de vida: ${calculadora.aniosVida}")
    println("Precio: $${calculadora.precio}")

    do {
        println("---- Operaciones disponibles ----")
        println("1. Sumar")
        println("2. Restar")
        println("3. Multiplicar")
        println("4. Dividir")
        println("5. Salir")
        print("Opción: ")

        val opcion = scanner.nextInt()

        when (opcion) {
            1 -> {
                println("Ingrese el primer número: ")
                val num1 = scanner.nextFloat()
                println("Ingrese el segundo número: ")
                val num2 = scanner.nextFloat()
                println("Respuesta: ${calculadora.sumar(num1, num2)}")
                }
            2 -> {
                println("Ingrese el primer número: ")
                val num1 = scanner.nextFloat()
                println("Ingrese el segundo número: ")
                val num2 = scanner.nextFloat()
                println("Respuesta: ${calculadora.restar(num1, num2)}")
            }
            3 -> {
                println("Ingrese el primer número: ")
                val num1 = scanner.nextFloat()
                println("Ingrese el segundo número: ")
                val num2 = scanner.nextFloat()
                println("Respuesta: ${calculadora.multiplicar(num1, num2)}")
            }
            4 -> {
                println("Ingrese el primer número: ")
                val num1 = scanner.nextFloat()
                println("Ingrese el segundo número: ")
                val num2 = scanner.nextFloat()
                println("Respuesta: ${calculadora.dividir(num1, num2)}")
            }
                5 -> println("Apagando calculadora")
                else -> println("Opción no válida")
        }
    }while (opcion != 5)




}