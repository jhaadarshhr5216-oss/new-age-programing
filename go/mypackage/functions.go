package mypackage

import (
	"math"
	"strings"
)

func Reverse(s string) string {
	r := []rune(s)

	for i, j := 0, len(r)-1; i < j; i, j = i+1, j-1 {
		r[i], r[j] = r[j], r[i]
	}

	return string(r)
}

func CountVowels(s string) int {
	count := 0

	for _, ch := range strings.ToLower(s) {
		if strings.ContainsRune("aeiou", ch) {
			count++
		}
	}

	return count
}

func Factorial(n int) int {
	if n < 0 || n > 20 {
		return -1
	}

	result := 1

	for i := 1; i <= n; i++ {
		result *= i
	}

	return result
}

func Power(base, exponent float64) float64 {
	return math.Pow(base, exponent)
}