package kotlinSpeciality

data class Student(val name: String, val rollNo: Int)

fun main() {
    //data classa je classa stvořená pouze k držení dat
    //data class nemůže být sealed, abstract, open nebo inner
    //data class může pouze implementovat rozhraní a ne dědit od jiných tříd
    /* při vytvnoření data classy nám Kotlin automaticky připraví metody:
    equals() – to check if two objects are equal
    hashCode() – used when storing objects in hash-based collections
    toString() – to get a string version of the object
    copy() – to copy an object with some modified values
     */
    //pokud jsou hashCode stejný, equals vyjde true

    //COPY FCE
    val student1 = Student("nevim", 5)
    val student2 = student1.copy(name = "Nevim2")

    println(student1)   //name=nevim, rollNo=5
    println(student2)   //name=Nevim2, rollNo=5


}