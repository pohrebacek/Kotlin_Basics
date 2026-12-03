package kotlinSpeciality

fun main() {
    val a: String = "idk"
    val b: String? = null
    val l = if (b != null) b.length else -1
    println(l)

    //nebo
    println(a?.length) //3
    println(b?.length) //null

    //bob?.department?.head?.name -> získá jménu bobova apartmánu, pokud teda existuje
    //person?.department?.head = random hodnota/funkce -> pokud něco z toho vlevo je null, tak se nic nepřiřadí. Slouží jako náhrada pro:
    /*
    if (person != null && person.department != null) {
        person.department.head = managersPool.getManager()
    }
     */



}