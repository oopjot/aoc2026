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

(def input3 "#.###
.##.#
##.##
.#.#.
.##.#")

(def input4 "#######
#######
#######
#######
#######
#######
#######")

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

; part 1
(let [grid-size  (grid-size input)
      trees-list (trees input)
      trees-set  (set trees-list)]
  (count
   (for [[x y] trees-list
         step  (range 1 (- grid-size (max x y)))
         :when (every? #(contains? trees-set %) [[(+ x step) (+ y step)]
                                                 [(+ x step) y]
                                                 [x (+ y step)]])]
     1)))

; part 2
(let [tree-seq (trees input)
      tree-set (set tree-seq)
      g        (grid-size input)]
  (count (for [tree  tree-seq
               dx    (range 1 (- g 1))
               dy    (range 0 (- g 1))
               :let  [others (map #(map + %1 %2)
                                  (repeat 3 tree) [[dx dy]
                                                   [(- dx dy) (+ dx dy)]
                                                   [(- dy) dx]])]
               :when (every? #(contains? tree-set
                                         %) others)]
           1)))

