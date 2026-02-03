fun jumlahKan(a:Int, b:Int): Int{
    val total = a + b
    return total
}
fun bagi (a: Int, b: Int): Int{
    if (b == 0){
        return 0
    } else {
        val result = a / b
        return result
    }
}

fun main() {
    println(jumlahKan(10,10))
    println(jumlahKan(100, 100))

    val result = jumlahKan(200, 200)
    println(result)

    val resul2 = jumlahKan(5, 5)
    println(bagi(100, 10))
    println(bagi(100, 0))
}