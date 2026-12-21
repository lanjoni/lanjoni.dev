(ns dev.lanjoni.infra.router
  (:require [reitit.frontend :as rf]
            [reitit.frontend.history :as history]
            [uix.core :as uix :refer [$ defhook defui]]))

(def ^:private route-context (uix/create-context))

(defui with-router [{:keys [routes children]}]
  (let [router (uix/use-memo #(rf/router routes) [routes])
        [route set-route] (uix/use-state
                           #(rf/match-by-path router (subs (or (not-empty js/location.hash) "#/") 1)))]
    (uix/use-effect
     (fn []
       (let [navigation (history/start! router
                                        (fn [match _]
                                          (when (and match (not (:fragment match)))
                                            (.scrollTo js/window 0 0))
                                          (set-route match))
                                        {:use-fragment true})]
         #(history/stop! navigation)))
     [router])
    ($ route-context {:value route} children)))

(defhook use-route []
  (uix/use-context route-context))
