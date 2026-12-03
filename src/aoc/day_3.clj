(ns aoc.day-3
  (:require [clojure.java.io :as io]
            [clojure.string :as str]))

(def input1 "#####
#####
#####
#####
#####")

(def input2 "#.#.#
.....
#.#.#
.....
#.#.#")

(def input
  (-> "day_3.txt"
      (io/resource)
      (slurp)))

(defn grid-size [input]
  (count (str/split-lines input)))

(map-indexed vector (str/split-lines input2))

(defn trees [input]
  (for [[x row] (map-indexed vector (str/split-lines input))
        [y col] (map-indexed vector row)
        :when   (= col \#)]
    [x y]))

(trees input2)

(defn squares [input]
  (let [grid-size  (grid-size input)
        trees-list (trees input)
        trees-set  (set trees-list)]
    (count
     (for [[x y] trees-list
           step  (range 1 (- grid-size (max x y)))
           :when (every? #(contains? trees-set %) [[(+ x step) (+ y step)]
                                                   [(+ x step) y]
                                                   [x (+ y step)]])]
       true))))

(squares input)

(defn squares-rotate [input]
  (let [grid-size  (grid-size input)
        trees-list (trees input)
        trees-set  (set trees-list)]
    (count
     (for [[x y] trees-list
           step  (range 1 (- grid-size (max x y)))
           :when (every? #(contains? trees-set %) [[(+ x step) (+ y step)]
                                                   [(+ x step) y]
                                                   [x (+ y step)]])]
       true))))

