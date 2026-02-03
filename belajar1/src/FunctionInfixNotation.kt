infix fun String.to(type: String): String{
    if (type == "UP"){
        return this.toUpperCase()
    } else {
        return this.toLowerCase()
    }
}

fun main() {
    val result = "Muhamad Ajil" to "UP"
    println(result)

    val result2 = "Ajil Mauladin" to "LOW"
    println(result2)

    1000 downTo 10
}