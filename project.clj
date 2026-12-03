(defproject code-art "0.1.0-SNAPSHOT"
  :description "Generative art sketches in Clojure and Quil"
  :dependencies [[org.clojure/clojure "1.11.1"]
                 [quil "4.3.1563"]]
  :main ^:skip-aot code-art.core
  :target-path "target/%s"
  :profiles {:uberjar {:aot :all}})
