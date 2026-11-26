
package main

import (
	"bufio"
	"fmt"
	"math"
	"os"
	"strconv"
	"strings"
)

func getInput(reader *bufio.Reader, message string) float64 {
	for {
		fmt.Print(message)
		input, err := reader.ReadString('\n')

		if err != nil && len(input) == 0 {
			fmt.Println("Input error. Try again.")
			continue
		}

		input = strings.TrimSpace(input)
		num, err := strconv.ParseFloat(input, 64)

		if err != nil || math.IsNaN(num) || math.IsInf(num, 0) {
			fmt.Println("Invalid input! Enter a numeric value.")
			continue
		}

		if num > 1000000 || num < -1000000 {
			fmt.Println("Out of range! Enter a value between -1000000 and 1000000.")
			continue
		}

		return num
	}
}

func main() {
	reader := bufio.NewReader(os.Stdin)

	fmt.Println("SIMPLE CALCULATOR")

	a := getInput(reader, "Enter first number: ")
	b := getInput(reader, "Enter second number: ")

	fmt.Println("\nFLOATING-POINT OPERATIONS")
	fmt.Println("Addition:", a+b)
	fmt.Println("Subtraction:", a-b)
	fmt.Println("Multiplication:", a*b)

	if math.Trunc(a) == a && math.Trunc(b) == b {
		x := int64(a)
		y := int64(b)

		fmt.Println("\nINTEGER OPERATIONS")
		fmt.Println("Addition:", x+y)
		fmt.Println("Subtraction:", x-y)
		fmt.Println("Multiplication:", x*y)
	} else {
		fmt.Println("\nInteger operations skipped: inputs are not whole numbers.")
	}
}
