fun hello(firstName: String, lastName: String? = null){
    if(lastName == null){
        println("Hello $firstName")
    } else {
        println("Hello $firstName $lastName")
    }
}

fun main() {
    hello("Ajil")
    hello("Azriel", "Mauladin")
    hello("Jill")
    hello("Muhamad", "Jill")
}