
;; Lab 11 - Question 2
;; Experiment 23: Exception Handling in Clojure

;; PART 1: ArithmeticException

(println "===== PART 1: ARITHMETIC EXCEPTION =====")

(try
  (let [result (/ 10 0)]
    (println "Result:" result))

  (catch ArithmeticException e
    (println "Arithmetic Exception:" (ex-message e)))

  (finally
    (println "Arithmetic Operation Completed")))


;; PART 2: NullPointerException

(println "\n===== PART 2: NULL POINTER EXCEPTION =====")

(try
  (let [text nil]
    (.length ^String text))

  (catch NullPointerException e
    (println "Null Pointer Exception:" (ex-message e)))

  (finally
    (println "Null Check Completed")))


;; PART 3: Custom Exception using ex-info

(println "\n===== PART 3: CUSTOM EXCEPTION =====")

(defn check-age [age]
  (if (< age 18)
    (throw
      (ex-info "Age must be 18 or above"
               {:type :invalid-age
                :provided-age age}))
    (str "Valid age: " age)))


(try
  (println (check-age 15))

  (catch clojure.lang.ExceptionInfo e
    (println "Custom Exception:" (ex-message e))
    (println "Exception Data:" (ex-data e))
    (println "Recovery: Please enter a valid age."))

  (finally
    (println "Age Validation Completed")))


;; PART 4: Successful Execution

(println "\n===== PART 4: SUCCESSFUL EXECUTION =====")

(try
  (println "Division Result:" (/ 20 4))
  (println "Program executed successfully.")

  (catch Exception e
    (println "Error:" (ex-message e)))

  (finally
    (println "Program Finished")))
