(ns dev.lanjoni.panels.about.components
  (:require [uix.core :refer [$ defui]]))

(defui content-list
  [{:keys [content]}]
  (for [{:keys [url title description]}
        content]
    ($ :li
       {:key title
        :className "my-2"
        :data-testid "content-list-component"}
       ($ :a
          {:href url
           :target "_blank"
           :className "underline hover:text-gray transition duration-300"}
          title)
       ($ :span ":")
       ($ :span
          {:className "ml-2"}
          description))))

(defui content-topic [{:keys [title content]}]
  ($ :div
     {:className "text-xl flex flex-col space-y-2"
      :data-testid "content-topic-component"}
     ($ :h1
        {:className "text-3xl font-bold"}
        title)
     content))
