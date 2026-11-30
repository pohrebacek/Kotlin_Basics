package basics

fun main() {
    println("ej")
    println(genAnswerString(50))
    voidFun()
    val stringLengthFunc: (String) -> Int = { input ->
        input.length
    }
    println(stringLengthFunc("Android"))




}

fun mapper(str: String): Int {
    return str.length
}

fun stringMapper(str: String, mapper: (String) -> Int)
: Int {
    return mapper(str)
}



fun voidFun() {
    println("voidd")
}

fun genAnswerString(count: Int): String {
    val answerString = if (count == 42) {
        "I have the answer."
    } else {
        "The answer eludes me"
    }

    return answerString
}