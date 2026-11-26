
module Lab6

open System

printfn "Enter marks for four subjects:"

let m1 = float(Console.ReadLine())
let m2 = float(Console.ReadLine())
let m3 = float(Console.ReadLine())
let m4 = float(Console.ReadLine())

let total = m1 + m2 + m3 + m4
let percentage = total / 4.0

let division =
    match percentage with
    | p when p >= 60.0 -> "First Division"
    | p when p >= 50.0 -> "Second Division"
    | p when p >= 40.0 -> "Third Division"
    | _ -> "Fail"

printfn "Total Marks: %.2f" total
printfn "Percentage: %.2f%%" percentage
printfn "Division: %s" division
