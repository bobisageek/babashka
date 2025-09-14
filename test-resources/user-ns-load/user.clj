(ns user)

; one-arg func for calling from -x
(defn foo [_] (println "bar"))

(defn the-input [] *input*)
