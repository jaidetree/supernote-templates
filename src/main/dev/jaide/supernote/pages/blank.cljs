(ns dev.jaide.supernote.pages.blank
  (:require
   [dev.jaide.supernote.theme :as t]
   [dev.jaide.supernote.grids :as grids]))

(def grids (->> [grids/sub-grid
                 grids/base-grid
                 grids/dot-grid]
                (reduce into [])))

(defn blank
  []
  grids
  #_(conj [:text
           {:x 200 :y 200 :font "Roboto" :size 18}
           "Can you read this?"]))
