(ns dev.jaide.supernote.page)

(defn- meta-key
  [[idx child]]
  (let [m (meta child)
        k (get m :layer)]
    (case k
      :pre-grid 0
      :grid 1
      :post-grid 2
      :fill 3
      (+ 4 idx))))

(defn- pre-log
  [[idx child]]
  (let [m (meta child)]
    (when (get m :log)
      (println "pre" idx child))
    [idx child]))

(defn- vec->child
  [[idx child]]
  (let [m (meta child)]
    (when (get m :log)
      (println "post" idx child))
    child))

(defn page
  [attrs children]
  (into [:page (or attrs {})]
        (->> children
             (map-indexed vector)
             (map pre-log)
             (sort-by meta-key)
             (map vec->child))))
