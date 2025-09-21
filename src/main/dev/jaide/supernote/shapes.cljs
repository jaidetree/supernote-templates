(ns dev.jaide.supernote.shapes
  (:require
   [clojure.string :as s]
   [clojure.pprint :refer [pprint]]))

(defn curve
  [x1 y1 x2 y2 x y]
  (str "C" x1 "," y1 " " x2 "," y2 " " x "," y))

(defn line
  [x y]
  (str "L" x "," y))

(defn move
  [x y]
  (str "M" x "," y))

(defn path
  [& args]
  (s/join " " args))

(defn- parse-radius
  [radius]
  (cond
    (number? radius) [radius radius radius radius]
    (not (vector? radius)) (throw (js/Error. "Expected vector of numbers got " (pr-str radius)))
    (= (count radius) 4) radius
    (= (count radius) 2) (let [[top bottom] radius]
                           [top top bottom bottom])
    :else (throw (js/Error. "Expected vector of 2 or 4 numbers, got " (pr-str radius)))))

(defn rounded-rect
  [{:keys [radius x y width height fill stroke stroke-width layer]}]
  (let [[top-left-radius top-right-radius bottom-left-radius bottom-right-radius] (parse-radius radius)]
    ^{:layer layer}
    [:path
     {:d (path
          (move x (- y top-left-radius))
          (curve x (- y top-left-radius) x y (+ x top-left-radius) y)
          (line (- (+ x width) top-right-radius) y)
          (curve (- (+ x width) top-right-radius) y
                 (+ x width) y
                 (+ x width) (- y top-right-radius))
          (line (+ x width) (+ (- y height) bottom-right-radius))
          (curve (+ x width) (+ (- y height) bottom-right-radius)
                 (+ x width) (- y height)
                 (- (+ x width) bottom-right-radius) (- y height))
          (line (+ x bottom-left-radius) (- y height))
          (curve (+ x bottom-left-radius) (- y height)
                 x (- y height)
                 x (+ (- y height) bottom-left-radius))
          (line x (- y top-left-radius))
          "Z")

      :stroke stroke
      :stroke-width stroke-width
      :fill fill}]))
