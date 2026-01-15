(ns andre
  (:require
   [malli.core :as m]
   [malli.dev :as mdev]))

(mdev/start!)

(defn myfn [x] (:name x))
(m/=> myfn [:=> [:cat [:map [:name :string]]] :string])

(myfn {}) ;; ✅
(myfn {:name "string"}) ;; ✅
(myfn (assoc {} :nsame "string")) ;; ✅

(myfn (assoc {} :name "string")) ;; ❌

(def x (assoc {} :name "string"))
(myfn x) ;; ❌

(assert (:name x))
(myfn x)
