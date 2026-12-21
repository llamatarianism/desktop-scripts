(ns utils 
 (:require [babashka.process :refer [shell]]))

(defn reset []
  (shell {:continue true} "pkill -x fuzzel")
  (shell {:continue true} "pkill -x nsxiv"))

(defn menu [& {:keys [prompt width lines]
               :or   {prompt "" width 40 lines 15}}]
  (shell {:continue true} "fuzzel --dmenu" (str "-p " prompt)
                                           (str "-w " width)
                                           (str "-l " lines)))
