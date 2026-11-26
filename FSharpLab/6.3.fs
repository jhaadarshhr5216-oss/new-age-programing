
module Lab6_Question3

open System
open System.Text.RegularExpressions
open System.Numerics

// PART 1: Reverse a string and check palindrome

let reverseString (s: string) =
    new string(s.ToCharArray() |> Array.rev)

let isPalindrome (s: string) =
    String.Equals(s, reverseString s, StringComparison.OrdinalIgnoreCase)

// PART 2: Transform string using pattern matching

let transformString (s: string) =
    match s with
    | x when x.Length > 0 && x |> Seq.forall Char.IsLetter ->
        x.ToUpper()
    | x when x.Length > 0 && x |> Seq.forall Char.IsDigit ->
        (BigInteger.Parse(x) * 2I).ToString()
    | x -> x

// PART 3: Validate email using Regex

let validateEmail (email: string) =
    Regex.IsMatch(email, @"^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}$")

// MAIN PROGRAM

printfn "===== PART 1: REVERSE AND PALINDROME ====="

let strings = ["madam"; "hello"; "level"]

strings
|> List.iter (fun s ->
    printfn "String: %s | Reverse: %s | Palindrome: %b"
        s (reverseString s) (isPalindrome s))

printfn "\n===== PART 2: STRING TRANSFORMATION ====="

let inputs = ["hello"; "123"; "Hello123"]

inputs
|> List.iter (fun s ->
    printfn "Input: %s | Output: %s" s (transformString s))

printfn "\n===== PART 3: EMAIL VALIDATION ====="

let emails = [
    "test@gmail.com"
    "adarsh123@yahoo.com"
    "invalid-email"
]

emails
|> List.iter (fun email ->
    printfn "Email: %s | Valid: %b" email (validateEmail email))
