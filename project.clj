(defproject rack "0.1.0-SNAPSHOT"
  :description "A REPL-friendly modular synthesizer engine in Clojure with VCO, LFO, VCA, and mono-summing mixer."
  :url "https://github.com/tuttlem/rack"
  :license {:name "MIT License"
            :url "https://opensource.org/licenses/MIT"}
  :dependencies [[org.clojure/clojure "1.11.1"]]
  :main ^:skip-aot rack.core
  :target-path "target/%s"

  :jvm-opts ["-Dclojure.compiler.direct-linking=true"
             "-Xms256m" "-Xmx512m"]

  :profiles
  {:dev     {:dependencies []} ;; dev-specific deps go here if needed
   :uberjar {:aot :all
             :jvm-opts ["-Dclojure.compiler.direct-linking=true"
                        "-Xms256m" "-Xmx512m"]}})
