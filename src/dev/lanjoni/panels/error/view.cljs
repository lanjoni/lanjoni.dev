(ns dev.lanjoni.panels.error.view
  (:require [uix.core :refer [$ defui]]
            [dev.lanjoni.components.link :refer [link]]))

(defui not-found []
  ($ :div
     {:className "fixed top-1/2 left-1/2 -translate-x-1/2 -translate-y-1/2"
      :data-testid "error-view"}
     ($ :div
        {:className "flex justify-center items-center flex-col mb-6"}
        ($ :h1
           {:className "text-5xl font-black"}
           "404"))
     ($ :img
        {:src "/images/memes/laziness-they-have-no-idea.webp"})
     ($ :div
        {:className "flex justify-center items-center flex-col"}
        ($ :div
           "Image from "
           ($ link
              {:title "clojure's deadly sin"
               :url "https://clojure-goes-fast.com/blog/clojures-deadly-sin/"})))))
