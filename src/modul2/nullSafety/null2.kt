package modul2

fun main(args: Array<String>) {
    // Null safety

    var maybeNumber: Int? = 15
    println((maybeNumber ?: 0) * 2)

    maybeNumber = null
    println((maybeNumber ?: 0) * 2)
}