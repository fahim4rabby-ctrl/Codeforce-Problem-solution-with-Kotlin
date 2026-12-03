fun soln() {
    var s = readLine()!!

    s = s.toCharArray().sorted().joinToString("")

    for (i in 1 until s.length) {
        if (s[i - 1] == s[i] - 1) {
            continue
        } else {
            println("NO")
            return
        }
    }

    println("YES")
}

fun main() {
    val t = readLine()!!.toInt()

    repeat(t) {
        soln()
    }
}
