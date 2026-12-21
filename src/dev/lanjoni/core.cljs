(ns dev.lanjoni.core
  (:require [dev.lanjoni.infra.router :refer [use-route with-router]]
            [dev.lanjoni.panels.error.view :refer [not-found]]
            [dev.lanjoni.panels.shell.view :refer [app-shell]]
            [dev.lanjoni.routes :refer [routes]]
            [uix.core :as uix :refer [$ defui]]
            [uix.dom :as dom]))

(defui app []
  (let [current-route (use-route)]
    (if-let [view (-> current-route :data :view)]
      ($ app-shell {:content view
                    :current-route current-route})
      ($ not-found))))

(defonce root
  (delay (dom/create-root (js/document.getElementById "app"))))

(defn render []
  (dom/render-root
   ($ uix/strict-mode
      ($ with-router {:routes routes}
         ($ app)))
   @root))

(defn ^:export init []
  (render))
