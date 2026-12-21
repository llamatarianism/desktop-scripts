(ns utils 
  (:require [babashka.process :refer [shell]]
            [clojure.string :as str]))

(defn reset []
  (shell {:continue true} "pkill -x fuzzel")
  (shell {:continue true} "pkill -x nsxiv"))

;; input is a vector of strings.
(defn menu [input & {:keys [prompt width lines]
                     :or   {prompt "" width 40 lines 15}}]
  (shell {:in (str/join "\n" input) :out :string :continue true} "fuzzel --dmenu" 
         (str "-p" prompt)
         (str "-w" width)
         (str "-l" lines)))
