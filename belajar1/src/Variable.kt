const val WELCOME = "Welcome to"
const val APP = "Kotlin"
fun main() {
    val firstname = "Ajil"
    val age = 30

    println(firstname)
    println(age)

    var name: String? = null
    name = "Ajil"
    println(name)
    println(name?.length)

    println("$WELCOME $APP")


}

