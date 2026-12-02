(ns aoc.main
  (:require
   [aoc.day2 :as day2]
   [aoc.day3 :as day3]))

(defn -main []
  (println "Day 2, Part 1:" (day2/part1))
  (println "Day 2, Part 2:" (day2/part2))
  (println "Day 3, Part 1:" (day3/part1)))

