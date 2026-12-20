(ns scripts.wallpaper)

(require '[babashka.process :refer [shell process]]
         '[babashka.fs :refer [home]] 
         '[clojure.string :as str])

(shell {:continue true} "pkill -x fuzzel")
(shell {:continue true} "pkill -x nsxiv")

(defn set-wall [path]
  (let [pids (-> (shell {:out :string :continue true} "pgrep swaybg") :out str/split-lines not-empty)]
    (process ["swaybg" "-i" path "-m" "fill"] {:continue true :err :discard})
    (when pids
      (Thread/sleep 1000)
      (doseq [pid pids] (shell {:continue true} "kill" pid)))))
    
(defn select-wallpaper []
  (let [wall-path (-> (shell {:out :string :continue true} "nsxiv -to" (str (home) "/Pictures/Wallpapers")) :out str/trim)]
    (cond
      (str/includes? wall-path " ") (throw (ex-info "ERROR: Multiple wallpapers selected" {:exit 1}))
      (not-empty wall-path) (set-wall wall-path)
      :else (throw (ex-info "ERROR: No wallpaper selected" {:exit 1})))))

(select-wallpaper)
