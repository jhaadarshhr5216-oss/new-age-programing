
package main

import "fmt"

type Person struct {
	Name   string
	Age    int
	Job    string
	Salary float64
}

func (p *Person) ReadData() {
	fmt.Print("Enter Name: ")
	fmt.Scan(&p.Name)

	fmt.Print("Enter Age: ")
	fmt.Scan(&p.Age)

	fmt.Print("Enter Job: ")
	fmt.Scan(&p.Job)

	fmt.Print("Enter Salary: ")
	fmt.Scan(&p.Salary)
}

func (p Person) Display() {
	fmt.Println("\nPERSON DETAILS")
	fmt.Println("Name:", p.Name)
	fmt.Println("Age:", p.Age)
	fmt.Println("Job:", p.Job)
	fmt.Println("Salary:", p.Salary)
}

func main() {
	var p1 Person
	var p2 Person

	fmt.Println("Enter First Person Details")
	p1.ReadData()
	p1.Display()

	fmt.Println("\nEnter Second Person Details")
	p2.ReadData()
	p2.Display()
}
