import javax.print.attribute.standard.PrinterLocation
fun toUpper(value: String): String = value.toUpperCase()

fun main() {


    val contohLambda: (String, String) -> String ={ firstName: String, lastName:String ->
        val result = "$firstName $lastName"
        result
    }

    val result = contohLambda("Ajil", "Mauladin")
    println(result)

    val sayHello: (String) -> String = {
        "Hello $it"
    }

    println(sayHello("Ajil"))

    val toUpperCase : (String) -> String = ::toUpper
    print(toUpperCase("ajil mauladin"))
}