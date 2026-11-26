
module Lab7_Question1

open System

printfn "===== ASYNCHRONOUS AND PARALLEL WORKFLOWS ====="

let task1 =
    async {
        printfn "Task 1 Started"
        do! Async.Sleep 2000
        printfn "Task 1 Completed"
        return "Result from Task 1"
    }

let task2 =
    async {
        printfn "Task 2 Started"
        do! Async.Sleep 1000
        printfn "Task 2 Completed"
        return "Result from Task 2"
    }

let task3 =
    async {
        printfn "Task 3 Started"
        do! Async.Sleep 1500
        printfn "Task 3 Completed"
        return "Result from Task 3"
    }

// Execute all three tasks concurrently

printfn "\nStarting all tasks in parallel..."

let tasks = [| task1; task2; task3 |]

let results =
    tasks
    |> Async.Parallel
    |> Async.RunSynchronously

// Print all results after parallel execution

printfn "\n===== ALL TASKS COMPLETED ====="

results
|> Array.iter (fun result ->
    printfn "%s" result)

printfn "\nProgram Finished Successfully"
