(ns aoc.day-2
  (:require [clojure.java.io :as io]
            [clojure.string :as str]))

(def input
  (-> "day_2.txt"
      (io/resource)
      (slurp)
      (str/trim-newline)))

(def pattern "roygbv")
(def path (apply str (repeat pattern)))

(defn step-d [pattern [start end]]
  (->> pattern
       (drop-while #(not= % start))
       (rest)
       (take-while #(not= % end))
       (count)
       (+ 1)))

(defn total-distance [input]
  (->> (cons \r input)
       (partition 2 1)
       (map #(step-d path %))
       (reduce + 0)))

(total-distance input)

(->> input
     (sort-by #(step-d path [\r %]) >)
     (total-distance))

