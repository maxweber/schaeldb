var schaeldb = {};
schaeldb.db = {};

/**
 * @constructor
 */
schaeldb.db.Datom = function() {};
schaeldb.db.Datom.prototype.e;
schaeldb.db.Datom.prototype.a;
schaeldb.db.Datom.prototype.v;
schaeldb.db.Datom.prototype.tx;
schaeldb.db.Datom.prototype.idx;

schaeldb.impl = {};
schaeldb.impl.entity = {};

/**
 * @constructor
 */
schaeldb.impl.entity.Entity = function() {};
schaeldb.impl.entity.Entity.prototype.db;
schaeldb.impl.entity.Entity.prototype.eid;
schaeldb.impl.entity.Entity.prototype.keys      = function() {};
schaeldb.impl.entity.Entity.prototype.entries   = function() {};
schaeldb.impl.entity.Entity.prototype.values    = function() {};
schaeldb.impl.entity.Entity.prototype.has       = function() {};
schaeldb.impl.entity.Entity.prototype.get       = function() {};
schaeldb.impl.entity.Entity.prototype.forEach   = function() {};
schaeldb.impl.entity.Entity.prototype.key_set   = function() {};
schaeldb.impl.entity.Entity.prototype.entry_set = function() {};
schaeldb.impl.entity.Entity.prototype.value_set = function() {};
