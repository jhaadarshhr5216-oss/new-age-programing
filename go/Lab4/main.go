
package main

import (
	"fmt"
)

func calculateSquares(ch chan string) {
	fmt.Println("Square Goroutine Started")

	for i := 1; i <= 5; i++ {
		ch <- fmt.Sprintf("Square of %d = %d", i, i*i)
	}

	fmt.Println("Square Goroutine Completed")
}

func calculateCubes(ch chan string) {
	fmt.Println("Cube Goroutine Started")

	for i := 1; i <= 5; i++ {
		ch <- fmt.Sprintf("Cube of %d = %d", i, i*i*i)
	}

	fmt.Println("Cube Goroutine Completed")
}

func calculateFibonacci(ch chan string) {
	fmt.Println("Fibonacci Goroutine Started")

	a, b := 0, 1

	for i := 0; i < 5; i++ {
		ch <- fmt.Sprintf("Fibonacci = %d", a)
		a, b = b, a+b
	}

	fmt.Println("Fibonacci Goroutine Completed")
}

func main() {
	ch := make(chan string, 15)

	fmt.Println("Main Function Started")

	go calculateSquares(ch)
	go calculateCubes(ch)
	go calculateFibonacci(ch)

	for i := 0; i < 15; i++ {
		fmt.Println(<-ch)
	}

	fmt.Println("All Tasks Completed")
}
