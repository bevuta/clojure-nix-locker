(ns build
  (:refer-clojure :exclude [compile])
  (:import (javax.tools ToolProvider)))

(defn compile [_]
  (let [args (into-array String ["-d" "target/classes" "src/Fixture.java"])]
    (when-not (zero? (.run (ToolProvider/getSystemJavaCompiler) nil nil nil args))
      (throw (ex-info "javac failed" {})))))
