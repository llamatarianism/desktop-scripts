(ns launcher
  (:require [utils :as utils]
            [babashka.process :refer [shell]]))

(utils/reset)

(defn launch []
  (shell "fuzzel" "-p   " "-w 40"))
