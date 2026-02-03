fun main() {

    val nilai = "D"

    when (nilai){
        "A" -> {
            println("Amazing")
        }
        "B" -> println("Good")
        "C" -> println("Not Bad")
        "D" -> println("Bad")
        "E" -> println("Try Again Next Year")
        else -> {
            println("Please Input Nilai Correctly")
        }


        }
    when(nilai){
        "A","B","C" ->{
            println("Congratulation You Pass")
        } else ->{
        println("Try Again Soon")
    }
    }
    val nilaiLulus: Array<String> = arrayOf("A","B","C")
    when (nilai) {
        in nilaiLulus -> println("Congratulations You Pass")
        !in nilaiLulus -> println("Try Again Next year")
    }

    val name = "Ajil"
    when(name){
        is String -> println("Name is String")
        !is String -> println("Name isn't String")
    }
    val nilaiUjian = 91
    when{
        nilaiUjian > 90 -> println("Amazing")
        nilaiUjian > 70 -> println("Good Joob")
        nilaiUjian > 60 -> println("Try Again Next Year")
    }
}