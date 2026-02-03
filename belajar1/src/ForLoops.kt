fun main() {
    var array = arrayOf("Ajil", "Muhamad", "Mauladin", "Azriel", "Jill")

    var total = 0
    for (name in array){
        println(name)
        total++
    }
    println("Total perulangan = $total")

    val ukuranArray = array.size - 1
    for (i in 0..ukuranArray){
        println("index $i = ${array.get(i)}")
    }
}