
module Lab6_Question2

open System

let isPrime n =
    if n <= 1 then
        false
    else
        let rec check divisor =
            if divisor * divisor > n then
                true
            elif n % divisor = 0 then
                false
            else
                check (divisor + 1)

        check 2

printfn "Enter an integer:"
let number = int(Console.ReadLine())

if isPrime number then
    printfn "%d is a Prime Number" number
else
    printfn "%d is Not a Prime Number" number
