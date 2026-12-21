(ns dev.lanjoni.panels.shell.view
  (:require [uix.core :refer [$ defui]]
            [dev.lanjoni.panels.shell.components :refer [navbar footer]]))

(defui app-shell
  [{:keys [content current-route]}]
  ($ :div
     {:className "container lg:mx-auto lg:max-w-screen-lg px-4 max-w-screen-sm flex flex-col min-h-screen"
      :data-testid "app-shell-container"}
     ($ navbar {})
     ($ content {:current-route current-route})
     ($ footer {})))
