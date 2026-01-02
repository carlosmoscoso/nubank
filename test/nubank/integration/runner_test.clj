(ns nubank.integration.runner-test
  (:require [clojure.test :refer :all]
            [clojure.test.check.generators :as gen]
            [clojure.test.check.properties :as prop]
            [clojure.test.check.clojure-test :refer [defspec]]
            [clojure.data.json :as json]
            [clojure.string :as str]
            [nubank.runner :refer [-main]]))

(def buy-operation-gen
  (gen/hash-map
   :operation (gen/return "buy")
   :unit-cost (gen/fmap bigdec (gen/large-integer* {:min 1 :max 50000}))
   :quantity (gen/return 1)))

(def sell-operation-gen
  (gen/hash-map
   :operation (gen/return "sell")
   :unit-cost (gen/fmap bigdec (gen/large-integer* {:min 1 :max 50000}))
   :quantity (gen/return 1)))

(defspec ^:integration test-output-has-same-size-as-input
  (prop/for-all [input (gen/let [buy-operations (gen/vector buy-operation-gen)
                                 sell-operations (gen/vector sell-operation-gen)]
                         (interleave buy-operations sell-operations))]
                (= (count
                    (json/read-str
                     (with-out-str
                       (with-in-str
                         (json/write-str input)
                         (-main)))))
                   (count input))))

(defspec ^:integration test-output-has-number-values
  (prop/for-all [input (gen/let [buy-operations (gen/vector buy-operation-gen)
                                 sell-operations (gen/vector sell-operation-gen)]
                         (interleave buy-operations sell-operations))]
                (every?
                 #(number? (get % "tax"))
                 (json/read-str
                  (with-out-str
                    (with-in-str
                      (json/write-str input)
                      (-main)))))))

(deftest ^:integration test-multiline-input
  (is (= (with-out-str
           (with-in-str
             (str
              (json/write-str
               [{:operation "buy", :unit-cost 10, :quantity 100}
                {:operation "sell", :unit-cost 15, :quantity 50}
                {:operation "sell", :unit-cost 15, :quantity 50}])
              (json/write-str
               [{:operation "buy", :unit-cost 10, :quantity 10000}
                {:operation "sell", :unit-cost 20, :quantity 5000}
                {:operation "sell", :unit-cost 5, :quantity 5000}]))
             (-main)))
         (str "[{\"tax\":0},{\"tax\":0},{\"tax\":0}]\n"
              "[{\"tax\":0},{\"tax\":10000.00},{\"tax\":0}]\n"))))
