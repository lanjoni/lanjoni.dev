(ns dev.lanjoni.components.link-test
  (:require [cljs.test :refer [deftest is testing use-fixtures]]
            [dev.lanjoni.components.link :refer [link]]
            [dev.lanjoni.aux.testing-library :as tl]
            [uix.core :refer [$]]))

(use-fixtures :each tl/sync-setup)

(deftest link-component-test
  (testing "link component should render with correct classes, href url and title"
    (let [rendered (tl/render ($ link {:url "https://docs.clj.codes" :title "clj codes"}))
          link-element (.getByRole rendered "link" #js {:name "clj codes"})]
      (is (= "https://docs.clj.codes" (.getAttribute link-element "href")))
      (is (= "_blank" (.getAttribute link-element "target")))
      (is (= "underline hover:text-gray transition duration-300"
             (.-className link-element))))))
