(ns dev.lanjoni.components.link
  (:require [uix.core :refer [$ defui]]))

(defui link
  [{:keys [url title]}]
  ($ :a
     {:href url
      :target "_blank"
      :className "underline hover:text-gray transition duration-300"
      :data-testid "link-component"}
     title))
