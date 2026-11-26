
module Lab7_Question2

printfn "===== HIGHER-ORDER FUNCTIONS IN F# ====="

// COLLECTION 1
let numbers = [1; 2; 3; 4; 5]

// 1. List.map - Square each element
let squared = List.map (fun x -> x * x) numbers

// 2. List.filter - Select even numbers
let evens = List.filter (fun x -> x % 2 = 0) numbers

// 3. List.fold - Calculate sum
let sum = List.fold (fun acc x -> acc + x) 0 numbers

printfn "\n===== LIST 1 ====="
printfn "Original List: %A" numbers
printfn "Squared List: %A" squared
printfn "Even Numbers: %A" evens
printfn "Sum of Elements: %d" sum


// COLLECTION 2
let marks = [45; 60; 75; 80; 90]

// 1. List.map - Add 5 to each mark
let updatedMarks = List.map (fun x -> x + 5) marks

// 2. List.filter - Select marks >= 60
let passed = List.filter (fun x -> x >= 60) marks

// 3. List.fold - Calculate product
let product = List.fold (fun acc x -> acc * x) 1 marks

printfn "\n===== LIST 2 ====="
printfn "Original List: %A" marks
printfn "Updated Marks: %A" updatedMarks
printfn "Passed Marks: %A" passed
printfn "Product of Elements: %d" product

printfn "\nProgram Completed Successfully"
