(ns scripts.gen
  (:require
   [clojure.pprint :refer [pprint]]
   [dev.jaide.hiccup-pdf.core :as pdf]
   [dev.jaide.supernote.theme :as t]
   [dev.jaide.supernote.page :refer [page]]
   [dev.jaide.supernote.shapes :as shape]
   [dev.jaide.supernote.pages.blank :refer [blank]]
   [dev.jaide.supernote.pages.day :refer [day]]
   ["fs" :as fs]))

(def doc
  {:width t/width-doc
   :height t/height-doc})

(defn write-file
  [content output-file]
  (.writeFileSync fs output-file content #js {:encoding "utf-8"}))

(defn -main
  [output-file]
  (-> (pdf/hiccup->pdf-document
       [:document {:title "Supernote Journal"
                   :width (:width doc)
                   :height (:height doc)}

        (into [:page {}]
              (blank))

        (page {} (day (js/Date.)))])
      (write-file output-file)))



