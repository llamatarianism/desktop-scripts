(ns wallpaper
  (:require [babashka.process :refer [shell process]]
            [babashka.fs :refer [home]] 
            [clojure.string :as str]
            [utils :as utils]))

(defn extract-pids [proc]
  (->> proc :out str/split-lines (remove str/blank?) not-empty))

(defn validate-selection [s]
  (cond
    (str/blank? s)        {:valid? false :err "No wallpaper selected"}
    (re-find #"\s" s)     {:valid? false :err "Multiple wallpapers selected"}
    :else                 {:valid? true}))

(defn set-wall [path]
  (let [pids (extract-pids (shell {:out :string :continue true} "pgrep swaybg"))]
    (process ["swaybg" "-i" path "-m" "fill"] {:continue true :err :discard})
    (when pids
      (Thread/sleep 1000)
      (doseq [pid pids] (shell {:continue true} "kill" pid)))))

(defn select-wallpaper []
  (utils/reset)
  (let [path (-> (shell {:out :string :continue true} "nsxiv -to" (str (home) "/Pictures/Wallpapers")) :out str/trim)
        {valid :valid? err :err} (validate-selection path)]
    (if valid
      (set-wall path)
      (throw (ex-info err {:exit 1})))))
