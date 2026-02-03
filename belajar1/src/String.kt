fun main() {
    var firstname: String = "Ajil"
    var lastname: String = "Mauladin"
    var fullname: String = "$firstname $lastname"


    var addres: String = """ 
        >Jalan garut,
        >Kabupaten garut,
        >Kota Garut,
        """.trimMargin(">")
    var desc: String = "$fullname length = ${fullname.length}"

    println(firstname)
    println(lastname)
    println(addres)
    println(fullname)
    println(desc)
}