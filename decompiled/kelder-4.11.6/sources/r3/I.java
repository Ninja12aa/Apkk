package r3;

import N1.ServiceConnectionC0161b;
import U2.C0184d;
import android.content.SharedPreferences;
import android.os.RemoteException;
import c5.AbstractC0767v;
import com.google.android.gms.internal.measurement.O2;
import com.google.android.gms.internal.measurement.Y2;
import g3.C0;
import g3.C1352b1;
import g3.C1366g0;
import g3.C1389o;
import g3.C1391o1;
import g3.C1396q0;
import g3.G0;
import g3.J1;
import g3.N1;
import g3.RunnableC1379k1;
import g3.RunnableC1385m1;
import g3.ServiceConnectionC1388n1;
import g3.T0;
import io.flutter.Build;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ScheduledExecutorService;
import k3.AbstractC1497j;
import k3.AbstractC1499l;
import k3.C1495h;
import k3.C1501n;
import k3.C1502o;
import k3.InterfaceC1492e;
import k3.InterfaceC1496i;
import m4.C1582a;

/* loaded from: classes.dex */
public final class I implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f11622S;

    /* renamed from: T, reason: collision with root package name */
    public Object f11623T;

    /* renamed from: U, reason: collision with root package name */
    public final Object f11624U;

    public /* synthetic */ I(int i5, Object obj, Object obj2) {
        this.f11622S = i5;
        this.f11623T = obj;
        this.f11624U = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0071 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void a() {
        /*
            r8 = this;
            java.lang.Object r0 = r8.f11624U
            g3.T0 r0 = (g3.T0) r0
            java.lang.Object r1 = r0.f2277S
            g3.q0 r1 = (g3.C1396q0) r1
            g3.w1 r1 = r1.f9715Z
            g3.C1396q0.h(r1)
            java.lang.Object r1 = r1.f2277S
            g3.q0 r1 = (g3.C1396q0) r1
            g3.g0 r2 = r1.f9712W
            g3.C1396q0.g(r2)
            g3.C0 r2 = r2.J()
            g3.B0 r3 = g3.B0.ANALYTICS_STORAGE
            boolean r2 = r2.i(r3)
            r3 = 0
            if (r2 != 0) goto L31
            g3.X r1 = r1.f9713X
            g3.C1396q0.i(r1)
            java.lang.String r2 = "Analytics storage consent denied; will not get session id"
            g3.V r1 = r1.f9400c0
            r1.a(r2)
        L2f:
            r1 = r3
            goto L5a
        L31:
            g3.g0 r2 = r1.f9712W
            g3.C1396q0.g(r2)
            L2.c r1 = r1.f9718c0
            r1.getClass()
            long r4 = java.lang.System.currentTimeMillis()
            boolean r1 = r2.L(r4)
            if (r1 != 0) goto L2f
            g3.f0 r1 = r2.f9572i0
            long r4 = r1.a()
            r6 = 0
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 != 0) goto L52
            goto L2f
        L52:
            long r1 = r1.a()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
        L5a:
            java.lang.Object r0 = r0.f2277S
            g3.q0 r0 = (g3.C1396q0) r0
            java.lang.Object r2 = r8.f11623T
            com.google.android.gms.internal.measurement.Y2 r2 = (com.google.android.gms.internal.measurement.Y2) r2
            if (r1 == 0) goto L71
            g3.T1 r0 = r0.f9716a0
            g3.C1396q0.g(r0)
            long r3 = r1.longValue()
            r0.q0(r2, r3)
            return
        L71:
            r2.n(r3)     // Catch: android.os.RemoteException -> L75
            return
        L75:
            r1 = move-exception
            g3.X r0 = r0.f9713X
            g3.C1396q0.i(r0)
            java.lang.String r2 = "getSessionId failed with exception"
            g3.V r0 = r0.f9395X
            r0.b(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: r3.I.a():void");
    }

    private final void b() {
        T0 t02 = (T0) this.f11624U;
        C1396q0 c1396q0 = (C1396q0) t02.f2277S;
        C1366g0 c1366g0 = c1396q0.f9712W;
        C1396q0.g(c1366g0);
        c1366g0.C();
        c1366g0.C();
        C1389o b2 = C1389o.b(c1366g0.G().getString("dma_consent_settings", null));
        C1389o c1389o = (C1389o) this.f11623T;
        int i5 = b2.f9670a;
        int i6 = c1389o.f9670a;
        boolean l6 = C0.l(i6, i5);
        g3.X x6 = c1396q0.f9713X;
        if (!l6) {
            C1396q0.i(x6);
            x6.f9401d0.b(Integer.valueOf(i6), "Lower precedence consent source ignored, proposed source");
            return;
        }
        SharedPreferences.Editor edit = c1366g0.G().edit();
        edit.putString("dma_consent_settings", c1389o.f9671b);
        edit.apply();
        C1396q0.i(x6);
        x6.f9403f0.b(c1389o, "Setting DMA consent(FE)");
        C1396q0 c1396q02 = (C1396q0) t02.f2277S;
        if (c1396q02.m().M()) {
            C1391o1 m6 = c1396q02.m();
            m6.C();
            m6.D();
            m6.Q(new RunnableC1385m1(m6, 1));
            return;
        }
        C1391o1 m7 = c1396q02.m();
        m7.C();
        m7.D();
        if (m7.L()) {
            m7.Q(new RunnableC1379k1(m7, m7.S(false), 1));
        }
    }

    private final void c() {
        C1391o1 c1391o1 = (C1391o1) this.f11624U;
        g3.J j = c1391o1.f9685V;
        C1396q0 c1396q0 = (C1396q0) c1391o1.f2277S;
        if (j == null) {
            g3.X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            x6.f9395X.a("Failed to send current screen to service");
            return;
        }
        try {
            C1352b1 c1352b1 = (C1352b1) this.f11623T;
            if (c1352b1 == null) {
                j.r(0L, null, null, c1396q0.f9708S.getPackageName());
            } else {
                j.r(c1352b1.f9447c, c1352b1.f9445a, c1352b1.f9446b, c1396q0.f9708S.getPackageName());
            }
            c1391o1.P();
        } catch (RemoteException e6) {
            g3.X x7 = ((C1396q0) c1391o1.f2277S).f9713X;
            C1396q0.i(x7);
            x7.f9395X.b(e6, "Failed to send current screen to the service");
        }
    }

    private final void d() {
        ServiceConnectionC1388n1 serviceConnectionC1388n1 = (ServiceConnectionC1388n1) this.f11624U;
        synchronized (serviceConnectionC1388n1) {
            try {
                serviceConnectionC1388n1.f9666a = false;
                C1391o1 c1391o1 = serviceConnectionC1388n1.f9668c;
                if (!c1391o1.T()) {
                    g3.X x6 = ((C1396q0) c1391o1.f2277S).f9713X;
                    C1396q0.i(x6);
                    x6.f9402e0.a("Connected to remote service");
                    g3.J j = (g3.J) this.f11623T;
                    c1391o1.C();
                    c1391o1.f9685V = j;
                    c1391o1.P();
                    c1391o1.R();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C1391o1 c1391o12 = ((ServiceConnectionC1388n1) this.f11624U).f9668c;
        ScheduledExecutorService scheduledExecutorService = c1391o12.f9688Y;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
            c1391o12.f9688Y = null;
        }
    }

    private final void e() {
        int i5 = 0;
        while (true) {
            try {
                ((Runnable) this.f11623T).run();
            } catch (Throwable th) {
                AbstractC0767v.i(I4.l.f2130S, th);
            }
            Runnable z2 = ((h5.h) this.f11624U).z();
            if (z2 == null) {
                return;
            }
            try {
                this.f11623T = z2;
                i5++;
                if (i5 >= 16) {
                    h5.h hVar = (h5.h) this.f11624U;
                    if (h5.b.j(hVar.f9930V, hVar)) {
                        h5.h hVar2 = (h5.h) this.f11624U;
                        h5.b.i(hVar2.f9930V, hVar2, this);
                        return;
                    }
                }
            } catch (Throwable th2) {
                h5.h hVar3 = (h5.h) this.f11624U;
                synchronized (hVar3.f9933Y) {
                    h5.h.f9928Z.decrementAndGet(hVar3);
                    throw th2;
                }
            }
        }
    }

    private final void f() {
        C1501n c1501n = (C1501n) this.f11624U;
        try {
            AbstractC1497j abstractC1497j = (AbstractC1497j) c1501n.f10508U.g((AbstractC1497j) this.f11623T);
            if (abstractC1497j == null) {
                c1501n.onFailure(new NullPointerException("Continuation returned null"));
                return;
            }
            G.b bVar = AbstractC1499l.f10497b;
            abstractC1497j.e(bVar, c1501n);
            abstractC1497j.d(bVar, c1501n);
            abstractC1497j.a(bVar, c1501n);
        } catch (C1495h e6) {
            if (!(e6.getCause() instanceof Exception)) {
                c1501n.f10509V.q(e6);
            } else {
                c1501n.f10509V.q((Exception) e6.getCause());
            }
        } catch (Exception e7) {
            c1501n.f10509V.q(e7);
        }
    }

    private final void g() {
        C1502o c1502o = (C1502o) this.f11624U;
        synchronized (c1502o.f10512U) {
            try {
                InterfaceC1492e interfaceC1492e = (InterfaceC1492e) c1502o.f10513V;
                if (interfaceC1492e != null) {
                    Exception h6 = ((AbstractC1497j) this.f11623T).h();
                    F2.C.h(h6);
                    interfaceC1492e.onFailure(h6);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void h() {
        C1502o c1502o = (C1502o) this.f11624U;
        try {
            AbstractC1497j then = ((InterfaceC1496i) c1502o.f10512U).then(((AbstractC1497j) this.f11623T).i());
            if (then == null) {
                c1502o.onFailure(new NullPointerException("Continuation returned null"));
                return;
            }
            G.b bVar = AbstractC1499l.f10497b;
            then.e(bVar, c1502o);
            then.d(bVar, c1502o);
            then.a(bVar, c1502o);
        } catch (CancellationException unused) {
            c1502o.onCanceled();
        } catch (C1495h e6) {
            if (e6.getCause() instanceof Exception) {
                c1502o.onFailure((Exception) e6.getCause());
            } else {
                c1502o.onFailure(e6);
            }
        } catch (Exception e7) {
            c1502o.onFailure(e7);
        }
    }

    private final void i() {
        ((m4.e) this.f11624U).f10968d.a((C1582a) this.f11623T);
    }

    private final void j() {
        try {
            k();
        } catch (Error e6) {
            synchronized (((X) this.f11624U).f11645T) {
                ((X) this.f11624U).f11646U = 1;
                throw e6;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x004c, code lost:
    
        r1 = r1 | java.lang.Thread.interrupted();
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004e, code lost:
    
        ((java.lang.Runnable) r10.f11623T).run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005c, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005d, code lost:
    
        r3.X.f11643X.a().log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + ((java.lang.Runnable) r10.f11623T), (java.lang.Throwable) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x007e, code lost:
    
        r10.f11623T = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0080, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0043, code lost:
    
        if (r1 == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void k() {
        /*
            r10 = this;
            r0 = 0
            r1 = r0
        L2:
            java.lang.Object r2 = r10.f11624U     // Catch: java.lang.Throwable -> L58
            r3.X r2 = (r3.X) r2     // Catch: java.lang.Throwable -> L58
            java.util.ArrayDeque r2 = r2.f11645T     // Catch: java.lang.Throwable -> L58
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L58
            r3 = 1
            if (r0 != 0) goto L2c
            java.lang.Object r0 = r10.f11624U     // Catch: java.lang.Throwable -> L20
            r3.X r0 = (r3.X) r0     // Catch: java.lang.Throwable -> L20
            int r4 = r0.f11646U     // Catch: java.lang.Throwable -> L20
            r5 = 4
            if (r4 != r5) goto L22
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L46
        L18:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
            goto L46
        L20:
            r0 = move-exception
            goto L81
        L22:
            long r6 = r0.f11647V     // Catch: java.lang.Throwable -> L20
            r8 = 1
            long r6 = r6 + r8
            r0.f11647V = r6     // Catch: java.lang.Throwable -> L20
            r0.f11646U = r5     // Catch: java.lang.Throwable -> L20
            r0 = r3
        L2c:
            java.lang.Object r4 = r10.f11624U     // Catch: java.lang.Throwable -> L20
            r3.X r4 = (r3.X) r4     // Catch: java.lang.Throwable -> L20
            java.util.ArrayDeque r4 = r4.f11645T     // Catch: java.lang.Throwable -> L20
            java.lang.Object r4 = r4.poll()     // Catch: java.lang.Throwable -> L20
            java.lang.Runnable r4 = (java.lang.Runnable) r4     // Catch: java.lang.Throwable -> L20
            r10.f11623T = r4     // Catch: java.lang.Throwable -> L20
            if (r4 != 0) goto L47
            java.lang.Object r0 = r10.f11624U     // Catch: java.lang.Throwable -> L20
            r3.X r0 = (r3.X) r0     // Catch: java.lang.Throwable -> L20
            r0.f11646U = r3     // Catch: java.lang.Throwable -> L20
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L46
            goto L18
        L46:
            return
        L47:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            boolean r2 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L58
            r1 = r1 | r2
            r2 = 0
            java.lang.Object r3 = r10.f11623T     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            java.lang.Runnable r3 = (java.lang.Runnable) r3     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            r3.run()     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
        L55:
            r10.f11623T = r2     // Catch: java.lang.Throwable -> L58
            goto L2
        L58:
            r0 = move-exception
            goto L83
        L5a:
            r0 = move-exception
            goto L7e
        L5c:
            r3 = move-exception
            r3.Q r4 = r3.X.f11643X     // Catch: java.lang.Throwable -> L5a
            java.util.logging.Logger r4 = r4.a()     // Catch: java.lang.Throwable -> L5a
            java.util.logging.Level r5 = java.util.logging.Level.SEVERE     // Catch: java.lang.Throwable -> L5a
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5a
            r6.<init>()     // Catch: java.lang.Throwable -> L5a
            java.lang.String r7 = "Exception while executing runnable "
            r6.append(r7)     // Catch: java.lang.Throwable -> L5a
            java.lang.Object r7 = r10.f11623T     // Catch: java.lang.Throwable -> L5a
            java.lang.Runnable r7 = (java.lang.Runnable) r7     // Catch: java.lang.Throwable -> L5a
            r6.append(r7)     // Catch: java.lang.Throwable -> L5a
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L5a
            r4.log(r5, r6, r3)     // Catch: java.lang.Throwable -> L5a
            goto L55
        L7e:
            r10.f11623T = r2     // Catch: java.lang.Throwable -> L58
            throw r0     // Catch: java.lang.Throwable -> L58
        L81:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            throw r0     // Catch: java.lang.Throwable -> L58
        L83:
            if (r1 == 0) goto L8c
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            r1.interrupt()
        L8c:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: r3.I.k():void");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(24:56|(1:58)(9:285|286|287|288|(1:290)(2:311|(4:313|292|293|(28:295|(1:297)(1:309)|298|299|301|302|303|60|(2:62|(2:64|(2:66|(2:68|(2:70|(2:72|(1:74)(1:278))(1:279))(1:280))(1:281))(1:282))(1:283))(1:284)|75|76|77|(1:79)(1:275)|80|(1:82)(1:274)|83|(1:85)|87|88|(1:90)(2:271|(8:273|(3:264|265|(6:267|(5:95|(1:97)(3:255|(3:258|(1:260)(1:261)|256)|262)|(1:99)(1:254)|100|(36:102|(1:104)(1:251)|105|(1:107)|108|(1:110)(1:250)|111|(1:113)|(3:249|115|(1:117))|118|(2:245|(18:247|(1:135)|136|(1:138)|139|(2:239|(1:244))(1:143)|144|(3:235|(1:237)|238)|148|(1:150)|151|(1:155)|156|(3:158|(7:160|(1:162)(1:177)|163|(1:165)|166|(4:170|(1:172)|173|(1:175))|176)|178)(9:195|(3:197|(2:200|(5:202|(1:204)(1:209)|205|(1:207)|208))|210)(1:234)|211|(1:213)|214|215|216|217|(5:219|(1:221)(1:229)|(1:225)|(1:227)|228))|179|(3:181|(1:183)(1:192)|(5:185|(1:187)|188|(1:190)|191))|193|194))(1:121)|122|(1:132)|133|(0)|136|(0)|139|(1:141)|239|(1:244)|144|(1:146)|235|(0)|238|148|(0)|151|(2:153|155)|156|(0)(0)|179|(0)|193|194)(2:252|253))|263|(0)(0)|100|(0)(0)))|93|(0)|263|(0)(0)|100|(0)(0)))|91|(0)|93|(0)|263|(0)(0)|100|(0)(0))))|291|292|293|(0))|59|60|(0)(0)|75|76|77|(0)(0)|80|(0)(0)|83|(0)|87|88|(0)(0)|91|(0)|93|(0)|263|(0)(0)|100|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(9:285|286|287|288|(1:290)(2:311|(4:313|292|293|(28:295|(1:297)(1:309)|298|299|301|302|303|60|(2:62|(2:64|(2:66|(2:68|(2:70|(2:72|(1:74)(1:278))(1:279))(1:280))(1:281))(1:282))(1:283))(1:284)|75|76|77|(1:79)(1:275)|80|(1:82)(1:274)|83|(1:85)|87|88|(1:90)(2:271|(8:273|(3:264|265|(6:267|(5:95|(1:97)(3:255|(3:258|(1:260)(1:261)|256)|262)|(1:99)(1:254)|100|(36:102|(1:104)(1:251)|105|(1:107)|108|(1:110)(1:250)|111|(1:113)|(3:249|115|(1:117))|118|(2:245|(18:247|(1:135)|136|(1:138)|139|(2:239|(1:244))(1:143)|144|(3:235|(1:237)|238)|148|(1:150)|151|(1:155)|156|(3:158|(7:160|(1:162)(1:177)|163|(1:165)|166|(4:170|(1:172)|173|(1:175))|176)|178)(9:195|(3:197|(2:200|(5:202|(1:204)(1:209)|205|(1:207)|208))|210)(1:234)|211|(1:213)|214|215|216|217|(5:219|(1:221)(1:229)|(1:225)|(1:227)|228))|179|(3:181|(1:183)(1:192)|(5:185|(1:187)|188|(1:190)|191))|193|194))(1:121)|122|(1:132)|133|(0)|136|(0)|139|(1:141)|239|(1:244)|144|(1:146)|235|(0)|238|148|(0)|151|(2:153|155)|156|(0)(0)|179|(0)|193|194)(2:252|253))|263|(0)(0)|100|(0)(0)))|93|(0)|263|(0)(0)|100|(0)(0)))|91|(0)|93|(0)|263|(0)(0)|100|(0)(0))))|291|292|293|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x045f, code lost:
    
        if (r1.Z() == 1) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x02da, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x02db, code lost:
    
        g3.C1396q0.i(r7);
        r7.f9395X.c(g3.X.K(r3), "Fetching Google App Id failed with exception. appId", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x020c, code lost:
    
        r0 = r23;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x052a  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0557  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x063e  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x080a  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x06a3  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x05da  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0875  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0320 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:271:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x02b8 A[Catch: IllegalStateException -> 0x02da, TryCatch #11 {IllegalStateException -> 0x02da, blocks: (B:77:0x02af, B:80:0x02be, B:83:0x02c6, B:85:0x02ca, B:275:0x02b8), top: B:76:0x02af }] */
    /* JADX WARN: Removed duplicated region for block: B:284:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x01e8 A[Catch: NameNotFoundException -> 0x020c, TryCatch #12 {NameNotFoundException -> 0x020c, blocks: (B:293:0x01dd, B:295:0x01e8, B:297:0x01f4), top: B:292:0x01dd }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02c4 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02ca A[Catch: IllegalStateException -> 0x02da, TRY_LEAVE, TryCatch #11 {IllegalStateException -> 0x02da, blocks: (B:77:0x02af, B:80:0x02be, B:83:0x02c6, B:85:0x02ca, B:275:0x02b8), top: B:76:0x02af }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x037b  */
    /* JADX WARN: Type inference failed for: r2v85, types: [g3.S0] */
    /* JADX WARN: Type inference failed for: r4v22, types: [E2.f, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v23, types: [E2.f, java.lang.Object] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 3042
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r3.I.run():void");
    }

    public String toString() {
        switch (this.f11622S) {
            case 0:
                J1 j12 = new J1(I.class.getSimpleName());
                U.g gVar = new U.g(27);
                ((U.g) j12.f9190U).f3122U = gVar;
                j12.f9190U = gVar;
                gVar.f3121T = (U.g) this.f11624U;
                return j12.toString();
            case Build.API_LEVELS.API_21 /* 21 */:
                Runnable runnable = (Runnable) this.f11623T;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i5 = ((X) this.f11624U).f11646U;
                sb.append(i5 != 1 ? i5 != 2 ? i5 != 3 ? i5 != 4 ? "null" : "RUNNING" : "QUEUED" : "QUEUING" : "IDLE");
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ I(int i5, Object obj, Object obj2, boolean z2) {
        this.f11622S = i5;
        this.f11624U = obj;
        this.f11623T = obj2;
    }

    public I(E2.k kVar, E2.C c6) {
        this.f11622S = 3;
        Objects.requireNonNull(kVar);
        this.f11624U = kVar;
        this.f11623T = c6;
    }

    public I(ServiceConnectionC0161b serviceConnectionC0161b, O2 o22, ServiceConnectionC0161b serviceConnectionC0161b2) {
        this.f11622S = 8;
        this.f11623T = o22;
        this.f11624U = serviceConnectionC0161b;
    }

    public I(C0184d c0184d, N1 n12, Runnable runnable) {
        this.f11622S = 15;
        this.f11623T = n12;
        this.f11624U = runnable;
        Objects.requireNonNull(c0184d);
    }

    public I(C1396q0 c1396q0, G0 g02) {
        this.f11622S = 9;
        this.f11623T = g02;
        Objects.requireNonNull(c1396q0);
        this.f11624U = c1396q0;
    }

    public I(T0 t02, Y2 y22) {
        this.f11622S = 10;
        this.f11623T = y22;
        Objects.requireNonNull(t02);
        this.f11624U = t02;
    }

    public I(T0 t02, C1389o c1389o) {
        this.f11622S = 11;
        this.f11623T = c1389o;
        Objects.requireNonNull(t02);
        this.f11624U = t02;
    }

    public I(ServiceConnectionC1388n1 serviceConnectionC1388n1, g3.J j) {
        this.f11622S = 14;
        this.f11623T = j;
        Objects.requireNonNull(serviceConnectionC1388n1);
        this.f11624U = serviceConnectionC1388n1;
    }

    public I(C1391o1 c1391o1, C1352b1 c1352b1) {
        this.f11622S = 12;
        this.f11623T = c1352b1;
        Objects.requireNonNull(c1391o1);
        this.f11624U = c1391o1;
    }

    public I(C1501n c1501n, AbstractC1497j abstractC1497j) {
        this.f11622S = 17;
        this.f11623T = abstractC1497j;
        Objects.requireNonNull(c1501n);
        this.f11624U = c1501n;
    }

    public I(C1502o c1502o, AbstractC1497j abstractC1497j) {
        this.f11622S = 18;
        this.f11623T = abstractC1497j;
        Objects.requireNonNull(c1502o);
        this.f11624U = c1502o;
    }

    public I(C1502o c1502o, AbstractC1497j abstractC1497j, byte b2) {
        this.f11622S = 19;
        this.f11623T = abstractC1497j;
        Objects.requireNonNull(c1502o);
        this.f11624U = c1502o;
    }

    public I(X x6) {
        this.f11622S = 21;
        this.f11624U = x6;
    }
}
