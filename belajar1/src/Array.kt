fun main() {
    var name: Array<String> = arrayOf("Muhamad","Azriel","Mauladin")


    //name.set(0,"M.")
    name[0] = "Maze"
    println(name[0])

    val nilai: Array<Int> = arrayOf(16,5,3)
    println(nilai[0])
    println(nilai[1])
    println(nilai[2])

    val members: Array<String?> = arrayOfNulls(5)
    members[0]= "1"
    members[1]= "2"
    members[2]= "3"
    members[3]= "4"
    members[4]= "5"
    println(members[2])
    println(members.size)
}