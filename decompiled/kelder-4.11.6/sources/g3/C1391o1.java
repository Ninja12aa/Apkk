package g3;

import Y2.U7;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import e0.C1280c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import u.AbstractC1781v;

/* renamed from: g3.o1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1391o1 extends I {

    /* renamed from: U, reason: collision with root package name */
    public final ServiceConnectionC1388n1 f9684U;

    /* renamed from: V, reason: collision with root package name */
    public J f9685V;

    /* renamed from: W, reason: collision with root package name */
    public volatile Boolean f9686W;

    /* renamed from: X, reason: collision with root package name */
    public final C1382l1 f9687X;

    /* renamed from: Y, reason: collision with root package name */
    public ScheduledExecutorService f9688Y;

    /* renamed from: Z, reason: collision with root package name */
    public final U7 f9689Z;

    /* renamed from: a0, reason: collision with root package name */
    public final ArrayList f9690a0;

    /* renamed from: b0, reason: collision with root package name */
    public final C1382l1 f9691b0;

    public C1391o1(C1396q0 c1396q0) {
        super(c1396q0);
        this.f9690a0 = new ArrayList();
        this.f9689Z = new U7(c1396q0.f9718c0);
        this.f9684U = new ServiceConnectionC1388n1(this);
        this.f9687X = new C1382l1(this, c1396q0, 0);
        this.f9691b0 = new C1382l1(this, c1396q0, 1);
    }

    @Override // g3.I
    public final boolean F() {
        return false;
    }

    public final void G(AtomicReference atomicReference) {
        C();
        D();
        Q(new B2.k(this, atomicReference, S(false)));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void H(android.os.Bundle r8) {
        /*
            r7 = this;
            r7.C()
            r7.D()
            g3.t r4 = new g3.t
            r4.<init>(r8)
            r7.O()
            java.lang.Object r0 = r7.f2277S
            g3.q0 r0 = (g3.C1396q0) r0
            g3.g r1 = r0.f9711V
            r2 = 0
            g3.F r3 = g3.G.f9103W0
            boolean r1 = r1.N(r2, r3)
            r2 = 0
            if (r1 == 0) goto L59
            g3.Q r0 = r0.l()
            java.lang.Object r1 = r0.f2277S
            g3.q0 r1 = (g3.C1396q0) r1
            g3.T1 r3 = r1.f9716a0
            g3.C1396q0.g(r3)
            byte[] r3 = g3.T1.l0(r4)
            g3.X r1 = r1.f9713X
            if (r3 != 0) goto L3f
            g3.C1396q0.i(r1)
            java.lang.String r0 = "Null default event parameters; not writing to database"
            g3.V r1 = r1.f9396Y
            r1.a(r0)
        L3d:
            r0 = r2
            goto L54
        L3f:
            int r5 = r3.length
            r6 = 131072(0x20000, float:1.83671E-40)
            if (r5 <= r6) goto L4f
            g3.C1396q0.i(r1)
            java.lang.String r0 = "Default event parameters too long for local database. Sending directly to service"
            g3.V r1 = r1.f9396Y
            r1.a(r0)
            goto L3d
        L4f:
            r1 = 4
            boolean r0 = r0.J(r3, r1)
        L54:
            if (r0 == 0) goto L59
            r0 = 1
            r3 = r0
            goto L5a
        L59:
            r3 = r2
        L5a:
            g3.V1 r2 = r7.S(r2)
            B2.l r0 = new B2.l
            r1 = r7
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r7.Q(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.C1391o1.H(android.os.Bundle):void");
    }

    public final void I() {
        C();
        D();
        if (T()) {
            return;
        }
        if (J()) {
            ServiceConnectionC1388n1 serviceConnectionC1388n1 = this.f9684U;
            C1391o1 c1391o1 = serviceConnectionC1388n1.f9668c;
            c1391o1.C();
            Context context = ((C1396q0) c1391o1.f2277S).f9708S;
            synchronized (serviceConnectionC1388n1) {
                try {
                    if (serviceConnectionC1388n1.f9666a) {
                        X x6 = ((C1396q0) serviceConnectionC1388n1.f9668c.f2277S).f9713X;
                        C1396q0.i(x6);
                        x6.f9403f0.a("Connection attempt already in progress");
                        return;
                    } else {
                        if (serviceConnectionC1388n1.f9667b != null && (serviceConnectionC1388n1.f9667b.s() || serviceConnectionC1388n1.f9667b.r())) {
                            X x7 = ((C1396q0) serviceConnectionC1388n1.f9668c.f2277S).f9713X;
                            C1396q0.i(x7);
                            x7.f9403f0.a("Already awaiting connection attempt");
                            return;
                        }
                        serviceConnectionC1388n1.f9667b = new T(context, Looper.getMainLooper(), F2.O.a(context), C2.g.f822b, 93, serviceConnectionC1388n1, serviceConnectionC1388n1, null);
                        X x8 = ((C1396q0) serviceConnectionC1388n1.f9668c.f2277S).f9713X;
                        C1396q0.i(x8);
                        x8.f9403f0.a("Connecting to remote service");
                        serviceConnectionC1388n1.f9666a = true;
                        F2.C.h(serviceConnectionC1388n1.f9667b);
                        serviceConnectionC1388n1.f9667b.c();
                        return;
                    }
                } finally {
                }
            }
        }
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        if (c1396q0.f9711V.F()) {
            return;
        }
        List<ResolveInfo> queryIntentServices = c1396q0.f9708S.getPackageManager().queryIntentServices(new Intent().setClassName(c1396q0.f9708S, "com.google.android.gms.measurement.AppMeasurementService"), 65536);
        if (queryIntentServices == null || queryIntentServices.isEmpty()) {
            X x9 = c1396q0.f9713X;
            C1396q0.i(x9);
            x9.f9395X.a("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            return;
        }
        Intent intent = new Intent("com.google.android.gms.measurement.START");
        intent.setComponent(new ComponentName(c1396q0.f9708S, "com.google.android.gms.measurement.AppMeasurementService"));
        ServiceConnectionC1388n1 serviceConnectionC1388n12 = this.f9684U;
        C1391o1 c1391o12 = serviceConnectionC1388n12.f9668c;
        c1391o12.C();
        Context context2 = ((C1396q0) c1391o12.f2277S).f9708S;
        K2.a b2 = K2.a.b();
        synchronized (serviceConnectionC1388n12) {
            try {
                if (serviceConnectionC1388n12.f9666a) {
                    X x10 = ((C1396q0) serviceConnectionC1388n12.f9668c.f2277S).f9713X;
                    C1396q0.i(x10);
                    x10.f9403f0.a("Connection attempt already in progress");
                } else {
                    C1391o1 c1391o13 = serviceConnectionC1388n12.f9668c;
                    X x11 = ((C1396q0) c1391o13.f2277S).f9713X;
                    C1396q0.i(x11);
                    x11.f9403f0.a("Using local app measurement service");
                    serviceConnectionC1388n12.f9666a = true;
                    b2.a(context2, intent, c1391o13.f9684U, 129);
                }
            } finally {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean J() {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.C1391o1.J():boolean");
    }

    public final void K() {
        C();
        D();
        ServiceConnectionC1388n1 serviceConnectionC1388n1 = this.f9684U;
        if (serviceConnectionC1388n1.f9667b != null && (serviceConnectionC1388n1.f9667b.r() || serviceConnectionC1388n1.f9667b.s())) {
            serviceConnectionC1388n1.f9667b.e();
        }
        serviceConnectionC1388n1.f9667b = null;
        try {
            K2.a.b().c(((C1396q0) this.f2277S).f9708S, serviceConnectionC1388n1);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.f9685V = null;
    }

    public final boolean L() {
        C();
        D();
        if (!J()) {
            return true;
        }
        T1 t12 = ((C1396q0) this.f2277S).f9716a0;
        C1396q0.g(t12);
        return t12.n0() >= ((Integer) G.f9078J0.a(null)).intValue();
    }

    public final boolean M() {
        C();
        D();
        if (!J()) {
            return true;
        }
        T1 t12 = ((C1396q0) this.f2277S).f9716a0;
        C1396q0.g(t12);
        return t12.n0() >= 241200;
    }

    public final void N(ComponentName componentName) {
        C();
        if (this.f9685V != null) {
            this.f9685V = null;
            X x6 = ((C1396q0) this.f2277S).f9713X;
            C1396q0.i(x6);
            x6.f9403f0.b(componentName, "Disconnected from device MeasurementService");
            C();
            I();
        }
    }

    public final void O() {
        ((C1396q0) this.f2277S).getClass();
    }

    public final void P() {
        C();
        U7 u7 = this.f9689Z;
        ((L2.c) u7.f4606U).getClass();
        u7.f4605T = SystemClock.elapsedRealtime();
        ((C1396q0) this.f2277S).getClass();
        this.f9687X.b(((Long) G.f9106Y.a(null)).longValue());
    }

    public final void Q(Runnable runnable) {
        C();
        if (T()) {
            runnable.run();
            return;
        }
        ArrayList arrayList = this.f9690a0;
        long size = arrayList.size();
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        c1396q0.getClass();
        if (size >= 1000) {
            X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            x6.f9395X.a("Discarding data. Max runnable queue size reached");
        } else {
            arrayList.add(runnable);
            this.f9691b0.b(60000L);
            I();
        }
    }

    public final void R() {
        C();
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        X x6 = c1396q0.f9713X;
        C1396q0.i(x6);
        ArrayList arrayList = this.f9690a0;
        x6.f9403f0.b(Integer.valueOf(arrayList.size()), "Processing queued up service tasks");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                ((Runnable) it.next()).run();
            } catch (RuntimeException e6) {
                X x7 = c1396q0.f9713X;
                C1396q0.i(x7);
                x7.f9395X.b(e6, "Task exception while flushing queue");
            }
        }
        arrayList.clear();
        this.f9691b0.c();
    }

    public final V1 S(boolean z2) {
        long abs;
        Pair pair;
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        c1396q0.getClass();
        O q2 = c1396q0.q();
        String str = null;
        if (z2) {
            X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            C1396q0 c1396q02 = (C1396q0) x6.f2277S;
            C1366g0 c1366g0 = c1396q02.f9712W;
            C1396q0.g(c1366g0);
            if (c1366g0.f9560W != null) {
                C1366g0 c1366g02 = c1396q02.f9712W;
                C1396q0.g(c1366g02);
                C1280c c1280c = c1366g02.f9560W;
                C1366g0 c1366g03 = (C1366g0) c1280c.f8522e;
                c1366g03.C();
                c1366g03.C();
                long j = ((C1366g0) c1280c.f8522e).G().getLong((String) c1280c.f8519b, 0L);
                if (j == 0) {
                    c1280c.b();
                    abs = 0;
                } else {
                    ((C1396q0) c1366g03.f2277S).f9718c0.getClass();
                    abs = Math.abs(j - System.currentTimeMillis());
                }
                long j6 = c1280c.f8518a;
                if (abs >= j6) {
                    if (abs > j6 + j6) {
                        c1280c.b();
                    } else {
                        String string = c1366g03.G().getString((String) c1280c.f8521d, null);
                        long j7 = c1366g03.G().getLong((String) c1280c.f8520c, 0L);
                        c1280c.b();
                        pair = (string == null || j7 <= 0) ? C1366g0.f9557r0 : new Pair(string, Long.valueOf(j7));
                        if (pair != null && pair != C1366g0.f9557r0) {
                            String valueOf = String.valueOf(pair.second);
                            String str2 = (String) pair.first;
                            str = AbstractC1781v.f(new StringBuilder(valueOf.length() + 1 + String.valueOf(str2).length()), valueOf, ":", str2);
                        }
                    }
                }
                pair = null;
                if (pair != null) {
                    String valueOf2 = String.valueOf(pair.second);
                    String str22 = (String) pair.first;
                    str = AbstractC1781v.f(new StringBuilder(valueOf2.length() + 1 + String.valueOf(str22).length()), valueOf2, ":", str22);
                }
            }
        }
        return q2.G(str);
    }

    public final boolean T() {
        C();
        D();
        return this.f9685V != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x045f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x045f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0400 A[Catch: all -> 0x0370, TRY_ENTER, TryCatch #50 {all -> 0x0370, blocks: (B:198:0x042c, B:222:0x0400, B:224:0x0406, B:225:0x0409, B:213:0x044a, B:338:0x035b, B:342:0x0365, B:343:0x0376), top: B:197:0x042c }] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x045f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0604  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x02cd A[Catch: all -> 0x01f9, SQLiteException -> 0x02a9, SQLiteDatabaseLockedException -> 0x02ae, SQLiteFullException -> 0x02b2, TryCatch #58 {all -> 0x01f9, blocks: (B:163:0x01d2, B:169:0x01e8, B:171:0x01ed, B:178:0x020d, B:181:0x0211, B:182:0x0214, B:232:0x021c, B:235:0x0230, B:237:0x0246, B:240:0x024f, B:241:0x0252, B:243:0x0240, B:246:0x0256, B:249:0x026a, B:251:0x0280, B:254:0x028a, B:255:0x028d, B:257:0x027a, B:267:0x0291, B:275:0x02a5, B:277:0x02cd, B:287:0x02d7, B:288:0x02da, B:293:0x02c7, B:262:0x02e7, B:264:0x02f2, B:335:0x0346), top: B:162:0x01d2 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0568 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x05df  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0495  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void U(g3.J r67, G2.a r68, g3.V1 r69) {
        /*
            Method dump skipped, instructions count: 1665
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.C1391o1.U(g3.J, G2.a, g3.V1):void");
    }

    public final void V(C1359e c1359e) {
        boolean J5;
        C();
        D();
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        c1396q0.getClass();
        Q l6 = c1396q0.l();
        C1396q0 c1396q02 = (C1396q0) l6.f2277S;
        C1396q0.g(c1396q02.f9716a0);
        byte[] l02 = T1.l0(c1359e);
        if (l02.length > 131072) {
            X x6 = c1396q02.f9713X;
            C1396q0.i(x6);
            x6.f9396Y.a("Conditional user property too long for local database. Sending directly to service");
            J5 = false;
        } else {
            J5 = l6.J(l02, 2);
        }
        Q(new RunnableC1373i1(this, S(true), J5, new C1359e(c1359e)));
    }
}
