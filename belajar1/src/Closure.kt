fun main() {

    var counter: Int = 0

    val lambdaIncrement = {
        println("Lambda Increment")
        counter++
    }
    val anonymousIncrement = fun(){
        println("Anonymous FunctionIncrement")
        counter++
    }

    fun functionIncrement(){
        println("Functionincrement")
        counter++
    }
    lambdaIncrement()
    anonymousIncrement()
    functionIncrement()
    lambdaIncrement()
    anonymousIncrement()
    functionIncrement()

    println(counter)
}