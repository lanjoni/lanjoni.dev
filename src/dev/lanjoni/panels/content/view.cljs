(ns dev.lanjoni.panels.content.view
  (:require [dev.lanjoni.components.loading :refer [loading]]
            [dev.lanjoni.components.markdown :refer [markdown]]
            [uix.core :as uix :refer [$ defui]]))

(defui article [{:keys [content-name]}]
  (let [[result set-result] (uix/use-state {:status :loading})]
    (uix/use-effect
     (fn []
       (let [controller (js/AbortController.)
             signal (.-signal controller)]
         (-> (js/fetch (str "/md/" (js/encodeURIComponent content-name) ".md")
                       #js {:signal signal})
             (.then (fn [response]
                      (if (.-ok response)
                        (.text response)
                        (throw (ex-info "Unable to load article" {:status (.-status response)})))))
             (.then (fn [text]
                      (when-not (.-aborted signal)
                        (set-result {:status :ready :text text}))))
             (.catch (fn [_]
                       (when-not (.-aborted signal)
                         (set-result {:status :error})))))
         #(.abort controller)))
     [content-name])
    (case (:status result)
      :loading ($ loading {:center true})
      :error ($ :p {:role "alert" :className "py-10"} "Unable to load this article.")
      :ready ($ :article {:className "prose md:container md:mx-auto py-10"}
                ($ markdown {:content (:text result)})))))

(defui content [{:keys [current-route]}]
  (let [content-name (get-in current-route [:path-params :content-name])]
    ($ article {:key content-name :content-name content-name})))
