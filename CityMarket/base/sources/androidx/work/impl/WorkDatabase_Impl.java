package androidx.work.impl;

import N1.A;
import N1.B;
import N1.C0914b;
import V1.c;
import V1.f;
import V1.g;
import V1.i;
import V1.j;
import V1.m;
import V1.n;
import V1.p;
import V1.q;
import V1.s;
import V1.t;
import V1.w;
import V1.x;
import android.content.Context;
import android.database.Cursor;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.room.RoomDatabase;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import p174kotlin.Unit;
import p174kotlin.collections.C2979o;
import p174kotlin.jvm.internal.Intrinsics;
import p207n1.e;
import p207n1.l;
import p287s1.h;
import p303t1.b;

/* JADX INFO: loaded from: classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f16088v = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public volatile t f16089o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public volatile c f16090p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile x f16091q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile j f16092r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile n f16093s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile q f16094t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public volatile f f16095u;

    public class a extends n1.q.b {
        public a(int i10) {
            super(i10);
        }

        @Override // n1.q.b
        public final void a(b bVar) {
            bVar.y("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            bVar.y("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
            bVar.y("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
            bVar.y("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `required_network_type` INTEGER NOT NULL, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
            bVar.y("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
            bVar.y("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
            bVar.y("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            bVar.y("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
            bVar.y("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            bVar.y("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            bVar.y("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
            bVar.y("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            bVar.y("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            bVar.y("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            bVar.y("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '5181942b9ebc31ce68dacb56c16fd79f')");
        }

        @Override // n1.q.b
        public final void b(b db2) {
            db2.y("DROP TABLE IF EXISTS `Dependency`");
            db2.y("DROP TABLE IF EXISTS `WorkSpec`");
            db2.y("DROP TABLE IF EXISTS `WorkTag`");
            db2.y("DROP TABLE IF EXISTS `SystemIdInfo`");
            db2.y("DROP TABLE IF EXISTS `WorkName`");
            db2.y("DROP TABLE IF EXISTS `WorkProgress`");
            db2.y("DROP TABLE IF EXISTS `Preference`");
            int i10 = WorkDatabase_Impl.f16088v;
            WorkDatabase_Impl workDatabase_Impl = WorkDatabase_Impl.this;
            List<? extends RoomDatabase.b> list = workDatabase_Impl.f15928f;
            if (list != null) {
                int size = list.size();
                for (int i11 = 0; i11 < size; i11++) {
                    workDatabase_Impl.f15928f.get(i11).getClass();
                    Intrinsics.checkNotNullParameter(db2, "db");
                }
            }
        }

        @Override // n1.q.b
        public final void c(b db2) {
            int i10 = WorkDatabase_Impl.f16088v;
            WorkDatabase_Impl workDatabase_Impl = WorkDatabase_Impl.this;
            List<? extends RoomDatabase.b> list = workDatabase_Impl.f15928f;
            if (list != null) {
                int size = list.size();
                for (int i11 = 0; i11 < size; i11++) {
                    workDatabase_Impl.f15928f.get(i11).getClass();
                    Intrinsics.checkNotNullParameter(db2, "db");
                }
            }
        }

        @Override // n1.q.b
        public final void d(b database) {
            WorkDatabase_Impl workDatabase_Impl = WorkDatabase_Impl.this;
            int i10 = WorkDatabase_Impl.f16088v;
            workDatabase_Impl.f15923a = database;
            database.y("PRAGMA foreign_keys = ON");
            WorkDatabase_Impl workDatabase_Impl2 = WorkDatabase_Impl.this;
            workDatabase_Impl2.getClass();
            Intrinsics.checkNotNullParameter(database, "db");
            l lVar = workDatabase_Impl2.f15926d;
            lVar.getClass();
            Intrinsics.checkNotNullParameter(database, "database");
            synchronized (lVar.f33492m) {
                if (lVar.f33487h) {
                    Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
                } else {
                    database.y("PRAGMA temp_store = MEMORY;");
                    database.y("PRAGMA recursive_triggers='ON';");
                    database.y("CREATE TEMP TABLE room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                    lVar.e(database);
                    lVar.f33488i = database.I("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1");
                    lVar.f33487h = true;
                    Unit unit = Unit.f31176a;
                }
            }
            List<? extends RoomDatabase.b> list = WorkDatabase_Impl.this.f15928f;
            if (list != null) {
                int size = list.size();
                for (int i11 = 0; i11 < size; i11++) {
                    WorkDatabase_Impl.this.f15928f.get(i11).a(database);
                }
            }
        }

        @Override // n1.q.b
        public final void e(b bVar) {
        }

        @Override // n1.q.b
        public final void f(b db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            p013ad.b bVarB = C2979o.b();
            Cursor cursorB = db2.b("SELECT name FROM sqlite_master WHERE type = 'trigger'");
            while (cursorB.moveToNext()) {
                try {
                    bVarB.add(cursorB.getString(0));
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        p156jd.c.a(cursorB, th);
                        throw th2;
                    }
                }
            }
            Unit unit = Unit.f31176a;
            p156jd.c.a(cursorB, null);
            ListIterator listIterator = C2979o.a(bVarB).listIterator(0);
            while (true) {
                ad.b.c cVar = (ad.b.c) listIterator;
                if (!cVar.hasNext()) {
                    return;
                }
                String triggerName = (String) cVar.next();
                Intrinsics.checkNotNullExpressionValue(triggerName, "triggerName");
                if (p174kotlin.text.n.q(triggerName, "room_fts_content_sync_", false)) {
                    db2.y("DROP TRIGGER IF EXISTS ".concat(triggerName));
                }
            }
        }

        @Override // n1.q.b
        public final n1.q.c g(b bVar) {
            HashMap map = new HashMap(2);
            map.put("work_spec_id", new p1.c.a("work_spec_id", "TEXT", true, 1, null, 1));
            map.put("prerequisite_id", new p1.c.a("prerequisite_id", "TEXT", true, 2, null, 1));
            HashSet hashSet = new HashSet(2);
            hashSet.add(new p239p1.c.C0434c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            hashSet.add(new p239p1.c.C0434c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList("id")));
            HashSet hashSet2 = new HashSet(2);
            hashSet2.add(new p1.c.e("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
            hashSet2.add(new p1.c.e("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id"), Arrays.asList("ASC")));
            p239p1.c cVar = new p239p1.c("Dependency", map, hashSet, hashSet2);
            p239p1.c cVarA = p239p1.c.a(bVar, "Dependency");
            if (!cVar.equals(cVarA)) {
                return new n1.q.c(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + cVar + "\n Found:\n" + cVarA);
            }
            HashMap map2 = new HashMap(27);
            map2.put("id", new p1.c.a("id", "TEXT", true, 1, null, 1));
            map2.put("state", new p1.c.a("state", "INTEGER", true, 0, null, 1));
            map2.put("worker_class_name", new p1.c.a("worker_class_name", "TEXT", true, 0, null, 1));
            map2.put("input_merger_class_name", new p1.c.a("input_merger_class_name", "TEXT", false, 0, null, 1));
            map2.put("input", new p1.c.a("input", "BLOB", true, 0, null, 1));
            map2.put("output", new p1.c.a("output", "BLOB", true, 0, null, 1));
            map2.put("initial_delay", new p1.c.a("initial_delay", "INTEGER", true, 0, null, 1));
            map2.put("interval_duration", new p1.c.a("interval_duration", "INTEGER", true, 0, null, 1));
            map2.put("flex_duration", new p1.c.a("flex_duration", "INTEGER", true, 0, null, 1));
            map2.put("run_attempt_count", new p1.c.a("run_attempt_count", "INTEGER", true, 0, null, 1));
            map2.put("backoff_policy", new p1.c.a("backoff_policy", "INTEGER", true, 0, null, 1));
            map2.put("backoff_delay_duration", new p1.c.a("backoff_delay_duration", "INTEGER", true, 0, null, 1));
            map2.put("last_enqueue_time", new p1.c.a("last_enqueue_time", "INTEGER", true, 0, null, 1));
            map2.put("minimum_retention_duration", new p1.c.a("minimum_retention_duration", "INTEGER", true, 0, null, 1));
            map2.put("schedule_requested_at", new p1.c.a("schedule_requested_at", "INTEGER", true, 0, null, 1));
            map2.put("run_in_foreground", new p1.c.a("run_in_foreground", "INTEGER", true, 0, null, 1));
            map2.put("out_of_quota_policy", new p1.c.a("out_of_quota_policy", "INTEGER", true, 0, null, 1));
            map2.put("period_count", new p1.c.a("period_count", "INTEGER", true, 0, "0", 1));
            map2.put("generation", new p1.c.a("generation", "INTEGER", true, 0, "0", 1));
            map2.put("required_network_type", new p1.c.a("required_network_type", "INTEGER", true, 0, null, 1));
            map2.put("requires_charging", new p1.c.a("requires_charging", "INTEGER", true, 0, null, 1));
            map2.put("requires_device_idle", new p1.c.a("requires_device_idle", "INTEGER", true, 0, null, 1));
            map2.put("requires_battery_not_low", new p1.c.a("requires_battery_not_low", "INTEGER", true, 0, null, 1));
            map2.put("requires_storage_not_low", new p1.c.a("requires_storage_not_low", "INTEGER", true, 0, null, 1));
            map2.put("trigger_content_update_delay", new p1.c.a("trigger_content_update_delay", "INTEGER", true, 0, null, 1));
            map2.put("trigger_max_content_delay", new p1.c.a("trigger_max_content_delay", "INTEGER", true, 0, null, 1));
            map2.put("content_uri_triggers", new p1.c.a("content_uri_triggers", "BLOB", true, 0, null, 1));
            HashSet hashSet3 = new HashSet(0);
            HashSet hashSet4 = new HashSet(2);
            hashSet4.add(new p1.c.e("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at"), Arrays.asList("ASC")));
            hashSet4.add(new p1.c.e("index_WorkSpec_last_enqueue_time", false, Arrays.asList("last_enqueue_time"), Arrays.asList("ASC")));
            p239p1.c cVar2 = new p239p1.c("WorkSpec", map2, hashSet3, hashSet4);
            p239p1.c cVarA2 = p239p1.c.a(bVar, "WorkSpec");
            if (!cVar2.equals(cVarA2)) {
                return new n1.q.c(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + cVar2 + "\n Found:\n" + cVarA2);
            }
            HashMap map3 = new HashMap(2);
            map3.put("tag", new p1.c.a("tag", "TEXT", true, 1, null, 1));
            map3.put("work_spec_id", new p1.c.a("work_spec_id", "TEXT", true, 2, null, 1));
            HashSet hashSet5 = new HashSet(1);
            hashSet5.add(new p239p1.c.C0434c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            HashSet hashSet6 = new HashSet(1);
            hashSet6.add(new p1.c.e("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
            p239p1.c cVar3 = new p239p1.c("WorkTag", map3, hashSet5, hashSet6);
            p239p1.c cVarA3 = p239p1.c.a(bVar, "WorkTag");
            if (!cVar3.equals(cVarA3)) {
                return new n1.q.c(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + cVar3 + "\n Found:\n" + cVarA3);
            }
            HashMap map4 = new HashMap(3);
            map4.put("work_spec_id", new p1.c.a("work_spec_id", "TEXT", true, 1, null, 1));
            map4.put("generation", new p1.c.a("generation", "INTEGER", true, 2, "0", 1));
            map4.put("system_id", new p1.c.a("system_id", "INTEGER", true, 0, null, 1));
            HashSet hashSet7 = new HashSet(1);
            hashSet7.add(new p239p1.c.C0434c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            p239p1.c cVar4 = new p239p1.c("SystemIdInfo", map4, hashSet7, new HashSet(0));
            p239p1.c cVarA4 = p239p1.c.a(bVar, "SystemIdInfo");
            if (!cVar4.equals(cVarA4)) {
                return new n1.q.c(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + cVar4 + "\n Found:\n" + cVarA4);
            }
            HashMap map5 = new HashMap(2);
            map5.put(Constants.NAME, new p1.c.a(Constants.NAME, "TEXT", true, 1, null, 1));
            map5.put("work_spec_id", new p1.c.a("work_spec_id", "TEXT", true, 2, null, 1));
            HashSet hashSet8 = new HashSet(1);
            hashSet8.add(new p239p1.c.C0434c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            HashSet hashSet9 = new HashSet(1);
            hashSet9.add(new p1.c.e("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
            p239p1.c cVar5 = new p239p1.c("WorkName", map5, hashSet8, hashSet9);
            p239p1.c cVarA5 = p239p1.c.a(bVar, "WorkName");
            if (!cVar5.equals(cVarA5)) {
                return new n1.q.c(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + cVar5 + "\n Found:\n" + cVarA5);
            }
            HashMap map6 = new HashMap(2);
            map6.put("work_spec_id", new p1.c.a("work_spec_id", "TEXT", true, 1, null, 1));
            map6.put("progress", new p1.c.a("progress", "BLOB", true, 0, null, 1));
            HashSet hashSet10 = new HashSet(1);
            hashSet10.add(new p239p1.c.C0434c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            p239p1.c cVar6 = new p239p1.c("WorkProgress", map6, hashSet10, new HashSet(0));
            p239p1.c cVarA6 = p239p1.c.a(bVar, "WorkProgress");
            if (!cVar6.equals(cVarA6)) {
                return new n1.q.c(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + cVar6 + "\n Found:\n" + cVarA6);
            }
            HashMap map7 = new HashMap(2);
            map7.put(io.flutter.plugins.firebase.crashlytics.Constants.KEY, new p1.c.a(io.flutter.plugins.firebase.crashlytics.Constants.KEY, "TEXT", true, 1, null, 1));
            map7.put("long_value", new p1.c.a("long_value", "INTEGER", false, 0, null, 1));
            p239p1.c cVar7 = new p239p1.c("Preference", map7, new HashSet(0), new HashSet(0));
            p239p1.c cVarA7 = p239p1.c.a(bVar, "Preference");
            if (cVar7.equals(cVarA7)) {
                return new n1.q.c(true, null);
            }
            return new n1.q.c(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + cVar7 + "\n Found:\n" + cVarA7);
        }
    }

    @Override // androidx.room.RoomDatabase
    public final l d() {
        return new l(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // androidx.room.RoomDatabase
    public final h e(e eVar) {
        p207n1.q callback = new p207n1.q(eVar, new a(16), "5181942b9ebc31ce68dacb56c16fd79f", "ae2044fb577e65ee8bb576ca48a2f06e");
        h.b.f35742f.getClass();
        Context context = eVar.f33457a;
        Intrinsics.checkNotNullParameter(context, "context");
        h.b.a aVar = new h.b.a(context);
        aVar.f35749b = eVar.f33458b;
        Intrinsics.checkNotNullParameter(callback, "callback");
        aVar.f35750c = callback;
        return eVar.f33459c.a(aVar.a());
    }

    @Override // androidx.room.RoomDatabase
    public final List g(@NonNull LinkedHashMap linkedHashMap) {
        return Arrays.asList(new A(), new B());
    }

    @Override // androidx.room.RoomDatabase
    public final Set<Class<? extends C0914b>> i() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    public final Map<Class<?>, List<Class<?>>> j() {
        HashMap map = new HashMap();
        map.put(s.class, Collections.emptyList());
        map.put(V1.b.class, Collections.emptyList());
        map.put(w.class, Collections.emptyList());
        map.put(i.class, Collections.emptyList());
        map.put(m.class, Collections.emptyList());
        map.put(p.class, Collections.emptyList());
        map.put(V1.e.class, Collections.emptyList());
        map.put(g.class, Collections.emptyList());
        return map;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final V1.b q() {
        c cVar;
        if (this.f16090p != null) {
            return this.f16090p;
        }
        synchronized (this) {
            try {
                if (this.f16090p == null) {
                    this.f16090p = new c(this);
                }
                cVar = this.f16090p;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final V1.e r() {
        f fVar;
        if (this.f16095u != null) {
            return this.f16095u;
        }
        synchronized (this) {
            try {
                if (this.f16095u == null) {
                    this.f16095u = new f(this);
                }
                fVar = this.f16095u;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final i s() {
        j jVar;
        if (this.f16092r != null) {
            return this.f16092r;
        }
        synchronized (this) {
            try {
                if (this.f16092r == null) {
                    this.f16092r = new j(this);
                }
                jVar = this.f16092r;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final m t() {
        n nVar;
        if (this.f16093s != null) {
            return this.f16093s;
        }
        synchronized (this) {
            try {
                if (this.f16093s == null) {
                    this.f16093s = new n(this);
                }
                nVar = this.f16093s;
            } catch (Throwable th) {
                throw th;
            }
        }
        return nVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final p u() {
        q qVar;
        if (this.f16094t != null) {
            return this.f16094t;
        }
        synchronized (this) {
            try {
                if (this.f16094t == null) {
                    this.f16094t = new q(this);
                }
                qVar = this.f16094t;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final s v() {
        t tVar;
        if (this.f16089o != null) {
            return this.f16089o;
        }
        synchronized (this) {
            try {
                if (this.f16089o == null) {
                    this.f16089o = new t(this);
                }
                tVar = this.f16089o;
            } catch (Throwable th) {
                throw th;
            }
        }
        return tVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final w w() {
        x xVar;
        if (this.f16091q != null) {
            return this.f16091q;
        }
        synchronized (this) {
            try {
                if (this.f16091q == null) {
                    this.f16091q = new x(this);
                }
                xVar = this.f16091q;
            } catch (Throwable th) {
                throw th;
            }
        }
        return xVar;
    }
}
