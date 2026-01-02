(ns nubank.core)

(defn initial-state [tax-rate exemption-limit]
  {:tax-rate tax-rate
   :exemption-limit exemption-limit
   :weighted-average 0M
   :accumulated-loss 0M
   :quantity-held 0
   :results []})

(defn round-$ [amount]
  (.setScale (bigdec amount) 2 java.math.RoundingMode/HALF_UP))

(defn process-purchase [state {:keys [quantity unit-cost]}]
  (let [quantity-held (:quantity-held state)
        weighted-avg (:weighted-average state)
        new-quantity-held (+ quantity quantity-held)
        new-weighted-avg (if (pos? new-quantity-held)
                           (round-$
                            (/ (+ (* quantity unit-cost)
                                  (* quantity-held weighted-avg))
                               (bigdec new-quantity-held)))
                           0M)]
    (-> state
        (update :results conj {"tax" 0M})
        (assoc :quantity-held new-quantity-held)
        (assoc :weighted-average new-weighted-avg))))

(defn process-sale-at-loss [state quantity loss-per-share]
  (-> state
      (update :results conj {"tax" 0M})
      (update :quantity-held - quantity)
      (update :accumulated-loss + (round-$ (* loss-per-share quantity)))))

(defn process-sale-below-exemption-limit [state quantity]
  (-> state
      (update :results conj {"tax" 0M})
      (update :quantity-held - quantity)))

(defn process-sale-with-taxable-profit [state quantity profit tax-rate]
  (let [deductible-loss (min (:accumulated-loss state) profit)
        taxable-profit (- profit deductible-loss)
        tax (round-$ (* taxable-profit tax-rate))]
    (-> state
        (update :results conj {"tax" tax})
        (update :quantity-held - quantity)
        (update :accumulated-loss - deductible-loss))))

(defn process-sale [state {:keys [quantity unit-cost]}]
  (let [weighted-avg (:weighted-average state)]
    (cond
      (< unit-cost weighted-avg)
      (process-sale-at-loss state quantity (- weighted-avg unit-cost))
      
      (<= (* (bigdec quantity) unit-cost) (:exemption-limit state))
      (process-sale-below-exemption-limit state quantity)
      
      :else
      (let [profit (* (- unit-cost weighted-avg) quantity)]
        (process-sale-with-taxable-profit state quantity profit (:tax-rate state))))))

(defn process-operation [state {type :operation :as operation}]
  (case type
    "buy" (process-purchase state operation)
    "sell" (process-sale state operation)))

(defn calculate-tax [operations & {:keys [rate exemption-limit]
                                   :or   {rate 0.20 exemption-limit 20000M}}]
  (:results
   (reduce process-operation (initial-state rate exemption-limit) operations)))
