package h1;

import android.database.Cursor;
import h1.p;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class r implements q {

    /* renamed from: a, reason: collision with root package name */
    private final androidx.room.h f28379a;

    /* renamed from: b, reason: collision with root package name */
    private final p0.a f28380b;

    /* renamed from: c, reason: collision with root package name */
    private final p0.d f28381c;

    /* renamed from: d, reason: collision with root package name */
    private final p0.d f28382d;

    /* renamed from: e, reason: collision with root package name */
    private final p0.d f28383e;

    /* renamed from: f, reason: collision with root package name */
    private final p0.d f28384f;

    /* renamed from: g, reason: collision with root package name */
    private final p0.d f28385g;

    /* renamed from: h, reason: collision with root package name */
    private final p0.d f28386h;

    /* renamed from: i, reason: collision with root package name */
    private final p0.d f28387i;

    /* renamed from: j, reason: collision with root package name */
    private final p0.d f28388j;

    class a extends p0.a {
        a(androidx.room.h hVar) {
            super(hVar);
        }

        @Override // p0.d
        public String d() {
            return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`period_start_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // p0.a
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(t0.f fVar, p pVar) {
            String str = pVar.f28359a;
            if (str == null) {
                fVar.w0(1);
            } else {
                fVar.A(1, str);
            }
            fVar.U(2, v.j(pVar.f28360b));
            String str2 = pVar.f28361c;
            if (str2 == null) {
                fVar.w0(3);
            } else {
                fVar.A(3, str2);
            }
            String str3 = pVar.f28362d;
            if (str3 == null) {
                fVar.w0(4);
            } else {
                fVar.A(4, str3);
            }
            byte[] n10 = androidx.work.e.n(pVar.f28363e);
            if (n10 == null) {
                fVar.w0(5);
            } else {
                fVar.e0(5, n10);
            }
            byte[] n11 = androidx.work.e.n(pVar.f28364f);
            if (n11 == null) {
                fVar.w0(6);
            } else {
                fVar.e0(6, n11);
            }
            fVar.U(7, pVar.f28365g);
            fVar.U(8, pVar.f28366h);
            fVar.U(9, pVar.f28367i);
            fVar.U(10, pVar.f28369k);
            fVar.U(11, v.a(pVar.f28370l));
            fVar.U(12, pVar.f28371m);
            fVar.U(13, pVar.f28372n);
            fVar.U(14, pVar.f28373o);
            fVar.U(15, pVar.f28374p);
            fVar.U(16, pVar.f28375q ? 1L : 0L);
            fVar.U(17, v.i(pVar.f28376r));
            androidx.work.c cVar = pVar.f28368j;
            if (cVar != null) {
                fVar.U(18, v.h(cVar.b()));
                fVar.U(19, cVar.g() ? 1L : 0L);
                fVar.U(20, cVar.h() ? 1L : 0L);
                fVar.U(21, cVar.f() ? 1L : 0L);
                fVar.U(22, cVar.i() ? 1L : 0L);
                fVar.U(23, cVar.c());
                fVar.U(24, cVar.d());
                byte[] c10 = v.c(cVar.a());
                if (c10 != null) {
                    fVar.e0(25, c10);
                    return;
                }
            } else {
                fVar.w0(18);
                fVar.w0(19);
                fVar.w0(20);
                fVar.w0(21);
                fVar.w0(22);
                fVar.w0(23);
                fVar.w0(24);
            }
            fVar.w0(25);
        }
    }

    class b extends p0.d {
        b(androidx.room.h hVar) {
            super(hVar);
        }

        @Override // p0.d
        public String d() {
            return "DELETE FROM workspec WHERE id=?";
        }
    }

    class c extends p0.d {
        c(androidx.room.h hVar) {
            super(hVar);
        }

        @Override // p0.d
        public String d() {
            return "UPDATE workspec SET output=? WHERE id=?";
        }
    }

    class d extends p0.d {
        d(androidx.room.h hVar) {
            super(hVar);
        }

        @Override // p0.d
        public String d() {
            return "UPDATE workspec SET period_start_time=? WHERE id=?";
        }
    }

    class e extends p0.d {
        e(androidx.room.h hVar) {
            super(hVar);
        }

        @Override // p0.d
        public String d() {
            return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
        }
    }

    class f extends p0.d {
        f(androidx.room.h hVar) {
            super(hVar);
        }

        @Override // p0.d
        public String d() {
            return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
        }
    }

    class g extends p0.d {
        g(androidx.room.h hVar) {
            super(hVar);
        }

        @Override // p0.d
        public String d() {
            return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
        }
    }

    class h extends p0.d {
        h(androidx.room.h hVar) {
            super(hVar);
        }

        @Override // p0.d
        public String d() {
            return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
        }
    }

    class i extends p0.d {
        i(androidx.room.h hVar) {
            super(hVar);
        }

        @Override // p0.d
        public String d() {
            return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
        }
    }

    public r(androidx.room.h hVar) {
        this.f28379a = hVar;
        this.f28380b = new a(hVar);
        this.f28381c = new b(hVar);
        this.f28382d = new c(hVar);
        this.f28383e = new d(hVar);
        this.f28384f = new e(hVar);
        this.f28385g = new f(hVar);
        this.f28386h = new g(hVar);
        this.f28387i = new h(hVar);
        this.f28388j = new i(hVar);
    }

    @Override // h1.q
    public int a(androidx.work.u uVar, String... strArr) {
        this.f28379a.b();
        StringBuilder b10 = r0.e.b();
        b10.append("UPDATE workspec SET state=");
        b10.append("?");
        b10.append(" WHERE id IN (");
        r0.e.a(b10, strArr.length);
        b10.append(")");
        t0.f d10 = this.f28379a.d(b10.toString());
        d10.U(1, v.j(uVar));
        int i10 = 2;
        for (String str : strArr) {
            if (str == null) {
                d10.w0(i10);
            } else {
                d10.A(i10, str);
            }
            i10++;
        }
        this.f28379a.c();
        try {
            int D = d10.D();
            this.f28379a.r();
            return D;
        } finally {
            this.f28379a.g();
        }
    }

    @Override // h1.q
    public int b(String str, long j10) {
        this.f28379a.b();
        t0.f a10 = this.f28386h.a();
        a10.U(1, j10);
        if (str == null) {
            a10.w0(2);
        } else {
            a10.A(2, str);
        }
        this.f28379a.c();
        try {
            int D = a10.D();
            this.f28379a.r();
            return D;
        } finally {
            this.f28379a.g();
            this.f28386h.f(a10);
        }
    }

    @Override // h1.q
    public List c(String str) {
        p0.c c10 = p0.c.c("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            c10.w0(1);
        } else {
            c10.A(1, str);
        }
        this.f28379a.b();
        Cursor b10 = r0.c.b(this.f28379a, c10, false, null);
        try {
            int b11 = r0.b.b(b10, "id");
            int b12 = r0.b.b(b10, "state");
            ArrayList arrayList = new ArrayList(b10.getCount());
            while (b10.moveToNext()) {
                p.b bVar = new p.b();
                bVar.f28377a = b10.getString(b11);
                bVar.f28378b = v.g(b10.getInt(b12));
                arrayList.add(bVar);
            }
            return arrayList;
        } finally {
            b10.close();
            c10.release();
        }
    }

    @Override // h1.q
    public List d(long j10) {
        p0.c cVar;
        p0.c c10 = p0.c.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE period_start_time >= ? AND state IN (2, 3, 5) ORDER BY period_start_time DESC", 1);
        c10.U(1, j10);
        this.f28379a.b();
        Cursor b10 = r0.c.b(this.f28379a, c10, false, null);
        try {
            int b11 = r0.b.b(b10, "required_network_type");
            int b12 = r0.b.b(b10, "requires_charging");
            int b13 = r0.b.b(b10, "requires_device_idle");
            int b14 = r0.b.b(b10, "requires_battery_not_low");
            int b15 = r0.b.b(b10, "requires_storage_not_low");
            int b16 = r0.b.b(b10, "trigger_content_update_delay");
            int b17 = r0.b.b(b10, "trigger_max_content_delay");
            int b18 = r0.b.b(b10, "content_uri_triggers");
            int b19 = r0.b.b(b10, "id");
            int b20 = r0.b.b(b10, "state");
            int b21 = r0.b.b(b10, "worker_class_name");
            int b22 = r0.b.b(b10, "input_merger_class_name");
            int b23 = r0.b.b(b10, "input");
            int b24 = r0.b.b(b10, "output");
            cVar = c10;
            try {
                int b25 = r0.b.b(b10, "initial_delay");
                int b26 = r0.b.b(b10, "interval_duration");
                int b27 = r0.b.b(b10, "flex_duration");
                int b28 = r0.b.b(b10, "run_attempt_count");
                int b29 = r0.b.b(b10, "backoff_policy");
                int b30 = r0.b.b(b10, "backoff_delay_duration");
                int b31 = r0.b.b(b10, "period_start_time");
                int b32 = r0.b.b(b10, "minimum_retention_duration");
                int b33 = r0.b.b(b10, "schedule_requested_at");
                int b34 = r0.b.b(b10, "run_in_foreground");
                int b35 = r0.b.b(b10, "out_of_quota_policy");
                int i10 = b24;
                ArrayList arrayList = new ArrayList(b10.getCount());
                while (b10.moveToNext()) {
                    String string = b10.getString(b19);
                    int i11 = b19;
                    String string2 = b10.getString(b21);
                    int i12 = b21;
                    androidx.work.c cVar2 = new androidx.work.c();
                    int i13 = b11;
                    cVar2.k(v.e(b10.getInt(b11)));
                    cVar2.m(b10.getInt(b12) != 0);
                    cVar2.n(b10.getInt(b13) != 0);
                    cVar2.l(b10.getInt(b14) != 0);
                    cVar2.o(b10.getInt(b15) != 0);
                    int i14 = b12;
                    int i15 = b13;
                    cVar2.p(b10.getLong(b16));
                    cVar2.q(b10.getLong(b17));
                    cVar2.j(v.b(b10.getBlob(b18)));
                    p pVar = new p(string, string2);
                    pVar.f28360b = v.g(b10.getInt(b20));
                    pVar.f28362d = b10.getString(b22);
                    pVar.f28363e = androidx.work.e.g(b10.getBlob(b23));
                    int i16 = i10;
                    pVar.f28364f = androidx.work.e.g(b10.getBlob(i16));
                    int i17 = b25;
                    i10 = i16;
                    pVar.f28365g = b10.getLong(i17);
                    int i18 = b22;
                    int i19 = b26;
                    pVar.f28366h = b10.getLong(i19);
                    int i20 = b14;
                    int i21 = b27;
                    pVar.f28367i = b10.getLong(i21);
                    int i22 = b28;
                    pVar.f28369k = b10.getInt(i22);
                    int i23 = b29;
                    pVar.f28370l = v.d(b10.getInt(i23));
                    b27 = i21;
                    int i24 = b30;
                    pVar.f28371m = b10.getLong(i24);
                    int i25 = b31;
                    pVar.f28372n = b10.getLong(i25);
                    b31 = i25;
                    int i26 = b32;
                    pVar.f28373o = b10.getLong(i26);
                    int i27 = b33;
                    pVar.f28374p = b10.getLong(i27);
                    int i28 = b34;
                    pVar.f28375q = b10.getInt(i28) != 0;
                    int i29 = b35;
                    pVar.f28376r = v.f(b10.getInt(i29));
                    pVar.f28368j = cVar2;
                    arrayList.add(pVar);
                    b12 = i14;
                    b35 = i29;
                    b22 = i18;
                    b25 = i17;
                    b26 = i19;
                    b28 = i22;
                    b33 = i27;
                    b19 = i11;
                    b21 = i12;
                    b11 = i13;
                    b34 = i28;
                    b32 = i26;
                    b13 = i15;
                    b30 = i24;
                    b14 = i20;
                    b29 = i23;
                }
                b10.close();
                cVar.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                b10.close();
                cVar.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            cVar = c10;
        }
    }

    @Override // h1.q
    public void delete(String str) {
        this.f28379a.b();
        t0.f a10 = this.f28381c.a();
        if (str == null) {
            a10.w0(1);
        } else {
            a10.A(1, str);
        }
        this.f28379a.c();
        try {
            a10.D();
            this.f28379a.r();
        } finally {
            this.f28379a.g();
            this.f28381c.f(a10);
        }
    }

    @Override // h1.q
    public List e(int i10) {
        p0.c cVar;
        p0.c c10 = p0.c.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY period_start_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND state NOT IN (2, 3, 5))", 1);
        c10.U(1, i10);
        this.f28379a.b();
        Cursor b10 = r0.c.b(this.f28379a, c10, false, null);
        try {
            int b11 = r0.b.b(b10, "required_network_type");
            int b12 = r0.b.b(b10, "requires_charging");
            int b13 = r0.b.b(b10, "requires_device_idle");
            int b14 = r0.b.b(b10, "requires_battery_not_low");
            int b15 = r0.b.b(b10, "requires_storage_not_low");
            int b16 = r0.b.b(b10, "trigger_content_update_delay");
            int b17 = r0.b.b(b10, "trigger_max_content_delay");
            int b18 = r0.b.b(b10, "content_uri_triggers");
            int b19 = r0.b.b(b10, "id");
            int b20 = r0.b.b(b10, "state");
            int b21 = r0.b.b(b10, "worker_class_name");
            int b22 = r0.b.b(b10, "input_merger_class_name");
            int b23 = r0.b.b(b10, "input");
            int b24 = r0.b.b(b10, "output");
            cVar = c10;
            try {
                int b25 = r0.b.b(b10, "initial_delay");
                int b26 = r0.b.b(b10, "interval_duration");
                int b27 = r0.b.b(b10, "flex_duration");
                int b28 = r0.b.b(b10, "run_attempt_count");
                int b29 = r0.b.b(b10, "backoff_policy");
                int b30 = r0.b.b(b10, "backoff_delay_duration");
                int b31 = r0.b.b(b10, "period_start_time");
                int b32 = r0.b.b(b10, "minimum_retention_duration");
                int b33 = r0.b.b(b10, "schedule_requested_at");
                int b34 = r0.b.b(b10, "run_in_foreground");
                int b35 = r0.b.b(b10, "out_of_quota_policy");
                int i11 = b24;
                ArrayList arrayList = new ArrayList(b10.getCount());
                while (b10.moveToNext()) {
                    String string = b10.getString(b19);
                    int i12 = b19;
                    String string2 = b10.getString(b21);
                    int i13 = b21;
                    androidx.work.c cVar2 = new androidx.work.c();
                    int i14 = b11;
                    cVar2.k(v.e(b10.getInt(b11)));
                    cVar2.m(b10.getInt(b12) != 0);
                    cVar2.n(b10.getInt(b13) != 0);
                    cVar2.l(b10.getInt(b14) != 0);
                    cVar2.o(b10.getInt(b15) != 0);
                    int i15 = b12;
                    int i16 = b13;
                    cVar2.p(b10.getLong(b16));
                    cVar2.q(b10.getLong(b17));
                    cVar2.j(v.b(b10.getBlob(b18)));
                    p pVar = new p(string, string2);
                    pVar.f28360b = v.g(b10.getInt(b20));
                    pVar.f28362d = b10.getString(b22);
                    pVar.f28363e = androidx.work.e.g(b10.getBlob(b23));
                    int i17 = i11;
                    pVar.f28364f = androidx.work.e.g(b10.getBlob(i17));
                    i11 = i17;
                    int i18 = b25;
                    pVar.f28365g = b10.getLong(i18);
                    int i19 = b22;
                    int i20 = b26;
                    pVar.f28366h = b10.getLong(i20);
                    int i21 = b14;
                    int i22 = b27;
                    pVar.f28367i = b10.getLong(i22);
                    int i23 = b28;
                    pVar.f28369k = b10.getInt(i23);
                    int i24 = b29;
                    pVar.f28370l = v.d(b10.getInt(i24));
                    b27 = i22;
                    int i25 = b30;
                    pVar.f28371m = b10.getLong(i25);
                    int i26 = b31;
                    pVar.f28372n = b10.getLong(i26);
                    b31 = i26;
                    int i27 = b32;
                    pVar.f28373o = b10.getLong(i27);
                    int i28 = b33;
                    pVar.f28374p = b10.getLong(i28);
                    int i29 = b34;
                    pVar.f28375q = b10.getInt(i29) != 0;
                    int i30 = b35;
                    pVar.f28376r = v.f(b10.getInt(i30));
                    pVar.f28368j = cVar2;
                    arrayList.add(pVar);
                    b35 = i30;
                    b12 = i15;
                    b22 = i19;
                    b25 = i18;
                    b26 = i20;
                    b28 = i23;
                    b33 = i28;
                    b19 = i12;
                    b21 = i13;
                    b11 = i14;
                    b34 = i29;
                    b32 = i27;
                    b13 = i16;
                    b30 = i25;
                    b14 = i21;
                    b29 = i24;
                }
                b10.close();
                cVar.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                b10.close();
                cVar.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            cVar = c10;
        }
    }

    @Override // h1.q
    public List f() {
        p0.c cVar;
        p0.c c10 = p0.c.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at<>-1", 0);
        this.f28379a.b();
        Cursor b10 = r0.c.b(this.f28379a, c10, false, null);
        try {
            int b11 = r0.b.b(b10, "required_network_type");
            int b12 = r0.b.b(b10, "requires_charging");
            int b13 = r0.b.b(b10, "requires_device_idle");
            int b14 = r0.b.b(b10, "requires_battery_not_low");
            int b15 = r0.b.b(b10, "requires_storage_not_low");
            int b16 = r0.b.b(b10, "trigger_content_update_delay");
            int b17 = r0.b.b(b10, "trigger_max_content_delay");
            int b18 = r0.b.b(b10, "content_uri_triggers");
            int b19 = r0.b.b(b10, "id");
            int b20 = r0.b.b(b10, "state");
            int b21 = r0.b.b(b10, "worker_class_name");
            int b22 = r0.b.b(b10, "input_merger_class_name");
            int b23 = r0.b.b(b10, "input");
            int b24 = r0.b.b(b10, "output");
            cVar = c10;
            try {
                int b25 = r0.b.b(b10, "initial_delay");
                int b26 = r0.b.b(b10, "interval_duration");
                int b27 = r0.b.b(b10, "flex_duration");
                int b28 = r0.b.b(b10, "run_attempt_count");
                int b29 = r0.b.b(b10, "backoff_policy");
                int b30 = r0.b.b(b10, "backoff_delay_duration");
                int b31 = r0.b.b(b10, "period_start_time");
                int b32 = r0.b.b(b10, "minimum_retention_duration");
                int b33 = r0.b.b(b10, "schedule_requested_at");
                int b34 = r0.b.b(b10, "run_in_foreground");
                int b35 = r0.b.b(b10, "out_of_quota_policy");
                int i10 = b24;
                ArrayList arrayList = new ArrayList(b10.getCount());
                while (b10.moveToNext()) {
                    String string = b10.getString(b19);
                    int i11 = b19;
                    String string2 = b10.getString(b21);
                    int i12 = b21;
                    androidx.work.c cVar2 = new androidx.work.c();
                    int i13 = b11;
                    cVar2.k(v.e(b10.getInt(b11)));
                    cVar2.m(b10.getInt(b12) != 0);
                    cVar2.n(b10.getInt(b13) != 0);
                    cVar2.l(b10.getInt(b14) != 0);
                    cVar2.o(b10.getInt(b15) != 0);
                    int i14 = b12;
                    int i15 = b13;
                    cVar2.p(b10.getLong(b16));
                    cVar2.q(b10.getLong(b17));
                    cVar2.j(v.b(b10.getBlob(b18)));
                    p pVar = new p(string, string2);
                    pVar.f28360b = v.g(b10.getInt(b20));
                    pVar.f28362d = b10.getString(b22);
                    pVar.f28363e = androidx.work.e.g(b10.getBlob(b23));
                    int i16 = i10;
                    pVar.f28364f = androidx.work.e.g(b10.getBlob(i16));
                    i10 = i16;
                    int i17 = b25;
                    pVar.f28365g = b10.getLong(i17);
                    int i18 = b23;
                    int i19 = b26;
                    pVar.f28366h = b10.getLong(i19);
                    int i20 = b14;
                    int i21 = b27;
                    pVar.f28367i = b10.getLong(i21);
                    int i22 = b28;
                    pVar.f28369k = b10.getInt(i22);
                    int i23 = b29;
                    pVar.f28370l = v.d(b10.getInt(i23));
                    b27 = i21;
                    int i24 = b30;
                    pVar.f28371m = b10.getLong(i24);
                    int i25 = b31;
                    pVar.f28372n = b10.getLong(i25);
                    b31 = i25;
                    int i26 = b32;
                    pVar.f28373o = b10.getLong(i26);
                    int i27 = b33;
                    pVar.f28374p = b10.getLong(i27);
                    int i28 = b34;
                    pVar.f28375q = b10.getInt(i28) != 0;
                    int i29 = b35;
                    pVar.f28376r = v.f(b10.getInt(i29));
                    pVar.f28368j = cVar2;
                    arrayList.add(pVar);
                    b35 = i29;
                    b12 = i14;
                    b23 = i18;
                    b25 = i17;
                    b26 = i19;
                    b28 = i22;
                    b33 = i27;
                    b19 = i11;
                    b21 = i12;
                    b11 = i13;
                    b34 = i28;
                    b32 = i26;
                    b13 = i15;
                    b30 = i24;
                    b14 = i20;
                    b29 = i23;
                }
                b10.close();
                cVar.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                b10.close();
                cVar.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            cVar = c10;
        }
    }

    @Override // h1.q
    public void g(String str, androidx.work.e eVar) {
        this.f28379a.b();
        t0.f a10 = this.f28382d.a();
        byte[] n10 = androidx.work.e.n(eVar);
        if (n10 == null) {
            a10.w0(1);
        } else {
            a10.e0(1, n10);
        }
        if (str == null) {
            a10.w0(2);
        } else {
            a10.A(2, str);
        }
        this.f28379a.c();
        try {
            a10.D();
            this.f28379a.r();
        } finally {
            this.f28379a.g();
            this.f28382d.f(a10);
        }
    }

    @Override // h1.q
    public void h(p pVar) {
        this.f28379a.b();
        this.f28379a.c();
        try {
            this.f28380b.h(pVar);
            this.f28379a.r();
        } finally {
            this.f28379a.g();
        }
    }

    @Override // h1.q
    public List i() {
        p0.c cVar;
        p0.c c10 = p0.c.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=1", 0);
        this.f28379a.b();
        Cursor b10 = r0.c.b(this.f28379a, c10, false, null);
        try {
            int b11 = r0.b.b(b10, "required_network_type");
            int b12 = r0.b.b(b10, "requires_charging");
            int b13 = r0.b.b(b10, "requires_device_idle");
            int b14 = r0.b.b(b10, "requires_battery_not_low");
            int b15 = r0.b.b(b10, "requires_storage_not_low");
            int b16 = r0.b.b(b10, "trigger_content_update_delay");
            int b17 = r0.b.b(b10, "trigger_max_content_delay");
            int b18 = r0.b.b(b10, "content_uri_triggers");
            int b19 = r0.b.b(b10, "id");
            int b20 = r0.b.b(b10, "state");
            int b21 = r0.b.b(b10, "worker_class_name");
            int b22 = r0.b.b(b10, "input_merger_class_name");
            int b23 = r0.b.b(b10, "input");
            int b24 = r0.b.b(b10, "output");
            cVar = c10;
            try {
                int b25 = r0.b.b(b10, "initial_delay");
                int b26 = r0.b.b(b10, "interval_duration");
                int b27 = r0.b.b(b10, "flex_duration");
                int b28 = r0.b.b(b10, "run_attempt_count");
                int b29 = r0.b.b(b10, "backoff_policy");
                int b30 = r0.b.b(b10, "backoff_delay_duration");
                int b31 = r0.b.b(b10, "period_start_time");
                int b32 = r0.b.b(b10, "minimum_retention_duration");
                int b33 = r0.b.b(b10, "schedule_requested_at");
                int b34 = r0.b.b(b10, "run_in_foreground");
                int b35 = r0.b.b(b10, "out_of_quota_policy");
                int i10 = b24;
                ArrayList arrayList = new ArrayList(b10.getCount());
                while (b10.moveToNext()) {
                    String string = b10.getString(b19);
                    int i11 = b19;
                    String string2 = b10.getString(b21);
                    int i12 = b21;
                    androidx.work.c cVar2 = new androidx.work.c();
                    int i13 = b11;
                    cVar2.k(v.e(b10.getInt(b11)));
                    cVar2.m(b10.getInt(b12) != 0);
                    cVar2.n(b10.getInt(b13) != 0);
                    cVar2.l(b10.getInt(b14) != 0);
                    cVar2.o(b10.getInt(b15) != 0);
                    int i14 = b12;
                    int i15 = b13;
                    cVar2.p(b10.getLong(b16));
                    cVar2.q(b10.getLong(b17));
                    cVar2.j(v.b(b10.getBlob(b18)));
                    p pVar = new p(string, string2);
                    pVar.f28360b = v.g(b10.getInt(b20));
                    pVar.f28362d = b10.getString(b22);
                    pVar.f28363e = androidx.work.e.g(b10.getBlob(b23));
                    int i16 = i10;
                    pVar.f28364f = androidx.work.e.g(b10.getBlob(i16));
                    i10 = i16;
                    int i17 = b25;
                    pVar.f28365g = b10.getLong(i17);
                    int i18 = b23;
                    int i19 = b26;
                    pVar.f28366h = b10.getLong(i19);
                    int i20 = b14;
                    int i21 = b27;
                    pVar.f28367i = b10.getLong(i21);
                    int i22 = b28;
                    pVar.f28369k = b10.getInt(i22);
                    int i23 = b29;
                    pVar.f28370l = v.d(b10.getInt(i23));
                    b27 = i21;
                    int i24 = b30;
                    pVar.f28371m = b10.getLong(i24);
                    int i25 = b31;
                    pVar.f28372n = b10.getLong(i25);
                    b31 = i25;
                    int i26 = b32;
                    pVar.f28373o = b10.getLong(i26);
                    int i27 = b33;
                    pVar.f28374p = b10.getLong(i27);
                    int i28 = b34;
                    pVar.f28375q = b10.getInt(i28) != 0;
                    int i29 = b35;
                    pVar.f28376r = v.f(b10.getInt(i29));
                    pVar.f28368j = cVar2;
                    arrayList.add(pVar);
                    b35 = i29;
                    b12 = i14;
                    b23 = i18;
                    b25 = i17;
                    b26 = i19;
                    b28 = i22;
                    b33 = i27;
                    b19 = i11;
                    b21 = i12;
                    b11 = i13;
                    b34 = i28;
                    b32 = i26;
                    b13 = i15;
                    b30 = i24;
                    b14 = i20;
                    b29 = i23;
                }
                b10.close();
                cVar.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                b10.close();
                cVar.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            cVar = c10;
        }
    }

    @Override // h1.q
    public boolean j() {
        boolean z10 = false;
        p0.c c10 = p0.c.c("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1", 0);
        this.f28379a.b();
        Cursor b10 = r0.c.b(this.f28379a, c10, false, null);
        try {
            if (b10.moveToFirst()) {
                if (b10.getInt(0) != 0) {
                    z10 = true;
                }
            }
            return z10;
        } finally {
            b10.close();
            c10.release();
        }
    }

    @Override // h1.q
    public List k(String str) {
        p0.c c10 = p0.c.c("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            c10.w0(1);
        } else {
            c10.A(1, str);
        }
        this.f28379a.b();
        Cursor b10 = r0.c.b(this.f28379a, c10, false, null);
        try {
            ArrayList arrayList = new ArrayList(b10.getCount());
            while (b10.moveToNext()) {
                arrayList.add(b10.getString(0));
            }
            return arrayList;
        } finally {
            b10.close();
            c10.release();
        }
    }

    @Override // h1.q
    public androidx.work.u l(String str) {
        p0.c c10 = p0.c.c("SELECT state FROM workspec WHERE id=?", 1);
        if (str == null) {
            c10.w0(1);
        } else {
            c10.A(1, str);
        }
        this.f28379a.b();
        Cursor b10 = r0.c.b(this.f28379a, c10, false, null);
        try {
            return b10.moveToFirst() ? v.g(b10.getInt(0)) : null;
        } finally {
            b10.close();
            c10.release();
        }
    }

    @Override // h1.q
    public p m(String str) {
        p0.c cVar;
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
        int b21;
        int b22;
        int b23;
        p pVar;
        p0.c c10 = p0.c.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE id=?", 1);
        if (str == null) {
            c10.w0(1);
        } else {
            c10.A(1, str);
        }
        this.f28379a.b();
        Cursor b24 = r0.c.b(this.f28379a, c10, false, null);
        try {
            b10 = r0.b.b(b24, "required_network_type");
            b11 = r0.b.b(b24, "requires_charging");
            b12 = r0.b.b(b24, "requires_device_idle");
            b13 = r0.b.b(b24, "requires_battery_not_low");
            b14 = r0.b.b(b24, "requires_storage_not_low");
            b15 = r0.b.b(b24, "trigger_content_update_delay");
            b16 = r0.b.b(b24, "trigger_max_content_delay");
            b17 = r0.b.b(b24, "content_uri_triggers");
            b18 = r0.b.b(b24, "id");
            b19 = r0.b.b(b24, "state");
            b20 = r0.b.b(b24, "worker_class_name");
            b21 = r0.b.b(b24, "input_merger_class_name");
            b22 = r0.b.b(b24, "input");
            b23 = r0.b.b(b24, "output");
            cVar = c10;
        } catch (Throwable th) {
            th = th;
            cVar = c10;
        }
        try {
            int b25 = r0.b.b(b24, "initial_delay");
            int b26 = r0.b.b(b24, "interval_duration");
            int b27 = r0.b.b(b24, "flex_duration");
            int b28 = r0.b.b(b24, "run_attempt_count");
            int b29 = r0.b.b(b24, "backoff_policy");
            int b30 = r0.b.b(b24, "backoff_delay_duration");
            int b31 = r0.b.b(b24, "period_start_time");
            int b32 = r0.b.b(b24, "minimum_retention_duration");
            int b33 = r0.b.b(b24, "schedule_requested_at");
            int b34 = r0.b.b(b24, "run_in_foreground");
            int b35 = r0.b.b(b24, "out_of_quota_policy");
            if (b24.moveToFirst()) {
                String string = b24.getString(b18);
                String string2 = b24.getString(b20);
                androidx.work.c cVar2 = new androidx.work.c();
                cVar2.k(v.e(b24.getInt(b10)));
                cVar2.m(b24.getInt(b11) != 0);
                cVar2.n(b24.getInt(b12) != 0);
                cVar2.l(b24.getInt(b13) != 0);
                cVar2.o(b24.getInt(b14) != 0);
                cVar2.p(b24.getLong(b15));
                cVar2.q(b24.getLong(b16));
                cVar2.j(v.b(b24.getBlob(b17)));
                p pVar2 = new p(string, string2);
                pVar2.f28360b = v.g(b24.getInt(b19));
                pVar2.f28362d = b24.getString(b21);
                pVar2.f28363e = androidx.work.e.g(b24.getBlob(b22));
                pVar2.f28364f = androidx.work.e.g(b24.getBlob(b23));
                pVar2.f28365g = b24.getLong(b25);
                pVar2.f28366h = b24.getLong(b26);
                pVar2.f28367i = b24.getLong(b27);
                pVar2.f28369k = b24.getInt(b28);
                pVar2.f28370l = v.d(b24.getInt(b29));
                pVar2.f28371m = b24.getLong(b30);
                pVar2.f28372n = b24.getLong(b31);
                pVar2.f28373o = b24.getLong(b32);
                pVar2.f28374p = b24.getLong(b33);
                pVar2.f28375q = b24.getInt(b34) != 0;
                pVar2.f28376r = v.f(b24.getInt(b35));
                pVar2.f28368j = cVar2;
                pVar = pVar2;
            } else {
                pVar = null;
            }
            b24.close();
            cVar.release();
            return pVar;
        } catch (Throwable th2) {
            th = th2;
            b24.close();
            cVar.release();
            throw th;
        }
    }

    @Override // h1.q
    public int n(String str) {
        this.f28379a.b();
        t0.f a10 = this.f28385g.a();
        if (str == null) {
            a10.w0(1);
        } else {
            a10.A(1, str);
        }
        this.f28379a.c();
        try {
            int D = a10.D();
            this.f28379a.r();
            return D;
        } finally {
            this.f28379a.g();
            this.f28385g.f(a10);
        }
    }

    @Override // h1.q
    public List o(String str) {
        p0.c c10 = p0.c.c("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        if (str == null) {
            c10.w0(1);
        } else {
            c10.A(1, str);
        }
        this.f28379a.b();
        Cursor b10 = r0.c.b(this.f28379a, c10, false, null);
        try {
            ArrayList arrayList = new ArrayList(b10.getCount());
            while (b10.moveToNext()) {
                arrayList.add(b10.getString(0));
            }
            return arrayList;
        } finally {
            b10.close();
            c10.release();
        }
    }

    @Override // h1.q
    public List p(String str) {
        p0.c c10 = p0.c.c("SELECT output FROM workspec WHERE id IN (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)", 1);
        if (str == null) {
            c10.w0(1);
        } else {
            c10.A(1, str);
        }
        this.f28379a.b();
        Cursor b10 = r0.c.b(this.f28379a, c10, false, null);
        try {
            ArrayList arrayList = new ArrayList(b10.getCount());
            while (b10.moveToNext()) {
                arrayList.add(androidx.work.e.g(b10.getBlob(0)));
            }
            return arrayList;
        } finally {
            b10.close();
            c10.release();
        }
    }

    @Override // h1.q
    public int q(String str) {
        this.f28379a.b();
        t0.f a10 = this.f28384f.a();
        if (str == null) {
            a10.w0(1);
        } else {
            a10.A(1, str);
        }
        this.f28379a.c();
        try {
            int D = a10.D();
            this.f28379a.r();
            return D;
        } finally {
            this.f28379a.g();
            this.f28384f.f(a10);
        }
    }

    @Override // h1.q
    public void r(String str, long j10) {
        this.f28379a.b();
        t0.f a10 = this.f28383e.a();
        a10.U(1, j10);
        if (str == null) {
            a10.w0(2);
        } else {
            a10.A(2, str);
        }
        this.f28379a.c();
        try {
            a10.D();
            this.f28379a.r();
        } finally {
            this.f28379a.g();
            this.f28383e.f(a10);
        }
    }

    @Override // h1.q
    public List s(int i10) {
        p0.c cVar;
        p0.c c10 = p0.c.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 ORDER BY period_start_time LIMIT ?", 1);
        c10.U(1, i10);
        this.f28379a.b();
        Cursor b10 = r0.c.b(this.f28379a, c10, false, null);
        try {
            int b11 = r0.b.b(b10, "required_network_type");
            int b12 = r0.b.b(b10, "requires_charging");
            int b13 = r0.b.b(b10, "requires_device_idle");
            int b14 = r0.b.b(b10, "requires_battery_not_low");
            int b15 = r0.b.b(b10, "requires_storage_not_low");
            int b16 = r0.b.b(b10, "trigger_content_update_delay");
            int b17 = r0.b.b(b10, "trigger_max_content_delay");
            int b18 = r0.b.b(b10, "content_uri_triggers");
            int b19 = r0.b.b(b10, "id");
            int b20 = r0.b.b(b10, "state");
            int b21 = r0.b.b(b10, "worker_class_name");
            int b22 = r0.b.b(b10, "input_merger_class_name");
            int b23 = r0.b.b(b10, "input");
            int b24 = r0.b.b(b10, "output");
            cVar = c10;
            try {
                int b25 = r0.b.b(b10, "initial_delay");
                int b26 = r0.b.b(b10, "interval_duration");
                int b27 = r0.b.b(b10, "flex_duration");
                int b28 = r0.b.b(b10, "run_attempt_count");
                int b29 = r0.b.b(b10, "backoff_policy");
                int b30 = r0.b.b(b10, "backoff_delay_duration");
                int b31 = r0.b.b(b10, "period_start_time");
                int b32 = r0.b.b(b10, "minimum_retention_duration");
                int b33 = r0.b.b(b10, "schedule_requested_at");
                int b34 = r0.b.b(b10, "run_in_foreground");
                int b35 = r0.b.b(b10, "out_of_quota_policy");
                int i11 = b24;
                ArrayList arrayList = new ArrayList(b10.getCount());
                while (b10.moveToNext()) {
                    String string = b10.getString(b19);
                    int i12 = b19;
                    String string2 = b10.getString(b21);
                    int i13 = b21;
                    androidx.work.c cVar2 = new androidx.work.c();
                    int i14 = b11;
                    cVar2.k(v.e(b10.getInt(b11)));
                    cVar2.m(b10.getInt(b12) != 0);
                    cVar2.n(b10.getInt(b13) != 0);
                    cVar2.l(b10.getInt(b14) != 0);
                    cVar2.o(b10.getInt(b15) != 0);
                    int i15 = b12;
                    int i16 = b13;
                    cVar2.p(b10.getLong(b16));
                    cVar2.q(b10.getLong(b17));
                    cVar2.j(v.b(b10.getBlob(b18)));
                    p pVar = new p(string, string2);
                    pVar.f28360b = v.g(b10.getInt(b20));
                    pVar.f28362d = b10.getString(b22);
                    pVar.f28363e = androidx.work.e.g(b10.getBlob(b23));
                    int i17 = i11;
                    pVar.f28364f = androidx.work.e.g(b10.getBlob(i17));
                    i11 = i17;
                    int i18 = b25;
                    pVar.f28365g = b10.getLong(i18);
                    int i19 = b22;
                    int i20 = b26;
                    pVar.f28366h = b10.getLong(i20);
                    int i21 = b14;
                    int i22 = b27;
                    pVar.f28367i = b10.getLong(i22);
                    int i23 = b28;
                    pVar.f28369k = b10.getInt(i23);
                    int i24 = b29;
                    pVar.f28370l = v.d(b10.getInt(i24));
                    b27 = i22;
                    int i25 = b30;
                    pVar.f28371m = b10.getLong(i25);
                    int i26 = b31;
                    pVar.f28372n = b10.getLong(i26);
                    b31 = i26;
                    int i27 = b32;
                    pVar.f28373o = b10.getLong(i27);
                    int i28 = b33;
                    pVar.f28374p = b10.getLong(i28);
                    int i29 = b34;
                    pVar.f28375q = b10.getInt(i29) != 0;
                    int i30 = b35;
                    pVar.f28376r = v.f(b10.getInt(i30));
                    pVar.f28368j = cVar2;
                    arrayList.add(pVar);
                    b35 = i30;
                    b12 = i15;
                    b22 = i19;
                    b25 = i18;
                    b26 = i20;
                    b28 = i23;
                    b33 = i28;
                    b19 = i12;
                    b21 = i13;
                    b11 = i14;
                    b34 = i29;
                    b32 = i27;
                    b13 = i16;
                    b30 = i25;
                    b14 = i21;
                    b29 = i24;
                }
                b10.close();
                cVar.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                b10.close();
                cVar.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            cVar = c10;
        }
    }

    @Override // h1.q
    public int t() {
        this.f28379a.b();
        t0.f a10 = this.f28387i.a();
        this.f28379a.c();
        try {
            int D = a10.D();
            this.f28379a.r();
            return D;
        } finally {
            this.f28379a.g();
            this.f28387i.f(a10);
        }
    }
}
