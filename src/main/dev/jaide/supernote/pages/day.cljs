(ns dev.jaide.supernote.pages.day
  (:require
   [dev.jaide.supernote.theme :as t]
   [dev.jaide.supernote.config :as c]
   [dev.jaide.supernote.page :refer [page]]
   [dev.jaide.supernote.pages.blank :refer [blank]]
   [dev.jaide.supernote.shapes :as shape]))

(def width-tasks (* t/size-base-grid 30))
(def height-tasks (* t/size-base-grid 30))
(def height-agenda (* t/size-base-grid 12))
(def height-mood (* t/size-base-grid 3))
(def height-habits (* t/size-base-grid 11))

(defn checkbox
  [{:keys [x y font-size y-offset]} label]
  [[shape/rounded-rect
    {:radius 6
     :x x
     :y (- t/height-doc y)
     :height t/size-base-grid
     :width t/size-base-grid
     :stroke t/border-box
     :stroke-width 2}]
   [:text
    {:x (+ x t/size-base-grid t/size-sub-grid)
     :y (+ y
           t/size-sub-grid
           (or y-offset 0))
     :font "Roboto"
     :size font-size}
    label]])

(defn tasks
  []
  [[shape/rounded-rect
    {:radius [10 0]
     :x (* t/size-base-grid 2)
     :y (- t/height-doc (* 3 t/size-base-grid))
     :width (* t/size-base-grid 30)
     :height (* t/size-base-grid 1.5)
     :fill t/bg-heading}]
   [shape/rounded-rect
    {:radius 10
     :x (* t/size-base-grid 2)
     :y (- t/height-doc (* 3 t/size-base-grid))
     :width (* t/size-base-grid 30)
     :height height-tasks
     :stroke t/border-box
     :stroke-width 2}]])

(defn agenda
  []
  [[shape/rounded-rect
    {:radius [10 0]
     :x (+ width-tasks (* t/size-base-grid 4))
     :y (- t/height-doc (* 3 t/size-base-grid))
     :width (* t/size-base-grid 12)
     :height (* t/size-base-grid 1.5)
     :fill t/bg-heading}]
   [shape/rounded-rect
    {:radius 10
     :x (+ width-tasks (* t/size-base-grid 4))
     :y (- t/height-doc (* 3 t/size-base-grid))
     :width (* t/size-base-grid 12)
     :height height-agenda
     :stroke t/border-box
     :stroke-width 2}]])

(defn mood
  []
  [[shape/rounded-rect
    {:radius 60
     :x (+ width-tasks (* t/size-base-grid 4))
     :y (- t/height-doc
           height-agenda
           (* t/size-base-grid 3)
           (* t/size-base-grid 3))
     :width (* t/size-base-grid 12)
     :height height-mood
     :stroke t/border-box
     :stroke-width 2}]
   [:text
    {:x (+ width-tasks
           (* t/size-base-grid 4)
           (* t/size-base-grid 1.5)
           (* t/size-base-grid 3.5))
     :y (+ height-agenda
           (* t/size-base-grid 3)
           (* t/size-base-grid 2))
     :font "Roboto"
     :size 32}
    "Mood"]
   [:circle
    {:cx (+ width-tasks
            (* t/size-base-grid 4)
            (* t/size-base-grid 1.5))
     :cy (+ height-agenda
            (* t/size-base-grid 3)
            (* t/size-base-grid 2)
            (* t/size-base-grid 2.5))
     :r 50
     :fill t/bg-heading}]])

(defn habits
  []
  (let [y (- t/height-doc
             height-agenda
             (* t/size-base-grid 3)
             (* t/size-base-grid 2)
             height-mood
             (* t/size-base-grid 2))
        x-checkbox (+ width-tasks (* t/size-base-grid 5))
        y-checkbox (+ height-agenda
                      (* t/size-base-grid 3)
                      (* t/size-base-grid 2)
                      height-mood
                      (* t/size-base-grid 1)
                      (* t/size-base-grid (count c/habits)))]
    (into [[shape/rounded-rect
            {:radius [10 0]
             :x (+ width-tasks (* t/size-base-grid 4))
             :y y
             :width (* t/size-base-grid 12)
             :height (* t/size-base-grid 1.5)
             :fill t/bg-heading}]
           [shape/rounded-rect
            {:radius 10
             :x (+ width-tasks (* t/size-base-grid 4))
             :y y
             :width (* t/size-base-grid 12)
             :height height-habits
             :stroke t/border-box
             :stroke-width 2}]]
          (->> (for [i (range 0 (count c/habits))]
                 (checkbox
                  {:x x-checkbox
                   :y (+ y-checkbox
                         (* i t/size-base-grid 2))
                   :y-offset 10
                   :font-size 24}
                  (nth c/habits i)))
               (reduce into [])))))

(defn journal
  []
  (for [i (range 0 14)]
    (let [y (+ height-tasks
               (* t/size-base-grid 6)
               (* i t/size-base-grid 2))]
      [:line
       {:x1 (* t/size-base-grid 2)
        :x2 (+ (* t/size-base-grid 2)
               width-tasks)
        :y1 y
        :y2 y
        :stroke t/border-box
        :stroke-width 2}])))

(defn day
  [date]
  (-> (blank)
      (into (tasks))
      (into (agenda))
      (into (mood))
      (into (habits))
      (into (journal))))
