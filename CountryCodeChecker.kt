fun main() {
    println("Enter the country code:")
    val input = readln()
    val code = try {
        input.toInt()
    } catch (e: NumberFormatException) {
        0
    }
    val output = when (code) {
        27 -> "South Africa"
        267 -> "Botswana"
        258 -> "Mozambique"
        266 -> "Lesotho"
        else -> "Unknown country code"
    }
    println(output)
}