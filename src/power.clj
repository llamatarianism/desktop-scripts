(ns power
  (:require [utils :as utils]
            [babashka.process :refer [shell]]
            [clojure.string :as str]))

(defn you-sure? [choice]
  (let [res (utils/menu ["Yes" "No"] {:prompt (str choice "?  ")
                                      :lines 2})]
    (-> res :out (= "Yes\n"))))

(defn power-menu []
  (let [res (-> (utils/menu ["Lock" "Logout" "Reboot" "Shutdown"]
                            {:prompt "󰐥  " :lines 4})
                :out str/trim)]
    (when (and (seq res) (you-sure? res))
      (case res
        "Lock" (shell "swaylock")
        "Logout" (shell "loginctl terminate-session self")
        "Reboot" (shell "systemctl reboot")
        "Shutdown" (shell "systemctl poweroff")))))


