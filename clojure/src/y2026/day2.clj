(ns y2026.day2)

(def colors "roygbv")
(def waypoints (cycle colors))

(def instructions "ogovovbbvooobbvorgogbgvrovgogvgvrgvggvrgvbrbvvgroooooooovvgrvgvggoboobgggobrvgooogggoogobbvogggobvovoggvgogvrogrogobbboggvogooggogobogvggbvgovoobgvggoooobrrrorovggoorgogggooovooogvbvgrgrgrobovrgvggbbborgvgbvogovvogvvvvogvvrorbgvbvvgbrvrgobvbvvoogvbvvvvrovrggvbvobgovgogovovbbggrrggvvvggggggovgbrgoogbrrgoooorvgvgbgorrogobbobrgvbogovgogrgvgovrovogvovgoorobrovbbgoggvvgorvoorogggooogovrbroogobrovvgggrobrvvoogrvgoogvgoggoobogovvggvvbogbgboooogrogoovogrovgoggogvbovogvooobvggggrobgovrgggovogogggobggbovrobrgovobggvgrvovobgvvbgvrvbvoovogvogobvgrgovogvooggbovobvggvorrgvrgovogrvbgogvvbbrbovrrovgvgbovggrbgrgborgbvovoobovgboogroogrvrgobogrbvoovggoogvoovvovgbovgogobgvvvrbgbgrvgoooovorvvbbrrroobogogvbvgbvooggrgvvggvrvrorbvgvooggrbbrogbovvbgoggovvgobobrbvgvoboggbgogovgoobvvgooooobovoobvgrbgroggorovvgoggogvororvggbrrbbvrvorogoorvrgorbrvrgrgboovvoroorrvrrgogooogvvgbvgogorrggbgogobgboooogrvovbvoooggvvrgobroogovvrgoggvrgoooogroovogrbvgoobggggobgvgovgvovbvgorgobgvrggbgboggooorvvoobobvggbgogorbvvrvovgggrg")

(reduce
 (fn [acc next-waypoint]
   (let [[dropped remaining]
         (split-with #(not= % next-waypoint) (:waypoints acc))]
     {:distance (+ (:distance acc) (inc (count dropped)))
      :waypoints (rest remaining)}))
 {:distance 0 :waypoints (rest waypoints)}
 instructions)

(defn dist [from to]
  (let [i #(clojure.string/index-of colors %)]
    (inc (mod (- (i to) (i from) 1) (count colors)))))

(sort dist "rybryb")
