package androidx.work.impl.model;

import android.database.Cursor;
import androidx.sqlite.db.SupportSQLiteStatement;
import androidx.work.impl.model.k;
import androidx.work.o;
import com.onesignal.outcomes.OSOutcomeConstants;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class l implements WorkSpecDao {

    /* renamed from: a, reason: collision with root package name */
    private final androidx.room.f f5190a;

    /* renamed from: b, reason: collision with root package name */
    private final b0.a f5191b;

    /* renamed from: c, reason: collision with root package name */
    private final b0.f f5192c;

    /* renamed from: d, reason: collision with root package name */
    private final b0.f f5193d;

    /* renamed from: e, reason: collision with root package name */
    private final b0.f f5194e;

    /* renamed from: f, reason: collision with root package name */
    private final b0.f f5195f;

    /* renamed from: g, reason: collision with root package name */
    private final b0.f f5196g;

    /* renamed from: h, reason: collision with root package name */
    private final b0.f f5197h;

    /* renamed from: i, reason: collision with root package name */
    private final b0.f f5198i;

    /* renamed from: j, reason: collision with root package name */
    private final b0.f f5199j;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends b0.a {
        a(androidx.room.f fVar) {
            super(fVar);
        }

        @Override // b0.f
        public String d() {
            return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`period_start_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // b0.a
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(SupportSQLiteStatement supportSQLiteStatement, k kVar) {
            String str = kVar.f5170a;
            if (str == null) {
                supportSQLiteStatement.V(1);
            } else {
                supportSQLiteStatement.l(1, str);
            }
            supportSQLiteStatement.D(2, WorkTypeConverters.j(kVar.f5171b));
            String str2 = kVar.f5172c;
            if (str2 == null) {
                supportSQLiteStatement.V(3);
            } else {
                supportSQLiteStatement.l(3, str2);
            }
            String str3 = kVar.f5173d;
            if (str3 == null) {
                supportSQLiteStatement.V(4);
            } else {
                supportSQLiteStatement.l(4, str3);
            }
            byte[] n6 = androidx.work.d.n(kVar.f5174e);
            if (n6 == null) {
                supportSQLiteStatement.V(5);
            } else {
                supportSQLiteStatement.G(5, n6);
            }
            byte[] n7 = androidx.work.d.n(kVar.f5175f);
            if (n7 == null) {
                supportSQLiteStatement.V(6);
            } else {
                supportSQLiteStatement.G(6, n7);
            }
            supportSQLiteStatement.D(7, kVar.f5176g);
            supportSQLiteStatement.D(8, kVar.f5177h);
            supportSQLiteStatement.D(9, kVar.f5178i);
            supportSQLiteStatement.D(10, kVar.f5180k);
            supportSQLiteStatement.D(11, WorkTypeConverters.a(kVar.f5181l));
            supportSQLiteStatement.D(12, kVar.f5182m);
            supportSQLiteStatement.D(13, kVar.f5183n);
            supportSQLiteStatement.D(14, kVar.f5184o);
            supportSQLiteStatement.D(15, kVar.f5185p);
            supportSQLiteStatement.D(16, kVar.f5186q ? 1L : 0L);
            supportSQLiteStatement.D(17, WorkTypeConverters.i(kVar.f5187r));
            androidx.work.b bVar = kVar.f5179j;
            if (bVar != null) {
                supportSQLiteStatement.D(18, WorkTypeConverters.h(bVar.b()));
                supportSQLiteStatement.D(19, bVar.g() ? 1L : 0L);
                supportSQLiteStatement.D(20, bVar.h() ? 1L : 0L);
                supportSQLiteStatement.D(21, bVar.f() ? 1L : 0L);
                supportSQLiteStatement.D(22, bVar.i() ? 1L : 0L);
                supportSQLiteStatement.D(23, bVar.c());
                supportSQLiteStatement.D(24, bVar.d());
                byte[] c7 = WorkTypeConverters.c(bVar.a());
                if (c7 == null) {
                    supportSQLiteStatement.V(25);
                    return;
                } else {
                    supportSQLiteStatement.G(25, c7);
                    return;
                }
            }
            supportSQLiteStatement.V(18);
            supportSQLiteStatement.V(19);
            supportSQLiteStatement.V(20);
            supportSQLiteStatement.V(21);
            supportSQLiteStatement.V(22);
            supportSQLiteStatement.V(23);
            supportSQLiteStatement.V(24);
            supportSQLiteStatement.V(25);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b extends b0.f {
        b(androidx.room.f fVar) {
            super(fVar);
        }

        @Override // b0.f
        public String d() {
            return "DELETE FROM workspec WHERE id=?";
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class c extends b0.f {
        c(androidx.room.f fVar) {
            super(fVar);
        }

        @Override // b0.f
        public String d() {
            return "UPDATE workspec SET output=? WHERE id=?";
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class d extends b0.f {
        d(androidx.room.f fVar) {
            super(fVar);
        }

        @Override // b0.f
        public String d() {
            return "UPDATE workspec SET period_start_time=? WHERE id=?";
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class e extends b0.f {
        e(androidx.room.f fVar) {
            super(fVar);
        }

        @Override // b0.f
        public String d() {
            return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class f extends b0.f {
        f(androidx.room.f fVar) {
            super(fVar);
        }

        @Override // b0.f
        public String d() {
            return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class g extends b0.f {
        g(androidx.room.f fVar) {
            super(fVar);
        }

        @Override // b0.f
        public String d() {
            return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class h extends b0.f {
        h(androidx.room.f fVar) {
            super(fVar);
        }

        @Override // b0.f
        public String d() {
            return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class i extends b0.f {
        i(androidx.room.f fVar) {
            super(fVar);
        }

        @Override // b0.f
        public String d() {
            return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
        }
    }

    public l(androidx.room.f fVar) {
        this.f5190a = fVar;
        this.f5191b = new a(fVar);
        this.f5192c = new b(fVar);
        this.f5193d = new c(fVar);
        this.f5194e = new d(fVar);
        this.f5195f = new e(fVar);
        this.f5196g = new f(fVar);
        this.f5197h = new g(fVar);
        this.f5198i = new h(fVar);
        this.f5199j = new i(fVar);
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public void a(String str) {
        this.f5190a.b();
        SupportSQLiteStatement a7 = this.f5192c.a();
        if (str == null) {
            a7.V(1);
        } else {
            a7.l(1, str);
        }
        this.f5190a.c();
        try {
            a7.o();
            this.f5190a.r();
        } finally {
            this.f5190a.g();
            this.f5192c.f(a7);
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public int b(o oVar, String... strArr) {
        this.f5190a.b();
        StringBuilder b7 = d0.e.b();
        b7.append("UPDATE workspec SET state=");
        b7.append("?");
        b7.append(" WHERE id IN (");
        d0.e.a(b7, strArr.length);
        b7.append(")");
        SupportSQLiteStatement d6 = this.f5190a.d(b7.toString());
        d6.D(1, WorkTypeConverters.j(oVar));
        int i6 = 2;
        for (String str : strArr) {
            if (str == null) {
                d6.V(i6);
            } else {
                d6.l(i6, str);
            }
            i6++;
        }
        this.f5190a.c();
        try {
            int o6 = d6.o();
            this.f5190a.r();
            return o6;
        } finally {
            this.f5190a.g();
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public int c(String str, long j6) {
        this.f5190a.b();
        SupportSQLiteStatement a7 = this.f5197h.a();
        a7.D(1, j6);
        if (str == null) {
            a7.V(2);
        } else {
            a7.l(2, str);
        }
        this.f5190a.c();
        try {
            int o6 = a7.o();
            this.f5190a.r();
            return o6;
        } finally {
            this.f5190a.g();
            this.f5197h.f(a7);
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public List d(String str) {
        b0.e j6 = b0.e.j("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            j6.V(1);
        } else {
            j6.l(1, str);
        }
        this.f5190a.b();
        Cursor b7 = d0.c.b(this.f5190a, j6, false, null);
        try {
            int b8 = d0.b.b(b7, OSOutcomeConstants.OUTCOME_ID);
            int b9 = d0.b.b(b7, "state");
            ArrayList arrayList = new ArrayList(b7.getCount());
            while (b7.moveToNext()) {
                k.b bVar = new k.b();
                bVar.f5188a = b7.getString(b8);
                bVar.f5189b = WorkTypeConverters.g(b7.getInt(b9));
                arrayList.add(bVar);
            }
            return arrayList;
        } finally {
            b7.close();
            j6.B();
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public List e(long j6) {
        b0.e eVar;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        b0.e j7 = b0.e.j("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE period_start_time >= ? AND state IN (2, 3, 5) ORDER BY period_start_time DESC", 1);
        j7.D(1, j6);
        this.f5190a.b();
        Cursor b7 = d0.c.b(this.f5190a, j7, false, null);
        try {
            int b8 = d0.b.b(b7, "required_network_type");
            int b9 = d0.b.b(b7, "requires_charging");
            int b10 = d0.b.b(b7, "requires_device_idle");
            int b11 = d0.b.b(b7, "requires_battery_not_low");
            int b12 = d0.b.b(b7, "requires_storage_not_low");
            int b13 = d0.b.b(b7, "trigger_content_update_delay");
            int b14 = d0.b.b(b7, "trigger_max_content_delay");
            int b15 = d0.b.b(b7, "content_uri_triggers");
            int b16 = d0.b.b(b7, OSOutcomeConstants.OUTCOME_ID);
            int b17 = d0.b.b(b7, "state");
            int b18 = d0.b.b(b7, "worker_class_name");
            int b19 = d0.b.b(b7, "input_merger_class_name");
            int b20 = d0.b.b(b7, "input");
            int b21 = d0.b.b(b7, "output");
            eVar = j7;
            try {
                int b22 = d0.b.b(b7, "initial_delay");
                int b23 = d0.b.b(b7, "interval_duration");
                int b24 = d0.b.b(b7, "flex_duration");
                int b25 = d0.b.b(b7, "run_attempt_count");
                int b26 = d0.b.b(b7, "backoff_policy");
                int b27 = d0.b.b(b7, "backoff_delay_duration");
                int b28 = d0.b.b(b7, "period_start_time");
                int b29 = d0.b.b(b7, "minimum_retention_duration");
                int b30 = d0.b.b(b7, "schedule_requested_at");
                int b31 = d0.b.b(b7, "run_in_foreground");
                int b32 = d0.b.b(b7, "out_of_quota_policy");
                int i6 = b21;
                ArrayList arrayList = new ArrayList(b7.getCount());
                while (b7.moveToNext()) {
                    String string = b7.getString(b16);
                    int i7 = b16;
                    String string2 = b7.getString(b18);
                    int i8 = b18;
                    androidx.work.b bVar = new androidx.work.b();
                    int i9 = b8;
                    bVar.k(WorkTypeConverters.e(b7.getInt(b8)));
                    if (b7.getInt(b9) != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    bVar.m(z6);
                    if (b7.getInt(b10) != 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    bVar.n(z7);
                    if (b7.getInt(b11) != 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    bVar.l(z8);
                    if (b7.getInt(b12) != 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    bVar.o(z9);
                    int i10 = b9;
                    int i11 = b10;
                    bVar.p(b7.getLong(b13));
                    bVar.q(b7.getLong(b14));
                    bVar.j(WorkTypeConverters.b(b7.getBlob(b15)));
                    k kVar = new k(string, string2);
                    kVar.f5171b = WorkTypeConverters.g(b7.getInt(b17));
                    kVar.f5173d = b7.getString(b19);
                    kVar.f5174e = androidx.work.d.g(b7.getBlob(b20));
                    int i12 = i6;
                    kVar.f5175f = androidx.work.d.g(b7.getBlob(i12));
                    int i13 = b22;
                    i6 = i12;
                    kVar.f5176g = b7.getLong(i13);
                    int i14 = b19;
                    int i15 = b23;
                    kVar.f5177h = b7.getLong(i15);
                    int i16 = b11;
                    int i17 = b24;
                    kVar.f5178i = b7.getLong(i17);
                    int i18 = b25;
                    kVar.f5180k = b7.getInt(i18);
                    int i19 = b26;
                    kVar.f5181l = WorkTypeConverters.d(b7.getInt(i19));
                    b24 = i17;
                    int i20 = b27;
                    kVar.f5182m = b7.getLong(i20);
                    int i21 = b28;
                    kVar.f5183n = b7.getLong(i21);
                    b28 = i21;
                    int i22 = b29;
                    kVar.f5184o = b7.getLong(i22);
                    int i23 = b30;
                    kVar.f5185p = b7.getLong(i23);
                    int i24 = b31;
                    if (b7.getInt(i24) != 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    kVar.f5186q = z10;
                    int i25 = b32;
                    kVar.f5187r = WorkTypeConverters.f(b7.getInt(i25));
                    kVar.f5179j = bVar;
                    arrayList.add(kVar);
                    b27 = i20;
                    b11 = i16;
                    b26 = i19;
                    b9 = i10;
                    b32 = i25;
                    b19 = i14;
                    b22 = i13;
                    b23 = i15;
                    b25 = i18;
                    b30 = i23;
                    b16 = i7;
                    b18 = i8;
                    b8 = i9;
                    b31 = i24;
                    b29 = i22;
                    b10 = i11;
                }
                b7.close();
                eVar.B();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                b7.close();
                eVar.B();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            eVar = j7;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public List f(int i6) {
        b0.e eVar;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        b0.e j6 = b0.e.j("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY period_start_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND state NOT IN (2, 3, 5))", 1);
        j6.D(1, i6);
        this.f5190a.b();
        Cursor b7 = d0.c.b(this.f5190a, j6, false, null);
        try {
            int b8 = d0.b.b(b7, "required_network_type");
            int b9 = d0.b.b(b7, "requires_charging");
            int b10 = d0.b.b(b7, "requires_device_idle");
            int b11 = d0.b.b(b7, "requires_battery_not_low");
            int b12 = d0.b.b(b7, "requires_storage_not_low");
            int b13 = d0.b.b(b7, "trigger_content_update_delay");
            int b14 = d0.b.b(b7, "trigger_max_content_delay");
            int b15 = d0.b.b(b7, "content_uri_triggers");
            int b16 = d0.b.b(b7, OSOutcomeConstants.OUTCOME_ID);
            int b17 = d0.b.b(b7, "state");
            int b18 = d0.b.b(b7, "worker_class_name");
            int b19 = d0.b.b(b7, "input_merger_class_name");
            int b20 = d0.b.b(b7, "input");
            int b21 = d0.b.b(b7, "output");
            eVar = j6;
            try {
                int b22 = d0.b.b(b7, "initial_delay");
                int b23 = d0.b.b(b7, "interval_duration");
                int b24 = d0.b.b(b7, "flex_duration");
                int b25 = d0.b.b(b7, "run_attempt_count");
                int b26 = d0.b.b(b7, "backoff_policy");
                int b27 = d0.b.b(b7, "backoff_delay_duration");
                int b28 = d0.b.b(b7, "period_start_time");
                int b29 = d0.b.b(b7, "minimum_retention_duration");
                int b30 = d0.b.b(b7, "schedule_requested_at");
                int b31 = d0.b.b(b7, "run_in_foreground");
                int b32 = d0.b.b(b7, "out_of_quota_policy");
                int i7 = b21;
                ArrayList arrayList = new ArrayList(b7.getCount());
                while (b7.moveToNext()) {
                    String string = b7.getString(b16);
                    int i8 = b16;
                    String string2 = b7.getString(b18);
                    int i9 = b18;
                    androidx.work.b bVar = new androidx.work.b();
                    int i10 = b8;
                    bVar.k(WorkTypeConverters.e(b7.getInt(b8)));
                    if (b7.getInt(b9) != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    bVar.m(z6);
                    if (b7.getInt(b10) != 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    bVar.n(z7);
                    if (b7.getInt(b11) != 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    bVar.l(z8);
                    if (b7.getInt(b12) != 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    bVar.o(z9);
                    int i11 = b9;
                    int i12 = b10;
                    bVar.p(b7.getLong(b13));
                    bVar.q(b7.getLong(b14));
                    bVar.j(WorkTypeConverters.b(b7.getBlob(b15)));
                    k kVar = new k(string, string2);
                    kVar.f5171b = WorkTypeConverters.g(b7.getInt(b17));
                    kVar.f5173d = b7.getString(b19);
                    kVar.f5174e = androidx.work.d.g(b7.getBlob(b20));
                    int i13 = i7;
                    kVar.f5175f = androidx.work.d.g(b7.getBlob(i13));
                    i7 = i13;
                    int i14 = b22;
                    kVar.f5176g = b7.getLong(i14);
                    int i15 = b19;
                    int i16 = b23;
                    kVar.f5177h = b7.getLong(i16);
                    int i17 = b11;
                    int i18 = b24;
                    kVar.f5178i = b7.getLong(i18);
                    int i19 = b25;
                    kVar.f5180k = b7.getInt(i19);
                    int i20 = b26;
                    kVar.f5181l = WorkTypeConverters.d(b7.getInt(i20));
                    b24 = i18;
                    int i21 = b27;
                    kVar.f5182m = b7.getLong(i21);
                    int i22 = b28;
                    kVar.f5183n = b7.getLong(i22);
                    b28 = i22;
                    int i23 = b29;
                    kVar.f5184o = b7.getLong(i23);
                    int i24 = b30;
                    kVar.f5185p = b7.getLong(i24);
                    int i25 = b31;
                    if (b7.getInt(i25) != 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    kVar.f5186q = z10;
                    int i26 = b32;
                    kVar.f5187r = WorkTypeConverters.f(b7.getInt(i26));
                    kVar.f5179j = bVar;
                    arrayList.add(kVar);
                    b27 = i21;
                    b11 = i17;
                    b26 = i20;
                    b32 = i26;
                    b9 = i11;
                    b19 = i15;
                    b22 = i14;
                    b23 = i16;
                    b25 = i19;
                    b30 = i24;
                    b16 = i8;
                    b18 = i9;
                    b8 = i10;
                    b31 = i25;
                    b29 = i23;
                    b10 = i12;
                }
                b7.close();
                eVar.B();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                b7.close();
                eVar.B();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            eVar = j6;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public void g(k kVar) {
        this.f5190a.b();
        this.f5190a.c();
        try {
            this.f5191b.h(kVar);
            this.f5190a.r();
        } finally {
            this.f5190a.g();
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public List h() {
        b0.e eVar;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        b0.e j6 = b0.e.j("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at<>-1", 0);
        this.f5190a.b();
        Cursor b7 = d0.c.b(this.f5190a, j6, false, null);
        try {
            int b8 = d0.b.b(b7, "required_network_type");
            int b9 = d0.b.b(b7, "requires_charging");
            int b10 = d0.b.b(b7, "requires_device_idle");
            int b11 = d0.b.b(b7, "requires_battery_not_low");
            int b12 = d0.b.b(b7, "requires_storage_not_low");
            int b13 = d0.b.b(b7, "trigger_content_update_delay");
            int b14 = d0.b.b(b7, "trigger_max_content_delay");
            int b15 = d0.b.b(b7, "content_uri_triggers");
            int b16 = d0.b.b(b7, OSOutcomeConstants.OUTCOME_ID);
            int b17 = d0.b.b(b7, "state");
            int b18 = d0.b.b(b7, "worker_class_name");
            int b19 = d0.b.b(b7, "input_merger_class_name");
            int b20 = d0.b.b(b7, "input");
            int b21 = d0.b.b(b7, "output");
            eVar = j6;
            try {
                int b22 = d0.b.b(b7, "initial_delay");
                int b23 = d0.b.b(b7, "interval_duration");
                int b24 = d0.b.b(b7, "flex_duration");
                int b25 = d0.b.b(b7, "run_attempt_count");
                int b26 = d0.b.b(b7, "backoff_policy");
                int b27 = d0.b.b(b7, "backoff_delay_duration");
                int b28 = d0.b.b(b7, "period_start_time");
                int b29 = d0.b.b(b7, "minimum_retention_duration");
                int b30 = d0.b.b(b7, "schedule_requested_at");
                int b31 = d0.b.b(b7, "run_in_foreground");
                int b32 = d0.b.b(b7, "out_of_quota_policy");
                int i6 = b21;
                ArrayList arrayList = new ArrayList(b7.getCount());
                while (b7.moveToNext()) {
                    String string = b7.getString(b16);
                    int i7 = b16;
                    String string2 = b7.getString(b18);
                    int i8 = b18;
                    androidx.work.b bVar = new androidx.work.b();
                    int i9 = b8;
                    bVar.k(WorkTypeConverters.e(b7.getInt(b8)));
                    if (b7.getInt(b9) != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    bVar.m(z6);
                    if (b7.getInt(b10) != 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    bVar.n(z7);
                    if (b7.getInt(b11) != 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    bVar.l(z8);
                    if (b7.getInt(b12) != 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    bVar.o(z9);
                    int i10 = b9;
                    int i11 = b10;
                    bVar.p(b7.getLong(b13));
                    bVar.q(b7.getLong(b14));
                    bVar.j(WorkTypeConverters.b(b7.getBlob(b15)));
                    k kVar = new k(string, string2);
                    kVar.f5171b = WorkTypeConverters.g(b7.getInt(b17));
                    kVar.f5173d = b7.getString(b19);
                    kVar.f5174e = androidx.work.d.g(b7.getBlob(b20));
                    int i12 = i6;
                    kVar.f5175f = androidx.work.d.g(b7.getBlob(i12));
                    i6 = i12;
                    int i13 = b22;
                    kVar.f5176g = b7.getLong(i13);
                    int i14 = b20;
                    int i15 = b23;
                    kVar.f5177h = b7.getLong(i15);
                    int i16 = b11;
                    int i17 = b24;
                    kVar.f5178i = b7.getLong(i17);
                    int i18 = b25;
                    kVar.f5180k = b7.getInt(i18);
                    int i19 = b26;
                    kVar.f5181l = WorkTypeConverters.d(b7.getInt(i19));
                    b24 = i17;
                    int i20 = b27;
                    kVar.f5182m = b7.getLong(i20);
                    int i21 = b28;
                    kVar.f5183n = b7.getLong(i21);
                    b28 = i21;
                    int i22 = b29;
                    kVar.f5184o = b7.getLong(i22);
                    int i23 = b30;
                    kVar.f5185p = b7.getLong(i23);
                    int i24 = b31;
                    if (b7.getInt(i24) != 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    kVar.f5186q = z10;
                    int i25 = b32;
                    kVar.f5187r = WorkTypeConverters.f(b7.getInt(i25));
                    kVar.f5179j = bVar;
                    arrayList.add(kVar);
                    b27 = i20;
                    b11 = i16;
                    b26 = i19;
                    b32 = i25;
                    b9 = i10;
                    b20 = i14;
                    b22 = i13;
                    b23 = i15;
                    b25 = i18;
                    b30 = i23;
                    b16 = i7;
                    b18 = i8;
                    b8 = i9;
                    b31 = i24;
                    b29 = i22;
                    b10 = i11;
                }
                b7.close();
                eVar.B();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                b7.close();
                eVar.B();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            eVar = j6;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public void i(String str, androidx.work.d dVar) {
        this.f5190a.b();
        SupportSQLiteStatement a7 = this.f5193d.a();
        byte[] n6 = androidx.work.d.n(dVar);
        if (n6 == null) {
            a7.V(1);
        } else {
            a7.G(1, n6);
        }
        if (str == null) {
            a7.V(2);
        } else {
            a7.l(2, str);
        }
        this.f5190a.c();
        try {
            a7.o();
            this.f5190a.r();
        } finally {
            this.f5190a.g();
            this.f5193d.f(a7);
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public List j() {
        b0.e eVar;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        b0.e j6 = b0.e.j("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=1", 0);
        this.f5190a.b();
        Cursor b7 = d0.c.b(this.f5190a, j6, false, null);
        try {
            int b8 = d0.b.b(b7, "required_network_type");
            int b9 = d0.b.b(b7, "requires_charging");
            int b10 = d0.b.b(b7, "requires_device_idle");
            int b11 = d0.b.b(b7, "requires_battery_not_low");
            int b12 = d0.b.b(b7, "requires_storage_not_low");
            int b13 = d0.b.b(b7, "trigger_content_update_delay");
            int b14 = d0.b.b(b7, "trigger_max_content_delay");
            int b15 = d0.b.b(b7, "content_uri_triggers");
            int b16 = d0.b.b(b7, OSOutcomeConstants.OUTCOME_ID);
            int b17 = d0.b.b(b7, "state");
            int b18 = d0.b.b(b7, "worker_class_name");
            int b19 = d0.b.b(b7, "input_merger_class_name");
            int b20 = d0.b.b(b7, "input");
            int b21 = d0.b.b(b7, "output");
            eVar = j6;
            try {
                int b22 = d0.b.b(b7, "initial_delay");
                int b23 = d0.b.b(b7, "interval_duration");
                int b24 = d0.b.b(b7, "flex_duration");
                int b25 = d0.b.b(b7, "run_attempt_count");
                int b26 = d0.b.b(b7, "backoff_policy");
                int b27 = d0.b.b(b7, "backoff_delay_duration");
                int b28 = d0.b.b(b7, "period_start_time");
                int b29 = d0.b.b(b7, "minimum_retention_duration");
                int b30 = d0.b.b(b7, "schedule_requested_at");
                int b31 = d0.b.b(b7, "run_in_foreground");
                int b32 = d0.b.b(b7, "out_of_quota_policy");
                int i6 = b21;
                ArrayList arrayList = new ArrayList(b7.getCount());
                while (b7.moveToNext()) {
                    String string = b7.getString(b16);
                    int i7 = b16;
                    String string2 = b7.getString(b18);
                    int i8 = b18;
                    androidx.work.b bVar = new androidx.work.b();
                    int i9 = b8;
                    bVar.k(WorkTypeConverters.e(b7.getInt(b8)));
                    if (b7.getInt(b9) != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    bVar.m(z6);
                    if (b7.getInt(b10) != 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    bVar.n(z7);
                    if (b7.getInt(b11) != 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    bVar.l(z8);
                    if (b7.getInt(b12) != 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    bVar.o(z9);
                    int i10 = b9;
                    int i11 = b10;
                    bVar.p(b7.getLong(b13));
                    bVar.q(b7.getLong(b14));
                    bVar.j(WorkTypeConverters.b(b7.getBlob(b15)));
                    k kVar = new k(string, string2);
                    kVar.f5171b = WorkTypeConverters.g(b7.getInt(b17));
                    kVar.f5173d = b7.getString(b19);
                    kVar.f5174e = androidx.work.d.g(b7.getBlob(b20));
                    int i12 = i6;
                    kVar.f5175f = androidx.work.d.g(b7.getBlob(i12));
                    i6 = i12;
                    int i13 = b22;
                    kVar.f5176g = b7.getLong(i13);
                    int i14 = b20;
                    int i15 = b23;
                    kVar.f5177h = b7.getLong(i15);
                    int i16 = b11;
                    int i17 = b24;
                    kVar.f5178i = b7.getLong(i17);
                    int i18 = b25;
                    kVar.f5180k = b7.getInt(i18);
                    int i19 = b26;
                    kVar.f5181l = WorkTypeConverters.d(b7.getInt(i19));
                    b24 = i17;
                    int i20 = b27;
                    kVar.f5182m = b7.getLong(i20);
                    int i21 = b28;
                    kVar.f5183n = b7.getLong(i21);
                    b28 = i21;
                    int i22 = b29;
                    kVar.f5184o = b7.getLong(i22);
                    int i23 = b30;
                    kVar.f5185p = b7.getLong(i23);
                    int i24 = b31;
                    if (b7.getInt(i24) != 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    kVar.f5186q = z10;
                    int i25 = b32;
                    kVar.f5187r = WorkTypeConverters.f(b7.getInt(i25));
                    kVar.f5179j = bVar;
                    arrayList.add(kVar);
                    b27 = i20;
                    b11 = i16;
                    b26 = i19;
                    b32 = i25;
                    b9 = i10;
                    b20 = i14;
                    b22 = i13;
                    b23 = i15;
                    b25 = i18;
                    b30 = i23;
                    b16 = i7;
                    b18 = i8;
                    b8 = i9;
                    b31 = i24;
                    b29 = i22;
                    b10 = i11;
                }
                b7.close();
                eVar.B();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                b7.close();
                eVar.B();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            eVar = j6;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public boolean k() {
        boolean z6 = false;
        b0.e j6 = b0.e.j("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1", 0);
        this.f5190a.b();
        Cursor b7 = d0.c.b(this.f5190a, j6, false, null);
        try {
            if (b7.moveToFirst()) {
                if (b7.getInt(0) != 0) {
                    z6 = true;
                }
            }
            return z6;
        } finally {
            b7.close();
            j6.B();
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public List l(String str) {
        b0.e j6 = b0.e.j("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            j6.V(1);
        } else {
            j6.l(1, str);
        }
        this.f5190a.b();
        Cursor b7 = d0.c.b(this.f5190a, j6, false, null);
        try {
            ArrayList arrayList = new ArrayList(b7.getCount());
            while (b7.moveToNext()) {
                arrayList.add(b7.getString(0));
            }
            return arrayList;
        } finally {
            b7.close();
            j6.B();
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public o m(String str) {
        b0.e j6 = b0.e.j("SELECT state FROM workspec WHERE id=?", 1);
        if (str == null) {
            j6.V(1);
        } else {
            j6.l(1, str);
        }
        this.f5190a.b();
        o oVar = null;
        Cursor b7 = d0.c.b(this.f5190a, j6, false, null);
        try {
            if (b7.moveToFirst()) {
                oVar = WorkTypeConverters.g(b7.getInt(0));
            }
            return oVar;
        } finally {
            b7.close();
            j6.B();
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public k n(String str) {
        b0.e eVar;
        int b7;
        int b8;
        int b9;
        int b10;
        int b11;
        int b12;
        int b13;
        int b14;
        int b15;
        int b16;
        int b17;
        int b18;
        int b19;
        int b20;
        k kVar;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        b0.e j6 = b0.e.j("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE id=?", 1);
        if (str == null) {
            j6.V(1);
        } else {
            j6.l(1, str);
        }
        this.f5190a.b();
        Cursor b21 = d0.c.b(this.f5190a, j6, false, null);
        try {
            b7 = d0.b.b(b21, "required_network_type");
            b8 = d0.b.b(b21, "requires_charging");
            b9 = d0.b.b(b21, "requires_device_idle");
            b10 = d0.b.b(b21, "requires_battery_not_low");
            b11 = d0.b.b(b21, "requires_storage_not_low");
            b12 = d0.b.b(b21, "trigger_content_update_delay");
            b13 = d0.b.b(b21, "trigger_max_content_delay");
            b14 = d0.b.b(b21, "content_uri_triggers");
            b15 = d0.b.b(b21, OSOutcomeConstants.OUTCOME_ID);
            b16 = d0.b.b(b21, "state");
            b17 = d0.b.b(b21, "worker_class_name");
            b18 = d0.b.b(b21, "input_merger_class_name");
            b19 = d0.b.b(b21, "input");
            b20 = d0.b.b(b21, "output");
            eVar = j6;
        } catch (Throwable th) {
            th = th;
            eVar = j6;
        }
        try {
            int b22 = d0.b.b(b21, "initial_delay");
            int b23 = d0.b.b(b21, "interval_duration");
            int b24 = d0.b.b(b21, "flex_duration");
            int b25 = d0.b.b(b21, "run_attempt_count");
            int b26 = d0.b.b(b21, "backoff_policy");
            int b27 = d0.b.b(b21, "backoff_delay_duration");
            int b28 = d0.b.b(b21, "period_start_time");
            int b29 = d0.b.b(b21, "minimum_retention_duration");
            int b30 = d0.b.b(b21, "schedule_requested_at");
            int b31 = d0.b.b(b21, "run_in_foreground");
            int b32 = d0.b.b(b21, "out_of_quota_policy");
            if (b21.moveToFirst()) {
                String string = b21.getString(b15);
                String string2 = b21.getString(b17);
                androidx.work.b bVar = new androidx.work.b();
                bVar.k(WorkTypeConverters.e(b21.getInt(b7)));
                if (b21.getInt(b8) != 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                bVar.m(z6);
                if (b21.getInt(b9) != 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                bVar.n(z7);
                if (b21.getInt(b10) != 0) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                bVar.l(z8);
                if (b21.getInt(b11) != 0) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                bVar.o(z9);
                bVar.p(b21.getLong(b12));
                bVar.q(b21.getLong(b13));
                bVar.j(WorkTypeConverters.b(b21.getBlob(b14)));
                k kVar2 = new k(string, string2);
                kVar2.f5171b = WorkTypeConverters.g(b21.getInt(b16));
                kVar2.f5173d = b21.getString(b18);
                kVar2.f5174e = androidx.work.d.g(b21.getBlob(b19));
                kVar2.f5175f = androidx.work.d.g(b21.getBlob(b20));
                kVar2.f5176g = b21.getLong(b22);
                kVar2.f5177h = b21.getLong(b23);
                kVar2.f5178i = b21.getLong(b24);
                kVar2.f5180k = b21.getInt(b25);
                kVar2.f5181l = WorkTypeConverters.d(b21.getInt(b26));
                kVar2.f5182m = b21.getLong(b27);
                kVar2.f5183n = b21.getLong(b28);
                kVar2.f5184o = b21.getLong(b29);
                kVar2.f5185p = b21.getLong(b30);
                if (b21.getInt(b31) != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                kVar2.f5186q = z10;
                kVar2.f5187r = WorkTypeConverters.f(b21.getInt(b32));
                kVar2.f5179j = bVar;
                kVar = kVar2;
            } else {
                kVar = null;
            }
            b21.close();
            eVar.B();
            return kVar;
        } catch (Throwable th2) {
            th = th2;
            b21.close();
            eVar.B();
            throw th;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public int o(String str) {
        this.f5190a.b();
        SupportSQLiteStatement a7 = this.f5196g.a();
        if (str == null) {
            a7.V(1);
        } else {
            a7.l(1, str);
        }
        this.f5190a.c();
        try {
            int o6 = a7.o();
            this.f5190a.r();
            return o6;
        } finally {
            this.f5190a.g();
            this.f5196g.f(a7);
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public List p(String str) {
        b0.e j6 = b0.e.j("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        if (str == null) {
            j6.V(1);
        } else {
            j6.l(1, str);
        }
        this.f5190a.b();
        Cursor b7 = d0.c.b(this.f5190a, j6, false, null);
        try {
            ArrayList arrayList = new ArrayList(b7.getCount());
            while (b7.moveToNext()) {
                arrayList.add(b7.getString(0));
            }
            return arrayList;
        } finally {
            b7.close();
            j6.B();
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public List q(String str) {
        b0.e j6 = b0.e.j("SELECT output FROM workspec WHERE id IN (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)", 1);
        if (str == null) {
            j6.V(1);
        } else {
            j6.l(1, str);
        }
        this.f5190a.b();
        Cursor b7 = d0.c.b(this.f5190a, j6, false, null);
        try {
            ArrayList arrayList = new ArrayList(b7.getCount());
            while (b7.moveToNext()) {
                arrayList.add(androidx.work.d.g(b7.getBlob(0)));
            }
            return arrayList;
        } finally {
            b7.close();
            j6.B();
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public int r(String str) {
        this.f5190a.b();
        SupportSQLiteStatement a7 = this.f5195f.a();
        if (str == null) {
            a7.V(1);
        } else {
            a7.l(1, str);
        }
        this.f5190a.c();
        try {
            int o6 = a7.o();
            this.f5190a.r();
            return o6;
        } finally {
            this.f5190a.g();
            this.f5195f.f(a7);
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public void s(String str, long j6) {
        this.f5190a.b();
        SupportSQLiteStatement a7 = this.f5194e.a();
        a7.D(1, j6);
        if (str == null) {
            a7.V(2);
        } else {
            a7.l(2, str);
        }
        this.f5190a.c();
        try {
            a7.o();
            this.f5190a.r();
        } finally {
            this.f5190a.g();
            this.f5194e.f(a7);
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public List t(int i6) {
        b0.e eVar;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        b0.e j6 = b0.e.j("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 ORDER BY period_start_time LIMIT ?", 1);
        j6.D(1, i6);
        this.f5190a.b();
        Cursor b7 = d0.c.b(this.f5190a, j6, false, null);
        try {
            int b8 = d0.b.b(b7, "required_network_type");
            int b9 = d0.b.b(b7, "requires_charging");
            int b10 = d0.b.b(b7, "requires_device_idle");
            int b11 = d0.b.b(b7, "requires_battery_not_low");
            int b12 = d0.b.b(b7, "requires_storage_not_low");
            int b13 = d0.b.b(b7, "trigger_content_update_delay");
            int b14 = d0.b.b(b7, "trigger_max_content_delay");
            int b15 = d0.b.b(b7, "content_uri_triggers");
            int b16 = d0.b.b(b7, OSOutcomeConstants.OUTCOME_ID);
            int b17 = d0.b.b(b7, "state");
            int b18 = d0.b.b(b7, "worker_class_name");
            int b19 = d0.b.b(b7, "input_merger_class_name");
            int b20 = d0.b.b(b7, "input");
            int b21 = d0.b.b(b7, "output");
            eVar = j6;
            try {
                int b22 = d0.b.b(b7, "initial_delay");
                int b23 = d0.b.b(b7, "interval_duration");
                int b24 = d0.b.b(b7, "flex_duration");
                int b25 = d0.b.b(b7, "run_attempt_count");
                int b26 = d0.b.b(b7, "backoff_policy");
                int b27 = d0.b.b(b7, "backoff_delay_duration");
                int b28 = d0.b.b(b7, "period_start_time");
                int b29 = d0.b.b(b7, "minimum_retention_duration");
                int b30 = d0.b.b(b7, "schedule_requested_at");
                int b31 = d0.b.b(b7, "run_in_foreground");
                int b32 = d0.b.b(b7, "out_of_quota_policy");
                int i7 = b21;
                ArrayList arrayList = new ArrayList(b7.getCount());
                while (b7.moveToNext()) {
                    String string = b7.getString(b16);
                    int i8 = b16;
                    String string2 = b7.getString(b18);
                    int i9 = b18;
                    androidx.work.b bVar = new androidx.work.b();
                    int i10 = b8;
                    bVar.k(WorkTypeConverters.e(b7.getInt(b8)));
                    if (b7.getInt(b9) != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    bVar.m(z6);
                    if (b7.getInt(b10) != 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    bVar.n(z7);
                    if (b7.getInt(b11) != 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    bVar.l(z8);
                    if (b7.getInt(b12) != 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    bVar.o(z9);
                    int i11 = b9;
                    int i12 = b10;
                    bVar.p(b7.getLong(b13));
                    bVar.q(b7.getLong(b14));
                    bVar.j(WorkTypeConverters.b(b7.getBlob(b15)));
                    k kVar = new k(string, string2);
                    kVar.f5171b = WorkTypeConverters.g(b7.getInt(b17));
                    kVar.f5173d = b7.getString(b19);
                    kVar.f5174e = androidx.work.d.g(b7.getBlob(b20));
                    int i13 = i7;
                    kVar.f5175f = androidx.work.d.g(b7.getBlob(i13));
                    i7 = i13;
                    int i14 = b22;
                    kVar.f5176g = b7.getLong(i14);
                    int i15 = b19;
                    int i16 = b23;
                    kVar.f5177h = b7.getLong(i16);
                    int i17 = b11;
                    int i18 = b24;
                    kVar.f5178i = b7.getLong(i18);
                    int i19 = b25;
                    kVar.f5180k = b7.getInt(i19);
                    int i20 = b26;
                    kVar.f5181l = WorkTypeConverters.d(b7.getInt(i20));
                    b24 = i18;
                    int i21 = b27;
                    kVar.f5182m = b7.getLong(i21);
                    int i22 = b28;
                    kVar.f5183n = b7.getLong(i22);
                    b28 = i22;
                    int i23 = b29;
                    kVar.f5184o = b7.getLong(i23);
                    int i24 = b30;
                    kVar.f5185p = b7.getLong(i24);
                    int i25 = b31;
                    if (b7.getInt(i25) != 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    kVar.f5186q = z10;
                    int i26 = b32;
                    kVar.f5187r = WorkTypeConverters.f(b7.getInt(i26));
                    kVar.f5179j = bVar;
                    arrayList.add(kVar);
                    b27 = i21;
                    b11 = i17;
                    b26 = i20;
                    b32 = i26;
                    b9 = i11;
                    b19 = i15;
                    b22 = i14;
                    b23 = i16;
                    b25 = i19;
                    b30 = i24;
                    b16 = i8;
                    b18 = i9;
                    b8 = i10;
                    b31 = i25;
                    b29 = i23;
                    b10 = i12;
                }
                b7.close();
                eVar.B();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                b7.close();
                eVar.B();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            eVar = j6;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    public int u() {
        this.f5190a.b();
        SupportSQLiteStatement a7 = this.f5198i.a();
        this.f5190a.c();
        try {
            int o6 = a7.o();
            this.f5190a.r();
            return o6;
        } finally {
            this.f5190a.g();
            this.f5198i.f(a7);
        }
    }
}
