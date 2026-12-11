package com.google.android.gms.measurement.internal;

import B.B0;
import B2.l;
import F2.C;
import H.k;
import O2.a;
import O2.b;
import U.g;
import Y2.P7;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.facebook.appevents.AppEventsConstants;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.internal.measurement.C0846h3;
import com.google.android.gms.internal.measurement.C0866j3;
import com.google.android.gms.internal.measurement.InterfaceC0776a3;
import com.google.android.gms.internal.measurement.InterfaceC0806d3;
import com.google.android.gms.internal.measurement.InterfaceC0836g3;
import com.google.android.gms.internal.measurement.V2;
import com.google.android.gms.internal.measurement.Y2;
import g3.C1352b1;
import g3.C1361e1;
import g3.C1390o0;
import g3.C1396q0;
import g3.C1403t;
import g3.C1406u;
import g3.C1417y;
import g3.D1;
import g3.E0;
import g3.F0;
import g3.F1;
import g3.G;
import g3.J0;
import g3.K0;
import g3.M0;
import g3.N0;
import g3.O;
import g3.O0;
import g3.Q0;
import g3.RunnableC1348a0;
import g3.RunnableC1393p0;
import g3.T0;
import g3.T1;
import g3.U1;
import g3.V;
import g3.X;
import g3.X0;
import g3.Z0;
import h0.C1434e;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import r3.I;

@DynamiteApi
/* loaded from: classes.dex */
public class AppMeasurementDynamiteService extends V2 {

    /* renamed from: c, reason: collision with root package name */
    public C1396q0 f8023c;

    /* renamed from: d, reason: collision with root package name */
    public final C1434e f8024d;

    public AppMeasurementDynamiteService() {
        super("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        this.f8023c = null;
        this.f8024d = new C1434e(0);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void beginAdUnitExposure(String str, long j) {
        e();
        C1417y c1417y = this.f8023c.f9721f0;
        C1396q0.e(c1417y);
        c1417y.D(j, str);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        e();
        T0 t02 = this.f8023c.f9720e0;
        C1396q0.h(t02);
        t02.Q(str, str2, bundle);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void clearMeasurementEnabled(long j) {
        e();
        T0 t02 = this.f8023c.f9720e0;
        C1396q0.h(t02);
        t02.D();
        C1390o0 c1390o0 = ((C1396q0) t02.f2277S).f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.L(new k(t02, (Boolean) null));
    }

    public final void e() {
        if (this.f8023c == null) {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void endAdUnitExposure(String str, long j) {
        e();
        C1417y c1417y = this.f8023c.f9721f0;
        C1396q0.e(c1417y);
        c1417y.E(j, str);
    }

    public final void f(String str, Y2 y22) {
        e();
        T1 t12 = this.f8023c.f9716a0;
        C1396q0.g(t12);
        t12.p0(str, y22);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void generateEventId(Y2 y22) {
        e();
        T1 t12 = this.f8023c.f9716a0;
        C1396q0.g(t12);
        long A02 = t12.A0();
        e();
        T1 t13 = this.f8023c.f9716a0;
        C1396q0.g(t13);
        t13.q0(y22, A02);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void getAppInstanceId(Y2 y22) {
        e();
        C1390o0 c1390o0 = this.f8023c.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.L(new RunnableC1393p0(this, y22, 0));
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void getCachedAppInstanceId(Y2 y22) {
        e();
        T0 t02 = this.f8023c.f9720e0;
        C1396q0.h(t02);
        f((String) t02.f9313Y.get(), y22);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void getConditionalUserProperties(String str, String str2, Y2 y22) {
        e();
        C1390o0 c1390o0 = this.f8023c.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.L(new P7((Object) this, (Object) y22, str, (Object) str2, 5));
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void getCurrentScreenClass(Y2 y22) {
        e();
        T0 t02 = this.f8023c.f9720e0;
        C1396q0.h(t02);
        C1361e1 c1361e1 = ((C1396q0) t02.f2277S).f9719d0;
        C1396q0.h(c1361e1);
        C1352b1 c1352b1 = c1361e1.f9531U;
        f(c1352b1 != null ? c1352b1.f9446b : null, y22);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void getCurrentScreenName(Y2 y22) {
        e();
        T0 t02 = this.f8023c.f9720e0;
        C1396q0.h(t02);
        C1361e1 c1361e1 = ((C1396q0) t02.f2277S).f9719d0;
        C1396q0.h(c1361e1);
        C1352b1 c1352b1 = c1361e1.f9531U;
        f(c1352b1 != null ? c1352b1.f9445a : null, y22);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void getGmpAppId(Y2 y22) {
        e();
        T0 t02 = this.f8023c.f9720e0;
        C1396q0.h(t02);
        f(t02.R(), y22);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void getMaxUserProperties(String str, Y2 y22) {
        e();
        T0 t02 = this.f8023c.f9720e0;
        C1396q0.h(t02);
        C.e(str);
        ((C1396q0) t02.f2277S).getClass();
        e();
        T1 t12 = this.f8023c.f9716a0;
        C1396q0.g(t12);
        t12.r0(y22, 25);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void getSessionId(Y2 y22) {
        e();
        T0 t02 = this.f8023c.f9720e0;
        C1396q0.h(t02);
        C1390o0 c1390o0 = ((C1396q0) t02.f2277S).f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.L(new I(t02, y22));
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void getTestFlag(Y2 y22, int i5) {
        e();
        if (i5 == 0) {
            T1 t12 = this.f8023c.f9716a0;
            C1396q0.g(t12);
            T0 t02 = this.f8023c.f9720e0;
            C1396q0.h(t02);
            AtomicReference atomicReference = new AtomicReference();
            C1390o0 c1390o0 = ((C1396q0) t02.f2277S).f9714Y;
            C1396q0.i(c1390o0);
            t12.p0((String) c1390o0.M(atomicReference, 15000L, "String test flag value", new M0(t02, atomicReference, 1)), y22);
            return;
        }
        if (i5 == 1) {
            T1 t13 = this.f8023c.f9716a0;
            C1396q0.g(t13);
            T0 t03 = this.f8023c.f9720e0;
            C1396q0.h(t03);
            AtomicReference atomicReference2 = new AtomicReference();
            C1390o0 c1390o02 = ((C1396q0) t03.f2277S).f9714Y;
            C1396q0.i(c1390o02);
            t13.q0(y22, ((Long) c1390o02.M(atomicReference2, 15000L, "long test flag value", new O0(t03, atomicReference2, 0))).longValue());
            return;
        }
        if (i5 == 2) {
            T1 t14 = this.f8023c.f9716a0;
            C1396q0.g(t14);
            T0 t04 = this.f8023c.f9720e0;
            C1396q0.h(t04);
            AtomicReference atomicReference3 = new AtomicReference();
            C1390o0 c1390o03 = ((C1396q0) t04.f2277S).f9714Y;
            C1396q0.i(c1390o03);
            double doubleValue = ((Double) c1390o03.M(atomicReference3, 15000L, "double test flag value", new O0(t04, atomicReference3, 1))).doubleValue();
            Bundle bundle = new Bundle();
            bundle.putDouble("r", doubleValue);
            try {
                y22.n(bundle);
                return;
            } catch (RemoteException e6) {
                X x6 = ((C1396q0) t14.f2277S).f9713X;
                C1396q0.i(x6);
                x6.f9398a0.b(e6, "Error returning double value to wrapper");
                return;
            }
        }
        if (i5 == 3) {
            T1 t15 = this.f8023c.f9716a0;
            C1396q0.g(t15);
            T0 t05 = this.f8023c.f9720e0;
            C1396q0.h(t05);
            AtomicReference atomicReference4 = new AtomicReference();
            C1390o0 c1390o04 = ((C1396q0) t05.f2277S).f9714Y;
            C1396q0.i(c1390o04);
            t15.r0(y22, ((Integer) c1390o04.M(atomicReference4, 15000L, "int test flag value", new M0(t05, atomicReference4, 2))).intValue());
            return;
        }
        if (i5 != 4) {
            return;
        }
        T1 t16 = this.f8023c.f9716a0;
        C1396q0.g(t16);
        T0 t06 = this.f8023c.f9720e0;
        C1396q0.h(t06);
        AtomicReference atomicReference5 = new AtomicReference();
        C1390o0 c1390o05 = ((C1396q0) t06.f2277S).f9714Y;
        C1396q0.i(c1390o05);
        t16.t0(y22, ((Boolean) c1390o05.M(atomicReference5, 15000L, "boolean test flag value", new M0(t06, atomicReference5, 0))).booleanValue());
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void getUserProperties(String str, String str2, boolean z2, Y2 y22) {
        e();
        C1390o0 c1390o0 = this.f8023c.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.L(new l(this, y22, str, str2, z2));
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void initForTests(Map map) {
        e();
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void initialize(a aVar, C0846h3 c0846h3, long j) {
        C1396q0 c1396q0 = this.f8023c;
        if (c1396q0 == null) {
            Context context = (Context) b.N(aVar);
            C.h(context);
            this.f8023c = C1396q0.r(context, c0846h3, Long.valueOf(j), null);
        } else {
            X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            x6.f9398a0.a("Attempting to initialize multiple times");
        }
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void initializeWithElapsedTime(a aVar, C0846h3 c0846h3, long j, long j6) {
        C1396q0 c1396q0 = this.f8023c;
        if (c1396q0 == null) {
            Context context = (Context) b.N(aVar);
            C.h(context);
            this.f8023c = C1396q0.r(context, c0846h3, Long.valueOf(j), Long.valueOf(j6));
        } else {
            X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            x6.f9398a0.a("Attempting to initialize multiple times");
        }
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void isDataCollectionEnabled(Y2 y22) {
        e();
        C1390o0 c1390o0 = this.f8023c.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.L(new RunnableC1393p0(this, y22, 1));
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void logEvent(String str, String str2, Bundle bundle, boolean z2, boolean z6, long j) {
        e();
        T0 t02 = this.f8023c.f9720e0;
        C1396q0.h(t02);
        t02.H(str, str2, bundle, z2, z6, j, 0L);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void logEventAndBundle(String str, String str2, Bundle bundle, Y2 y22, long j) {
        e();
        C.e(str2);
        String str3 = true != this.f8023c.f9711V.N(null, G.f9127f1) ? "app" : "auto";
        (bundle != null ? new Bundle(bundle) : new Bundle()).putString("_o", str3);
        C1406u c1406u = new C1406u(str2, new C1403t(bundle), str3, j, 0L);
        C1390o0 c1390o0 = this.f8023c.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.L(new P7(this, y22, c1406u, str));
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void logEventWithElapsedTime(String str, String str2, Bundle bundle, boolean z2, boolean z6, long j, long j6) {
        e();
        T0 t02 = this.f8023c.f9720e0;
        C1396q0.h(t02);
        t02.H(str, str2, bundle, z2, z6, j, j6);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void logHealthData(int i5, String str, a aVar, a aVar2, a aVar3) {
        e();
        Object N5 = aVar == null ? null : b.N(aVar);
        Object N6 = aVar2 == null ? null : b.N(aVar2);
        Object N7 = aVar3 != null ? b.N(aVar3) : null;
        X x6 = this.f8023c.f9713X;
        C1396q0.i(x6);
        x6.L(i5, true, false, str, N5, N6, N7);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void onActivityCreated(a aVar, Bundle bundle, long j) {
        e();
        Activity activity = (Activity) b.N(aVar);
        C.h(activity);
        onActivityCreatedByScionActivityInfo(C0866j3.a(activity), bundle, j);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void onActivityCreatedByScionActivityInfo(C0866j3 c0866j3, Bundle bundle, long j) {
        e();
        T0 t02 = this.f8023c.f9720e0;
        C1396q0.h(t02);
        Q0 q0 = t02.f9309U;
        if (q0 != null) {
            T0 t03 = this.f8023c.f9720e0;
            C1396q0.h(t03);
            t03.V();
            q0.a(c0866j3, bundle);
        }
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void onActivityDestroyed(a aVar, long j) {
        e();
        Activity activity = (Activity) b.N(aVar);
        C.h(activity);
        onActivityDestroyedByScionActivityInfo(C0866j3.a(activity), j);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void onActivityDestroyedByScionActivityInfo(C0866j3 c0866j3, long j) {
        e();
        T0 t02 = this.f8023c.f9720e0;
        C1396q0.h(t02);
        Q0 q0 = t02.f9309U;
        if (q0 != null) {
            T0 t03 = this.f8023c.f9720e0;
            C1396q0.h(t03);
            t03.V();
            q0.b(c0866j3);
        }
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void onActivityPaused(a aVar, long j) {
        e();
        Activity activity = (Activity) b.N(aVar);
        C.h(activity);
        onActivityPausedByScionActivityInfo(C0866j3.a(activity), j);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void onActivityPausedByScionActivityInfo(C0866j3 c0866j3, long j) {
        e();
        T0 t02 = this.f8023c.f9720e0;
        C1396q0.h(t02);
        Q0 q0 = t02.f9309U;
        if (q0 != null) {
            T0 t03 = this.f8023c.f9720e0;
            C1396q0.h(t03);
            t03.V();
            q0.c(c0866j3);
        }
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void onActivityResumed(a aVar, long j) {
        e();
        Activity activity = (Activity) b.N(aVar);
        C.h(activity);
        onActivityResumedByScionActivityInfo(C0866j3.a(activity), j);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void onActivityResumedByScionActivityInfo(C0866j3 c0866j3, long j) {
        e();
        T0 t02 = this.f8023c.f9720e0;
        C1396q0.h(t02);
        Q0 q0 = t02.f9309U;
        if (q0 != null) {
            T0 t03 = this.f8023c.f9720e0;
            C1396q0.h(t03);
            t03.V();
            q0.d(c0866j3);
        }
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void onActivitySaveInstanceState(a aVar, Y2 y22, long j) {
        e();
        Activity activity = (Activity) b.N(aVar);
        C.h(activity);
        onActivitySaveInstanceStateByScionActivityInfo(C0866j3.a(activity), y22, j);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void onActivitySaveInstanceStateByScionActivityInfo(C0866j3 c0866j3, Y2 y22, long j) {
        e();
        T0 t02 = this.f8023c.f9720e0;
        C1396q0.h(t02);
        Q0 q0 = t02.f9309U;
        Bundle bundle = new Bundle();
        if (q0 != null) {
            T0 t03 = this.f8023c.f9720e0;
            C1396q0.h(t03);
            t03.V();
            q0.e(c0866j3, bundle);
        }
        try {
            y22.n(bundle);
        } catch (RemoteException e6) {
            X x6 = this.f8023c.f9713X;
            C1396q0.i(x6);
            x6.f9398a0.b(e6, "Error returning bundle value to wrapper");
        }
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void onActivityStarted(a aVar, long j) {
        e();
        Activity activity = (Activity) b.N(aVar);
        C.h(activity);
        onActivityStartedByScionActivityInfo(C0866j3.a(activity), j);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void onActivityStartedByScionActivityInfo(C0866j3 c0866j3, long j) {
        e();
        T0 t02 = this.f8023c.f9720e0;
        C1396q0.h(t02);
        if (t02.f9309U != null) {
            T0 t03 = this.f8023c.f9720e0;
            C1396q0.h(t03);
            t03.V();
        }
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void onActivityStopped(a aVar, long j) {
        e();
        Activity activity = (Activity) b.N(aVar);
        C.h(activity);
        onActivityStoppedByScionActivityInfo(C0866j3.a(activity), j);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void onActivityStoppedByScionActivityInfo(C0866j3 c0866j3, long j) {
        e();
        T0 t02 = this.f8023c.f9720e0;
        C1396q0.h(t02);
        if (t02.f9309U != null) {
            T0 t03 = this.f8023c.f9720e0;
            C1396q0.h(t03);
            t03.V();
        }
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void performAction(Bundle bundle, Y2 y22, long j) {
        e();
        y22.n(null);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void registerOnMeasurementEventListener(InterfaceC0806d3 interfaceC0806d3) {
        Object obj;
        e();
        C1434e c1434e = this.f8024d;
        synchronized (c1434e) {
            try {
                obj = (F0) c1434e.get(Integer.valueOf(interfaceC0806d3.b()));
                if (obj == null) {
                    obj = new U1(this, interfaceC0806d3);
                    c1434e.put(Integer.valueOf(interfaceC0806d3.b()), obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        T0 t02 = this.f8023c.f9720e0;
        C1396q0.h(t02);
        t02.D();
        if (t02.f9311W.add(obj)) {
            return;
        }
        X x6 = ((C1396q0) t02.f2277S).f9713X;
        C1396q0.i(x6);
        x6.f9398a0.a("OnEventListener already registered");
    }

    @Override // com.google.android.gms.internal.measurement.W2
    @Deprecated
    public void resetAnalyticsData(long j) {
        e();
        T0 t02 = this.f8023c.f9720e0;
        C1396q0.h(t02);
        t02.f9313Y.set(null);
        C1390o0 c1390o0 = ((C1396q0) t02.f2277S).f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.L(new K0(t02, j, 1));
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void resetAnalyticsDataWithElapsedTime(long j, long j6) {
        e();
        T0 t02 = this.f8023c.f9720e0;
        C1396q0.h(t02);
        t02.f9313Y.set(null);
        C1390o0 c1390o0 = ((C1396q0) t02.f2277S).f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.L(new K0(t02, j, 1));
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void retrieveAndUploadBatches(InterfaceC0776a3 interfaceC0776a3) {
        Z0 z02;
        e();
        T0 t02 = this.f8023c.f9720e0;
        C1396q0.h(t02);
        t02.D();
        C1396q0 c1396q0 = (C1396q0) t02.f2277S;
        C1390o0 c1390o0 = c1396q0.f9714Y;
        C1396q0.i(c1390o0);
        if (c1390o0.I()) {
            X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            x6.f9395X.a("Cannot retrieve and upload batches from analytics worker thread");
            return;
        }
        C1390o0 c1390o02 = c1396q0.f9714Y;
        C1396q0.i(c1390o02);
        if (Thread.currentThread() == c1390o02.f9677V) {
            X x7 = c1396q0.f9713X;
            C1396q0.i(x7);
            x7.f9395X.a("Cannot retrieve and upload batches from analytics network thread");
            return;
        }
        if (I3.a.k()) {
            X x8 = c1396q0.f9713X;
            C1396q0.i(x8);
            x8.f9395X.a("Cannot retrieve and upload batches from main thread");
            return;
        }
        X x9 = c1396q0.f9713X;
        C1396q0.i(x9);
        x9.f9403f0.a("[sgtm] Started client-side batch upload work.");
        boolean z2 = false;
        int i5 = 0;
        int i6 = 0;
        while (!z2) {
            X x10 = c1396q0.f9713X;
            C1396q0.i(x10);
            x10.f9403f0.a("[sgtm] Getting upload batches from service (FE)");
            AtomicReference atomicReference = new AtomicReference();
            C1390o0 c1390o03 = c1396q0.f9714Y;
            C1396q0.i(c1390o03);
            c1390o03.M(atomicReference, 10000L, "[sgtm] Getting upload batches", new O0(t02, atomicReference, 3, false));
            F1 f12 = (F1) atomicReference.get();
            if (f12 == null) {
                break;
            }
            ArrayList arrayList = f12.f9059S;
            if (arrayList.isEmpty()) {
                break;
            }
            X x11 = c1396q0.f9713X;
            C1396q0.i(x11);
            x11.f9403f0.b(Integer.valueOf(arrayList.size()), "[sgtm] Retrieved upload batches. count");
            i5 += arrayList.size();
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z2 = false;
                    break;
                }
                D1 d12 = (D1) it.next();
                try {
                    URL url = new URI(d12.f9047U).toURL();
                    AtomicReference atomicReference2 = new AtomicReference();
                    O q2 = ((C1396q0) t02.f2277S).q();
                    q2.D();
                    C.h(q2.f9253Y);
                    String str = q2.f9253Y;
                    C1396q0 c1396q02 = (C1396q0) t02.f2277S;
                    X x12 = c1396q02.f9713X;
                    C1396q0.i(x12);
                    V v3 = x12.f9403f0;
                    Long valueOf = Long.valueOf(d12.f9045S);
                    v3.d("[sgtm] Uploading data from app. row_id, url, uncompressed size", valueOf, d12.f9047U, Integer.valueOf(d12.f9046T.length));
                    if (!TextUtils.isEmpty(d12.f9051Y)) {
                        X x13 = c1396q02.f9713X;
                        C1396q0.i(x13);
                        x13.f9403f0.c(valueOf, "[sgtm] Uploading data from app. row_id", d12.f9051Y);
                    }
                    HashMap hashMap = new HashMap();
                    Bundle bundle = d12.f9048V;
                    for (String str2 : bundle.keySet()) {
                        String string = bundle.getString(str2);
                        if (!TextUtils.isEmpty(string)) {
                            hashMap.put(str2, string);
                        }
                    }
                    X0 x02 = c1396q02.f9722g0;
                    C1396q0.i(x02);
                    byte[] bArr = d12.f9046T;
                    B0 b02 = new B0(t02, atomicReference2, d12, 29);
                    x02.E();
                    C.h(url);
                    C.h(bArr);
                    C1390o0 c1390o04 = ((C1396q0) x02.f2277S).f9714Y;
                    C1396q0.i(c1390o04);
                    c1390o04.O(new RunnableC1348a0(x02, str, url, bArr, hashMap, b02));
                    try {
                        T1 t12 = c1396q02.f9716a0;
                        C1396q0.g(t12);
                        C1396q0 c1396q03 = (C1396q0) t12.f2277S;
                        c1396q03.f9718c0.getClass();
                        long currentTimeMillis = System.currentTimeMillis() + 60000;
                        synchronized (atomicReference2) {
                            for (long j = 60000; atomicReference2.get() == null && j > 0; j = currentTimeMillis - System.currentTimeMillis()) {
                                try {
                                    atomicReference2.wait(j);
                                    c1396q03.f9718c0.getClass();
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    } catch (InterruptedException unused) {
                        X x14 = ((C1396q0) t02.f2277S).f9713X;
                        C1396q0.i(x14);
                        x14.f9398a0.a("[sgtm] Interrupted waiting for uploading batch");
                    }
                    z02 = atomicReference2.get() == null ? Z0.UNKNOWN : (Z0) atomicReference2.get();
                } catch (MalformedURLException | URISyntaxException e6) {
                    X x15 = ((C1396q0) t02.f2277S).f9713X;
                    C1396q0.i(x15);
                    x15.f9395X.d("[sgtm] Bad upload url for row_id", d12.f9047U, Long.valueOf(d12.f9045S), e6);
                    z02 = Z0.FAILURE;
                }
                if (z02 != Z0.SUCCESS) {
                    if (z02 == Z0.BACKOFF) {
                        z2 = true;
                        break;
                    }
                } else {
                    i6++;
                }
            }
        }
        X x16 = c1396q0.f9713X;
        C1396q0.i(x16);
        x16.f9403f0.c(Integer.valueOf(i5), "[sgtm] Completed client-side batch upload work. total, success", Integer.valueOf(i6));
        try {
            interfaceC0776a3.a();
        } catch (RemoteException e7) {
            C1396q0 c1396q04 = this.f8023c;
            C.h(c1396q04);
            X x17 = c1396q04.f9713X;
            C1396q0.i(x17);
            x17.f9398a0.b(e7, "Failed to call IDynamiteUploadBatchesCallback");
        }
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void setConditionalUserProperty(Bundle bundle, long j) {
        e();
        if (bundle == null) {
            X x6 = this.f8023c.f9713X;
            C1396q0.i(x6);
            x6.f9395X.a("Conditional user property must not be null");
        } else {
            T0 t02 = this.f8023c.f9720e0;
            C1396q0.h(t02);
            t02.P(bundle, j);
        }
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void setConsent(Bundle bundle, long j) {
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void setConsentThirdParty(Bundle bundle, long j) {
        e();
        T0 t02 = this.f8023c.f9720e0;
        C1396q0.h(t02);
        t02.W(bundle, -20, j);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void setCurrentScreen(a aVar, String str, String str2, long j) {
        e();
        Activity activity = (Activity) b.N(aVar);
        C.h(activity);
        setCurrentScreenByScionActivityInfo(C0866j3.a(activity), str, str2, j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0087, code lost:
    
        if (r3 > 500) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00af, code lost:
    
        if (r3 > 500) goto L34;
     */
    @Override // com.google.android.gms.internal.measurement.W2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setCurrentScreenByScionActivityInfo(com.google.android.gms.internal.measurement.C0866j3 r6, java.lang.String r7, java.lang.String r8, long r9) {
        /*
            r5 = this;
            r5.e()
            g3.q0 r9 = r5.f8023c
            g3.e1 r9 = r9.f9719d0
            g3.C1396q0.h(r9)
            java.lang.Object r10 = r9.f2277S
            g3.q0 r10 = (g3.C1396q0) r10
            g3.g r0 = r10.f9711V
            boolean r0 = r0.R()
            if (r0 != 0) goto L23
            g3.X r6 = r10.f9713X
            g3.C1396q0.i(r6)
            g3.V r6 = r6.f9400c0
            java.lang.String r7 = "setCurrentScreen cannot be called while screen reporting is disabled."
            r6.a(r7)
            return
        L23:
            g3.b1 r0 = r9.f9531U
            if (r0 != 0) goto L34
            g3.X r6 = r10.f9713X
            g3.C1396q0.i(r6)
            g3.V r6 = r6.f9400c0
            java.lang.String r7 = "setCurrentScreen cannot be called while no activity active"
            r6.a(r7)
            return
        L34:
            java.util.concurrent.ConcurrentHashMap r1 = r9.f9534X
            int r2 = r6.f7392S
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r3 = r1.get(r2)
            if (r3 != 0) goto L4f
            g3.X r6 = r10.f9713X
            g3.C1396q0.i(r6)
            g3.V r6 = r6.f9400c0
            java.lang.String r7 = "setCurrentScreen must be called with an activity in the activity lifecycle"
            r6.a(r7)
            return
        L4f:
            if (r8 != 0) goto L57
            java.lang.String r8 = r6.f7393T
            java.lang.String r8 = r9.H(r8)
        L57:
            java.lang.String r3 = r0.f9446b
            java.lang.String r0 = r0.f9445a
            boolean r3 = java.util.Objects.equals(r3, r8)
            boolean r0 = java.util.Objects.equals(r0, r7)
            if (r3 == 0) goto L74
            if (r0 == 0) goto L74
            g3.X r6 = r10.f9713X
            g3.C1396q0.i(r6)
            g3.V r6 = r6.f9400c0
            java.lang.String r7 = "setCurrentScreen cannot be called with the same class and name"
            r6.a(r7)
            return
        L74:
            r0 = 500(0x1f4, float:7.0E-43)
            if (r7 == 0) goto L9e
            int r3 = r7.length()
            if (r3 <= 0) goto L89
            int r3 = r7.length()
            g3.g r4 = r10.f9711V
            r4.getClass()
            if (r3 <= r0) goto L9e
        L89:
            g3.X r6 = r10.f9713X
            g3.C1396q0.i(r6)
            g3.V r6 = r6.f9400c0
            int r7 = r7.length()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.String r8 = "Invalid screen name length in setCurrentScreen. Length"
            r6.b(r7, r8)
            return
        L9e:
            if (r8 == 0) goto Lc6
            int r3 = r8.length()
            if (r3 <= 0) goto Lb1
            int r3 = r8.length()
            g3.g r4 = r10.f9711V
            r4.getClass()
            if (r3 <= r0) goto Lc6
        Lb1:
            g3.X r6 = r10.f9713X
            g3.C1396q0.i(r6)
            g3.V r6 = r6.f9400c0
            int r7 = r8.length()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.String r8 = "Invalid class name length in setCurrentScreen. Length"
            r6.b(r7, r8)
            return
        Lc6:
            g3.X r0 = r10.f9713X
            g3.C1396q0.i(r0)
            g3.V r0 = r0.f9403f0
            if (r7 != 0) goto Ld2
            java.lang.String r3 = "null"
            goto Ld3
        Ld2:
            r3 = r7
        Ld3:
            java.lang.String r4 = "Setting current screen to name, class"
            r0.c(r3, r4, r8)
            g3.b1 r0 = new g3.b1
            g3.T1 r10 = r10.f9716a0
            g3.C1396q0.g(r10)
            long r3 = r10.A0()
            r0.<init>(r7, r8, r3)
            r1.put(r2, r0)
            java.lang.String r6 = r6.f7393T
            r7 = 1
            r9.K(r6, r0, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.AppMeasurementDynamiteService.setCurrentScreenByScionActivityInfo(com.google.android.gms.internal.measurement.j3, java.lang.String, java.lang.String, long):void");
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void setDataCollectionEnabled(boolean z2) {
        e();
        T0 t02 = this.f8023c.f9720e0;
        C1396q0.h(t02);
        t02.D();
        C1390o0 c1390o0 = ((C1396q0) t02.f2277S).f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.L(new J0(t02, z2));
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void setDefaultEventParameters(Bundle bundle) {
        e();
        T0 t02 = this.f8023c.f9720e0;
        C1396q0.h(t02);
        Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        C1390o0 c1390o0 = ((C1396q0) t02.f2277S).f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.L(new N0(t02, bundle2, 1));
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void setEventInterceptor(InterfaceC0806d3 interfaceC0806d3) {
        e();
        g gVar = new g(24, this, interfaceC0806d3, false);
        C1390o0 c1390o0 = this.f8023c.f9714Y;
        C1396q0.i(c1390o0);
        if (!c1390o0.I()) {
            C1390o0 c1390o02 = this.f8023c.f9714Y;
            C1396q0.i(c1390o02);
            c1390o02.L(new k(12, this, gVar, false));
            return;
        }
        T0 t02 = this.f8023c.f9720e0;
        C1396q0.h(t02);
        t02.C();
        t02.D();
        E0 e02 = t02.f9310V;
        if (gVar != e02) {
            C.k(e02 == null, "EventInterceptor already set.");
        }
        t02.f9310V = gVar;
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void setInstanceIdProvider(InterfaceC0836g3 interfaceC0836g3) {
        e();
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void setMeasurementEnabled(boolean z2, long j) {
        e();
        T0 t02 = this.f8023c.f9720e0;
        C1396q0.h(t02);
        Boolean valueOf = Boolean.valueOf(z2);
        t02.D();
        C1390o0 c1390o0 = ((C1396q0) t02.f2277S).f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.L(new k(t02, valueOf));
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void setMinimumSessionDuration(long j) {
        e();
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void setSessionTimeoutDuration(long j) {
        e();
        T0 t02 = this.f8023c.f9720e0;
        C1396q0.h(t02);
        C1390o0 c1390o0 = ((C1396q0) t02.f2277S).f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.L(new K0(t02, j, 0));
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void setSgtmDebugInfo(Intent intent) {
        e();
        T0 t02 = this.f8023c.f9720e0;
        C1396q0.h(t02);
        Uri data = intent.getData();
        C1396q0 c1396q0 = (C1396q0) t02.f2277S;
        if (data == null) {
            X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            x6.f9401d0.a("Activity intent has no data. Preview Mode was not enabled.");
            return;
        }
        String queryParameter = data.getQueryParameter("sgtm_debug_enable");
        if (queryParameter == null || !queryParameter.equals(AppEventsConstants.EVENT_PARAM_VALUE_YES)) {
            X x7 = c1396q0.f9713X;
            C1396q0.i(x7);
            x7.f9401d0.a("[sgtm] Preview Mode was not enabled.");
            c1396q0.f9711V.f9554U = null;
            return;
        }
        String queryParameter2 = data.getQueryParameter("sgtm_preview_key");
        if (TextUtils.isEmpty(queryParameter2)) {
            return;
        }
        X x8 = c1396q0.f9713X;
        C1396q0.i(x8);
        x8.f9401d0.b(queryParameter2, "[sgtm] Preview Mode was enabled. Using the sgtmPreviewKey: ");
        c1396q0.f9711V.f9554U = queryParameter2;
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void setUserId(String str, long j) {
        e();
        T0 t02 = this.f8023c.f9720e0;
        C1396q0.h(t02);
        C1396q0 c1396q0 = (C1396q0) t02.f2277S;
        if (str != null && TextUtils.isEmpty(str)) {
            X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            x6.f9398a0.a("User ID must be non-empty or null");
        } else {
            C1390o0 c1390o0 = c1396q0.f9714Y;
            C1396q0.i(c1390o0);
            c1390o0.L(new k(14, t02, str));
            t02.M(null, "_id", str, true, j);
        }
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void setUserProperty(String str, String str2, a aVar, boolean z2, long j) {
        e();
        Object N5 = b.N(aVar);
        T0 t02 = this.f8023c.f9720e0;
        C1396q0.h(t02);
        t02.M(str, str2, N5, z2, j);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public void unregisterOnMeasurementEventListener(InterfaceC0806d3 interfaceC0806d3) {
        Object obj;
        e();
        C1434e c1434e = this.f8024d;
        synchronized (c1434e) {
            obj = (F0) c1434e.remove(Integer.valueOf(interfaceC0806d3.b()));
        }
        if (obj == null) {
            obj = new U1(this, interfaceC0806d3);
        }
        T0 t02 = this.f8023c.f9720e0;
        C1396q0.h(t02);
        t02.D();
        if (t02.f9311W.remove(obj)) {
            return;
        }
        X x6 = ((C1396q0) t02.f2277S).f9713X;
        C1396q0.i(x6);
        x6.f9398a0.a("OnEventListener had not been registered");
    }
}
