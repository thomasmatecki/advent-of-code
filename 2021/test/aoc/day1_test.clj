(ns aoc.day1-test
  (:require
   [clojure.test :refer [deftest is]]
   [aoc.day1 :as subject]))

(deftest move-test
  (is (= true
         (subject/foo))))