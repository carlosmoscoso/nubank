(ns nubank.runner
  (:require [clojure.java.io :as io]
            [cheshire.core :as json]
            [nubank.core :as core])
  (:gen-class))

(defn -main [& args]
  (doseq [line (line-seq (java.io.BufferedReader. *in*))]
    (when (not (empty? line))
      (doseq [operations (-> (java.io.StringReader. line)
                             (json/parsed-seq true))]
        (println
         (json/generate-string
          (core/calculate-tax operations)))))))
