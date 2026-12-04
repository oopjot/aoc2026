(ns aoc.day-4
  (:require [clojure.java.io :as io]
            [clojure.string :as str]))

(def input
  (-> "day_4.txt"
      (io/resource)
      (slurp)
      (str/split-lines)))

(defn match? [colors]
  (let [s (set colors)]
    (if (contains? s \?)
      (<= (count s) 2)
      (= (count s) 1))))

(defn instructions [barcode]
  (let [len (count barcode)
        n   (count (disj (set barcode) \?))]
    (if (<= n 1)
      1
      (loop [p-lens (range n (+ 1 len))]
        (let [p-len (first p-lens)
              ok?   (->> barcode
                         (map-indexed vector)
                         (group-by (fn [[i _]] (mod i p-len)))
                         (#(update-vals % (fn [a] (map second a))))
                         (every? (comp match? second)))]
          (if ok?
            p-len
            (recur (rest p-lens))))))))

; p1
(reduce + 0 (map instructions input))
; p2
(instructions (apply concat input))
