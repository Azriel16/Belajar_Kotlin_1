fun main() {

    val nilaiUjian = 80
    val nilaiAbsen = 80
    val nilaiTambahan = 70
    val apakahLulusUjian = nilaiUjian > 75
    val apakahLulusAbsen = nilaiAbsen > 75
    val apakahLulusTambahan = nilaiTambahan > 75

    val apakahLulus = (apakahLulusUjian && apakahLulusAbsen) && apakahLulusTambahan
    println(apakahLulus)
}