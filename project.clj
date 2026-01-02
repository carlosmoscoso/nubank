(defproject nubank "0.1.0-SNAPSHOT"
  :dependencies [[cheshire "6.1.0"]
                 [org.clojure/clojure "1.12.3"]]
  :profiles {:dev {:dependencies [[org.clojure/data.json "2.5.1"]
                                  [org.clojure/test.check "1.1.2"]
                                  [org.clojure/tools.namespace "1.5.0"]
                                  [com.stuartsierra/component.repl "1.0.0"]]
                   :source-paths ["dev"]}}
  :test-selectors {:default #(not (:integration %))
                   :integration :integration
                   :all (constantly true)}
  :repl-options {:init-ns nubank.core}
  :aot [nubank.runner]
  :main nubank.runner)
