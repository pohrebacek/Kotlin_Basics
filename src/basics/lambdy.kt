package basics

fun main() {
    //podobný Javě
    //fce bez jména je anonymní fce

    //val lambda_name : Data_type = { argument_list -> code_body }
    val sum1 = {a: Int, b: Int -> a + b}
    val sum2:(Int,Int) -> Int = { a, b -> a + b} //to za první šipkou je návratový typ, pokud to vrací void tak napíšeme Unit

    //volání lambda fcí
    println(sum1(2, 1))
    println(sum2(2, 1))

    val sum3 : String.(Int) -> String = { this + it} //this je to co v Javě prakticky, it je to co předávám fci za argument
    println("nevim".sum3(50))


    val numbers = arrayOf(1,-2,3,-4,5)
    println(numbers.filter {  it > 0 }) //[1, 3, 5]

    //anonymní fce
    val anonymous1 = fun(a: Int, b: Int) : Int = a * b
    val anonymous2 = fun(a: Int, b: Int): Int {
        val mul = a * b
        return mul
    }

    //return v lambdě nás vyhodí z main fce
    //return z anonymní fce fachá normálně
}