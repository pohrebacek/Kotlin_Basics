package kotlinSpeciality

fun main() {
    //SAFE CALL OPERATOR
    val a: String = "idk"
    val b: String? = null
    val l = if (b != null) b.length else -1
    println(l)

    //nebo
    println(a?.length) //3
    println(b?.length) //null
    //println(b.length) //ani nepujde zkompilovat

    //bob?.department?.head?.name -> získá jménu bobova apartmánu, pokud teda existuje
    //person?.department?.head = random hodnota/funkce -> pokud něco z toho vlevo je null, tak se nic nepřiřadí. Slouží jako náhrada pro:
    /*
    if (person != null && person.department != null) {
        person.department.head = managersPool.getManager()
    }
     */


    //ELVIS OPERATOR
    val l2 = b?.length ?: 0 //kontroluje jestli to je null, púokud ne tak vráti length, pokud je tak vrátí námi zvolenou not-null value. Prosttě místo if (b != null) b.length else -1

    //NOT-NULL ASSERTION OPERATOR
    //chová se k proměnný jako k non-null hodnotě, když to je null tak hodí null pointer
    val l3 = a!!.length //3
    val l4 = b!!.length //NPE

    //nullable receiver

    //let function
    b?.let {println("ej")} //spustí blok kodu pokud je kontrolovaná hodnota not null

    //SAFE CASTS - pokud se nepovede převést hodnotu na danej datovej typ tak to vrátí null
    // Declares a variable of type Any, which can hold any type of value
    val c: Any = "Hello, Kotlin!"

    // Safe casts to Int using the 'as?' operator
        val cInt: Int? = c as? Int
    // Safe casts to String using the 'as?' operator
        val cString: String? = c as? String

        println(cInt)
    // null
        println(cString)
    // "Hello, Kotlin!"


    //COLLECTIONS OF A NULLABLE TYPE
    val nullableList: List<Int?> = listOf(1, 2, null, 4)
    val intList: List<Int> = nullableList.filterNotNull()
    println(intList) // [1, 2, 4]
}