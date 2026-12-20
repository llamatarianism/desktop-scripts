(ns main)

(require '[wallpaper :as wallpaper])

(defn -main [& _args]
  (wallpaper/select-wallpaper))
