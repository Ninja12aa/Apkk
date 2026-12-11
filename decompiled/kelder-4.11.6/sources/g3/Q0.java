package g3;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.SystemClock;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.internal.measurement.C0866j3;
import com.google.android.gms.internal.measurement.F6;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Objects;

/* loaded from: classes.dex */
public final class Q0 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ T0 f9290S;

    public Q0(T0 t02) {
        this.f9290S = t02;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0045 A[Catch: all -> 0x0025, RuntimeException -> 0x0028, TryCatch #0 {RuntimeException -> 0x0028, blocks: (B:3:0x0002, B:5:0x0016, B:7:0x001c, B:12:0x0045, B:15:0x004c, B:19:0x005e, B:23:0x006b, B:30:0x002a, B:32:0x0031, B:34:0x003d), top: B:2:0x0002, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(com.google.android.gms.internal.measurement.C0866j3 r9, android.os.Bundle r10) {
        /*
            r8 = this;
            g3.T0 r1 = r8.f9290S
            java.lang.Object r0 = r1.f2277S     // Catch: java.lang.Throwable -> L25 java.lang.RuntimeException -> L28
            g3.q0 r0 = (g3.C1396q0) r0     // Catch: java.lang.Throwable -> L25 java.lang.RuntimeException -> L28
            g3.X r2 = r0.f9713X     // Catch: java.lang.Throwable -> L25 java.lang.RuntimeException -> L28
            g3.C1396q0.i(r2)     // Catch: java.lang.Throwable -> L25 java.lang.RuntimeException -> L28
            g3.V r2 = r2.f9403f0     // Catch: java.lang.Throwable -> L25 java.lang.RuntimeException -> L28
            java.lang.String r3 = "onActivityCreated"
            r2.a(r3)     // Catch: java.lang.Throwable -> L25 java.lang.RuntimeException -> L28
            android.content.Intent r2 = r9.f7394U     // Catch: java.lang.Throwable -> L25 java.lang.RuntimeException -> L28
            if (r2 == 0) goto L7a
            android.net.Uri r3 = r2.getData()     // Catch: java.lang.Throwable -> L25 java.lang.RuntimeException -> L28
            if (r3 == 0) goto L2a
            boolean r4 = r3.isHierarchical()     // Catch: java.lang.Throwable -> L25 java.lang.RuntimeException -> L28
            if (r4 != 0) goto L23
            goto L2a
        L23:
            r5 = r3
            goto L43
        L25:
            r0 = move-exception
            goto La4
        L28:
            r0 = move-exception
            goto L87
        L2a:
            android.os.Bundle r3 = r2.getExtras()     // Catch: java.lang.Throwable -> L25 java.lang.RuntimeException -> L28
            r4 = 0
            if (r3 == 0) goto L42
            java.lang.String r5 = "com.android.vending.referral_url"
            java.lang.String r3 = r3.getString(r5)     // Catch: java.lang.Throwable -> L25 java.lang.RuntimeException -> L28
            boolean r5 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L25 java.lang.RuntimeException -> L28
            if (r5 != 0) goto L42
            android.net.Uri r3 = android.net.Uri.parse(r3)     // Catch: java.lang.Throwable -> L25 java.lang.RuntimeException -> L28
            goto L23
        L42:
            r5 = r4
        L43:
            if (r5 == 0) goto L7a
            boolean r3 = r5.isHierarchical()     // Catch: java.lang.Throwable -> L25 java.lang.RuntimeException -> L28
            if (r3 != 0) goto L4c
            goto L7a
        L4c:
            g3.T1 r3 = r0.f9716a0     // Catch: java.lang.Throwable -> L25 java.lang.RuntimeException -> L28
            g3.C1396q0.g(r3)     // Catch: java.lang.Throwable -> L25 java.lang.RuntimeException -> L28
            boolean r2 = g3.T1.E0(r2)     // Catch: java.lang.Throwable -> L25 java.lang.RuntimeException -> L28
            if (r2 == 0) goto L5b
            java.lang.String r2 = "gs"
        L59:
            r6 = r2
            goto L5e
        L5b:
            java.lang.String r2 = "auto"
            goto L59
        L5e:
            java.lang.String r2 = "referrer"
            java.lang.String r7 = r5.getQueryParameter(r2)     // Catch: java.lang.Throwable -> L25 java.lang.RuntimeException -> L28
            if (r10 != 0) goto L69
            r2 = 1
        L67:
            r4 = r2
            goto L6b
        L69:
            r2 = 0
            goto L67
        L6b:
            g3.o0 r0 = r0.f9714Y     // Catch: java.lang.Throwable -> L25 java.lang.RuntimeException -> L28
            g3.C1396q0.i(r0)     // Catch: java.lang.Throwable -> L25 java.lang.RuntimeException -> L28
            B2.l r2 = new B2.l     // Catch: java.lang.Throwable -> L25 java.lang.RuntimeException -> L28
            r3 = r8
            r2.<init>(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L25 java.lang.RuntimeException -> L28
            r0.L(r2)     // Catch: java.lang.Throwable -> L25 java.lang.RuntimeException -> L28
            goto L97
        L7a:
            java.lang.Object r0 = r1.f2277S
            g3.q0 r0 = (g3.C1396q0) r0
            g3.e1 r0 = r0.f9719d0
            g3.C1396q0.h(r0)
            r0.J(r9, r10)
            return
        L87:
            java.lang.Object r2 = r1.f2277S     // Catch: java.lang.Throwable -> L25
            g3.q0 r2 = (g3.C1396q0) r2     // Catch: java.lang.Throwable -> L25
            g3.X r2 = r2.f9713X     // Catch: java.lang.Throwable -> L25
            g3.C1396q0.i(r2)     // Catch: java.lang.Throwable -> L25
            g3.V r2 = r2.f9395X     // Catch: java.lang.Throwable -> L25
            java.lang.String r3 = "Throwable caught in onActivityCreated"
            r2.b(r0, r3)     // Catch: java.lang.Throwable -> L25
        L97:
            java.lang.Object r0 = r1.f2277S
            g3.q0 r0 = (g3.C1396q0) r0
            g3.e1 r0 = r0.f9719d0
            g3.C1396q0.h(r0)
            r0.J(r9, r10)
            return
        La4:
            java.lang.Object r1 = r1.f2277S
            g3.q0 r1 = (g3.C1396q0) r1
            g3.e1 r1 = r1.f9719d0
            g3.C1396q0.h(r1)
            r1.J(r9, r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.Q0.a(com.google.android.gms.internal.measurement.j3, android.os.Bundle):void");
    }

    public final void b(C0866j3 c0866j3) {
        C1361e1 c1361e1 = ((C1396q0) this.f9290S.f2277S).f9719d0;
        C1396q0.h(c1361e1);
        synchronized (c1361e1.f9540d0) {
            try {
                if (Objects.equals(c1361e1.f9535Y, c0866j3)) {
                    c1361e1.f9535Y = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (((C1396q0) c1361e1.f2277S).f9711V.R()) {
            c1361e1.f9534X.remove(Integer.valueOf(c0866j3.f7392S));
        }
    }

    public final void c(C0866j3 c0866j3) {
        C1396q0 c1396q0 = (C1396q0) this.f9290S.f2277S;
        C1361e1 c1361e1 = c1396q0.f9719d0;
        C1396q0.h(c1361e1);
        synchronized (c1361e1.f9540d0) {
            c1361e1.f9539c0 = false;
            c1361e1.f9536Z = true;
        }
        C1396q0 c1396q02 = (C1396q0) c1361e1.f2277S;
        c1396q02.f9718c0.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (c1396q02.f9711V.R()) {
            C1352b1 M5 = c1361e1.M(c0866j3);
            c1361e1.f9532V = c1361e1.f9531U;
            c1361e1.f9531U = null;
            C1390o0 c1390o0 = c1396q02.f9714Y;
            C1396q0.i(c1390o0);
            c1390o0.L(new F6(c1361e1, M5, elapsedRealtime));
        } else {
            c1361e1.f9531U = null;
            C1390o0 c1390o02 = c1396q02.f9714Y;
            C1396q0.i(c1390o02);
            c1390o02.L(new RunnableC1415x(c1361e1, elapsedRealtime));
        }
        C1414w1 c1414w1 = c1396q0.f9715Z;
        C1396q0.h(c1414w1);
        C1396q0 c1396q03 = (C1396q0) c1414w1.f2277S;
        c1396q03.f9718c0.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        C1390o0 c1390o03 = c1396q03.f9714Y;
        C1396q0.i(c1390o03);
        c1390o03.L(new RunnableC1402s1(c1414w1, elapsedRealtime2, 1));
    }

    public final void d(C0866j3 c0866j3) {
        C1396q0 c1396q0 = (C1396q0) this.f9290S.f2277S;
        C1414w1 c1414w1 = c1396q0.f9715Z;
        C1396q0.h(c1414w1);
        C1396q0 c1396q02 = (C1396q0) c1414w1.f2277S;
        c1396q02.f9718c0.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        C1390o0 c1390o0 = c1396q02.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.L(new RunnableC1402s1(c1414w1, elapsedRealtime, 0));
        C1361e1 c1361e1 = c1396q0.f9719d0;
        C1396q0.h(c1361e1);
        Object obj = c1361e1.f9540d0;
        synchronized (obj) {
            try {
                c1361e1.f9539c0 = true;
                if (!Objects.equals(c0866j3, c1361e1.f9535Y)) {
                    synchronized (obj) {
                        c1361e1.f9535Y = c0866j3;
                        c1361e1.f9536Z = false;
                        C1396q0 c1396q03 = (C1396q0) c1361e1.f2277S;
                        if (c1396q03.f9711V.R()) {
                            c1361e1.f9537a0 = null;
                            C1390o0 c1390o02 = c1396q03.f9714Y;
                            C1396q0.i(c1390o02);
                            c1390o02.L(new RunnableC1358d1(c1361e1, 1));
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C1396q0 c1396q04 = (C1396q0) c1361e1.f2277S;
        if (!c1396q04.f9711V.R()) {
            c1361e1.f9531U = c1361e1.f9537a0;
            C1390o0 c1390o03 = c1396q04.f9714Y;
            C1396q0.i(c1390o03);
            c1390o03.L(new RunnableC1358d1(c1361e1, 0));
            return;
        }
        c1361e1.K(c0866j3.f7393T, c1361e1.M(c0866j3), false);
        C1417y c1417y = ((C1396q0) c1361e1.f2277S).f9721f0;
        C1396q0.e(c1417y);
        C1396q0 c1396q05 = (C1396q0) c1417y.f2277S;
        c1396q05.f9718c0.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        C1390o0 c1390o04 = c1396q05.f9714Y;
        C1396q0.i(c1390o04);
        c1390o04.L(new RunnableC1415x(c1417y, elapsedRealtime2));
    }

    public final void e(C0866j3 c0866j3, Bundle bundle) {
        C1352b1 c1352b1;
        C1361e1 c1361e1 = ((C1396q0) this.f9290S.f2277S).f9719d0;
        C1396q0.h(c1361e1);
        if (!((C1396q0) c1361e1.f2277S).f9711V.R() || bundle == null || (c1352b1 = (C1352b1) c1361e1.f9534X.get(Integer.valueOf(c0866j3.f7392S))) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong(ViewHierarchyConstants.ID_KEY, c1352b1.f9447c);
        bundle2.putString(Constants.NAME, c1352b1.f9445a);
        bundle2.putString("referrer_name", c1352b1.f9446b);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        a(C0866j3.a(activity), bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        b(C0866j3.a(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        c(C0866j3.a(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        d(C0866j3.a(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        e(C0866j3.a(activity), bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
