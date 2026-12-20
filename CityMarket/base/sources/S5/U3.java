package S5;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.os.Binder;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.measurement.C1603d2;
import com.google.android.gms.internal.measurement.N8;
import com.google.android.gms.internal.measurement.P8;
import com.google.android.gms.internal.measurement.Q8;
import com.google.android.gms.internal.measurement.R8;
import com.google.android.gms.internal.measurement.zzhb;
import com.google.android.gms.internal.measurement.zzhc;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import p227o5.C3132i;
import p227o5.C3133j;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class U3 extends AbstractBinderC1212x2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p6 f7108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Boolean f7109f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f7110g;

    public U3(p6 p6Var, String str) {
        C3247p.h(p6Var);
        this.f7108e = p6Var;
        this.f7110g = null;
    }

    @Override // S5.InterfaceC1219y2
    public final void F(final E6 e10, final List list) {
        T3(e10);
        V3(new Runnable() { // from class: S5.R3
            @Override // java.lang.Runnable
            public final void run() {
                p6 p6Var = this.f7058a.f7108e;
                p6Var.W();
                p6Var.e().g();
                p6Var.m0();
                E6 e11 = e10;
                C3247p.h(e11);
                List<C1181t> list2 = list;
                C3247p.h(list2);
                String str = e11.f6838a;
                C3247p.e(str);
                if (p6.U(e11)) {
                    if (!e11.f6845h) {
                        p6Var.d0(e11);
                        return;
                    }
                    if (list2.isEmpty()) {
                        return;
                    }
                    com.google.android.gms.internal.measurement.G6 g10 = p6Var.f7507c;
                    p6.V(g10);
                    g10.W();
                    boolean zQ = p6Var.f0().q(null, C1198v2.f7699S0);
                    try {
                        for (C1181t c1181t : list2) {
                            if (zQ) {
                                p6Var.f7515k.b(c1181t.f7623c, str, c1181t.f7621a, c1181t.f7622b);
                            } else {
                                com.google.android.gms.internal.measurement.G6 g11 = p6Var.f7507c;
                                p6.V(g11);
                                g11.R(str, c1181t.f7621a, c1181t.f7622b, c1181t.f7623c, c1181t.f7624d);
                            }
                        }
                        com.google.android.gms.internal.measurement.G6 g12 = p6Var.f7507c;
                        p6.V(g12);
                        g12.X();
                    } finally {
                        com.google.android.gms.internal.measurement.G6 g13 = p6Var.f7507c;
                        p6.V(g13);
                        g13.Y();
                    }
                }
            }
        });
    }

    @Override // S5.InterfaceC1219y2
    public final List H(String str, String str2, String str3, boolean z10) {
        U3(str, true);
        p6 p6Var = this.f7108e;
        try {
            List<w6> list = (List) p6Var.e().o(new CallableC1227z3(this, str, str2, str3)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (w6 w6Var : list) {
                if (z10 || !z6.N(w6Var.f7807c)) {
                    arrayList.add(new u6(w6Var));
                }
            }
            return arrayList;
        } catch (InterruptedException e10) {
            e = e10;
            N2 n2C = p6Var.c();
            n2C.f6995f.c(N2.p(str), e, "Failed to get user properties as. appId");
            return Collections.emptyList();
        } catch (ExecutionException e11) {
            e = e11;
            N2 n2C2 = p6Var.c();
            n2C2.f6995f.c(N2.p(str), e, "Failed to get user properties as. appId");
            return Collections.emptyList();
        }
    }

    @Override // S5.InterfaceC1219y2
    public final void I0(E6 e10) {
        C3247p.e(e10.f6838a);
        C3247p.h(e10.f6856s);
        M3(new E3(this, e10));
    }

    @Override // S5.InterfaceC1219y2
    public final void J0(E6 e10, final V5 v10, final C2 c10) {
        T3(e10);
        final String str = e10.f6838a;
        C3247p.h(str);
        this.f7108e.e().q(new Runnable() { // from class: S5.P3
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                C2 c11 = c10;
                final p6 p6Var = this.f7027a.f7108e;
                p6Var.W();
                p6Var.e().g();
                p6Var.m0();
                C1133m c1133mF0 = p6Var.f0();
                C1191u2 c1191u2 = C1198v2.f7686M;
                final String str2 = str;
                if (c1133mF0.q(str2, c1191u2)) {
                    p6Var.e().q(new Runnable() { // from class: S5.n6
                        @Override // java.lang.Runnable
                        public final void run() throws Throwable {
                            p6 p6Var2 = p6Var;
                            C1053b6 c1053b6 = p6Var2.f7514j;
                            c1053b6.g();
                            String str3 = str2;
                            C1045a6 c1045a6I = c1053b6.i(str3);
                            if (c1045a6I.f7220c == zzhc.SGTM_CLIENT) {
                                p6Var2.c().f7003n.b(str3, "[sgtm] bundling and queuing sgtm events on retrieving. appId");
                                int iO = p6Var2.f0().o(str3, C1198v2.f7763r0);
                                for (int i10 = 0; i10 < iO && p6Var2.H(0L, str3); i10++) {
                                }
                                p6Var2.d().getClass();
                                p6Var2.s(System.currentTimeMillis(), str3);
                            }
                        }
                    });
                }
                com.google.android.gms.internal.measurement.G6 g10 = p6Var.f7507c;
                p6.V(g10);
                List<s6> listQ = g10.q(str2, v10, ((Integer) C1198v2.f7666C.a(null)).intValue());
                ArrayList arrayList = new ArrayList();
                for (s6 s6Var : listQ) {
                    boolean zT = p6Var.t(str2, s6Var.f7614d);
                    long j10 = s6Var.f7611a;
                    if (zT) {
                        int i10 = s6Var.f7620j;
                        if (i10 > 0) {
                            int iIntValue = ((Integer) C1198v2.f7662A.a(null)).intValue();
                            long j11 = s6Var.f7619i;
                            if (iIntValue <= 0 || i10 <= iIntValue) {
                                long jLongValue = ((Long) C1198v2.f7776y.a(null)).longValue();
                                long jLongValue2 = ((Long) C1198v2.f7778z.a(null)).longValue();
                                int i11 = 1;
                                while (true) {
                                    if (i11 >= i10) {
                                        jLongValue2 = jLongValue;
                                        break;
                                    }
                                    jLongValue += jLongValue;
                                    if (jLongValue >= jLongValue2 || jLongValue < 0) {
                                        break;
                                    } else {
                                        i11++;
                                    }
                                }
                                p6Var.d().getClass();
                                if (System.currentTimeMillis() >= j11 + jLongValue2) {
                                }
                            }
                            N2 n2C = p6Var.c();
                            n2C.f7003n.d("[sgtm] batch skipped waiting for next retry. appId, rowId, lastUploadMillis", str2, Long.valueOf(j10), Long.valueOf(j11));
                        }
                        Bundle bundle = new Bundle();
                        for (Map.Entry entry : s6Var.f7615e.entrySet()) {
                            bundle.putString((String) entry.getKey(), (String) entry.getValue());
                        }
                        byte[] bArrB = s6Var.f7613c.b();
                        int iZza = s6Var.f7616f.zza();
                        T5 t10 = new T5(s6Var.f7611a, bArrB, s6Var.f7614d, bundle, iZza, s6Var.f7618h, "");
                        try {
                            N8 n10 = (N8) t6.T(P8.F(), t10.f7096b);
                            for (int i12 = 0; i12 < ((P8) n10.f17495b).z(); i12++) {
                                Q8 q10 = (Q8) ((P8) n10.f17495b).A(i12).p();
                                p6Var.d().getClass();
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                q10.m();
                                ((R8) q10.f17495b).p0(jCurrentTimeMillis);
                                n10.m();
                                ((P8) n10.f17495b).H(i12, (R8) q10.p());
                            }
                            t10.f7096b = ((P8) n10.p()).b();
                            if (Log.isLoggable(p6Var.c().r(), 2)) {
                                t6 t6Var = p6Var.f7511g;
                                p6.V(t6Var);
                                t10.f7101g = t6Var.J((P8) n10.p());
                            }
                            arrayList.add(t10);
                        } catch (C1603d2 unused) {
                            p6Var.c().f6998i.b(str2, "Failed to parse queued batch. appId");
                        }
                    } else {
                        N2 n2C2 = p6Var.c();
                        n2C2.f7003n.d("[sgtm] batch skipped due to destination in backoff. appId, rowId, url", str2, Long.valueOf(j10), s6Var.f7614d);
                    }
                }
                X5 x10 = new X5(arrayList);
                try {
                    c11.W(x10);
                    p6Var.c().f7003n.c(str2, Integer.valueOf(x10.f7149a.size()), "[sgtm] Sending queued upload batches to client. appId, count");
                } catch (RemoteException e11) {
                    p6Var.c().f6995f.c(str2, e11, "[sgtm] Failed to return upload batches for app");
                }
            }
        });
    }

    @Override // S5.InterfaceC1219y2
    public final void L3(E6 e10) {
        T3(e10);
        V3(new M3(this, e10));
    }

    @Override // S5.InterfaceC1219y2
    public final void M2(final E6 e10) {
        C3247p.e(e10.f6838a);
        C3247p.h(e10.f6856s);
        M3(new Runnable() { // from class: S5.N3
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                p6 p6Var = this.f7004a.f7108e;
                p6Var.W();
                p6Var.o0(e10);
            }
        });
    }

    public final void M3(Runnable runnable) {
        p6 p6Var = this.f7108e;
        if (p6Var.e().n()) {
            runnable.run();
        } else {
            p6Var.e().s(runnable);
        }
    }

    @Override // S5.InterfaceC1219y2
    public final void O0(final Bundle bundle, final E6 e10) {
        T3(e10);
        final String str = e10.f6838a;
        C3247p.h(str);
        V3(new Runnable() { // from class: S5.S3
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                U3 u10 = this.f7084a;
                u10.getClass();
                Bundle bundle2 = bundle;
                boolean zIsEmpty = bundle2.isEmpty();
                String str2 = str;
                p6 p6Var = u10.f7108e;
                if (zIsEmpty) {
                    com.google.android.gms.internal.measurement.G6 g10 = p6Var.f7507c;
                    p6.V(g10);
                    g10.g();
                    g10.i();
                    try {
                        g10.Z().execSQL("delete from default_event_params where app_id=?", new String[]{str2});
                    } catch (SQLiteException e11) {
                        N2 n10 = g10.f7124a.f7580f;
                        C1178s3.m(n10);
                        n10.f6995f.b(e11, "Error clearing default event params");
                    }
                    return;
                }
                com.google.android.gms.internal.measurement.G6 g11 = p6Var.f7507c;
                p6.V(g11);
                g11.g();
                g11.i();
                C1202w c1202w = new C1202w(g11.f7124a, "", str2, "dep", 0L, 0L, 0L, bundle2);
                t6 t6Var = g11.f7088b.f7511g;
                p6.V(t6Var);
                byte[] bArrB = t6Var.H(c1202w).b();
                N2 n11 = g11.f7124a.f7580f;
                C1178s3.m(n11);
                n11.f7003n.c(str2, Integer.valueOf(bArrB.length), "Saving default event parameters, appId, data size");
                ContentValues contentValues = new ContentValues();
                contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, str2);
                contentValues.put(Constants.PARAMETERS, bArrB);
                try {
                    if (g11.Z().insertWithOnConflict("default_event_params", null, contentValues, 5) == -1) {
                        C1178s3.m(n11);
                        n11.f6995f.b(N2.p(str2), "Failed to insert default event parameters (got -1). appId");
                    }
                } catch (SQLiteException e12) {
                    C1178s3.m(n11);
                    n11.f6995f.c(N2.p(str2), e12, "Error storing default event parameters. appId");
                }
                com.google.android.gms.internal.measurement.G6 g12 = p6Var.f7507c;
                p6.V(g12);
                long j10 = e10.f6832D;
                try {
                    if (g12.C("select count(*) from raw_events where app_id=? and timestamp >= ? and name not like '!_%' escape '!' limit 1;", new String[]{str2, String.valueOf(j10)}, 0L) <= 0 && g12.C("select count(*) from raw_events where app_id=? and timestamp >= ? and name like '!_%' escape '!' limit 1;", new String[]{str2, String.valueOf(j10)}, 0L) > 0) {
                        com.google.android.gms.internal.measurement.G6 g13 = p6Var.f7507c;
                        p6.V(g13);
                        g13.O(str2, Long.valueOf(j10), null, bundle2);
                    }
                } catch (SQLiteException e13) {
                    N2 n12 = g12.f7124a.f7580f;
                    C1178s3.m(n12);
                    n12.f6995f.b(e13, "Error checking backfill conditions");
                }
            }
        });
    }

    @Override // S5.InterfaceC1219y2
    public final void Q2(E6 e10) {
        T3(e10);
        V3(new D3(this, e10));
    }

    @Override // S5.InterfaceC1219y2
    public final void R3(E6 e10) {
        T3(e10);
        V3(new RunnableC1192u3(this, e10));
    }

    @Override // S5.InterfaceC1219y2
    public final List S0(String str, String str2, String str3) {
        U3(str, true);
        p6 p6Var = this.f7108e;
        try {
            return (List) p6Var.e().o(new B3(this, str, str2, str3)).get();
        } catch (InterruptedException | ExecutionException e10) {
            p6Var.c().f6995f.b(e10, "Failed to get conditional user properties as");
            return Collections.emptyList();
        }
    }

    public final void T3(E6 e10) {
        C3247p.h(e10);
        String str = e10.f6838a;
        C3247p.e(str);
        U3(str, false);
        this.f7108e.l0().p(e10.f6839b);
    }

    public final void U3(String str, boolean z10) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        p6 p6Var = this.f7108e;
        if (zIsEmpty) {
            p6Var.c().f6995f.a("Measurement Service called without app package");
            throw new SecurityException("Measurement Service called without app package");
        }
        if (z10) {
            try {
                if (this.f7109f == null) {
                    boolean z11 = true;
                    if (!"com.google.android.gms".equals(this.f7110g) && !p370x5.g.a(p6Var.f7517m.f7575a, Binder.getCallingUid()) && !C3133j.a(p6Var.f7517m.f7575a).b(Binder.getCallingUid())) {
                        z11 = false;
                    }
                    this.f7109f = Boolean.valueOf(z11);
                }
                if (this.f7109f.booleanValue()) {
                    return;
                }
            } catch (SecurityException e10) {
                p6Var.c().f6995f.b(N2.p(str), "Measurement Service called with invalid calling package. appId");
                throw e10;
            }
        }
        if (this.f7110g == null) {
            Context context = p6Var.f7517m.f7575a;
            int callingUid = Binder.getCallingUid();
            AtomicBoolean atomicBoolean = C3132i.f33906a;
            if (p370x5.g.b(context, callingUid, str)) {
                this.f7110g = str;
            }
        }
        if (str.equals(this.f7110g)) {
            return;
        }
        throw new SecurityException("Unknown calling package name '" + str + "'.");
    }

    public final void V3(Runnable runnable) {
        p6 p6Var = this.f7108e;
        if (p6Var.e().n()) {
            runnable.run();
        } else {
            p6Var.e().q(runnable);
        }
    }

    @Override // S5.InterfaceC1219y2
    public final void Z0(u6 u6Var, E6 e10) {
        C3247p.h(u6Var);
        T3(e10);
        V3(new J3(this, u6Var, e10));
    }

    @Override // S5.InterfaceC1219y2
    public final void m1(C c10, E6 e10) {
        C3247p.h(c10);
        T3(e10);
        V3(new G3(this, c10, e10));
    }

    @Override // S5.InterfaceC1219y2
    public final List m2(String str, String str2, boolean z10, E6 e10) {
        T3(e10);
        String str3 = e10.f6838a;
        C3247p.h(str3);
        p6 p6Var = this.f7108e;
        try {
            List<w6> list = (List) p6Var.e().o(new CallableC1220y3(this, str3, str, str2)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (w6 w6Var : list) {
                if (z10 || !z6.N(w6Var.f7807c)) {
                    arrayList.add(new u6(w6Var));
                }
            }
            return arrayList;
        } catch (InterruptedException e11) {
            e = e11;
            N2 n2C = p6Var.c();
            n2C.f6995f.c(N2.p(str3), e, "Failed to query user properties. appId");
            return Collections.emptyList();
        } catch (ExecutionException e12) {
            e = e12;
            N2 n2C2 = p6Var.c();
            n2C2.f6995f.c(N2.p(str3), e, "Failed to query user properties. appId");
            return Collections.emptyList();
        }
    }

    @Override // S5.InterfaceC1219y2
    public final void n2(C1102i c1102i, E6 e10) {
        C3247p.h(c1102i);
        C3247p.h(c1102i.f7368c);
        T3(e10);
        C1102i c1102i2 = new C1102i(c1102i);
        c1102i2.f7366a = e10.f6838a;
        V3(new RunnableC1206w3(this, c1102i2, e10));
    }

    @Override // S5.InterfaceC1219y2
    public final void p2(final E6 e10) {
        C3247p.e(e10.f6838a);
        C3247p.h(e10.f6856s);
        M3(new Runnable() { // from class: S5.T3
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                p6 p6Var = this.f7093a.f7108e;
                p6Var.W();
                p6Var.n0(e10);
            }
        });
    }

    @Override // S5.InterfaceC1219y2
    public final List r0(String str, String str2, E6 e10) {
        T3(e10);
        String str3 = e10.f6838a;
        C3247p.h(str3);
        p6 p6Var = this.f7108e;
        try {
            return (List) p6Var.e().o(new A3(this, str3, str, str2)).get();
        } catch (InterruptedException | ExecutionException e11) {
            p6Var.c().f6995f.b(e11, "Failed to get conditional user properties");
            return Collections.emptyList();
        }
    }

    @Override // S5.InterfaceC1219y2
    public final void s1(E6 e10) {
        String str = e10.f6838a;
        C3247p.e(str);
        U3(str, false);
        V3(new C3(this, e10));
    }

    @Override // S5.InterfaceC1219y2
    public final void t0(long j10, String str, String str2, String str3) {
        V3(new RunnableC1199v3(this, str2, str3, str, j10));
    }

    @Override // S5.InterfaceC1219y2
    public final byte[] t2(C c10, String str) {
        C3247p.e(str);
        C3247p.h(c10);
        U3(str, true);
        p6 p6Var = this.f7108e;
        N2 n2C = p6Var.c();
        C1178s3 c1178s3 = p6Var.f7517m;
        F2 f10 = c1178s3.f7584j;
        String str2 = c10.f6771a;
        n2C.f7002m.b(f10.a(str2), "Log and bundle. event");
        p6Var.d().getClass();
        long jNanoTime = System.nanoTime() / 1000000;
        try {
            byte[] bArr = (byte[]) p6Var.e().p(new I3(this, c10, str)).get();
            if (bArr == null) {
                p6Var.c().f6995f.b(N2.p(str), "Log and bundle returned null. appId");
                bArr = new byte[0];
            }
            p6Var.d().getClass();
            p6Var.c().f7002m.d("Log and bundle processed. event, size, time_ms", c1178s3.f7584j.a(str2), Integer.valueOf(bArr.length), Long.valueOf((System.nanoTime() / 1000000) - jNanoTime));
            return bArr;
        } catch (InterruptedException e10) {
            e = e10;
            N2 n2C2 = p6Var.c();
            n2C2.f6995f.d("Failed to log and bundle. appId, event, error", N2.p(str), c1178s3.f7584j.a(str2), e);
            return null;
        } catch (ExecutionException e11) {
            e = e11;
            N2 n2C3 = p6Var.c();
            n2C3.f6995f.d("Failed to log and bundle. appId, event, error", N2.p(str), c1178s3.f7584j.a(str2), e);
            return null;
        }
    }

    @Override // S5.InterfaceC1219y2
    public final C1140n t3(E6 e10) {
        T3(e10);
        String str = e10.f6838a;
        C3247p.e(str);
        p6 p6Var = this.f7108e;
        try {
            return (C1140n) p6Var.e().p(new F3(this, e10)).get(10000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e11) {
            N2 n2C = p6Var.c();
            n2C.f6995f.c(N2.p(str), e11, "Failed to get consent. appId");
            return new C1140n(null);
        }
    }

    @Override // S5.InterfaceC1219y2
    public final String u0(E6 e10) {
        T3(e10);
        p6 p6Var = this.f7108e;
        try {
            return (String) p6Var.e().o(new CallableC1093g6(p6Var, e10)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e11) {
            N2 n2C = p6Var.c();
            n2C.f6995f.c(N2.p(e10.f6838a), e11, "Failed to get app instance id. appId");
            return null;
        }
    }

    @Override // S5.InterfaceC1219y2
    public final void y(final E6 e10, final C1086g c1086g) {
        T3(e10);
        V3(new Runnable() { // from class: S5.Q3
            /* JADX WARN: Code duplicated, block: B:28:0x00fb  */
            /* JADX WARN: Code duplicated, block: B:60:0x023b  */
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                long j10;
                C1086g c1086g2;
                Cursor cursorQuery;
                Cursor cursor;
                p6 p6Var = this.f7045a.f7108e;
                p6Var.W();
                String str = e10.f6838a;
                C3247p.h(str);
                p6Var.e().g();
                p6Var.m0();
                com.google.android.gms.internal.measurement.G6 g10 = p6Var.f7507c;
                p6.V(g10);
                C1086g c1086g3 = c1086g;
                long j11 = c1086g3.f7292a;
                g10.g();
                g10.i();
                Cursor cursor2 = null;
                s6VarI = null;
                s6 s6VarI = null;
                try {
                    cursorQuery = g10.Z().query("upload_queue", new String[]{"rowid", HiAnalyticsConstant.BI_KEY_APP_ID, "measurement_batch", "upload_uri", "upload_headers", "upload_type", "retry_count", "creation_timestamp", "associated_row_id", "last_upload_timestamp"}, "rowid=?", new String[]{String.valueOf(j11)}, null, null, null, "1");
                    try {
                        if (cursorQuery.moveToFirst()) {
                            String string = cursorQuery.getString(1);
                            C3247p.h(string);
                            cursor = cursorQuery;
                            j10 = j11;
                            c1086g2 = c1086g3;
                            try {
                                s6VarI = g10.I(j11, string, cursorQuery.getBlob(2), cursorQuery.getString(3), cursorQuery.getString(4), cursorQuery.getInt(5), cursorQuery.getInt(6), cursorQuery.getLong(7), cursorQuery.getLong(8), cursorQuery.getLong(9));
                                cursor.close();
                            } catch (SQLiteException e11) {
                                e = e11;
                                cursorQuery = cursor;
                                try {
                                    N2 n10 = g10.f7124a.f7580f;
                                    C1178s3.m(n10);
                                    n10.f6995f.c(Long.valueOf(j10), e, "Error when querying MeasurementBatch from upload_queue. rowId");
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    cursor2 = cursorQuery;
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                cursor2 = cursor;
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                throw th;
                            }
                        } else {
                            j10 = j11;
                            c1086g2 = c1086g3;
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                        }
                    } catch (SQLiteException e12) {
                        e = e12;
                        cursor = cursorQuery;
                        j10 = j11;
                        c1086g2 = c1086g3;
                    } catch (Throwable th3) {
                        th = th3;
                        cursor = cursorQuery;
                    }
                } catch (SQLiteException e13) {
                    e = e13;
                    j10 = j11;
                    c1086g2 = c1086g3;
                    g10 = g10;
                    cursorQuery = null;
                } catch (Throwable th4) {
                    th = th4;
                }
                s6 s6Var = s6VarI;
                if (s6Var == null) {
                    p6Var.c().f6998i.c(str, Long.valueOf(j10), "[sgtm] Queued batch doesn't exist. appId, rowId");
                    return;
                }
                int iZza = zzhb.SUCCESS.zza();
                HashMap map = p6Var.f7499F;
                C1086g c1086g4 = c1086g2;
                int i10 = c1086g4.f7293b;
                String str2 = s6Var.f7614d;
                if (i10 != iZza) {
                    if (i10 == zzhb.BACKOFF.zza()) {
                        l6 l6Var = (l6) map.get(str2);
                        if (l6Var == null) {
                            l6Var = new l6(p6Var);
                            map.put(str2, l6Var);
                        } else {
                            l6Var.f7435b++;
                            l6Var.f7436c = l6Var.a();
                        }
                        p6Var.d().getClass();
                        long jCurrentTimeMillis = l6Var.f7436c - System.currentTimeMillis();
                        p6Var.c().f7003n.d("[sgtm] Putting sGTM server in backoff mode. appId, destination, nextRetryInSeconds", str, str2, Long.valueOf(jCurrentTimeMillis / 1000));
                    }
                    com.google.android.gms.internal.measurement.G6 g11 = p6Var.f7507c;
                    p6.V(g11);
                    Long lValueOf = Long.valueOf(c1086g4.f7292a);
                    g11.w(lValueOf);
                    p6Var.c().f7003n.c(str, lValueOf, "[sgtm] increased batch retry count after failed client upload. appId, rowId");
                    return;
                }
                if (map.containsKey(str2)) {
                    map.remove(str2);
                }
                com.google.android.gms.internal.measurement.G6 g12 = p6Var.f7507c;
                p6.V(g12);
                Long lValueOf2 = Long.valueOf(j10);
                g12.s(lValueOf2);
                p6Var.c().f7003n.c(str, lValueOf2, "[sgtm] queued batch deleted after successful client upload. appId, rowId");
                long j12 = c1086g4.f7294c;
                if (j12 > 0) {
                    com.google.android.gms.internal.measurement.G6 g13 = p6Var.f7507c;
                    p6.V(g13);
                    g13.g();
                    g13.i();
                    Long lValueOf3 = Long.valueOf(j12);
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("upload_type", Integer.valueOf(zzhc.GOOGLE_SIGNAL.zza()));
                    C1178s3 c1178s3 = g13.f7124a;
                    p370x5.b bVar = c1178s3.f7585k;
                    N2 n11 = c1178s3.f7580f;
                    bVar.getClass();
                    contentValues.put("creation_timestamp", Long.valueOf(System.currentTimeMillis()));
                    try {
                        if (g13.Z().update("upload_queue", contentValues, "rowid=? AND app_id=? AND upload_type=?", new String[]{String.valueOf(j12), str, String.valueOf(zzhc.GOOGLE_SIGNAL_PENDING.zza())}) != 1) {
                            C1178s3.m(n11);
                            n11.f6998i.c(str, lValueOf3, "Google Signal pending batch not updated. appId, rowId");
                        }
                        p6Var.c().f7003n.c(str, Long.valueOf(j12), "[sgtm] queued Google Signal batch updated. appId, signalRowId");
                        p6Var.u(str);
                    } catch (SQLiteException e14) {
                        C1178s3.m(n11);
                        n11.f6995f.d("Failed to update google Signal pending batch. appid, rowId", str, Long.valueOf(j12), e14);
                        throw e14;
                    }
                }
            }
        });
    }

    @Override // S5.InterfaceC1219y2
    public final void y1(E6 e10) {
        T3(e10);
        V3(new RunnableC1185t3(this, e10));
    }
}
