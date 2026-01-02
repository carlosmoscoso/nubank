(ns nubank.core-test
  (:require [clojure.test :refer :all]
            [nubank.core :as core]))

(deftest test-capital-gains-rules
  (are [input output] (= output (core/calculate-tax input))

    [{:operation "buy", :unit-cost 10, :quantity 100},
     {:operation "sell", :unit-cost 15, :quantity 50},
     {:operation "sell", :unit-cost 15, :quantity 50}]
    
    [{"tax" 0M}, 
     {"tax" 0M}, 
     {"tax" 0M}]

    [{:operation "buy", :unit-cost 10, :quantity 10000},
     {:operation "sell", :unit-cost 20, :quantity 5000},
     {:operation "sell", :unit-cost 5, :quantity 5000}]
    
    [{"tax" 0M},
     {"tax" 10000M},
     {"tax" 0M}]

    [{:operation "buy", :unit-cost 10, :quantity 10000},
     {:operation "sell", :unit-cost 5, :quantity 5000},
     {:operation "sell", :unit-cost 20, :quantity 3000}]

    [{"tax" 0M},
     {"tax" 0M},
     {"tax" 1000M}]

    [{:operation "buy", :unit-cost 10, :quantity 10000},
     {:operation "buy", :unit-cost 25, :quantity 5000},
     {:operation "sell", :unit-cost 15, :quantity 10000}]
    
    [{"tax" 0M},
     {"tax" 0M},
     {"tax" 0M}]

    [{:operation "buy", :unit-cost 10, :quantity 10000},
     {:operation "buy", :unit-cost 25, :quantity 5000},
     {:operation "sell", :unit-cost 15, :quantity 10000},
     {:operation "sell", :unit-cost 25, :quantity 5000}]

    [{"tax" 0M},
     {"tax" 0M},
     {"tax" 0M},
     {"tax" 10000M}]

    [{:operation "buy", :unit-cost 10, :quantity 10000},
     {:operation "sell", :unit-cost 2, :quantity 5000},
     {:operation "sell", :unit-cost 20, :quantity 2000},
     {:operation "sell", :unit-cost 20, :quantity 2000},
     {:operation "sell", :unit-cost 25, :quantity 1000}]
    
    [{"tax" 0M},
     {"tax" 0M},
     {"tax" 0M},
     {"tax" 0M},
     {"tax" 3000M}]
    
    [{:operation "buy", :unit-cost 10, :quantity 10000},
     {:operation "sell", :unit-cost 2, :quantity 5000},
     {:operation "sell", :unit-cost 20, :quantity 2000},
     {:operation "sell", :unit-cost 20, :quantity 2000},
     {:operation "sell", :unit-cost 25, :quantity 1000},
     {:operation "buy", :unit-cost 20, :quantity 10000},
     {:operation "sell", :unit-cost 15, :quantity 5000},
     {:operation "sell", :unit-cost 30, :quantity 4350},
     {:operation "sell", :unit-cost 30, :quantity 650}]

    [{"tax" 0M},
     {"tax" 0M},
     {"tax" 0M},
     {"tax" 0M},
     {"tax" 3000M},
     {"tax" 0M},
     {"tax" 0M},
     {"tax" 3700M},
     {"tax" 0M}]

    [{:operation "buy", :unit-cost 10, :quantity 10000},
     {:operation "sell", :unit-cost 50, :quantity 10000},
     {:operation "buy", :unit-cost 20, :quantity 10000},
     {:operation "sell", :unit-cost 50, :quantity 10000}]
    
    [{"tax" 0M},
     {"tax" 80000M},
     {"tax" 0M},
     {"tax" 60000M}]
    
    [{:operation "buy", :unit-cost 5000, :quantity 10},
     {:operation "sell", :unit-cost 4000, :quantity 5},
     {:operation "buy", :unit-cost 15000, :quantity 5},
     {:operation "buy", :unit-cost 4000, :quantity 2},
     {:operation "buy", :unit-cost 23000, :quantity 2},
     {:operation "sell", :unit-cost 20000, :quantity 1},
     {:operation "sell", :unit-cost 12000, :quantity 10},
     {:operation "sell", :unit-cost 15000, :quantity 3}]

    [{"tax" 0M},
     {"tax" 0M},
     {"tax" 0M},
     {"tax" 0M},
     {"tax" 0M},
     {"tax" 0M},
     {"tax" 1000M},
     {"tax" 2400M}]))
