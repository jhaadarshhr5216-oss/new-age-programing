
package main

import "testing"

func TestDivide(t *testing.T) {
	result, err := Divide(20, 5)

	if err != nil {
		t.Errorf("Unexpected error: %v", err)
	}

	if result != 4 {
		t.Errorf("Expected 4, got %v", result)
	}

	_, err = Divide(10, 0)

	if err == nil {
		t.Error("Expected division by zero error")
	}
}

func TestSquareRoot(t *testing.T) {
	result, err := SquareRoot(25)

	if err != nil {
		t.Errorf("Unexpected error: %v", err)
	}

	if result != 5 {
		t.Errorf("Expected 5, got %v", result)
	}

	_, err = SquareRoot(-9)

	if err == nil {
		t.Error("Expected negative number error")
	}
}

func TestParseNumber(t *testing.T) {
	result, err := ParseNumber("123")

	if err != nil {
		t.Errorf("Unexpected error: %v", err)
	}

	if result != 123 {
		t.Errorf("Expected 123, got %v", result)
	}

	_, err = ParseNumber("")

	if err == nil {
		t.Error("Expected empty input error")
	}

	_, err = ParseNumber("abc")

	if err == nil {
		t.Error("Expected invalid input error")
	}
}
