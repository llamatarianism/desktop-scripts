(ns utils 
 (:require [babashka.process :refer [shell]]))

(defn reset []
  (shell {:continue true} "pkill -x fuzzel")
  (shell {:continue true} "pkill -x nsxiv"))
