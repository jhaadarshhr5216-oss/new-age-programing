
;; Experiment 18: Sequence Transformations

;; COLLECTION 1: LIST
(println "===== LIST OPERATIONS =====")

(def numbers '(1 2 3 4 5 6 7 8 9 10))

(println "Original List:" numbers)

;; 1. MAP - Square each element
(def squared (map #(* % %) numbers))
(println "Squared List:" squared)

;; 2. FILTER - Select even numbers
(def evens (filter even? numbers))
(println "Even Numbers:" evens)

;; 3. REDUCE - Calculate sum
(def total (reduce + numbers))
(println "Sum:" total)

;; 4. TAKE AND DROP
(println "First 5 Elements:" (take 5 numbers))
(println "After Dropping 5 Elements:" (drop 5 numbers))

;; THREADING MACRO - Chain operations
(def result
  (->> numbers
       (filter even?)
       (map #(* % %))
       (take 3)))

(println "Threading Result:" result)


;; COLLECTION 2: VECTOR
(println "\n===== VECTOR OPERATIONS =====")

(def marks [45 60 75 80 90 35 95])

(println "Original Vector:" marks)

;; 1. MAP - Add 5 marks
(def updated-marks (map #(+ % 5) marks))
(println "Updated Marks:" updated-marks)

;; 2. FILTER - Select marks >= 60
(def passed (filter #(>= % 60) marks))
(println "Passed Marks:" passed)

;; 3. REDUCE - Find maximum marks
(def maximum (reduce max marks))
(println "Maximum Marks:" maximum)

;; 4. TAKE AND DROP
(println "First 3 Marks:" (take 3 marks))
(println "Remaining Marks:" (drop 3 marks))

;; THREADING MACRO - Chain operations
(def final-result
  (->> marks
       (filter #(>= % 60))
       (map #(+ % 5))
       (take 3)))

(println "Threading Result:" final-result)
