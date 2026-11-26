data class Student(val name: String, val branch: String, val percentage: Double)

fun main() {
    println("=== 1. Read-Only & Mutable Collections ===")
    // List
    val readOnlyList = listOf("Kotlin", "Go", "Clojure")
    val mutableList = mutableListOf("C++", "Java")
    mutableList.add("Python")
    mutableList.remove("Java")
    println("Read-Only List: $readOnlyList | Contains 'Go': ${readOnlyList.contains("Go")} | Get[1]: ${readOnlyList[1]}")
    println("Mutable List: $mutableList")

    
    val readOnlySet = setOf(10, 20, 30, 20)
    val mutableSet = mutableSetOf("A", "B")
    mutableSet.add("C")
    mutableSet.remove("A")
    println("Read-Only Set: $readOnlySet | Contains 20: ${readOnlySet.contains(20)}")
    println("Mutable Set: $mutableSet")

    // Map
    val readOnlyMap = mapOf(1 to "One", 2 to "Two")
    val mutableMap = mutableMapOf("IND" to "India", "USA" to "United States")
    mutableMap["JPN"] = "Japan"
    mutableMap.remove("USA")
    println("Read-Only Map: $readOnlyMap | Get[1]: ${readOnlyMap[1]}")
    println("Mutable Map: $mutableMap")

    println("\n=== 2. Functional Transformations (map, filter, reduce) ===")
    val numbers = listOf(1, 2, 3, 4, 5, 6)
    println("Original Numbers: $numbers")

    val squared = numbers.map { it * it }
    println("After map (squared): $squared")

    val evenSquares = squared.filter { it % 2 == 0 }
    println("After filter (even only): $evenSquares")

    val totalSum = evenSquares.reduce { acc, num -> acc + num }
    println("After reduce (sum): $totalSum")

    println("\n=== 3. Sorting & Grouping Objects ===")
    val students = listOf(
        Student("Adarsh", "CSE", 88.5),
        Student("Rohan", "ECE", 76.0),
        Student("Priya", "CSE", 92.0),
        Student("Neha", "IT", 81.5),
        Student("Vikram", "ECE", 85.0)
    )

    val sortedByPercentage = students.sortedByDescending { it.percentage }
    println("Sorted by Percentage (High to Low):")
    sortedByPercentage.forEach { println(" - ${it.name} (${it.branch}): ${it.percentage}%") }

    val groupedByBranch = students.groupBy { it.branch }
    println("\nGrouped by Branch:")
    groupedByBranch.forEach { (branch, list) ->
        println(" - $branch: ${list.map { it.name }}")
    }
}