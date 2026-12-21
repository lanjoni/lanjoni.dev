(ns dev.lanjoni.core
  (:require [dev.lanjoni.infra.flex.hook :refer [use-flex]]
            [dev.lanjoni.infra.routes.core :refer [init-routes!]]
            [dev.lanjoni.infra.routes.state :refer [routes-db]]
            [dev.lanjoni.panels.shell.view :refer [app-shell]]
            [dev.lanjoni.panels.error.view :refer [not-found]]
            [uix.core :refer [$ defui]]
            [uix.dom :as dom]))

(defui app []
  (let [{:keys [current-route]} (use-flex routes-db)]
    (if-let [view (-> current-route :data :view)]
      ($ app-shell {:content view
                    :current-route current-route})
      ($ not-found))))

(defonce root
  (dom/create-root (js/document.getElementById "app")))

(defn render []
  (dom/render-root ($ app) root))

(defn ^:export init []
  (init-routes!)
  (render))
