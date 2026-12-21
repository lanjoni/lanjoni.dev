(ns dev.lanjoni.core-test
  (:require [cljs.test :refer [async deftest is use-fixtures]]
            [dev.lanjoni.aux.testing-library :as tl]
            [dev.lanjoni.core :refer [app]]
            [dev.lanjoni.infra.router :refer [with-router]]
            [dev.lanjoni.routes :refer [routes]]
            [promesa.core :as p]
            [uix.core :refer [$]]))

(use-fixtures :each {:after tl/async-cleanup})

(deftest hash-routing-test
  (async done
         (let [url js/location.href
               set-hash! #(js/history.replaceState nil "" %)]
           (set-hash! "#/about")
           (-> (p/let [rendered (tl/render ($ with-router {:routes routes} ($ app)))]
                 (is (.getByRole rendered "heading" #js {:name "about me"}))
                 (set! js/location.hash "#/unknown")
                 (p/let [not-found (.findByTestId rendered "error-view")]
                   (is not-found)
                   (set! js/location.hash "#/writing")
                   (p/let [writing (.findByRole rendered "heading" #js {:name "writing"})]
                     (is writing))))
               (p/catch (fn [error] (is (nil? error))))
               (p/finally (fn []
                            (set-hash! url)
                            (done)))))))
