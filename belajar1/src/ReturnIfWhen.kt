fun main() {

    fun sayHello(name: String = ""): String {
        return when(name){
            "" ->  "Hello Dude"
            else ->  "Hello $name"
        }
//        return if(name == ""){
//            "Hello Dude"
//        } else{
//            "Hello $name"
//        }
    }

    println(sayHello())
    println(sayHello("Ajil"))
}