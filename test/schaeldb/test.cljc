(ns schaeldb.test
  (:require
    [clojure.test :as t :refer [is are deftest testing]]
    #?(:clj [clojure.java.shell :as sh])
    schaeldb.test.core
   
    schaeldb.test.components
    schaeldb.test.conn
    schaeldb.test.db
    schaeldb.test.entity
    schaeldb.test.explode
    schaeldb.test.filter
    schaeldb.test.ident
    schaeldb.test.index
    schaeldb.test.listen
    schaeldb.test.lookup-refs
    schaeldb.test.lru
    schaeldb.test.parser
    schaeldb.test.parser-find
    schaeldb.test.parser-return-map
    schaeldb.test.parser-rules
    schaeldb.test.parser-query
    schaeldb.test.parser-where
    schaeldb.test.pull-api
    schaeldb.test.pull-parser
    schaeldb.test.query
    schaeldb.test.query-aggregates
    schaeldb.test.query-find-specs
    schaeldb.test.query-fns
    schaeldb.test.query-not
    schaeldb.test.query-or
    schaeldb.test.query-pull
    schaeldb.test.query-return-map
    schaeldb.test.query-rules
    schaeldb.test.query-v3
    schaeldb.test.transact
    schaeldb.test.tuples
    schaeldb.test.validation
    schaeldb.test.upsert
    schaeldb.test.issues
    schaeldb.test.datafy))

(defn ^:export test-clj []
  (schaeldb.test.core/wrap-res #(t/run-all-tests #"schaeldb\..*")))

(defn ^:export test-cljs []
  (schaeldb.test.core/wrap-res #(t/run-all-tests #"schaeldb\..*")))

#?(:clj
   (defn test-node [& args]
     (let [res (apply sh/sh "node" "test_node.js" args)]
       (println (:out res))
       (binding [*out* *err*]
         (println (:err res)))
       (System/exit (:exit res)))))
