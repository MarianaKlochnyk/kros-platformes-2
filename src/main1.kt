fun main() {
    var s1 = 500
    var s2 = 1000
    var p1 = 0.25
    var p2 = 0.5
    var price = 0.0

    var s: Double
    println("Введіть суму:")
    s = readln().toDouble()

    if (s < s1) {
        price = s
        println("Ввартість покупки = %.2f".format(price))
    } else if (s >= s1 && s < s2) {
        price = s - (s * p1)
        println("Ввартість покупки = %.2f".format(price))
    } else {
        price = s - (s * p2)
        println("Ввартість покупки = %.2f".format(price))
    }
}