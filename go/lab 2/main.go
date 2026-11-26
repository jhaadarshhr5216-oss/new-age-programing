package main

import (
	"fmt"
	"lab2/mypackage"
)

func main() {
	text := "Hello World"

	fmt.Println("Original String:", text)
	fmt.Println("Reversed String:", mypackage.Reverse(text))
	fmt.Println("Number of Vowels:", mypackage.CountVowels(text))

	fmt.Println("\nMATHEMATICAL OPERATIONS")

	fmt.Println("Factorial of 5:", mypackage.Factorial(5))
	fmt.Println("Power of 2^3:", mypackage.Power(2, 3))
}