
fun main() {

    // PART 1: Default Parameters

    println("===== DEFAULT PARAMETERS =====")

    fun employee(name: String, salary: Int = 20000, bonus: Int = 5000) {
        println("Name: $name")
        println("Salary: $salary")
        println("Bonus: $bonus")
        println("Total Salary: ${salary + bonus}")
    }

    // Calling with default values
    employee("Adarsh")

    println()

    // Calling with custom values
    employee("Rahul", 30000, 8000)


    // PART 2: Named Arguments

    println("\n===== NAMED ARGUMENTS =====")

    employee(name = "Amit", bonus = 10000, salary = 40000)


    // PART 3: Variable Number of Arguments (Vararg)

    println("\n===== VARARG FUNCTION =====")

    fun printNumbers(vararg numbers: Int) {
        println("Numbers: ${numbers.joinToString()}")
    }

    printNumbers(10, 20, 30)
    printNumbers(5, 15, 25, 35, 45)


    // PART 4: Higher-Order Function

    println("\n===== HIGHER-ORDER FUNCTION =====")

    fun calculate(numbers: List<Int>, operation: (Int) -> Int): List<Int> {
        return numbers.map(operation)
    }

    val values = listOf(1, 2, 3, 4, 5)

    val squared = calculate(values) { it * it }

    println("Original List: $values")
    println("Squared List: $squared")

    val doubled = calculate(values) { it * 2 }

    println("Doubled List: $doubled")

}
