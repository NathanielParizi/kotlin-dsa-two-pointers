fun palindrome(text: String): Boolean {
    var left = 0
    var right = text.lastIndex
    while (left < right) {
        when {
            !text[left].isLetterOrDigit() -> left++
            !text[right].isLetterOrDigit() -> right--
            text[left].lowercaseChar() != text[right].lowercaseChar() -> return false
            else -> { left++; right-- }
        }
    }
    return true
}
fun moveZeroes(values: IntArray) {
    var write = 0
    for (value in values) if (value != 0) values[write++] = value
    values.fill(0, write)
}

fun main() {
    println(palindrome("Never odd or even"))
}
