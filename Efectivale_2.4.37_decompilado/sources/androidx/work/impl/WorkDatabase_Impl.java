package androidx.work.impl;

import androidx.room.c;
import androidx.room.f;
import androidx.room.g;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.work.impl.model.DependencyDao;
import androidx.work.impl.model.PreferenceDao;
import androidx.work.impl.model.SystemIdInfoDao;
import androidx.work.impl.model.WorkNameDao;
import androidx.work.impl.model.WorkProgressDao;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.model.WorkTagDao;
import androidx.work.impl.model.b;
import androidx.work.impl.model.d;
import androidx.work.impl.model.f;
import androidx.work.impl.model.h;
import androidx.work.impl.model.j;
import androidx.work.impl.model.l;
import androidx.work.impl.model.n;
import com.onesignal.outcomes.OSOutcomeConstants;
import d0.f;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {

    /* renamed from: m, reason: collision with root package name */
    private volatile WorkSpecDao f4990m;

    /* renamed from: n, reason: collision with root package name */
    private volatile DependencyDao f4991n;

    /* renamed from: o, reason: collision with root package name */
    private volatile WorkTagDao f4992o;

    /* renamed from: p, reason: collision with root package name */
    private volatile SystemIdInfoDao f4993p;

    /* renamed from: q, reason: collision with root package name */
    private volatile WorkNameDao f4994q;

    /* renamed from: r, reason: collision with root package name */
    private volatile WorkProgressDao f4995r;

    /* renamed from: s, reason: collision with root package name */
    private volatile PreferenceDao f4996s;

    @Override // androidx.work.impl.WorkDatabase
    public WorkProgressDao A() {
        WorkProgressDao workProgressDao;
        if (this.f4995r != null) {
            return this.f4995r;
        }
        synchronized (this) {
            try {
                if (this.f4995r == null) {
                    this.f4995r = new j(this);
                }
                workProgressDao = this.f4995r;
            } catch (Throwable th) {
                throw th;
            }
        }
        return workProgressDao;
    }

    @Override // androidx.work.impl.WorkDatabase
    public WorkSpecDao B() {
        WorkSpecDao workSpecDao;
        if (this.f4990m != null) {
            return this.f4990m;
        }
        synchronized (this) {
            try {
                if (this.f4990m == null) {
                    this.f4990m = new l(this);
                }
                workSpecDao = this.f4990m;
            } catch (Throwable th) {
                throw th;
            }
        }
        return workSpecDao;
    }

    @Override // androidx.work.impl.WorkDatabase
    public WorkTagDao C() {
        WorkTagDao workTagDao;
        if (this.f4992o != null) {
            return this.f4992o;
        }
        synchronized (this) {
            try {
                if (this.f4992o == null) {
                    this.f4992o = new n(this);
                }
                workTagDao = this.f4992o;
            } catch (Throwable th) {
                throw th;
            }
        }
        return workTagDao;
    }

    @Override // androidx.room.f
    protected c e() {
        return new c(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // androidx.room.f
    protected SupportSQLiteOpenHelper f(androidx.room.a aVar) {
        return aVar.f4325a.a(SupportSQLiteOpenHelper.b.a(aVar.f4326b).c(aVar.f4327c).b(new g(aVar, new a(12), "c103703e120ae8cc73c9248622f3cd1e", "49f946663a8deb7054212b8adda248c6")).a());
    }

    @Override // androidx.work.impl.WorkDatabase
    public DependencyDao t() {
        DependencyDao dependencyDao;
        if (this.f4991n != null) {
            return this.f4991n;
        }
        synchronized (this) {
            try {
                if (this.f4991n == null) {
                    this.f4991n = new b(this);
                }
                dependencyDao = this.f4991n;
            } catch (Throwable th) {
                throw th;
            }
        }
        return dependencyDao;
    }

    @Override // androidx.work.impl.WorkDatabase
    public PreferenceDao x() {
        PreferenceDao preferenceDao;
        if (this.f4996s != null) {
            return this.f4996s;
        }
        synchronized (this) {
            try {
                if (this.f4996s == null) {
                    this.f4996s = new d(this);
                }
                preferenceDao = this.f4996s;
            } catch (Throwable th) {
                throw th;
            }
        }
        return preferenceDao;
    }

    @Override // androidx.work.impl.WorkDatabase
    public SystemIdInfoDao y() {
        SystemIdInfoDao systemIdInfoDao;
        if (this.f4993p != null) {
            return this.f4993p;
        }
        synchronized (this) {
            try {
                if (this.f4993p == null) {
                    this.f4993p = new f(this);
                }
                systemIdInfoDao = this.f4993p;
            } catch (Throwable th) {
                throw th;
            }
        }
        return systemIdInfoDao;
    }

    @Override // androidx.work.impl.WorkDatabase
    public WorkNameDao z() {
        WorkNameDao workNameDao;
        if (this.f4994q != null) {
            return this.f4994q;
        }
        synchronized (this) {
            try {
                if (this.f4994q == null) {
                    this.f4994q = new h(this);
                }
                workNameDao = this.f4994q;
            } catch (Throwable th) {
                throw th;
            }
        }
        return workNameDao;
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends g.a {
        a(int i6) {
            super(i6);
        }

        @Override // androidx.room.g.a
        public void a(SupportSQLiteDatabase supportSQLiteDatabase) {
            supportSQLiteDatabase.k("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            supportSQLiteDatabase.k("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
            supportSQLiteDatabase.k("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
            supportSQLiteDatabase.k("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `period_start_time` INTEGER NOT NULL, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `required_network_type` INTEGER, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB, PRIMARY KEY(`id`))");
            supportSQLiteDatabase.k("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
            supportSQLiteDatabase.k("CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `WorkSpec` (`period_start_time`)");
            supportSQLiteDatabase.k("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            supportSQLiteDatabase.k("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
            supportSQLiteDatabase.k("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            supportSQLiteDatabase.k("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            supportSQLiteDatabase.k("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
            supportSQLiteDatabase.k("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            supportSQLiteDatabase.k("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            supportSQLiteDatabase.k("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            supportSQLiteDatabase.k("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'c103703e120ae8cc73c9248622f3cd1e')");
        }

        @Override // androidx.room.g.a
        public void b(SupportSQLiteDatabase supportSQLiteDatabase) {
            supportSQLiteDatabase.k("DROP TABLE IF EXISTS `Dependency`");
            supportSQLiteDatabase.k("DROP TABLE IF EXISTS `WorkSpec`");
            supportSQLiteDatabase.k("DROP TABLE IF EXISTS `WorkTag`");
            supportSQLiteDatabase.k("DROP TABLE IF EXISTS `SystemIdInfo`");
            supportSQLiteDatabase.k("DROP TABLE IF EXISTS `WorkName`");
            supportSQLiteDatabase.k("DROP TABLE IF EXISTS `WorkProgress`");
            supportSQLiteDatabase.k("DROP TABLE IF EXISTS `Preference`");
            if (((androidx.room.f) WorkDatabase_Impl.this).f4394h != null) {
                int size = ((androidx.room.f) WorkDatabase_Impl.this).f4394h.size();
                for (int i6 = 0; i6 < size; i6++) {
                    ((f.b) ((androidx.room.f) WorkDatabase_Impl.this).f4394h.get(i6)).b(supportSQLiteDatabase);
                }
            }
        }

        @Override // androidx.room.g.a
        protected void c(SupportSQLiteDatabase supportSQLiteDatabase) {
            if (((androidx.room.f) WorkDatabase_Impl.this).f4394h != null) {
                int size = ((androidx.room.f) WorkDatabase_Impl.this).f4394h.size();
                for (int i6 = 0; i6 < size; i6++) {
                    ((f.b) ((androidx.room.f) WorkDatabase_Impl.this).f4394h.get(i6)).a(supportSQLiteDatabase);
                }
            }
        }

        @Override // androidx.room.g.a
        public void d(SupportSQLiteDatabase supportSQLiteDatabase) {
            ((androidx.room.f) WorkDatabase_Impl.this).f4387a = supportSQLiteDatabase;
            supportSQLiteDatabase.k("PRAGMA foreign_keys = ON");
            WorkDatabase_Impl.this.m(supportSQLiteDatabase);
            if (((androidx.room.f) WorkDatabase_Impl.this).f4394h != null) {
                int size = ((androidx.room.f) WorkDatabase_Impl.this).f4394h.size();
                for (int i6 = 0; i6 < size; i6++) {
                    ((f.b) ((androidx.room.f) WorkDatabase_Impl.this).f4394h.get(i6)).c(supportSQLiteDatabase);
                }
            }
        }

        @Override // androidx.room.g.a
        public void f(SupportSQLiteDatabase supportSQLiteDatabase) {
            d0.c.a(supportSQLiteDatabase);
        }

        @Override // androidx.room.g.a
        protected g.b g(SupportSQLiteDatabase supportSQLiteDatabase) {
            HashMap hashMap = new HashMap(2);
            hashMap.put("work_spec_id", new f.a("work_spec_id", "TEXT", true, 1, null, 1));
            hashMap.put("prerequisite_id", new f.a("prerequisite_id", "TEXT", true, 2, null, 1));
            HashSet hashSet = new HashSet(2);
            hashSet.add(new f.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList(OSOutcomeConstants.OUTCOME_ID)));
            hashSet.add(new f.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList(OSOutcomeConstants.OUTCOME_ID)));
            HashSet hashSet2 = new HashSet(2);
            hashSet2.add(new f.d("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id")));
            hashSet2.add(new f.d("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id")));
            d0.f fVar = new d0.f("Dependency", hashMap, hashSet, hashSet2);
            d0.f a7 = d0.f.a(supportSQLiteDatabase, "Dependency");
            if (!fVar.equals(a7)) {
                return new g.b(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + fVar + "\n Found:\n" + a7);
            }
            HashMap hashMap2 = new HashMap(25);
            hashMap2.put(OSOutcomeConstants.OUTCOME_ID, new f.a(OSOutcomeConstants.OUTCOME_ID, "TEXT", true, 1, null, 1));
            hashMap2.put("state", new f.a("state", "INTEGER", true, 0, null, 1));
            hashMap2.put("worker_class_name", new f.a("worker_class_name", "TEXT", true, 0, null, 1));
            hashMap2.put("input_merger_class_name", new f.a("input_merger_class_name", "TEXT", false, 0, null, 1));
            hashMap2.put("input", new f.a("input", "BLOB", true, 0, null, 1));
            hashMap2.put("output", new f.a("output", "BLOB", true, 0, null, 1));
            hashMap2.put("initial_delay", new f.a("initial_delay", "INTEGER", true, 0, null, 1));
            hashMap2.put("interval_duration", new f.a("interval_duration", "INTEGER", true, 0, null, 1));
            hashMap2.put("flex_duration", new f.a("flex_duration", "INTEGER", true, 0, null, 1));
            hashMap2.put("run_attempt_count", new f.a("run_attempt_count", "INTEGER", true, 0, null, 1));
            hashMap2.put("backoff_policy", new f.a("backoff_policy", "INTEGER", true, 0, null, 1));
            hashMap2.put("backoff_delay_duration", new f.a("backoff_delay_duration", "INTEGER", true, 0, null, 1));
            hashMap2.put("period_start_time", new f.a("period_start_time", "INTEGER", true, 0, null, 1));
            hashMap2.put("minimum_retention_duration", new f.a("minimum_retention_duration", "INTEGER", true, 0, null, 1));
            hashMap2.put("schedule_requested_at", new f.a("schedule_requested_at", "INTEGER", true, 0, null, 1));
            hashMap2.put("run_in_foreground", new f.a("run_in_foreground", "INTEGER", true, 0, null, 1));
            hashMap2.put("out_of_quota_policy", new f.a("out_of_quota_policy", "INTEGER", true, 0, null, 1));
            hashMap2.put("required_network_type", new f.a("required_network_type", "INTEGER", false, 0, null, 1));
            hashMap2.put("requires_charging", new f.a("requires_charging", "INTEGER", true, 0, null, 1));
            hashMap2.put("requires_device_idle", new f.a("requires_device_idle", "INTEGER", true, 0, null, 1));
            hashMap2.put("requires_battery_not_low", new f.a("requires_battery_not_low", "INTEGER", true, 0, null, 1));
            hashMap2.put("requires_storage_not_low", new f.a("requires_storage_not_low", "INTEGER", true, 0, null, 1));
            hashMap2.put("trigger_content_update_delay", new f.a("trigger_content_update_delay", "INTEGER", true, 0, null, 1));
            hashMap2.put("trigger_max_content_delay", new f.a("trigger_max_content_delay", "INTEGER", true, 0, null, 1));
            hashMap2.put("content_uri_triggers", new f.a("content_uri_triggers", "BLOB", false, 0, null, 1));
            HashSet hashSet3 = new HashSet(0);
            HashSet hashSet4 = new HashSet(2);
            hashSet4.add(new f.d("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at")));
            hashSet4.add(new f.d("index_WorkSpec_period_start_time", false, Arrays.asList("period_start_time")));
            d0.f fVar2 = new d0.f("WorkSpec", hashMap2, hashSet3, hashSet4);
            d0.f a8 = d0.f.a(supportSQLiteDatabase, "WorkSpec");
            if (!fVar2.equals(a8)) {
                return new g.b(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + fVar2 + "\n Found:\n" + a8);
            }
            HashMap hashMap3 = new HashMap(2);
            hashMap3.put("tag", new f.a("tag", "TEXT", true, 1, null, 1));
            hashMap3.put("work_spec_id", new f.a("work_spec_id", "TEXT", true, 2, null, 1));
            HashSet hashSet5 = new HashSet(1);
            hashSet5.add(new f.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList(OSOutcomeConstants.OUTCOME_ID)));
            HashSet hashSet6 = new HashSet(1);
            hashSet6.add(new f.d("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id")));
            d0.f fVar3 = new d0.f("WorkTag", hashMap3, hashSet5, hashSet6);
            d0.f a9 = d0.f.a(supportSQLiteDatabase, "WorkTag");
            if (!fVar3.equals(a9)) {
                return new g.b(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + fVar3 + "\n Found:\n" + a9);
            }
            HashMap hashMap4 = new HashMap(2);
            hashMap4.put("work_spec_id", new f.a("work_spec_id", "TEXT", true, 1, null, 1));
            hashMap4.put("system_id", new f.a("system_id", "INTEGER", true, 0, null, 1));
            HashSet hashSet7 = new HashSet(1);
            hashSet7.add(new f.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList(OSOutcomeConstants.OUTCOME_ID)));
            d0.f fVar4 = new d0.f("SystemIdInfo", hashMap4, hashSet7, new HashSet(0));
            d0.f a10 = d0.f.a(supportSQLiteDatabase, "SystemIdInfo");
            if (!fVar4.equals(a10)) {
                return new g.b(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + fVar4 + "\n Found:\n" + a10);
            }
            HashMap hashMap5 = new HashMap(2);
            hashMap5.put("name", new f.a("name", "TEXT", true, 1, null, 1));
            hashMap5.put("work_spec_id", new f.a("work_spec_id", "TEXT", true, 2, null, 1));
            HashSet hashSet8 = new HashSet(1);
            hashSet8.add(new f.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList(OSOutcomeConstants.OUTCOME_ID)));
            HashSet hashSet9 = new HashSet(1);
            hashSet9.add(new f.d("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id")));
            d0.f fVar5 = new d0.f("WorkName", hashMap5, hashSet8, hashSet9);
            d0.f a11 = d0.f.a(supportSQLiteDatabase, "WorkName");
            if (!fVar5.equals(a11)) {
                return new g.b(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + fVar5 + "\n Found:\n" + a11);
            }
            HashMap hashMap6 = new HashMap(2);
            hashMap6.put("work_spec_id", new f.a("work_spec_id", "TEXT", true, 1, null, 1));
            hashMap6.put("progress", new f.a("progress", "BLOB", true, 0, null, 1));
            HashSet hashSet10 = new HashSet(1);
            hashSet10.add(new f.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList(OSOutcomeConstants.OUTCOME_ID)));
            d0.f fVar6 = new d0.f("WorkProgress", hashMap6, hashSet10, new HashSet(0));
            d0.f a12 = d0.f.a(supportSQLiteDatabase, "WorkProgress");
            if (!fVar6.equals(a12)) {
                return new g.b(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + fVar6 + "\n Found:\n" + a12);
            }
            HashMap hashMap7 = new HashMap(2);
            hashMap7.put("key", new f.a("key", "TEXT", true, 1, null, 1));
            hashMap7.put("long_value", new f.a("long_value", "INTEGER", false, 0, null, 1));
            d0.f fVar7 = new d0.f("Preference", hashMap7, new HashSet(0), new HashSet(0));
            d0.f a13 = d0.f.a(supportSQLiteDatabase, "Preference");
            if (!fVar7.equals(a13)) {
                return new g.b(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + fVar7 + "\n Found:\n" + a13);
            }
            return new g.b(true, null);
        }

        @Override // androidx.room.g.a
        public void e(SupportSQLiteDatabase supportSQLiteDatabase) {
        }
    }
}
