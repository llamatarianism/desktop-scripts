(ns main)

(require '[wallpaper :as wall]
         '[weather :as weather])

(defn -main [opt & _]
  (println opt)
  (case opt
    "wall" (wall/select-wallpaper)
    "weather" (weather/format-weather)
   :else 0)) 
