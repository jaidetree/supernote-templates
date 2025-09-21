(ns dev.jaide.supernote.grids
  (:require
   [dev.jaide.supernote.theme :as t]))

(def base-grid-spec
  {:size t/size-base-grid
   :color t/fg-base-grid
   :margin t/margin-base-grid})

(def sub-grid-spec
  {:size t/size-sub-grid
   :color t/fg-sub-grid
   :margin t/margin-sub-grid})

(def dot-grid-spec
  {:size t/size-dot-grid
   :color t/fg-dot-grid
   :radius t/radius-dot-grid
   :margin t/margin-dot-grid})

(defn- grid-cols
  [{:keys [size color margin]}]
  (let [width t/width-doc
        height t/height-doc
        offset (* size margin)]
    (for [i (range offset
                   (- width (* 0.5 offset))
                   size)]
      ^{:layer :grid}
      [:line
       {:x1 i
        :x2 i
        :y1 offset
        :y2 (- height offset)
        :stroke color}])))

(defn- grid-rows
  [{:keys [size color margin]}]
  (let [width t/width-doc
        height t/height-doc
        offset (* size margin)]
    (for [i (range offset
                   (- height (* 0.5 offset))
                   size)]
      ^{:layer :grid}
      [:line
       {:x1 offset
        :x2 (- width offset)
        :y1 i
        :y2 i
        :stroke color}])))

(defn grid
  [{:keys [size color margin] :as grid}]
  (-> (concat
       (grid-cols grid)
       (grid-rows grid))
      (vec)))

(defn- grid-dots
  [{:keys [size color margin radius]}]
  (let [width t/width-doc
        height t/height-doc
        offset (* size margin)]
    (for [row (range offset
                     (- width (* 0.5 offset))
                     size)
          col (range offset
                     (- height (* 0.5 offset))
                     size)]
      ^{:layer :grid}
      [:circle
       {:cx row
        :cy col
        :r radius
        :fill color}])))

(defn dots
  [{:keys [size color margin] :as grid}]
  (vec (grid-dots grid)))

(def sub-grid (grid sub-grid-spec))
(def base-grid (grid base-grid-spec))
(def dot-grid (grid-dots dot-grid-spec))
