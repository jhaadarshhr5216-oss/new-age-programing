
class Student(
    private val rollNo: Int,
    private var name: String,
    private var course: String,
    private var percentage: Double
) {

    // Function 1: Accept and update student details
    fun updateDetails() {

        println("\nEnter details for Roll No: $rollNo")

        print("Enter Name: ")
        name = readln()

        print("Enter Course: ")
        course = readln()

        print("Enter Percentage: ")
        percentage = readln().toDouble()
    }

    // Function 2: Display student details
    fun displayDetails() {

        println("\n===== STUDENT DETAILS =====")
        println("Roll Number: $rollNo")
        println("Name: $name")
        println("Course: $course")
        println("Percentage: $percentage%")
    }
}

fun main() {

    // Creating first Student object
    val student1 = Student(101, "Adarsh", "BCA", 85.5)

    // Creating second Student object
    val student2 = Student(102, "Rahul", "BBA", 78.5)

    // Calling both functions on first object
    student1.updateDetails()
    student1.displayDetails()

    // Calling both functions on second object
    student2.updateDetails()
    student2.displayDetails()
}
