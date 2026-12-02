(ns aoc.day2
  (:require
   [clojure.java.io :as io]
   [clojure.string :as str]))

(defn parse-command [command]
  (let [[direction amount] (str/split command #" ")]
    {:direction direction :amount (Integer/parseInt amount)}))

(def commands
  (->> (io/resource "2.txt")
       slurp
       str/split-lines
       (map parse-command)))

(defn move
  "position is [position depth]"
  [[position depth]
   {:keys [direction amount]}]
  (case direction
    "forward" [(+ position amount)
               depth]
    "down"    [position
               (+ depth amount)]
    "up"      [position
               (- depth amount)]))

(defn nav
  [[position depth aim]
   {:keys [direction amount]}]
  (case direction
    "down"    [position
               depth
               (+ aim amount)]
    "up"      [position
               depth
               (- aim amount)]
    "forward" [(+ position amount)
               (+ depth (* aim amount))
               aim]))

(defn run [start step]
  (let [final (reduce step start commands)]
    (apply * (take 2 final))))

(defn part1 []
  (run [0 0] move))

(defn part2 []
  (run [0 0 0] nav))

(defn -main []
  (println "Part 1:" (part1))
  (println "Part 2:" (part2)))