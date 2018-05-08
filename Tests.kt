object Tests {
    @JvmStatic
    fun main(args: Array<String>) {
        check(palindrome("") && palindrome("A,b,a") && !palindrome("abc"))
        val a = intArrayOf(0, 1, 0, -2)
        moveZeroes(a)
        check(a.contentEquals(intArrayOf(1, -2, 0, 0)))
        println("Tests passed")
    }
}
