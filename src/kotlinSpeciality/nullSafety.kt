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
}