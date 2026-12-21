(ns weather 
  (:require [cheshire.core :as json]
            [babashka.http-client :as http]
            [clojure.string :as str]))


(def icons [" " " " "󰖐 " "󰖐 " "" " " " " "󰖔 " " " " " "󰼶 " "󰼶 " "󰙿 " "" "" "󰖓 "
            " " " " "󰼶 " "󰼶 " "󰙿 " "" "" "󰖓 " " " " " "󰼶 " "󰼶 ""󰙿 " "" "" "󰖓 "" " " "
            "󰼶 " "󰼶 " "󰙿 " "" ""  "󰖓 "])

(def phase-map {"New Moon" ""     
                "Waxing Crescent" ""
                "First Quarter" ""
                "Waxing Gibbous" ""
                "Full Moon" ""
                "Waning Gibbous" ""
                "Last Quarter" ""
                "Waning Crescent" ""})



(defn get-temp [w] (get-in w ["current_condition" 0 "temp_C"]))

(defn get-icon [w]
  (let [url (get-in w ["current_condition" 0 "weatherIconUrl" 0 "value"])
        icon_num (-> url (str/split #"_") (get 3))]
    (get icons (dec (parse-long icon_num)))))

(defn get-phase [w]
  (let [phase (get-in w ["weather" 0 "astronomy" 0 "moon_phase"])]
    (get phase-map phase)))

(defn get-weather [] (json/parse-string (:body (http/get "https://wttr.in/?format=j2"))))

(defn format-weather []
  (let [[icon temp phase] ((juxt get-icon get-temp get-phase) (get-weather))]
    (print (json/generate-string {"text" (str icon temp "°C")
                                  "alt" (str "MOON: " phase)}))))
