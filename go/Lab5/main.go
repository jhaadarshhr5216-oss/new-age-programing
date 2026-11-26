
package main

import (
	"fmt"
	"math"
	"strconv"
	"strings"
)

func Divide(a, b float64) (float64, error) {
	if b == 0 {
		return 0, fmt.Errorf("division by zero is not allowed")
	}

	return a / b, nil
}

func SquareRoot(n float64) (float64, error) {
	if n < 0 {
		return 0, fmt.Errorf("negative number cannot have a real square root")
	}

	return math.Sqrt(n), nil
}

func ParseNumber(input string) (float64, error) {
	input = strings.TrimSpace(input)

	if input == "" {
		return 0, fmt.Errorf("input cannot be empty")
	}

	num, err := strconv.ParseFloat(input, 64)

	if err != nil {
		return 0, fmt.Errorf("invalid numeric input: %s", input)
	}

	return num, nil
}

func main() {
	fmt.Println("ERROR HANDLING DEMONSTRATION")

	result, err := Divide(20, 5)
	if err != nil {
		fmt.Println("Error:", err)
	} else {
		fmt.Println("Division Result:", result)
	}

	result, err = Divide(10, 0)
	if err != nil {
		fmt.Println("Error:", err)
	}

	result, err = SquareRoot(25)
	if err != nil {
		fmt.Println("Error:", err)
	} else {
		fmt.Println("Square Root:", result)
	}

	result, err = SquareRoot(-9)
	if err != nil {
		fmt.Println("Error:", err)
	}

	result, err = ParseNumber("")
	if err != nil {
		fmt.Println("Error:", err)
	}

	result, err = ParseNumber("abc")
	if err != nil {
		fmt.Println("Error:", err)
	}
}
