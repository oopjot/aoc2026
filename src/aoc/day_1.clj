(ns aoc.day-1
  (:require [clojure.java.io :as io]
            [clojure.string :as str]))

(def lines
  (-> "day_1.txt"
      (io/resource)
      (slurp)
      (str/split-lines)))

(reduce * 1 (map (comp parse-long first) (take 3 (reverse (sort-by second (frequencies lines))))))

(reduce * 1 (map (comp parse-long first) (take 3 (sort-by second (frequencies lines)))))
