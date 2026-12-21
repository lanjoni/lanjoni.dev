(ns dev.lanjoni.components.loading
  (:require [uix.core :refer [$ defui]]))

(defui loading [{:keys [center]}]
  (if center
    ($ :span
       {:className "loading loading-bars loading-lg fixed top-1/2 left-1/2 -translate-x-1/2 -translate-y-1/2"
        :data-testid "loading-component"})
    ($ :span
       {:className "loading loading-bars loading-lg"
        :data-testid "loading-component"})))
