fun main() {
    val t = readLine()!!.toInt()
 
    repeat(t) {
        val (h, m) = readLine()!!.split(" ").map { it.toInt() }
 
        val ans = (23 - h) * 60 + (60 - m)
 
        println(ans)
    }
}
