
fun main() {

    // PART 1: Hello Kotlin
    println("Hello Kotlin!!!")


    // PART 2: Employee Bonus Calculation

    println("\n===== EMPLOYEE BONUS =====")

    print("Enter Department Code (IT/HR/Other): ")
    val deptCode = readLine()!!.uppercase()

    print("Enter Years of Experience: ")
    val years = readLine()!!.toInt()

    print("Enter Employee Salary: ")
    val salary = readLine()!!.toDouble()

    val bonusPercentage = when {
        deptCode == "IT" && years > 5 -> 20
        deptCode == "HR" && years > 3 -> 15
        else -> 10
    }

    val bonusAmount = salary * bonusPercentage / 100

    println("Department: $deptCode")
    println("Bonus Percentage: $bonusPercentage%")
    println("Bonus Amount: $bonusAmount")


    // PART 3: Average of Individual Digits

    println("\n===== DIGIT AVERAGE =====")

    print("Enter an integer: ")
    val number = readLine()!!.toInt()

    val digits = number.toString()
        .filter { it.isDigit() }
        .map { it.digitToInt() }

    val average = digits.average()

    println("Individual Digits: $digits")
    println("Sum of Digits: ${digits.sum()}")
    println("Average of Digits: $average")

}
