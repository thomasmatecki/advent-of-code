(ns aoc.day3
  (:require
   [clojure.java.io :as io]
   [clojure.string :as str]))

(def lines
  (->> (io/resource "3.txt")
       slurp
       str/split-lines))

(def line-count (count lines))
(def line-length (count (first lines)))

(def bits
  (->> lines
       seq
       (map #(map (partial = \1) %))))

(defn count-bits [bits]
  (->> bits
       (apply map vector)
       (map #(filter true? %))
       (map count)))

(def gamma-bit-counts
  (count-bits bits))

(defn bools->int [bs]
  (reduce (fn [acc b] (+ (* acc 2) (if b 1 0))) 0 bs))

(def gamma-bit-seq
  (map #(> (* 2 %) line-count) gamma-bit-counts))

(def epsilon-bit-seq
  (map not gamma-bit-seq))

(def gamma-rate
  (bools->int gamma-bit-seq))

(def epsilon-rate
  (bools->int epsilon-bit-seq))

(defn part1 []
  (* gamma-rate epsilon-rate))

(part1)

(defn make-sieve
  "Returns a function that can be used with reduce to filter bits according to
  the given comparator."
  [cmp]
  (fn [bits i]
    (let [bit-counts (count-bits bits)
          line-count (count bits)
          bit-seq (map #(cmp (* 2 %) line-count) bit-counts)]
      (if (= (count bits) 1)
        (reduced bits)
        (filter #(= (nth % i) (nth bit-seq i)) bits)))))

(defn apply-sieve [cmp bits]
  (->> (range line-length)
       (reduce (make-sieve cmp) bits)
       first
       bools->int))

(defn part2 []
  (* (apply-sieve <= bits) ; oxygen generator rating
     (apply-sieve > bits)) ; CO2 scrubber rating
  )

(part2)
