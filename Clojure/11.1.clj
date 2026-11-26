
;; Lab 11 - Question 1
;; Experiment 20: Java Interoperability in Clojure

;; PART 1: Calling Java Static Methods

(println "===== PART 1: JAVA STATIC METHODS =====")

(def absolute-value (Math/abs -25))
(println "Absolute Value:" absolute-value)

(def current-time (System/currentTimeMillis))
(println "Current Time in Milliseconds:" current-time)


;; PART 2: Creating Java Object Instances

(println "\n===== PART 2: JAVA OBJECT CREATION =====")

(def java-list (java.util.ArrayList.))

(.add java-list "Apple")
(.add java-list "Banana")
(.add java-list "Mango")

(println "Java ArrayList:" java-list)

(def java-map (java.util.HashMap.))

(.put java-map "Name" "Adarsh")
(.put java-map "Age" 21)
(.put java-map "City" "Gurgaon")

(println "Java HashMap:" java-map)


;; PART 3: Invoking Java Instance Methods

(println "\n===== PART 3: INSTANCE METHODS =====")

(println "ArrayList Size:" (.size java-list))
(println "First Element:" (.get java-list 0))

(println "HashMap Size:" (.size java-map))
(println "Name from HashMap:" (.get java-map "Name"))


;; PART 4: Converting Between Clojure and Java Collections

(println "\n===== PART 4: COLLECTION CONVERSION =====")

;; Clojure Vector to Java ArrayList

(def clojure-vector [10 20 30 40])

(def converted-list
  (java.util.ArrayList. clojure-vector))

(println "Original Clojure Vector:" clojure-vector)
(println "Converted Java ArrayList:" converted-list)


;; Java ArrayList to Clojure Vector

(def converted-vector (vec java-list))

(println "Java ArrayList to Clojure Vector:" converted-vector)


;; Clojure Map to Java HashMap

(def clojure-map {:subject "Clojure" :marks 95})

(def converted-map
  (java.util.HashMap. clojure-map))

(println "Original Clojure Map:" clojure-map)
(println "Converted Java HashMap:" converted-map)


;; Java HashMap to Clojure Map

(def final-clojure-map (into {} converted-map))

(println "Java HashMap to Clojure Map:" final-clojure-map)

(println "\n===== PROGRAM COMPLETED =====")
