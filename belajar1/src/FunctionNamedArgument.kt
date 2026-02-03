fun fullName(
    firstName: String,
    middleName: String,
    lastName: String
){
    println("Hello $firstName $middleName $lastName")
}

fun main() {
    fullName("Muhamad", "Ajil", "Mauladin")
    fullName(
        lastName = "Azzahra",
        firstName = "Intan",
        middleName = "Azliani"

    )
}