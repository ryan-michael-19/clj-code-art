(ns code-art.core
  (:require [quil.core :as q]
            [quil.middleware :as m]))

(def canvas-width 960)
(def canvas-height 720)

(defn setup
  []
  (q/frame-rate 1)
  (q/color-mode :hsb 360 100 100 100)
  {:seed 2026})

(defn draw
  [{:keys [seed]}]
  ;; Reset the random stream so each seed produces one stable composition.
  (q/random-seed seed)
  (q/background 228 32 12)
  (q/no-fill)
  (dotimes [_ 190]
    (let [x (q/random canvas-width)
          y (q/random canvas-height)
          base-size (q/random 8 48)
          hue (q/random 360)
          rings (int (q/random 3 9))]
      (q/stroke hue 62 96 72)
      (q/stroke-weight (q/random 0.6 1.8))
      (dotimes [ring rings]
        (let [diameter (+ base-size (* ring (q/random 5 13)))]
          (q/ellipse x y diameter diameter))))))

(defn key-pressed
  [state]
  (case (q/key-as-keyword)
    :r (update state :seed inc)
    :s (do
         (q/save-frame "output/code-art-####.png")
         state)
    state))

(q/defsketch code-art
  :title "Code Art"
  :size [canvas-width canvas-height]
  :setup setup
  :draw draw
  :key-pressed key-pressed
  :middleware [m/fun-mode])

(defn -main
  [& _args]
  ;; Requiring this namespace creates the sketch window.
  nil)
