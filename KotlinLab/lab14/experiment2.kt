fun main() {
    println("=== 1. Nullable vs Non-Nullable Types ===")
    val nonNullable: String = "Kotlin Null Safety"
    // nonNullable = null  // Compile-time error: Null can not be a value of a non-null type String
    println("Non-nullable value: $nonNullable (Length: ${nonNullable.length})")

    var nullable: String? = "Initial Value"
    println("Nullable before null: $nullable")
    nullable = null // Allowed because type is String?
    // println(nullable.length) // Compile-time error: Only safe (?.) or non-null asserted (!!.) calls are allowed
    println("Nullable after assigning null: $nullable")

    println("\n=== 2. Safe Call Operator (?.) ===")
    val safeLength: Int? = nullable?.length
    val safeUppercase: String? = nullable?.uppercase()
    println("Length using safe call (?.): $safeLength")
    println("Uppercase using safe call (?.): $safeUppercase")

    println("\n=== 3. Elvis Operator (?:) ===")
    val displayName: String = nullable ?: "Default Guest User"
    val finalLength: Int = nullable?.length ?: 0
    println("Display Name with Elvis (?:): $displayName")
    println("Length with Elvis (?:): $finalLength")

    println("\n=== 4. Not-Null Assertion (!!) with try-catch ===")
    try {
        println("Attempting force unwrap with !! on null...")
        val forcedLength = nullable!!.length
        println("Forced Length: $forcedLength")
    } catch (e: NullPointerException) {
        println("Caught Exception: ${e::class.simpleName} - Cannot force-unwrap a null reference!")
    }
}