package basics


class Key () {
    val key: Int = 1001
}

class Car (val wheels: List<Wheel>) {   //  předávam už seznam
    //val wheels = listOf<Wheel>()
    private val doorLock: Int = 1001
    var gallonsOfFuelInTank: Int = 15
        private set

    fun refuel(gallons: Int) {
        require(gallons > 0)    //když to neprojde tak zbytek fce se nepustí
        gallonsOfFuelInTank += gallons
    }

    fun unlockDoor(key: Key): Boolean {
        if (key.key == doorLock) {
            return true
        }
        return false
    }
    override fun toString(): String = "Car(wheels=$wheels)"


}

class Wheel (val position: String) {

    override fun toString(): String = "Wheel($position)"

}

fun main() {
    val car = Car(listOf(Wheel("FR"), Wheel("FL"), Wheel("BR"), Wheel("BL")))
    val wheels = car.wheels
    println(wheels.toString())
    println(car.toString())
    println(car.gallonsOfFuelInTank)
    car.refuel(5)
    println(car.gallonsOfFuelInTank)
    // car.gallonsOfFuelInTank = 500 -> nejde bcs setter je private
}