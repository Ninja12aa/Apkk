package androidx.work.impl;

import android.content.Context;
import android.os.Build;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static q0.a f5048a = new C0086a(1, 2);

    /* renamed from: b, reason: collision with root package name */
    public static q0.a f5049b = new b(3, 4);

    /* renamed from: c, reason: collision with root package name */
    public static q0.a f5050c = new c(4, 5);

    /* renamed from: d, reason: collision with root package name */
    public static q0.a f5051d = new d(6, 7);

    /* renamed from: e, reason: collision with root package name */
    public static q0.a f5052e = new e(7, 8);

    /* renamed from: f, reason: collision with root package name */
    public static q0.a f5053f = new f(8, 9);

    /* renamed from: g, reason: collision with root package name */
    public static q0.a f5054g = new g(11, 12);

    /* renamed from: androidx.work.impl.a$a, reason: collision with other inner class name */
    class C0086a extends q0.a {
        C0086a(int i10, int i11) {
            super(i10, i11);
        }

        @Override // q0.a
        public void a(t0.b bVar) {
            bVar.z("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            bVar.z("INSERT INTO SystemIdInfo(work_spec_id, system_id) SELECT work_spec_id, alarm_id AS system_id FROM alarmInfo");
            bVar.z("DROP TABLE IF EXISTS alarmInfo");
            bVar.z("INSERT OR IGNORE INTO worktag(tag, work_spec_id) SELECT worker_class_name AS tag, id AS work_spec_id FROM workspec");
        }
    }

    class b extends q0.a {
        b(int i10, int i11) {
            super(i10, i11);
        }

        @Override // q0.a
        public void a(t0.b bVar) {
            if (Build.VERSION.SDK_INT >= 23) {
                bVar.z("UPDATE workspec SET schedule_requested_at=0 WHERE state NOT IN (2, 3, 5) AND schedule_requested_at=-1 AND interval_duration<>0");
            }
        }
    }

    class c extends q0.a {
        c(int i10, int i11) {
            super(i10, i11);
        }

        @Override // q0.a
        public void a(t0.b bVar) {
            bVar.z("ALTER TABLE workspec ADD COLUMN `trigger_content_update_delay` INTEGER NOT NULL DEFAULT -1");
            bVar.z("ALTER TABLE workspec ADD COLUMN `trigger_max_content_delay` INTEGER NOT NULL DEFAULT -1");
        }
    }

    class d extends q0.a {
        d(int i10, int i11) {
            super(i10, i11);
        }

        @Override // q0.a
        public void a(t0.b bVar) {
            bVar.z("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        }
    }

    class e extends q0.a {
        e(int i10, int i11) {
            super(i10, i11);
        }

        @Override // q0.a
        public void a(t0.b bVar) {
            bVar.z("CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `workspec` (`period_start_time`)");
        }
    }

    class f extends q0.a {
        f(int i10, int i11) {
            super(i10, i11);
        }

        @Override // q0.a
        public void a(t0.b bVar) {
            bVar.z("ALTER TABLE workspec ADD COLUMN `run_in_foreground` INTEGER NOT NULL DEFAULT 0");
        }
    }

    class g extends q0.a {
        g(int i10, int i11) {
            super(i10, i11);
        }

        @Override // q0.a
        public void a(t0.b bVar) {
            bVar.z("ALTER TABLE workspec ADD COLUMN `out_of_quota_policy` INTEGER NOT NULL DEFAULT 0");
        }
    }

    public static class h extends q0.a {

        /* renamed from: c, reason: collision with root package name */
        final Context f5055c;

        public h(Context context, int i10, int i11) {
            super(i10, i11);
            this.f5055c = context;
        }

        @Override // q0.a
        public void a(t0.b bVar) {
            if (this.f32845b >= 10) {
                bVar.Z("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", 1});
            } else {
                this.f5055c.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
            }
        }
    }

    public static class i extends q0.a {

        /* renamed from: c, reason: collision with root package name */
        final Context f5056c;

        public i(Context context) {
            super(9, 10);
            this.f5056c = context;
        }

        @Override // q0.a
        public void a(t0.b bVar) {
            bVar.z("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            i1.h.b(this.f5056c, bVar);
            i1.f.a(this.f5056c, bVar);
        }
    }
}
