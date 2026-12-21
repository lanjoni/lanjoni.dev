(ns dev.lanjoni.panels.content.view-test
  (:require [cljs.test :refer [async deftest is use-fixtures]]
            [dev.lanjoni.aux.testing-library :as tl]
            [dev.lanjoni.panels.content.view :refer [content]]
            [promesa.core :as p]
            [uix.core :refer [$]]))

(use-fixtures :each {:after tl/async-cleanup})

(defn- article-view [slug]
  ($ content {:current-route {:path-params {:content-name slug}}}))

(deftest article-navigation-test
  (async done
         (let [fetch js/window.fetch
               slow-response (p/deferred)
               slow-signal (atom nil)]
           (set! js/window.fetch
                 (fn [url opts]
                   (case url
                     "/md/slow.md" (do (reset! slow-signal (.-signal opts)) slow-response)
                     "/md/fast.md" (p/resolved (js/Response. "# Current article"))
                     (p/resolved (js/Response. "" #js {:status 404})))))
           (-> (p/let [rendered (tl/render (article-view "slow"))]
                 (is (.getByTestId rendered "loading-component"))
                 (.rerender rendered (article-view "fast"))
                 (is (.-aborted @slow-signal))
                 (p/resolve! slow-response (js/Response. "# Previous article"))
                 (p/let [heading (.findByRole rendered "heading" #js {:name "Current article"})]
                   (is heading)
                   (is (= "prose md:container md:mx-auto py-10"
                          (.-className (.getByRole rendered "article"))))
                   (is (nil? (.queryByText rendered "Previous article")))
                   (.rerender rendered (article-view "missing"))
                   (p/let [error (.findByRole rendered "alert")]
                     (is (= "Unable to load this article." (.-textContent error)))
                     (is (nil? (.queryByRole rendered "article"))))))
               (p/catch (fn [error] (is (nil? error))))
               (p/finally (fn []
                            (set! js/window.fetch fetch)
                            (done)))))))
