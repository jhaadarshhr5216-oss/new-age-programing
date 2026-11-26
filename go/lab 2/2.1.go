
package main

import "fmt"

func main() {

    numbers := []int{10, 20, 30, 40, 50}

    fmt.Println("INITIAL SLICE:", numbers)

    numbers = append(numbers, 60)
    fmt.Println("AFTER ADDING ELEMENT:", numbers)

    index := 2
    numbers = append(numbers[:index], numbers[index+1:]...)
    fmt.Println("AFTER REMOVING ELEMENT:", numbers)

    numbers[1] = 100
    fmt.Println("AFTER UPDATING ELEMENT:", numbers)

    fmt.Println("\nINITIAL MAP:")

    marks := map[string]int{
        "Go": 85,
        "Python": 90,
        "Java": 80,
    }

    fmt.Println(marks)

    marks["C++"] = 95
    fmt.Println("\nAFTER INSERTING ELEMENT:")
    fmt.Println(marks)

    delete(marks, "Java")
    fmt.Println("\nAFTER DELETING ELEMENT:")
    fmt.Println(marks)

    fmt.Println("\nLOOKUP OPERATION:")
    subject := "Go"
    value, exists := marks[subject]

    if exists {
        fmt.Println(subject, "marks:", value)
    } else {
        fmt.Println(subject, "not found")
    }

    fmt.Println("\nFINAL MAP:")
    fmt.Println(marks)
}
