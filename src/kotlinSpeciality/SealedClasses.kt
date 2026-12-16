package kotlinSpeciality
//sealed class - dává nám uzavřený seznam podtříd v jednom balíčku, kompilátor tedy zná všechny varianty
//u sealed class nemusim psát u when else, u běžné dědičnosti musim
sealed class LessonStep(val lessonId: String) {

    // Varianta bez dalších parametrů – předá jen lessonId předkovi
    class Loading(lessonId: String) : LessonStep(lessonId)

    // Varianta s vlastními daty navíc
    data class Practicing(
        val id: String,
        val word: String,
        val attemptCount: Int,
        val isRecording: Boolean
    ) : LessonStep(id)

    data class Feedback(
        val id: String,
        val word: String,
        val isCorrect: Boolean,
        val tip: String
    ) : LessonStep(id)

    data class Completed(
        val id: String,
        val score: Int,
        val totalWords: Int
    ) : LessonStep(id)
}

fun main() {
    //when je klíčové slovíčko které v předané množiny výroků vrátí první výrok co vyjde jako true

    val accuracy = 95

    val badge = when {
        accuracy >= 80 -> "Výborně"
        accuracy >= 95 -> "Perfektní" // Sem se nikdy nedostane – 95 už chytil řádek nad tím!
        else -> "Zkus to dál"
    }

    val attempt1 = 2
    val bonusWords = setOf("rak", "ryba")
    val currentWord = "rak"

    val tip = when (attempt1) {  //druhá varianta: předávam variable a tu porovnávám
        1 -> "První pokus – zkus vyslovit pomalu."
        in 2..3 -> if (currentWord in bonusWords) { //2..3 je vlastně <2;3>
            "Těžší slovo – zkus si poslechnout vzor."
        } else {
            "Druhý nebo třetí pokus – hlídej špičku jazyka."
        }
        4, 5 -> "Už máš 4–5 pokusů, zkus to po slabikách."
        else -> "Dej si chvilku pauzu a vrať se k tomu později."
    }

    //is nám ověřuje zda je proměnná konkrétní podtřídou
    val practiceStep = LessonStep.Practicing(id = "lesson-r-01", word = "rak", attemptCount = 1, isRecording = false)
    if (practiceStep is LessonStep.Practicing) {
        // Tady už Kotlin ví, že `step` je konkrétně `Practicing`
        println("Cvičíme slovo: ${practiceStep.word}")
    }

    // Negace – "není typu"
    if (practiceStep !is LessonStep.Loading) {
        println("Už nenačítáme")
    }

    //in nám zjišťuje zda je hodnota v daném rozsahu (interval, seznam, kolekce...)
    val attempt = 2

    // Rozsah čísel od 1 do 3 včetně
    if (attempt in 1..3) {
        println("Zatím máš dost pokusů")
    }

    // Mimo rozsah (`!in`)
    if (attempt !in 1..3) {
        println("Přesáhl jsi doporučený počet pokusů")
    }

    // V seznamu slov
    val targetWords = listOf("rak", "ryba", "les")
    if ("rak" in targetWords) {
        println("Slovo je v dnešní lekci")
    }

    logStep(practiceStep)

}

fun logStep(step: LessonStep) {
    println("Lekce: ${step.lessonId}")

    val statusText = when (step) {
        is LessonStep.Loading -> "Načítám cvičení..."
        is LessonStep.Practicing -> "Cvičíme slovo: ${step.word} (pokus ${step.attemptCount})"
        is LessonStep.Feedback -> if (step.isCorrect) "Správně!" else "Zkus znovu: ${step.tip}"
        is LessonStep.Completed -> "Hotovo: ${step.score}/${step.totalWords}"
    }

    println(statusText)
}
