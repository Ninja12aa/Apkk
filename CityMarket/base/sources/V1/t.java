package V1;

import android.database.Cursor;
import android.os.Build;
import androidx.room.RoomDatabase;
import androidx.work.BackoffPolicy;
import androidx.work.NetworkType;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo$State;
import com.google.mlkit.common.MlKitException;
import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkSpecDao_Impl.java */
/* JADX INFO: loaded from: classes.dex */
public final class t implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RoomDatabase f8471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f8472b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f8473c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f8474d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f8475e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f8476f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f8477g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final l f8478h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final m f8479i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f8480j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b f8481k;

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    public class a extends p207n1.u {
        public a(t tVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // p207n1.u
        public final String c() {
            return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    public class b extends p207n1.u {
        public b(t tVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // p207n1.u
        public final String c() {
            return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    public class c extends p207n1.u {
        public c(t tVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // p207n1.u
        public final String c() {
            return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    public class d extends p207n1.u {
        public d(t tVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // p207n1.u
        public final String c() {
            return "UPDATE workspec SET generation=generation+1 WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    public class e extends p207n1.h<r> {
        public e(t tVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // p207n1.u
        public final String c() {
            return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // p207n1.h
        public final void e(p287s1.k kVar, r rVar) throws Throwable {
            int i10;
            int i11;
            byte[] byteArray;
            r rVar2 = rVar;
            String str = rVar2.f8449a;
            int i12 = 1;
            if (str == null) {
                kVar.A0(1);
            } else {
                kVar.A(1, str);
            }
            int i13 = y.f8486a;
            kVar.X(2, y.f(rVar2.f8450b));
            String str2 = rVar2.f8451c;
            if (str2 == null) {
                kVar.A0(3);
            } else {
                kVar.A(3, str2);
            }
            String str3 = rVar2.f8452d;
            if (str3 == null) {
                kVar.A0(4);
            } else {
                kVar.A(4, str3);
            }
            byte[] bArrC = androidx.work.d.c(rVar2.f8453e);
            if (bArrC == null) {
                kVar.A0(5);
            } else {
                kVar.a0(5, bArrC);
            }
            byte[] bArrC2 = androidx.work.d.c(rVar2.f8454f);
            if (bArrC2 == null) {
                kVar.A0(6);
            } else {
                kVar.a0(6, bArrC2);
            }
            kVar.X(7, rVar2.f8455g);
            kVar.X(8, rVar2.f8456h);
            kVar.X(9, rVar2.f8457i);
            kVar.X(10, rVar2.f8459k);
            BackoffPolicy backoffPolicy = rVar2.f8460l;
            Intrinsics.checkNotNullParameter(backoffPolicy, "backoffPolicy");
            int i14 = y.a.f8488b[backoffPolicy.ordinal()];
            if (i14 == 1) {
                i10 = 0;
            } else {
                if (i14 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                i10 = 1;
            }
            kVar.X(11, i10);
            kVar.X(12, rVar2.f8461m);
            kVar.X(13, rVar2.f8462n);
            kVar.X(14, rVar2.f8463o);
            kVar.X(15, rVar2.f8464p);
            kVar.X(16, rVar2.f8465q ? 1L : 0L);
            OutOfQuotaPolicy policy = rVar2.f8466r;
            Intrinsics.checkNotNullParameter(policy, "policy");
            int i15 = y.a.f8490d[policy.ordinal()];
            if (i15 == 1) {
                i11 = 0;
            } else {
                if (i15 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                i11 = 1;
            }
            kVar.X(17, i11);
            kVar.X(18, rVar2.f8467s);
            kVar.X(19, rVar2.f8468t);
            androidx.work.c cVar = rVar2.f8458j;
            if (cVar == null) {
                kVar.A0(20);
                kVar.A0(21);
                kVar.A0(22);
                kVar.A0(23);
                kVar.A0(24);
                kVar.A0(25);
                kVar.A0(26);
                kVar.A0(27);
                return;
            }
            NetworkType networkType = cVar.f16061a;
            Intrinsics.checkNotNullParameter(networkType, "networkType");
            int i16 = y.a.f8489c[networkType.ordinal()];
            if (i16 == 1) {
                i12 = 0;
            } else if (i16 != 2) {
                if (i16 == 3) {
                    i12 = 2;
                } else if (i16 == 4) {
                    i12 = 3;
                } else if (i16 == 5) {
                    i12 = 4;
                } else {
                    if (Build.VERSION.SDK_INT < 30 || networkType != NetworkType.TEMPORARILY_UNMETERED) {
                        throw new IllegalArgumentException("Could not convert " + networkType + " to int");
                    }
                    i12 = 5;
                }
            }
            kVar.X(20, i12);
            kVar.X(21, cVar.f16062b ? 1L : 0L);
            kVar.X(22, cVar.f16063c ? 1L : 0L);
            kVar.X(23, cVar.f16064d ? 1L : 0L);
            kVar.X(24, cVar.f16065e ? 1L : 0L);
            kVar.X(25, cVar.f16066f);
            kVar.X(26, cVar.f16067g);
            Set<androidx.work.c.C0203c> triggers = cVar.f16068h;
            Intrinsics.checkNotNullParameter(triggers, "triggers");
            if (triggers.isEmpty()) {
                byteArray = new byte[0];
            } else {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                    try {
                        objectOutputStream.writeInt(triggers.size());
                        for (androidx.work.c.C0203c c0203c : triggers) {
                            objectOutputStream.writeUTF(c0203c.f16077a.toString());
                            objectOutputStream.writeBoolean(c0203c.f16078b);
                        }
                        Unit unit = Unit.f31176a;
                        p156jd.c.a(objectOutputStream, null);
                        p156jd.c.a(byteArrayOutputStream, null);
                        byteArray = byteArrayOutputStream.toByteArray();
                        Intrinsics.checkNotNullExpressionValue(byteArray, "outputStream.toByteArray()");
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            p156jd.c.a(objectOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        p156jd.c.a(byteArrayOutputStream, th3);
                        throw th4;
                    }
                }
            }
            if (byteArray == null) {
                kVar.A0(27);
            } else {
                kVar.a0(27, byteArray);
            }
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    public class f extends p207n1.g<r> {
        public f(t tVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // p207n1.u
        public final String c() {
            return "UPDATE OR ABORT `WorkSpec` SET `id` = ?,`state` = ?,`worker_class_name` = ?,`input_merger_class_name` = ?,`input` = ?,`output` = ?,`initial_delay` = ?,`interval_duration` = ?,`flex_duration` = ?,`run_attempt_count` = ?,`backoff_policy` = ?,`backoff_delay_duration` = ?,`last_enqueue_time` = ?,`minimum_retention_duration` = ?,`schedule_requested_at` = ?,`run_in_foreground` = ?,`out_of_quota_policy` = ?,`period_count` = ?,`generation` = ?,`required_network_type` = ?,`requires_charging` = ?,`requires_device_idle` = ?,`requires_battery_not_low` = ?,`requires_storage_not_low` = ?,`trigger_content_update_delay` = ?,`trigger_max_content_delay` = ?,`content_uri_triggers` = ? WHERE `id` = ?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    public class g extends p207n1.u {
        public g(t tVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // p207n1.u
        public final String c() {
            return "DELETE FROM workspec WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    public class h extends p207n1.u {
        public h(t tVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // p207n1.u
        public final String c() {
            return "UPDATE workspec SET state=? WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    public class i extends p207n1.u {
        public i(t tVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // p207n1.u
        public final String c() {
            return "UPDATE workspec SET period_count=period_count+1 WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    public class j extends p207n1.u {
        public j(t tVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // p207n1.u
        public final String c() {
            return "UPDATE workspec SET output=? WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    public class k extends p207n1.u {
        public k(t tVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // p207n1.u
        public final String c() {
            return "UPDATE workspec SET last_enqueue_time=? WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    public class l extends p207n1.u {
        public l(t tVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // p207n1.u
        public final String c() {
            return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    public class m extends p207n1.u {
        public m(t tVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // p207n1.u
        public final String c() {
            return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
        }
    }

    public t(RoomDatabase roomDatabase) {
        this.f8471a = roomDatabase;
        this.f8472b = new e(this, roomDatabase);
        new f(this, roomDatabase);
        this.f8473c = new g(this, roomDatabase);
        this.f8474d = new h(this, roomDatabase);
        this.f8475e = new i(this, roomDatabase);
        this.f8476f = new j(this, roomDatabase);
        this.f8477g = new k(this, roomDatabase);
        this.f8478h = new l(this, roomDatabase);
        this.f8479i = new m(this, roomDatabase);
        this.f8480j = new a(this, roomDatabase);
        this.f8481k = new b(this, roomDatabase);
        new c(this, roomDatabase);
        new d(this, roomDatabase);
    }

    @Override // V1.s
    public final void a(String str) {
        RoomDatabase roomDatabase = this.f8471a;
        roomDatabase.b();
        g gVar = this.f8473c;
        p287s1.k kVarA = gVar.a();
        if (str == null) {
            kVarA.A0(1);
        } else {
            kVarA.A(1, str);
        }
        roomDatabase.c();
        try {
            kVarA.G();
            roomDatabase.o();
        } finally {
            roomDatabase.f();
            gVar.d(kVarA);
        }
    }

    @Override // V1.s
    public final ArrayList b() throws Throwable {
        p207n1.r rVar;
        p207n1.r rVarC = p207n1.r.c(1, "SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?");
        rVarC.X(1, MlKitException.CODE_SCANNER_UNAVAILABLE);
        RoomDatabase roomDatabase = this.f8471a;
        roomDatabase.b();
        Cursor cursorA = p239p1.b.a(roomDatabase, rVarC);
        try {
            int iA = p239p1.a.a(cursorA, "id");
            int iA2 = p239p1.a.a(cursorA, "state");
            int iA3 = p239p1.a.a(cursorA, "worker_class_name");
            int iA4 = p239p1.a.a(cursorA, "input_merger_class_name");
            int iA5 = p239p1.a.a(cursorA, "input");
            int iA6 = p239p1.a.a(cursorA, "output");
            int iA7 = p239p1.a.a(cursorA, "initial_delay");
            int iA8 = p239p1.a.a(cursorA, "interval_duration");
            int iA9 = p239p1.a.a(cursorA, "flex_duration");
            int iA10 = p239p1.a.a(cursorA, "run_attempt_count");
            int iA11 = p239p1.a.a(cursorA, "backoff_policy");
            int iA12 = p239p1.a.a(cursorA, "backoff_delay_duration");
            int iA13 = p239p1.a.a(cursorA, "last_enqueue_time");
            int iA14 = p239p1.a.a(cursorA, "minimum_retention_duration");
            rVar = rVarC;
            try {
                int iA15 = p239p1.a.a(cursorA, "schedule_requested_at");
                int iA16 = p239p1.a.a(cursorA, "run_in_foreground");
                int iA17 = p239p1.a.a(cursorA, "out_of_quota_policy");
                int iA18 = p239p1.a.a(cursorA, "period_count");
                int iA19 = p239p1.a.a(cursorA, "generation");
                int iA20 = p239p1.a.a(cursorA, "required_network_type");
                int iA21 = p239p1.a.a(cursorA, "requires_charging");
                int iA22 = p239p1.a.a(cursorA, "requires_device_idle");
                int iA23 = p239p1.a.a(cursorA, "requires_battery_not_low");
                int iA24 = p239p1.a.a(cursorA, "requires_storage_not_low");
                int iA25 = p239p1.a.a(cursorA, "trigger_content_update_delay");
                int iA26 = p239p1.a.a(cursorA, "trigger_max_content_delay");
                int iA27 = p239p1.a.a(cursorA, "content_uri_triggers");
                int i10 = iA14;
                ArrayList arrayList = new ArrayList(cursorA.getCount());
                while (cursorA.moveToNext()) {
                    byte[] blob = null;
                    String string = cursorA.isNull(iA) ? null : cursorA.getString(iA);
                    WorkInfo$State workInfo$StateE = y.e(cursorA.getInt(iA2));
                    String string2 = cursorA.isNull(iA3) ? null : cursorA.getString(iA3);
                    String string3 = cursorA.isNull(iA4) ? null : cursorA.getString(iA4);
                    androidx.work.d dVarA = androidx.work.d.a(cursorA.isNull(iA5) ? null : cursorA.getBlob(iA5));
                    androidx.work.d dVarA2 = androidx.work.d.a(cursorA.isNull(iA6) ? null : cursorA.getBlob(iA6));
                    long j10 = cursorA.getLong(iA7);
                    long j11 = cursorA.getLong(iA8);
                    long j12 = cursorA.getLong(iA9);
                    int i11 = cursorA.getInt(iA10);
                    BackoffPolicy backoffPolicyB = y.b(cursorA.getInt(iA11));
                    long j13 = cursorA.getLong(iA12);
                    long j14 = cursorA.getLong(iA13);
                    int i12 = i10;
                    long j15 = cursorA.getLong(i12);
                    int i13 = iA;
                    int i14 = iA15;
                    long j16 = cursorA.getLong(i14);
                    iA15 = i14;
                    iA16 = iA16;
                    boolean z10 = cursorA.getInt(iA16) != 0;
                    OutOfQuotaPolicy outOfQuotaPolicyD = y.d(cursorA.getInt(iA17));
                    iA17 = iA17;
                    int i15 = iA18;
                    int i16 = cursorA.getInt(i15);
                    iA18 = i15;
                    int i17 = iA19;
                    int i18 = cursorA.getInt(i17);
                    iA19 = i17;
                    int i19 = iA20;
                    NetworkType networkTypeC = y.c(cursorA.getInt(i19));
                    iA20 = i19;
                    iA21 = iA21;
                    boolean z11 = cursorA.getInt(iA21) != 0;
                    boolean z12 = cursorA.getInt(iA22) != 0;
                    boolean z13 = cursorA.getInt(iA23) != 0;
                    boolean z14 = cursorA.getInt(iA24) != 0;
                    long j17 = cursorA.getLong(iA25);
                    iA25 = iA25;
                    int i20 = iA26;
                    long j18 = cursorA.getLong(i20);
                    iA26 = i20;
                    int i21 = iA27;
                    if (!cursorA.isNull(i21)) {
                        blob = cursorA.getBlob(i21);
                    }
                    iA27 = i21;
                    arrayList.add(new r(string, workInfo$StateE, string2, string3, dVarA, dVarA2, j10, j11, j12, new androidx.work.c(networkTypeC, z11, z12, z13, z14, j17, j18, y.a(blob)), i11, backoffPolicyB, j13, j14, j15, j16, z10, outOfQuotaPolicyD, i16, i18));
                    iA = i13;
                    i10 = i12;
                }
                cursorA.close();
                rVar.e();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorA.close();
                rVar.e();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            rVar = rVarC;
        }
    }

    @Override // V1.s
    public final void c(String str) {
        RoomDatabase roomDatabase = this.f8471a;
        roomDatabase.b();
        i iVar = this.f8475e;
        p287s1.k kVarA = iVar.a();
        if (str == null) {
            kVarA.A0(1);
        } else {
            kVarA.A(1, str);
        }
        roomDatabase.c();
        try {
            kVarA.G();
            roomDatabase.o();
        } finally {
            roomDatabase.f();
            iVar.d(kVarA);
        }
    }

    @Override // V1.s
    public final int d(long j10, String str) {
        RoomDatabase roomDatabase = this.f8471a;
        roomDatabase.b();
        a aVar = this.f8480j;
        p287s1.k kVarA = aVar.a();
        kVarA.X(1, j10);
        if (str == null) {
            kVarA.A0(2);
        } else {
            kVarA.A(2, str);
        }
        roomDatabase.c();
        try {
            int iG = kVarA.G();
            roomDatabase.o();
            return iG;
        } finally {
            roomDatabase.f();
            aVar.d(kVarA);
        }
    }

    @Override // V1.s
    public final ArrayList e(String str) {
        p207n1.r rVarC = p207n1.r.c(1, "SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        if (str == null) {
            rVarC.A0(1);
        } else {
            rVarC.A(1, str);
        }
        RoomDatabase roomDatabase = this.f8471a;
        roomDatabase.b();
        Cursor cursorA = p239p1.b.a(roomDatabase, rVarC);
        try {
            ArrayList arrayList = new ArrayList(cursorA.getCount());
            while (cursorA.moveToNext()) {
                arrayList.add(new r.b(cursorA.isNull(0) ? null : cursorA.getString(0), y.e(cursorA.getInt(1))));
            }
            return arrayList;
        } finally {
            cursorA.close();
            rVarC.e();
        }
    }

    @Override // V1.s
    public final ArrayList f(long j10) throws Throwable {
        p207n1.r rVar;
        p207n1.r rVarC = p207n1.r.c(1, "SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC");
        rVarC.X(1, j10);
        RoomDatabase roomDatabase = this.f8471a;
        roomDatabase.b();
        Cursor cursorA = p239p1.b.a(roomDatabase, rVarC);
        try {
            int iA = p239p1.a.a(cursorA, "id");
            int iA2 = p239p1.a.a(cursorA, "state");
            int iA3 = p239p1.a.a(cursorA, "worker_class_name");
            int iA4 = p239p1.a.a(cursorA, "input_merger_class_name");
            int iA5 = p239p1.a.a(cursorA, "input");
            int iA6 = p239p1.a.a(cursorA, "output");
            int iA7 = p239p1.a.a(cursorA, "initial_delay");
            int iA8 = p239p1.a.a(cursorA, "interval_duration");
            int iA9 = p239p1.a.a(cursorA, "flex_duration");
            int iA10 = p239p1.a.a(cursorA, "run_attempt_count");
            int iA11 = p239p1.a.a(cursorA, "backoff_policy");
            int iA12 = p239p1.a.a(cursorA, "backoff_delay_duration");
            int iA13 = p239p1.a.a(cursorA, "last_enqueue_time");
            int iA14 = p239p1.a.a(cursorA, "minimum_retention_duration");
            rVar = rVarC;
            try {
                int iA15 = p239p1.a.a(cursorA, "schedule_requested_at");
                int iA16 = p239p1.a.a(cursorA, "run_in_foreground");
                int iA17 = p239p1.a.a(cursorA, "out_of_quota_policy");
                int iA18 = p239p1.a.a(cursorA, "period_count");
                int iA19 = p239p1.a.a(cursorA, "generation");
                int iA20 = p239p1.a.a(cursorA, "required_network_type");
                int iA21 = p239p1.a.a(cursorA, "requires_charging");
                int iA22 = p239p1.a.a(cursorA, "requires_device_idle");
                int iA23 = p239p1.a.a(cursorA, "requires_battery_not_low");
                int iA24 = p239p1.a.a(cursorA, "requires_storage_not_low");
                int iA25 = p239p1.a.a(cursorA, "trigger_content_update_delay");
                int iA26 = p239p1.a.a(cursorA, "trigger_max_content_delay");
                int iA27 = p239p1.a.a(cursorA, "content_uri_triggers");
                int i10 = iA14;
                ArrayList arrayList = new ArrayList(cursorA.getCount());
                while (cursorA.moveToNext()) {
                    byte[] blob = null;
                    String string = cursorA.isNull(iA) ? null : cursorA.getString(iA);
                    WorkInfo$State workInfo$StateE = y.e(cursorA.getInt(iA2));
                    String string2 = cursorA.isNull(iA3) ? null : cursorA.getString(iA3);
                    String string3 = cursorA.isNull(iA4) ? null : cursorA.getString(iA4);
                    androidx.work.d dVarA = androidx.work.d.a(cursorA.isNull(iA5) ? null : cursorA.getBlob(iA5));
                    androidx.work.d dVarA2 = androidx.work.d.a(cursorA.isNull(iA6) ? null : cursorA.getBlob(iA6));
                    long j11 = cursorA.getLong(iA7);
                    long j12 = cursorA.getLong(iA8);
                    long j13 = cursorA.getLong(iA9);
                    int i11 = cursorA.getInt(iA10);
                    BackoffPolicy backoffPolicyB = y.b(cursorA.getInt(iA11));
                    long j14 = cursorA.getLong(iA12);
                    long j15 = cursorA.getLong(iA13);
                    int i12 = i10;
                    long j16 = cursorA.getLong(i12);
                    int i13 = iA;
                    int i14 = iA15;
                    long j17 = cursorA.getLong(i14);
                    iA15 = i14;
                    int i15 = iA16;
                    int i16 = cursorA.getInt(i15);
                    iA16 = i15;
                    int i17 = iA17;
                    boolean z10 = i16 != 0;
                    OutOfQuotaPolicy outOfQuotaPolicyD = y.d(cursorA.getInt(i17));
                    iA17 = i17;
                    int i18 = iA18;
                    int i19 = cursorA.getInt(i18);
                    iA18 = i18;
                    int i20 = iA19;
                    int i21 = cursorA.getInt(i20);
                    iA19 = i20;
                    int i22 = iA20;
                    NetworkType networkTypeC = y.c(cursorA.getInt(i22));
                    iA20 = i22;
                    iA21 = iA21;
                    boolean z11 = cursorA.getInt(iA21) != 0;
                    boolean z12 = cursorA.getInt(iA22) != 0;
                    boolean z13 = cursorA.getInt(iA23) != 0;
                    boolean z14 = cursorA.getInt(iA24) != 0;
                    long j18 = cursorA.getLong(iA25);
                    iA25 = iA25;
                    int i23 = iA26;
                    long j19 = cursorA.getLong(i23);
                    iA26 = i23;
                    int i24 = iA27;
                    if (!cursorA.isNull(i24)) {
                        blob = cursorA.getBlob(i24);
                    }
                    iA27 = i24;
                    arrayList.add(new r(string, workInfo$StateE, string2, string3, dVarA, dVarA2, j11, j12, j13, new androidx.work.c(networkTypeC, z11, z12, z13, z14, j18, j19, y.a(blob)), i11, backoffPolicyB, j14, j15, j16, j17, z10, outOfQuotaPolicyD, i19, i21));
                    iA = i13;
                    i10 = i12;
                }
                cursorA.close();
                rVar.e();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorA.close();
                rVar.e();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            rVar = rVarC;
        }
    }

    @Override // V1.s
    public final ArrayList g(int i10) throws Throwable {
        p207n1.r rVar;
        p207n1.r rVarC = p207n1.r.c(1, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND state NOT IN (2, 3, 5))");
        rVarC.X(1, i10);
        RoomDatabase roomDatabase = this.f8471a;
        roomDatabase.b();
        Cursor cursorA = p239p1.b.a(roomDatabase, rVarC);
        try {
            int iA = p239p1.a.a(cursorA, "id");
            int iA2 = p239p1.a.a(cursorA, "state");
            int iA3 = p239p1.a.a(cursorA, "worker_class_name");
            int iA4 = p239p1.a.a(cursorA, "input_merger_class_name");
            int iA5 = p239p1.a.a(cursorA, "input");
            int iA6 = p239p1.a.a(cursorA, "output");
            int iA7 = p239p1.a.a(cursorA, "initial_delay");
            int iA8 = p239p1.a.a(cursorA, "interval_duration");
            int iA9 = p239p1.a.a(cursorA, "flex_duration");
            int iA10 = p239p1.a.a(cursorA, "run_attempt_count");
            int iA11 = p239p1.a.a(cursorA, "backoff_policy");
            int iA12 = p239p1.a.a(cursorA, "backoff_delay_duration");
            int iA13 = p239p1.a.a(cursorA, "last_enqueue_time");
            int iA14 = p239p1.a.a(cursorA, "minimum_retention_duration");
            rVar = rVarC;
            try {
                int iA15 = p239p1.a.a(cursorA, "schedule_requested_at");
                int iA16 = p239p1.a.a(cursorA, "run_in_foreground");
                int iA17 = p239p1.a.a(cursorA, "out_of_quota_policy");
                int iA18 = p239p1.a.a(cursorA, "period_count");
                int iA19 = p239p1.a.a(cursorA, "generation");
                int iA20 = p239p1.a.a(cursorA, "required_network_type");
                int iA21 = p239p1.a.a(cursorA, "requires_charging");
                int iA22 = p239p1.a.a(cursorA, "requires_device_idle");
                int iA23 = p239p1.a.a(cursorA, "requires_battery_not_low");
                int iA24 = p239p1.a.a(cursorA, "requires_storage_not_low");
                int iA25 = p239p1.a.a(cursorA, "trigger_content_update_delay");
                int iA26 = p239p1.a.a(cursorA, "trigger_max_content_delay");
                int iA27 = p239p1.a.a(cursorA, "content_uri_triggers");
                int i11 = iA14;
                ArrayList arrayList = new ArrayList(cursorA.getCount());
                while (cursorA.moveToNext()) {
                    byte[] blob = null;
                    String string = cursorA.isNull(iA) ? null : cursorA.getString(iA);
                    WorkInfo$State workInfo$StateE = y.e(cursorA.getInt(iA2));
                    String string2 = cursorA.isNull(iA3) ? null : cursorA.getString(iA3);
                    String string3 = cursorA.isNull(iA4) ? null : cursorA.getString(iA4);
                    androidx.work.d dVarA = androidx.work.d.a(cursorA.isNull(iA5) ? null : cursorA.getBlob(iA5));
                    androidx.work.d dVarA2 = androidx.work.d.a(cursorA.isNull(iA6) ? null : cursorA.getBlob(iA6));
                    long j10 = cursorA.getLong(iA7);
                    long j11 = cursorA.getLong(iA8);
                    long j12 = cursorA.getLong(iA9);
                    int i12 = cursorA.getInt(iA10);
                    BackoffPolicy backoffPolicyB = y.b(cursorA.getInt(iA11));
                    long j13 = cursorA.getLong(iA12);
                    long j14 = cursorA.getLong(iA13);
                    int i13 = i11;
                    long j15 = cursorA.getLong(i13);
                    int i14 = iA;
                    int i15 = iA15;
                    long j16 = cursorA.getLong(i15);
                    iA15 = i15;
                    iA16 = iA16;
                    boolean z10 = cursorA.getInt(iA16) != 0;
                    OutOfQuotaPolicy outOfQuotaPolicyD = y.d(cursorA.getInt(iA17));
                    iA17 = iA17;
                    int i16 = iA18;
                    int i17 = cursorA.getInt(i16);
                    iA18 = i16;
                    int i18 = iA19;
                    int i19 = cursorA.getInt(i18);
                    iA19 = i18;
                    int i20 = iA20;
                    NetworkType networkTypeC = y.c(cursorA.getInt(i20));
                    iA20 = i20;
                    iA21 = iA21;
                    boolean z11 = cursorA.getInt(iA21) != 0;
                    boolean z12 = cursorA.getInt(iA22) != 0;
                    boolean z13 = cursorA.getInt(iA23) != 0;
                    boolean z14 = cursorA.getInt(iA24) != 0;
                    long j17 = cursorA.getLong(iA25);
                    iA25 = iA25;
                    int i21 = iA26;
                    long j18 = cursorA.getLong(i21);
                    iA26 = i21;
                    int i22 = iA27;
                    if (!cursorA.isNull(i22)) {
                        blob = cursorA.getBlob(i22);
                    }
                    iA27 = i22;
                    arrayList.add(new r(string, workInfo$StateE, string2, string3, dVarA, dVarA2, j10, j11, j12, new androidx.work.c(networkTypeC, z11, z12, z13, z14, j17, j18, y.a(blob)), i12, backoffPolicyB, j13, j14, j15, j16, z10, outOfQuotaPolicyD, i17, i19));
                    iA = i14;
                    i11 = i13;
                }
                cursorA.close();
                rVar.e();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorA.close();
                rVar.e();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            rVar = rVarC;
        }
    }

    @Override // V1.s
    public final void h(r rVar) {
        RoomDatabase roomDatabase = this.f8471a;
        roomDatabase.b();
        roomDatabase.c();
        try {
            this.f8472b.f(rVar);
            roomDatabase.o();
        } finally {
            roomDatabase.f();
        }
    }

    @Override // V1.s
    public final ArrayList i() throws Throwable {
        p207n1.r rVar;
        p207n1.r rVarC = p207n1.r.c(0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1");
        RoomDatabase roomDatabase = this.f8471a;
        roomDatabase.b();
        Cursor cursorA = p239p1.b.a(roomDatabase, rVarC);
        try {
            int iA = p239p1.a.a(cursorA, "id");
            int iA2 = p239p1.a.a(cursorA, "state");
            int iA3 = p239p1.a.a(cursorA, "worker_class_name");
            int iA4 = p239p1.a.a(cursorA, "input_merger_class_name");
            int iA5 = p239p1.a.a(cursorA, "input");
            int iA6 = p239p1.a.a(cursorA, "output");
            int iA7 = p239p1.a.a(cursorA, "initial_delay");
            int iA8 = p239p1.a.a(cursorA, "interval_duration");
            int iA9 = p239p1.a.a(cursorA, "flex_duration");
            int iA10 = p239p1.a.a(cursorA, "run_attempt_count");
            int iA11 = p239p1.a.a(cursorA, "backoff_policy");
            int iA12 = p239p1.a.a(cursorA, "backoff_delay_duration");
            int iA13 = p239p1.a.a(cursorA, "last_enqueue_time");
            int iA14 = p239p1.a.a(cursorA, "minimum_retention_duration");
            rVar = rVarC;
            try {
                int iA15 = p239p1.a.a(cursorA, "schedule_requested_at");
                int iA16 = p239p1.a.a(cursorA, "run_in_foreground");
                int iA17 = p239p1.a.a(cursorA, "out_of_quota_policy");
                int iA18 = p239p1.a.a(cursorA, "period_count");
                int iA19 = p239p1.a.a(cursorA, "generation");
                int iA20 = p239p1.a.a(cursorA, "required_network_type");
                int iA21 = p239p1.a.a(cursorA, "requires_charging");
                int iA22 = p239p1.a.a(cursorA, "requires_device_idle");
                int iA23 = p239p1.a.a(cursorA, "requires_battery_not_low");
                int iA24 = p239p1.a.a(cursorA, "requires_storage_not_low");
                int iA25 = p239p1.a.a(cursorA, "trigger_content_update_delay");
                int iA26 = p239p1.a.a(cursorA, "trigger_max_content_delay");
                int iA27 = p239p1.a.a(cursorA, "content_uri_triggers");
                int i10 = iA14;
                ArrayList arrayList = new ArrayList(cursorA.getCount());
                while (cursorA.moveToNext()) {
                    byte[] blob = null;
                    String string = cursorA.isNull(iA) ? null : cursorA.getString(iA);
                    WorkInfo$State workInfo$StateE = y.e(cursorA.getInt(iA2));
                    String string2 = cursorA.isNull(iA3) ? null : cursorA.getString(iA3);
                    String string3 = cursorA.isNull(iA4) ? null : cursorA.getString(iA4);
                    androidx.work.d dVarA = androidx.work.d.a(cursorA.isNull(iA5) ? null : cursorA.getBlob(iA5));
                    androidx.work.d dVarA2 = androidx.work.d.a(cursorA.isNull(iA6) ? null : cursorA.getBlob(iA6));
                    long j10 = cursorA.getLong(iA7);
                    long j11 = cursorA.getLong(iA8);
                    long j12 = cursorA.getLong(iA9);
                    int i11 = cursorA.getInt(iA10);
                    BackoffPolicy backoffPolicyB = y.b(cursorA.getInt(iA11));
                    long j13 = cursorA.getLong(iA12);
                    long j14 = cursorA.getLong(iA13);
                    int i12 = i10;
                    long j15 = cursorA.getLong(i12);
                    int i13 = iA;
                    int i14 = iA15;
                    long j16 = cursorA.getLong(i14);
                    iA15 = i14;
                    iA16 = iA16;
                    boolean z10 = cursorA.getInt(iA16) != 0;
                    OutOfQuotaPolicy outOfQuotaPolicyD = y.d(cursorA.getInt(iA17));
                    iA17 = iA17;
                    int i15 = iA18;
                    int i16 = cursorA.getInt(i15);
                    iA18 = i15;
                    int i17 = iA19;
                    int i18 = cursorA.getInt(i17);
                    iA19 = i17;
                    int i19 = iA20;
                    NetworkType networkTypeC = y.c(cursorA.getInt(i19));
                    iA20 = i19;
                    iA21 = iA21;
                    boolean z11 = cursorA.getInt(iA21) != 0;
                    boolean z12 = cursorA.getInt(iA22) != 0;
                    boolean z13 = cursorA.getInt(iA23) != 0;
                    boolean z14 = cursorA.getInt(iA24) != 0;
                    long j17 = cursorA.getLong(iA25);
                    iA25 = iA25;
                    int i20 = iA26;
                    long j18 = cursorA.getLong(i20);
                    iA26 = i20;
                    int i21 = iA27;
                    if (!cursorA.isNull(i21)) {
                        blob = cursorA.getBlob(i21);
                    }
                    iA27 = i21;
                    arrayList.add(new r(string, workInfo$StateE, string2, string3, dVarA, dVarA2, j10, j11, j12, new androidx.work.c(networkTypeC, z11, z12, z13, z14, j17, j18, y.a(blob)), i11, backoffPolicyB, j13, j14, j15, j16, z10, outOfQuotaPolicyD, i16, i18));
                    iA = i13;
                    i10 = i12;
                }
                cursorA.close();
                rVar.e();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorA.close();
                rVar.e();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            rVar = rVarC;
        }
    }

    @Override // V1.s
    public final void j(String str, androidx.work.d dVar) throws Throwable {
        RoomDatabase roomDatabase = this.f8471a;
        roomDatabase.b();
        j jVar = this.f8476f;
        p287s1.k kVarA = jVar.a();
        byte[] bArrC = androidx.work.d.c(dVar);
        if (bArrC == null) {
            kVarA.A0(1);
        } else {
            kVarA.a0(1, bArrC);
        }
        if (str == null) {
            kVarA.A0(2);
        } else {
            kVarA.A(2, str);
        }
        roomDatabase.c();
        try {
            kVarA.G();
            roomDatabase.o();
        } finally {
            roomDatabase.f();
            jVar.d(kVarA);
        }
    }

    @Override // V1.s
    public final void k(long j10, String str) {
        RoomDatabase roomDatabase = this.f8471a;
        roomDatabase.b();
        k kVar = this.f8477g;
        p287s1.k kVarA = kVar.a();
        kVarA.X(1, j10);
        if (str == null) {
            kVarA.A0(2);
        } else {
            kVarA.A(2, str);
        }
        roomDatabase.c();
        try {
            kVarA.G();
            roomDatabase.o();
        } finally {
            roomDatabase.f();
            kVar.d(kVarA);
        }
    }

    @Override // V1.s
    public final int l(String str, WorkInfo$State workInfo$State) {
        RoomDatabase roomDatabase = this.f8471a;
        roomDatabase.b();
        h hVar = this.f8474d;
        p287s1.k kVarA = hVar.a();
        kVarA.X(1, y.f(workInfo$State));
        if (str == null) {
            kVarA.A0(2);
        } else {
            kVarA.A(2, str);
        }
        roomDatabase.c();
        try {
            int iG = kVarA.G();
            roomDatabase.o();
            return iG;
        } finally {
            roomDatabase.f();
            hVar.d(kVarA);
        }
    }

    @Override // V1.s
    public final ArrayList m() throws Throwable {
        p207n1.r rVar;
        p207n1.r rVarC = p207n1.r.c(0, "SELECT * FROM workspec WHERE state=1");
        RoomDatabase roomDatabase = this.f8471a;
        roomDatabase.b();
        Cursor cursorA = p239p1.b.a(roomDatabase, rVarC);
        try {
            int iA = p239p1.a.a(cursorA, "id");
            int iA2 = p239p1.a.a(cursorA, "state");
            int iA3 = p239p1.a.a(cursorA, "worker_class_name");
            int iA4 = p239p1.a.a(cursorA, "input_merger_class_name");
            int iA5 = p239p1.a.a(cursorA, "input");
            int iA6 = p239p1.a.a(cursorA, "output");
            int iA7 = p239p1.a.a(cursorA, "initial_delay");
            int iA8 = p239p1.a.a(cursorA, "interval_duration");
            int iA9 = p239p1.a.a(cursorA, "flex_duration");
            int iA10 = p239p1.a.a(cursorA, "run_attempt_count");
            int iA11 = p239p1.a.a(cursorA, "backoff_policy");
            int iA12 = p239p1.a.a(cursorA, "backoff_delay_duration");
            int iA13 = p239p1.a.a(cursorA, "last_enqueue_time");
            int iA14 = p239p1.a.a(cursorA, "minimum_retention_duration");
            rVar = rVarC;
            try {
                int iA15 = p239p1.a.a(cursorA, "schedule_requested_at");
                int iA16 = p239p1.a.a(cursorA, "run_in_foreground");
                int iA17 = p239p1.a.a(cursorA, "out_of_quota_policy");
                int iA18 = p239p1.a.a(cursorA, "period_count");
                int iA19 = p239p1.a.a(cursorA, "generation");
                int iA20 = p239p1.a.a(cursorA, "required_network_type");
                int iA21 = p239p1.a.a(cursorA, "requires_charging");
                int iA22 = p239p1.a.a(cursorA, "requires_device_idle");
                int iA23 = p239p1.a.a(cursorA, "requires_battery_not_low");
                int iA24 = p239p1.a.a(cursorA, "requires_storage_not_low");
                int iA25 = p239p1.a.a(cursorA, "trigger_content_update_delay");
                int iA26 = p239p1.a.a(cursorA, "trigger_max_content_delay");
                int iA27 = p239p1.a.a(cursorA, "content_uri_triggers");
                int i10 = iA14;
                ArrayList arrayList = new ArrayList(cursorA.getCount());
                while (cursorA.moveToNext()) {
                    byte[] blob = null;
                    String string = cursorA.isNull(iA) ? null : cursorA.getString(iA);
                    WorkInfo$State workInfo$StateE = y.e(cursorA.getInt(iA2));
                    String string2 = cursorA.isNull(iA3) ? null : cursorA.getString(iA3);
                    String string3 = cursorA.isNull(iA4) ? null : cursorA.getString(iA4);
                    androidx.work.d dVarA = androidx.work.d.a(cursorA.isNull(iA5) ? null : cursorA.getBlob(iA5));
                    androidx.work.d dVarA2 = androidx.work.d.a(cursorA.isNull(iA6) ? null : cursorA.getBlob(iA6));
                    long j10 = cursorA.getLong(iA7);
                    long j11 = cursorA.getLong(iA8);
                    long j12 = cursorA.getLong(iA9);
                    int i11 = cursorA.getInt(iA10);
                    BackoffPolicy backoffPolicyB = y.b(cursorA.getInt(iA11));
                    long j13 = cursorA.getLong(iA12);
                    long j14 = cursorA.getLong(iA13);
                    int i12 = i10;
                    long j15 = cursorA.getLong(i12);
                    int i13 = iA;
                    int i14 = iA15;
                    long j16 = cursorA.getLong(i14);
                    iA15 = i14;
                    iA16 = iA16;
                    boolean z10 = cursorA.getInt(iA16) != 0;
                    OutOfQuotaPolicy outOfQuotaPolicyD = y.d(cursorA.getInt(iA17));
                    iA17 = iA17;
                    int i15 = iA18;
                    int i16 = cursorA.getInt(i15);
                    iA18 = i15;
                    int i17 = iA19;
                    int i18 = cursorA.getInt(i17);
                    iA19 = i17;
                    int i19 = iA20;
                    NetworkType networkTypeC = y.c(cursorA.getInt(i19));
                    iA20 = i19;
                    iA21 = iA21;
                    boolean z11 = cursorA.getInt(iA21) != 0;
                    boolean z12 = cursorA.getInt(iA22) != 0;
                    boolean z13 = cursorA.getInt(iA23) != 0;
                    boolean z14 = cursorA.getInt(iA24) != 0;
                    long j17 = cursorA.getLong(iA25);
                    iA25 = iA25;
                    int i20 = iA26;
                    long j18 = cursorA.getLong(i20);
                    iA26 = i20;
                    int i21 = iA27;
                    if (!cursorA.isNull(i21)) {
                        blob = cursorA.getBlob(i21);
                    }
                    iA27 = i21;
                    arrayList.add(new r(string, workInfo$StateE, string2, string3, dVarA, dVarA2, j10, j11, j12, new androidx.work.c(networkTypeC, z11, z12, z13, z14, j17, j18, y.a(blob)), i11, backoffPolicyB, j13, j14, j15, j16, z10, outOfQuotaPolicyD, i16, i18));
                    iA = i13;
                    i10 = i12;
                }
                cursorA.close();
                rVar.e();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorA.close();
                rVar.e();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            rVar = rVarC;
        }
    }

    @Override // V1.s
    public final boolean n() {
        boolean z10 = false;
        p207n1.r rVarC = p207n1.r.c(0, "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1");
        RoomDatabase roomDatabase = this.f8471a;
        roomDatabase.b();
        Cursor cursorA = p239p1.b.a(roomDatabase, rVarC);
        try {
            if (cursorA.moveToFirst() && cursorA.getInt(0) != 0) {
                z10 = true;
            }
            return z10;
        } finally {
            cursorA.close();
            rVarC.e();
        }
    }

    @Override // V1.s
    public final ArrayList o(String str) {
        p207n1.r rVarC = p207n1.r.c(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        if (str == null) {
            rVarC.A0(1);
        } else {
            rVarC.A(1, str);
        }
        RoomDatabase roomDatabase = this.f8471a;
        roomDatabase.b();
        Cursor cursorA = p239p1.b.a(roomDatabase, rVarC);
        try {
            ArrayList arrayList = new ArrayList(cursorA.getCount());
            while (cursorA.moveToNext()) {
                arrayList.add(cursorA.isNull(0) ? null : cursorA.getString(0));
            }
            return arrayList;
        } finally {
            cursorA.close();
            rVarC.e();
        }
    }

    @Override // V1.s
    public final WorkInfo$State p(String str) {
        p207n1.r rVarC = p207n1.r.c(1, "SELECT state FROM workspec WHERE id=?");
        if (str == null) {
            rVarC.A0(1);
        } else {
            rVarC.A(1, str);
        }
        RoomDatabase roomDatabase = this.f8471a;
        roomDatabase.b();
        Cursor cursorA = p239p1.b.a(roomDatabase, rVarC);
        try {
            WorkInfo$State workInfo$StateE = null;
            if (cursorA.moveToFirst()) {
                Integer numValueOf = cursorA.isNull(0) ? null : Integer.valueOf(cursorA.getInt(0));
                if (numValueOf != null) {
                    int i10 = y.f8486a;
                    workInfo$StateE = y.e(numValueOf.intValue());
                }
            }
            return workInfo$StateE;
        } finally {
            cursorA.close();
            rVarC.e();
        }
    }

    @Override // V1.s
    public final r q(String str) throws Throwable {
        p207n1.r rVar;
        p207n1.r rVarC = p207n1.r.c(1, "SELECT * FROM workspec WHERE id=?");
        if (str == null) {
            rVarC.A0(1);
        } else {
            rVarC.A(1, str);
        }
        RoomDatabase roomDatabase = this.f8471a;
        roomDatabase.b();
        Cursor cursorA = p239p1.b.a(roomDatabase, rVarC);
        try {
            int iA = p239p1.a.a(cursorA, "id");
            int iA2 = p239p1.a.a(cursorA, "state");
            int iA3 = p239p1.a.a(cursorA, "worker_class_name");
            int iA4 = p239p1.a.a(cursorA, "input_merger_class_name");
            int iA5 = p239p1.a.a(cursorA, "input");
            int iA6 = p239p1.a.a(cursorA, "output");
            int iA7 = p239p1.a.a(cursorA, "initial_delay");
            int iA8 = p239p1.a.a(cursorA, "interval_duration");
            int iA9 = p239p1.a.a(cursorA, "flex_duration");
            int iA10 = p239p1.a.a(cursorA, "run_attempt_count");
            int iA11 = p239p1.a.a(cursorA, "backoff_policy");
            int iA12 = p239p1.a.a(cursorA, "backoff_delay_duration");
            int iA13 = p239p1.a.a(cursorA, "last_enqueue_time");
            int iA14 = p239p1.a.a(cursorA, "minimum_retention_duration");
            rVar = rVarC;
            try {
                int iA15 = p239p1.a.a(cursorA, "schedule_requested_at");
                int iA16 = p239p1.a.a(cursorA, "run_in_foreground");
                int iA17 = p239p1.a.a(cursorA, "out_of_quota_policy");
                int iA18 = p239p1.a.a(cursorA, "period_count");
                int iA19 = p239p1.a.a(cursorA, "generation");
                int iA20 = p239p1.a.a(cursorA, "required_network_type");
                int iA21 = p239p1.a.a(cursorA, "requires_charging");
                int iA22 = p239p1.a.a(cursorA, "requires_device_idle");
                int iA23 = p239p1.a.a(cursorA, "requires_battery_not_low");
                int iA24 = p239p1.a.a(cursorA, "requires_storage_not_low");
                int iA25 = p239p1.a.a(cursorA, "trigger_content_update_delay");
                int iA26 = p239p1.a.a(cursorA, "trigger_max_content_delay");
                int iA27 = p239p1.a.a(cursorA, "content_uri_triggers");
                r rVar2 = null;
                byte[] blob = null;
                if (cursorA.moveToFirst()) {
                    String string = cursorA.isNull(iA) ? null : cursorA.getString(iA);
                    WorkInfo$State workInfo$StateE = y.e(cursorA.getInt(iA2));
                    String string2 = cursorA.isNull(iA3) ? null : cursorA.getString(iA3);
                    String string3 = cursorA.isNull(iA4) ? null : cursorA.getString(iA4);
                    androidx.work.d dVarA = androidx.work.d.a(cursorA.isNull(iA5) ? null : cursorA.getBlob(iA5));
                    androidx.work.d dVarA2 = androidx.work.d.a(cursorA.isNull(iA6) ? null : cursorA.getBlob(iA6));
                    long j10 = cursorA.getLong(iA7);
                    long j11 = cursorA.getLong(iA8);
                    long j12 = cursorA.getLong(iA9);
                    int i10 = cursorA.getInt(iA10);
                    BackoffPolicy backoffPolicyB = y.b(cursorA.getInt(iA11));
                    long j13 = cursorA.getLong(iA12);
                    long j14 = cursorA.getLong(iA13);
                    long j15 = cursorA.getLong(iA14);
                    long j16 = cursorA.getLong(iA15);
                    boolean z10 = cursorA.getInt(iA16) != 0;
                    OutOfQuotaPolicy outOfQuotaPolicyD = y.d(cursorA.getInt(iA17));
                    int i11 = cursorA.getInt(iA18);
                    int i12 = cursorA.getInt(iA19);
                    NetworkType networkTypeC = y.c(cursorA.getInt(iA20));
                    boolean z11 = cursorA.getInt(iA21) != 0;
                    boolean z12 = cursorA.getInt(iA22) != 0;
                    boolean z13 = cursorA.getInt(iA23) != 0;
                    boolean z14 = cursorA.getInt(iA24) != 0;
                    long j17 = cursorA.getLong(iA25);
                    long j18 = cursorA.getLong(iA26);
                    if (!cursorA.isNull(iA27)) {
                        blob = cursorA.getBlob(iA27);
                    }
                    rVar2 = new r(string, workInfo$StateE, string2, string3, dVarA, dVarA2, j10, j11, j12, new androidx.work.c(networkTypeC, z11, z12, z13, z14, j17, j18, y.a(blob)), i10, backoffPolicyB, j13, j14, j15, j16, z10, outOfQuotaPolicyD, i11, i12);
                }
                cursorA.close();
                rVar.e();
                return rVar2;
            } catch (Throwable th) {
                th = th;
                cursorA.close();
                rVar.e();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            rVar = rVarC;
        }
    }

    @Override // V1.s
    public final int r(String str) {
        RoomDatabase roomDatabase = this.f8471a;
        roomDatabase.b();
        m mVar = this.f8479i;
        p287s1.k kVarA = mVar.a();
        if (str == null) {
            kVarA.A0(1);
        } else {
            kVarA.A(1, str);
        }
        roomDatabase.c();
        try {
            int iG = kVarA.G();
            roomDatabase.o();
            return iG;
        } finally {
            roomDatabase.f();
            mVar.d(kVarA);
        }
    }

    @Override // V1.s
    public final ArrayList s(String str) {
        p207n1.r rVarC = p207n1.r.c(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)");
        if (str == null) {
            rVarC.A0(1);
        } else {
            rVarC.A(1, str);
        }
        RoomDatabase roomDatabase = this.f8471a;
        roomDatabase.b();
        Cursor cursorA = p239p1.b.a(roomDatabase, rVarC);
        try {
            ArrayList arrayList = new ArrayList(cursorA.getCount());
            while (cursorA.moveToNext()) {
                arrayList.add(cursorA.isNull(0) ? null : cursorA.getString(0));
            }
            return arrayList;
        } finally {
            cursorA.close();
            rVarC.e();
        }
    }

    @Override // V1.s
    public final ArrayList t(String str) {
        p207n1.r rVarC = p207n1.r.c(1, "SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)");
        if (str == null) {
            rVarC.A0(1);
        } else {
            rVarC.A(1, str);
        }
        RoomDatabase roomDatabase = this.f8471a;
        roomDatabase.b();
        Cursor cursorA = p239p1.b.a(roomDatabase, rVarC);
        try {
            ArrayList arrayList = new ArrayList(cursorA.getCount());
            while (cursorA.moveToNext()) {
                arrayList.add(androidx.work.d.a(cursorA.isNull(0) ? null : cursorA.getBlob(0)));
            }
            return arrayList;
        } finally {
            cursorA.close();
            rVarC.e();
        }
    }

    @Override // V1.s
    public final int u(String str) {
        RoomDatabase roomDatabase = this.f8471a;
        roomDatabase.b();
        l lVar = this.f8478h;
        p287s1.k kVarA = lVar.a();
        if (str == null) {
            kVarA.A0(1);
        } else {
            kVarA.A(1, str);
        }
        roomDatabase.c();
        try {
            int iG = kVarA.G();
            roomDatabase.o();
            return iG;
        } finally {
            roomDatabase.f();
            lVar.d(kVarA);
        }
    }

    @Override // V1.s
    public final int v() {
        RoomDatabase roomDatabase = this.f8471a;
        roomDatabase.b();
        b bVar = this.f8481k;
        p287s1.k kVarA = bVar.a();
        roomDatabase.c();
        try {
            int iG = kVarA.G();
            roomDatabase.o();
            return iG;
        } finally {
            roomDatabase.f();
            bVar.d(kVarA);
        }
    }
}
