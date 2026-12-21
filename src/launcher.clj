(ns launcher
  (:require [utils :as utils]
            [babashka.process :refer [shell]]))

(defn launch []
  (utils/reset)
  (shell "fuzzel" "-p   " "-w 40"))
