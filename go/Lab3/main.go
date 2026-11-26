
package main

import "fmt"

type Student struct {
	Name string
	Age  int
	Marks float64
}

func updateValue(ptr *int) {
	*ptr = 100
}

func main() {
	var num int = 50

	fmt.Println("POINTER BASICS")
	fmt.Println("Original Value:", num)
	fmt.Println("Memory Address:", &num)
	fmt.Println("Value using Pointer:", *(&num))

	fmt.Println("\nPASS BY REFERENCE")

	ptr := &num

	fmt.Println("Before Modification:", num)
	updateValue(ptr)
	fmt.Println("After Modification:", num)

	fmt.Println("\nSTRUCT POINTER")

	student := new(Student)

	student.Name = "Adarsh"
	student.Age = 21
	student.Marks = 85.5

	fmt.Println("Student Name:", student.Name)
	fmt.Println("Student Age:", student.Age)
	fmt.Println("Student Marks:", student.Marks)
	fmt.Println("Student Address:", student)
}
