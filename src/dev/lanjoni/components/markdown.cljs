(ns dev.lanjoni.components.markdown
  (:require [uix.core :refer [$ defui]]
            ["react-markdown" :default ReactMarkdown]
            ["remark-gfm" :default remarkGfm]))

(defui markdown [{:keys [content]}]
  ($ :div
     {:data-testid "markdown-component"}
     ($ ReactMarkdown
        {:children content
         :remarkPlugins (clj->js [remarkGfm])})))
