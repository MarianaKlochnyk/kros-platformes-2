import kotlin.math.sqrt

fun main() {
    var a: Double
    println("Введіть значення a:")
    a = readln().toDouble()
    var b: Double
    println("Введіть значення b:")
    b = readln().toDouble()
    var c: Double
    println("Введіть значення c:")
    c = readln().toDouble()

    if (a == 0.0 && b == 0.0) {
        println("Немає розв'язків")
        return
    }

    val d = (c * a) * (c * a) + 4 * c * b

    if (d < 0) {
        println("Немає розв'язків")
        return
    }

    val x1 = (c * a + sqrt(((c * a) * (c * a)) + 4 * c * b)) / 2
    val x2 = (c * a - sqrt(((c * a) * (c * a)) + 4 * c * b)) / 2

    if (x1 > x2) {
        println("(-∞;" + String.format("%.2f", x2) + "]" + "[" + String.format("%.2f", x1) + ";+∞)")
        return
    }
    if (x2 > x1) {
        println("(-∞;" + String.format("%.2f", x1) + "]" + "[" + String.format("%.2f", x2) + ";+∞)")
        return
    }
}