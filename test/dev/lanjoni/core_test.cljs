(ns dev.lanjoni.core-test
  (:require [cljs.test :refer [deftest is use-fixtures]]
            [dev.lanjoni.aux.testing-library :as tl]
            [uix.core :refer [$]]))

(use-fixtures :each tl/sync-setup)

(deftest a-component-test
  (let [container (tl/render ($ :div "UIx"))
        div       (.getByText container "UIx")]
    (is (= "UIx" (.-textContent div)))))
