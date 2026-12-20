package com.google.android.gms.measurement.internal;

import A5.b;
import A5.c;
import S5.C;
import S5.C1133m;
import S5.C1178s3;
import S5.C1198v2;
import S5.C1223z;
import S5.C6;
import S5.D6;
import S5.E0;
import S5.E4;
import S5.H2;
import S5.I4;
import S5.I5;
import S5.InterfaceC1051b4;
import S5.K3;
import S5.N2;
import S5.R4;
import S5.RunnableC1083f4;
import S5.RunnableC1099h4;
import S5.RunnableC1100h5;
import S5.RunnableC1114j3;
import S5.RunnableC1115j4;
import S5.RunnableC1145n4;
import S5.RunnableC1152o4;
import S5.RunnableC1186t4;
import S5.RunnableC1200v4;
import S5.RunnableC1207w4;
import S5.RunnableC1214x4;
import S5.RunnableC1221y4;
import S5.RunnableC1228z4;
import S5.z6;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.internal.measurement.AbstractBinderC1741l5;
import com.google.android.gms.internal.measurement.B5;
import com.google.android.gms.internal.measurement.C1574b7;
import com.google.android.gms.internal.measurement.C1693i7;
import com.google.android.gms.internal.measurement.C1945x6;
import com.google.android.gms.internal.measurement.C1978z5;
import com.google.android.gms.internal.measurement.InterfaceC1809p5;
import com.google.android.gms.internal.measurement.InterfaceC1859s5;
import com.google.android.gms.internal.measurement.InterfaceC1910v5;
import com.google.android.gms.internal.measurement.InterfaceC1961y5;
import com.google.android.gms.internal.measurement.V6;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicReference;
import p080f0.a;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
@DynamiteApi
public class AppMeasurementDynamiteService extends AbstractBinderC1741l5 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C1178s3 f19462e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f19463f = new a();

    public final void M3() {
        if (this.f19462e == null) {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }

    public final void T3(String str, InterfaceC1809p5 interfaceC1809p5) {
        M3();
        z6 z6Var = this.f19462e.f7583i;
        C1178s3.k(z6Var);
        z6Var.W(str, interfaceC1809p5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void beginAdUnitExposure(@NonNull String str, long j10) {
        M3();
        E0 e10 = this.f19462e.f7588n;
        C1178s3.j(e10);
        e10.h(j10, str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void clearConditionalUserProperty(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle) {
        M3();
        R4 r10 = this.f19462e.f7587m;
        C1178s3.l(r10);
        r10.y(str, str2, bundle);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void clearMeasurementEnabled(long j10) {
        M3();
        R4 r10 = this.f19462e.f7587m;
        C1178s3.l(r10);
        r10.h();
        V6 v10 = r10.f7124a.f7581g;
        C1178s3.m(v10);
        v10.q(new RunnableC1228z4(r10, null));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void endAdUnitExposure(@NonNull String str, long j10) {
        M3();
        E0 e10 = this.f19462e.f7588n;
        C1178s3.j(e10);
        e10.i(j10, str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void generateEventId(InterfaceC1809p5 interfaceC1809p5) {
        M3();
        z6 z6Var = this.f19462e.f7583i;
        C1178s3.k(z6Var);
        long jJ0 = z6Var.j0();
        M3();
        z6 z6Var2 = this.f19462e.f7583i;
        C1178s3.k(z6Var2);
        z6Var2.X(interfaceC1809p5, jJ0);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void getAppInstanceId(InterfaceC1809p5 interfaceC1809p5) {
        M3();
        V6 v10 = this.f19462e.f7581g;
        C1178s3.m(v10);
        v10.q(new RunnableC1114j3(this, interfaceC1809p5));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void getCachedAppInstanceId(InterfaceC1809p5 interfaceC1809p5) {
        M3();
        R4 r10 = this.f19462e.f7587m;
        C1178s3.l(r10);
        T3((String) r10.f7065g.get(), interfaceC1809p5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void getConditionalUserProperties(String str, String str2, InterfaceC1809p5 interfaceC1809p5) {
        M3();
        V6 v10 = this.f19462e.f7581g;
        C1178s3.m(v10);
        v10.q(new RunnableC1100h5(this, interfaceC1809p5, str, str2));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void getCurrentScreenClass(InterfaceC1809p5 interfaceC1809p5) {
        M3();
        R4 r10 = this.f19462e.f7587m;
        C1178s3.l(r10);
        C1693i7 c1693i7 = r10.f7124a.f7586l;
        C1178s3.l(c1693i7);
        C1574b7 c1574b7 = c1693i7.f18066c;
        T3(c1574b7 != null ? c1574b7.f17902b : null, interfaceC1809p5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void getCurrentScreenName(InterfaceC1809p5 interfaceC1809p5) {
        M3();
        R4 r10 = this.f19462e.f7587m;
        C1178s3.l(r10);
        C1693i7 c1693i7 = r10.f7124a.f7586l;
        C1178s3.l(c1693i7);
        C1574b7 c1574b7 = c1693i7.f18066c;
        T3(c1574b7 != null ? c1574b7.f17901a : null, interfaceC1809p5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void getGmpAppId(InterfaceC1809p5 interfaceC1809p5) {
        M3();
        R4 r10 = this.f19462e.f7587m;
        C1178s3.l(r10);
        T3(r10.z(), interfaceC1809p5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void getMaxUserProperties(String str, InterfaceC1809p5 interfaceC1809p5) {
        M3();
        R4 r10 = this.f19462e.f7587m;
        C1178s3.l(r10);
        C3247p.e(str);
        r10.f7124a.getClass();
        M3();
        z6 z6Var = this.f19462e.f7583i;
        C1178s3.k(z6Var);
        z6Var.Y(interfaceC1809p5, 25);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void getSessionId(InterfaceC1809p5 interfaceC1809p5) {
        M3();
        R4 r10 = this.f19462e.f7587m;
        C1178s3.l(r10);
        V6 v10 = r10.f7124a.f7581g;
        C1178s3.m(v10);
        v10.q(new RunnableC1186t4(r10, interfaceC1809p5));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void getTestFlag(InterfaceC1809p5 interfaceC1809p5, int i10) {
        M3();
        if (i10 == 0) {
            z6 z6Var = this.f19462e.f7583i;
            C1178s3.k(z6Var);
            R4 r10 = this.f19462e.f7587m;
            C1178s3.l(r10);
            AtomicReference atomicReference = new AtomicReference();
            V6 v10 = r10.f7124a.f7581g;
            C1178s3.m(v10);
            z6Var.W((String) v10.r(atomicReference, 15000L, "String test flag value", new RunnableC1200v4(r10, atomicReference)), interfaceC1809p5);
            return;
        }
        if (i10 == 1) {
            z6 z6Var2 = this.f19462e.f7583i;
            C1178s3.k(z6Var2);
            R4 r11 = this.f19462e.f7587m;
            C1178s3.l(r11);
            AtomicReference atomicReference2 = new AtomicReference();
            V6 v11 = r11.f7124a.f7581g;
            C1178s3.m(v11);
            z6Var2.X(interfaceC1809p5, ((Long) v11.r(atomicReference2, 15000L, "long test flag value", new RunnableC1207w4(r11, atomicReference2))).longValue());
            return;
        }
        if (i10 == 2) {
            z6 z6Var3 = this.f19462e.f7583i;
            C1178s3.k(z6Var3);
            R4 r12 = this.f19462e.f7587m;
            C1178s3.l(r12);
            AtomicReference atomicReference3 = new AtomicReference();
            V6 v12 = r12.f7124a.f7581g;
            C1178s3.m(v12);
            double dDoubleValue = ((Double) v12.r(atomicReference3, 15000L, "double test flag value", new RunnableC1221y4(r12, atomicReference3))).doubleValue();
            Bundle bundle = new Bundle();
            bundle.putDouble("r", dDoubleValue);
            try {
                interfaceC1809p5.s(bundle);
                return;
            } catch (RemoteException e10) {
                N2 n10 = z6Var3.f7124a.f7580f;
                C1178s3.m(n10);
                n10.f6998i.b(e10, "Error returning double value to wrapper");
                return;
            }
        }
        if (i10 == 3) {
            z6 z6Var4 = this.f19462e.f7583i;
            C1178s3.k(z6Var4);
            R4 r13 = this.f19462e.f7587m;
            C1178s3.l(r13);
            AtomicReference atomicReference4 = new AtomicReference();
            V6 v13 = r13.f7124a.f7581g;
            C1178s3.m(v13);
            z6Var4.Y(interfaceC1809p5, ((Integer) v13.r(atomicReference4, 15000L, "int test flag value", new RunnableC1214x4(r13, atomicReference4))).intValue());
            return;
        }
        if (i10 != 4) {
            return;
        }
        z6 z6Var5 = this.f19462e.f7583i;
        C1178s3.k(z6Var5);
        R4 r14 = this.f19462e.f7587m;
        C1178s3.l(r14);
        AtomicReference atomicReference5 = new AtomicReference();
        V6 v14 = r14.f7124a.f7581g;
        C1178s3.m(v14);
        z6Var5.a0(interfaceC1809p5, ((Boolean) v14.r(atomicReference5, 15000L, "boolean test flag value", new RunnableC1152o4(r14, atomicReference5))).booleanValue());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void getUserProperties(String str, String str2, boolean z10, InterfaceC1809p5 interfaceC1809p5) {
        M3();
        V6 v10 = this.f19462e.f7581g;
        C1178s3.m(v10);
        v10.q(new RunnableC1115j4(this, interfaceC1809p5, str, str2, z10));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void initForTests(@NonNull Map map) {
        M3();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    @Deprecated
    public void initialize(b bVar, C1978z5 c1978z5, long j10) {
        C1178s3 c1178s3 = this.f19462e;
        if (c1178s3 != null) {
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f6998i.a("Attempting to initialize multiple times");
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Context context = (Context) c.T3(bVar);
        C3247p.h(context);
        C1178s3 c1178s3A = C1178s3.a(context, c1978z5, Long.valueOf(j10), null);
        this.f19462e = c1178s3A;
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        V6 v10 = c1178s3A.f7581g;
        C1178s3.m(v10);
        v10.q(new H2(this, c1178s3A, jElapsedRealtime2));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void initializeWithElapsedTime(b bVar, C1978z5 c1978z5, long j10, long j11) {
        C1178s3 c1178s3 = this.f19462e;
        if (c1178s3 != null) {
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f6998i.a("Attempting to initialize multiple times");
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Context context = (Context) c.T3(bVar);
        C3247p.h(context);
        final C1178s3 c1178s3A = C1178s3.a(context, c1978z5, Long.valueOf(j10), Long.valueOf(j11));
        this.f19462e = c1178s3A;
        if (c1178s3A.f7578d.q(null, C1198v2.f7749l1)) {
            if (c1178s3A.f7578d.q(null, C1198v2.f7699S0)) {
                final long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                V6 v10 = c1178s3A.f7581g;
                C1178s3.m(v10);
                v10.q(new Runnable() { // from class: S5.B6
                    @Override // java.lang.Runnable
                    public final void run() {
                        R4 r10 = c1178s3A.f7587m;
                        C1178s3.l(r10);
                        r10.I(jElapsedRealtime2, "sdk_init");
                    }
                });
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void isDataCollectionEnabled(InterfaceC1809p5 interfaceC1809p5) {
        M3();
        V6 v10 = this.f19462e.f7581g;
        C1178s3.m(v10);
        v10.q(new I5(this, interfaceC1809p5));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    @Deprecated
    public void logEvent(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle, boolean z10, boolean z11, long j10) {
        M3();
        final C1178s3 c1178s3 = this.f19462e;
        try {
            if (c1178s3.f7578d.q(null, C1198v2.f7737h1)) {
                V6 v10 = c1178s3.f7581g;
                C1178s3.m(v10);
                v10.q(new Runnable() { // from class: S5.j6
                    @Override // java.lang.Runnable
                    public final void run() {
                        R4 r10 = c1178s3.f7587m;
                        C1178s3.l(r10);
                        r10.G("legacy_log_event");
                    }
                });
            }
        } catch (IllegalStateException e10) {
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f6998i.b(e10, "Failed to record legacy logEvent diagnostic");
        }
        R4 r10 = c1178s3.f7587m;
        C1178s3.l(r10);
        r10.p(str, str2, bundle, z10, z11, j10, 0L);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void logEventAndBundle(String str, String str2, Bundle bundle, InterfaceC1809p5 interfaceC1809p5, long j10) {
        M3();
        C3247p.e(str2);
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putString("_o", "auto");
        C c10 = new C(str2, new C1223z(bundle2), "auto", j10, 0L);
        V6 v10 = this.f19462e.f7581g;
        C1178s3.m(v10);
        v10.q(new K3(this, interfaceC1809p5, c10, str));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void logEventWithElapsedTime(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle, boolean z10, boolean z11, long j10, long j11) {
        M3();
        R4 r10 = this.f19462e.f7587m;
        C1178s3.l(r10);
        r10.p(str, str2, bundle, z10, z11, j10, j11);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void logHealthData(int i10, @NonNull String str, @NonNull b bVar, @NonNull b bVar2, @NonNull b bVar3) {
        M3();
        Object objT3 = bVar == null ? null : c.T3(bVar);
        Object objT4 = bVar2 == null ? null : c.T3(bVar2);
        Object objT5 = bVar3 != null ? c.T3(bVar3) : null;
        N2 n10 = this.f19462e.f7580f;
        C1178s3.m(n10);
        n10.q(i10, true, false, str, objT3, objT4, objT5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void onActivityCreated(@NonNull b bVar, @NonNull Bundle bundle, long j10) {
        M3();
        Activity activity = (Activity) c.T3(bVar);
        C3247p.h(activity);
        onActivityCreatedByScionActivityInfo(B5.t(activity), bundle, j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void onActivityCreatedByScionActivityInfo(B5 b10, Bundle bundle, long j10) {
        M3();
        R4 r10 = this.f19462e.f7587m;
        C1178s3.l(r10);
        E4 e10 = r10.f7061c;
        if (e10 != null) {
            R4 r11 = this.f19462e.f7587m;
            C1178s3.l(r11);
            r11.J();
            e10.a(b10, bundle);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void onActivityDestroyed(@NonNull b bVar, long j10) {
        M3();
        Activity activity = (Activity) c.T3(bVar);
        C3247p.h(activity);
        onActivityDestroyedByScionActivityInfo(B5.t(activity), j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void onActivityDestroyedByScionActivityInfo(B5 b10, long j10) {
        M3();
        R4 r10 = this.f19462e.f7587m;
        C1178s3.l(r10);
        E4 e10 = r10.f7061c;
        if (e10 != null) {
            R4 r11 = this.f19462e.f7587m;
            C1178s3.l(r11);
            r11.J();
            e10.b(b10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void onActivityPaused(@NonNull b bVar, long j10) {
        M3();
        Activity activity = (Activity) c.T3(bVar);
        C3247p.h(activity);
        onActivityPausedByScionActivityInfo(B5.t(activity), j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void onActivityPausedByScionActivityInfo(B5 b10, long j10) {
        M3();
        R4 r10 = this.f19462e.f7587m;
        C1178s3.l(r10);
        E4 e10 = r10.f7061c;
        if (e10 != null) {
            R4 r11 = this.f19462e.f7587m;
            C1178s3.l(r11);
            r11.J();
            e10.c(b10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void onActivityResumed(@NonNull b bVar, long j10) {
        M3();
        Activity activity = (Activity) c.T3(bVar);
        C3247p.h(activity);
        onActivityResumedByScionActivityInfo(B5.t(activity), j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void onActivityResumedByScionActivityInfo(B5 b10, long j10) {
        M3();
        R4 r10 = this.f19462e.f7587m;
        C1178s3.l(r10);
        E4 e10 = r10.f7061c;
        if (e10 != null) {
            R4 r11 = this.f19462e.f7587m;
            C1178s3.l(r11);
            r11.J();
            e10.d(b10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void onActivitySaveInstanceState(b bVar, InterfaceC1809p5 interfaceC1809p5, long j10) {
        M3();
        Activity activity = (Activity) c.T3(bVar);
        C3247p.h(activity);
        onActivitySaveInstanceStateByScionActivityInfo(B5.t(activity), interfaceC1809p5, j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void onActivitySaveInstanceStateByScionActivityInfo(B5 b10, InterfaceC1809p5 interfaceC1809p5, long j10) {
        M3();
        R4 r10 = this.f19462e.f7587m;
        C1178s3.l(r10);
        E4 e10 = r10.f7061c;
        Bundle bundle = new Bundle();
        if (e10 != null) {
            R4 r11 = this.f19462e.f7587m;
            C1178s3.l(r11);
            r11.J();
            e10.e(b10, bundle);
        }
        try {
            interfaceC1809p5.s(bundle);
        } catch (RemoteException e11) {
            N2 n10 = this.f19462e.f7580f;
            C1178s3.m(n10);
            n10.f6998i.b(e11, "Error returning bundle value to wrapper");
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void onActivityStarted(@NonNull b bVar, long j10) {
        M3();
        Activity activity = (Activity) c.T3(bVar);
        C3247p.h(activity);
        onActivityStartedByScionActivityInfo(B5.t(activity), j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void onActivityStartedByScionActivityInfo(B5 b10, long j10) {
        M3();
        R4 r10 = this.f19462e.f7587m;
        C1178s3.l(r10);
        if (r10.f7061c != null) {
            R4 r11 = this.f19462e.f7587m;
            C1178s3.l(r11);
            r11.J();
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void onActivityStopped(@NonNull b bVar, long j10) {
        M3();
        Activity activity = (Activity) c.T3(bVar);
        C3247p.h(activity);
        onActivityStoppedByScionActivityInfo(B5.t(activity), j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void onActivityStoppedByScionActivityInfo(B5 b10, long j10) {
        M3();
        R4 r10 = this.f19462e.f7587m;
        C1178s3.l(r10);
        if (r10.f7061c != null) {
            R4 r11 = this.f19462e.f7587m;
            C1178s3.l(r11);
            r11.J();
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void performAction(Bundle bundle, InterfaceC1809p5 interfaceC1809p5, long j10) {
        M3();
        interfaceC1809p5.s(null);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void registerOnMeasurementEventListener(InterfaceC1910v5 interfaceC1910v5) {
        Object d10;
        M3();
        a aVar = this.f19463f;
        synchronized (aVar) {
            try {
                d10 = (InterfaceC1051b4) aVar.get(Integer.valueOf(interfaceC1910v5.zzf()));
                if (d10 == null) {
                    d10 = new D6(this, interfaceC1910v5);
                    aVar.put(Integer.valueOf(interfaceC1910v5.zzf()), d10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        R4 r10 = this.f19462e.f7587m;
        C1178s3.l(r10);
        r10.h();
        if (r10.f7063e.add(d10)) {
            return;
        }
        N2 n10 = r10.f7124a.f7580f;
        C1178s3.m(n10);
        n10.f6998i.a("OnEventListener already registered");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    @Deprecated
    public void resetAnalyticsData(long j10) {
        M3();
        R4 r10 = this.f19462e.f7587m;
        C1178s3.l(r10);
        r10.f7065g.set(null);
        V6 v10 = r10.f7124a.f7581g;
        C1178s3.m(v10);
        v10.q(new RunnableC1145n4(r10, j10));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void resetAnalyticsDataWithElapsedTime(long j10, long j11) {
        M3();
        R4 r10 = this.f19462e.f7587m;
        C1178s3.l(r10);
        r10.f7065g.set(null);
        V6 v10 = r10.f7124a.f7581g;
        C1178s3.m(v10);
        v10.q(new RunnableC1145n4(r10, j10));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void retrieveAndUploadBatches(final InterfaceC1859s5 interfaceC1859s5) {
        M3();
        R4 r10 = this.f19462e.f7587m;
        C1178s3.l(r10);
        r10.n(new Runnable() { // from class: S5.A6
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    interfaceC1859s5.zze();
                } catch (RemoteException e10) {
                    C1178s3 c1178s3 = this.f6751a.f19462e;
                    C3247p.h(c1178s3);
                    N2 n10 = c1178s3.f7580f;
                    C1178s3.m(n10);
                    n10.f6998i.b(e10, "Failed to call IDynamiteUploadBatchesCallback");
                }
            }
        });
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void setConditionalUserProperty(@NonNull Bundle bundle, long j10) {
        M3();
        if (bundle == null) {
            N2 n10 = this.f19462e.f7580f;
            C1178s3.m(n10);
            n10.f6995f.a("Conditional user property must not be null");
        } else {
            R4 r10 = this.f19462e.f7587m;
            C1178s3.l(r10);
            r10.x(bundle, j10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void setConsent(@NonNull Bundle bundle, long j10) {
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void setConsentThirdParty(@NonNull Bundle bundle, long j10) {
        M3();
        final R4 r10 = this.f19462e.f7587m;
        C1178s3.l(r10);
        C1178s3 c1178s3 = r10.f7124a;
        if (c1178s3.f7578d.q(null, C1198v2.f7743j1)) {
            C1945x6 c1945x6 = C1945x6.f18467c;
            Iterator<String> it = bundle.keySet().iterator();
            while (it.hasNext()) {
                if (!C1945x6.f18468d.contains(it.next())) {
                    V6 v10 = c1178s3.f7581g;
                    C1178s3.m(v10);
                    v10.q(new Runnable() { // from class: S5.Q4
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            r10.G("invalid_consent_type");
                        }
                    });
                    break;
                }
            }
        }
        r10.K(bundle, -20, j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void setCurrentScreen(@NonNull b bVar, @NonNull String str, @NonNull String str2, long j10) {
        M3();
        Activity activity = (Activity) c.T3(bVar);
        C3247p.h(activity);
        setCurrentScreenByScionActivityInfo(B5.t(activity), str, str2, j10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0097, code lost:
    
        if (r5 > 500) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00bf, code lost:
    
        if (r5 > 500) goto L33;
     */
    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setCurrentScreenByScionActivityInfo(com.google.android.gms.internal.measurement.B5 r19, java.lang.String r20, java.lang.String r21, long r22) {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.AppMeasurementDynamiteService.setCurrentScreenByScionActivityInfo(com.google.android.gms.internal.measurement.B5, java.lang.String, java.lang.String, long):void");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void setDataCollectionEnabled(boolean z10) {
        M3();
        R4 r10 = this.f19462e.f7587m;
        C1178s3.l(r10);
        r10.h();
        V6 v10 = r10.f7124a.f7581g;
        C1178s3.m(v10);
        v10.q(new RunnableC1083f4(r10, z10));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void setDefaultEventParameters(@NonNull Bundle bundle) {
        M3();
        final R4 r10 = this.f19462e.f7587m;
        C1178s3.l(r10);
        final Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        V6 v10 = r10.f7124a.f7581g;
        C1178s3.m(v10);
        v10.q(new Runnable() { // from class: S5.L4
            @Override // java.lang.Runnable
            public final void run() {
                C1193u4 c1193u4;
                C1133m c1133m;
                N2 n10;
                z6 z6Var;
                R4 r11 = r10;
                r11.getClass();
                Bundle bundle3 = bundle2;
                boolean zIsEmpty = bundle3.isEmpty();
                C1178s3 c1178s3 = r11.f7124a;
                if (!zIsEmpty) {
                    C1042a3 c1042a3 = c1178s3.f7579e;
                    C1178s3.k(c1042a3);
                    Bundle bundle4 = new Bundle(c1042a3.f7208w.a());
                    Iterator<String> it = bundle3.keySet().iterator();
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        c1193u4 = r11.f7078t;
                        c1133m = c1178s3.f7578d;
                        n10 = c1178s3.f7580f;
                        z6Var = c1178s3.f7583i;
                        if (!zHasNext) {
                            break;
                        }
                        String next = it.next();
                        Object obj = bundle3.get(next);
                        if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                            C1178s3.k(z6Var);
                            if (z6.m(obj)) {
                                z6.A(c1193u4, null, 27, null, null, 0);
                            }
                            C1178s3.m(n10);
                            n10.f7000k.c(next, obj, "Invalid default event parameter type. Name, value");
                        } else if (z6.N(next)) {
                            C1178s3.m(n10);
                            n10.f7000k.b(next, "Invalid default event parameter name. Name");
                        } else if (obj == null) {
                            bundle4.remove(next);
                        } else {
                            C1178s3.k(z6Var);
                            c1133m.getClass();
                            if (z6Var.n("param", next, 500, obj)) {
                                z6Var.z(bundle4, obj, next);
                            }
                        }
                    }
                    C1178s3.k(z6Var);
                    z6 z6Var2 = c1133m.f7124a.f7583i;
                    C1178s3.k(z6Var2);
                    int i10 = z6Var2.T(201500000) ? 100 : 25;
                    if (bundle4.size() > i10) {
                        TreeSet<String> treeSet = new TreeSet(bundle4.keySet());
                        int size = treeSet.size();
                        treeSet.removeAll(z6.f7850h);
                        int size2 = size - treeSet.size();
                        for (String str : treeSet) {
                            size2++;
                            if (size2 > i10) {
                                bundle4.remove(str);
                            }
                        }
                        C1178s3.k(z6Var);
                        z6.A(c1193u4, null, 26, null, null, 0);
                        C1178s3.m(n10);
                        n10.f7000k.a("Too many default event parameters set. Discarding beyond event parameter limit");
                    }
                    bundle3 = bundle4;
                }
                C1042a3 c1042a4 = c1178s3.f7579e;
                C1178s3.k(c1042a4);
                c1042a4.f7208w.b(bundle3);
                c1178s3.q().l(bundle3);
            }
        });
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void setEventInterceptor(InterfaceC1910v5 interfaceC1910v5) {
        M3();
        C6 c10 = new C6(this, interfaceC1910v5);
        V6 v10 = this.f19462e.f7581g;
        C1178s3.m(v10);
        if (!v10.n()) {
            V6 v11 = this.f19462e.f7581g;
            C1178s3.m(v11);
            v11.q(new I4(this, c10));
            return;
        }
        R4 r10 = this.f19462e.f7587m;
        C1178s3.l(r10);
        r10.g();
        r10.h();
        C6 c11 = r10.f7062d;
        if (c10 != c11) {
            C3247p.j("EventInterceptor already set.", c11 == null);
        }
        r10.f7062d = c10;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void setInstanceIdProvider(InterfaceC1961y5 interfaceC1961y5) {
        M3();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void setMeasurementEnabled(boolean z10, long j10) {
        M3();
        R4 r10 = this.f19462e.f7587m;
        C1178s3.l(r10);
        Boolean boolValueOf = Boolean.valueOf(z10);
        r10.h();
        V6 v10 = r10.f7124a.f7581g;
        C1178s3.m(v10);
        v10.q(new RunnableC1228z4(r10, boolValueOf));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void setMinimumSessionDuration(long j10) {
        M3();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void setSessionTimeoutDuration(long j10) {
        M3();
        R4 r10 = this.f19462e.f7587m;
        C1178s3.l(r10);
        V6 v10 = r10.f7124a.f7581g;
        C1178s3.m(v10);
        v10.q(new RunnableC1099h4(r10, j10));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void setSgtmDebugInfo(@NonNull Intent intent) {
        M3();
        R4 r10 = this.f19462e.f7587m;
        C1178s3.l(r10);
        if (intent == null) {
            return;
        }
        Uri data = intent.getData();
        C1178s3 c1178s3 = r10.f7124a;
        if (data == null) {
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f7001l.a("Activity intent has no data. Preview Mode was not enabled.");
            return;
        }
        if (c1178s3.f7578d.q(null, C1198v2.f7675G0)) {
            data = Uri.parse(data.toString());
        }
        String queryParameter = data.getQueryParameter("sgtm_debug_enable");
        C1133m c1133m = c1178s3.f7578d;
        N2 n11 = c1178s3.f7580f;
        if (queryParameter == null || !queryParameter.equals("1")) {
            C1178s3.m(n11);
            n11.f7001l.a("[sgtm] Preview Mode was not enabled.");
            c1133m.f7438c = null;
        } else {
            String queryParameter2 = data.getQueryParameter("sgtm_preview_key");
            if (TextUtils.isEmpty(queryParameter2)) {
                return;
            }
            C1178s3.m(n11);
            n11.f7001l.b(queryParameter2, "[sgtm] Preview Mode was enabled. Using the sgtmPreviewKey: ");
            c1133m.f7438c = queryParameter2;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void setUserId(@NonNull final String str, long j10) {
        M3();
        final R4 r10 = this.f19462e.f7587m;
        C1178s3.l(r10);
        C1178s3 c1178s3 = r10.f7124a;
        if (str == null || !TextUtils.isEmpty(str)) {
            V6 v10 = c1178s3.f7581g;
            C1178s3.m(v10);
            v10.q(new Runnable() { // from class: S5.M4
                @Override // java.lang.Runnable
                public final void run() {
                    C1178s3 c1178s4 = r10.f7124a;
                    D2 d2S = c1178s4.s();
                    String str2 = d2S.f6804r;
                    String str3 = str;
                    boolean z10 = false;
                    if (str2 != null && !str2.equals(str3)) {
                        z10 = true;
                    }
                    d2S.f6804r = str3;
                    if (z10) {
                        c1178s4.s().l();
                    }
                }
            });
            r10.u(null, "_id", str, true, j10);
            return;
        }
        N2 n10 = c1178s3.f7580f;
        C1178s3.m(n10);
        n10.f6998i.a("User ID must be non-empty or null");
        if (c1178s3.f7578d.q(null, C1198v2.f7740i1)) {
            V6 v11 = c1178s3.f7581g;
            C1178s3.m(v11);
            v11.q(new Runnable() { // from class: S5.N4
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    r10.G("invalid_user_id");
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void setUserProperty(@NonNull String str, @NonNull String str2, @NonNull b bVar, boolean z10, long j10) {
        M3();
        Object objT3 = c.T3(bVar);
        R4 r10 = this.f19462e.f7587m;
        C1178s3.l(r10);
        r10.u(str, str2, objT3, z10, j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public void unregisterOnMeasurementEventListener(InterfaceC1910v5 interfaceC1910v5) {
        Object d10;
        M3();
        a aVar = this.f19463f;
        synchronized (aVar) {
            d10 = (InterfaceC1051b4) aVar.remove(Integer.valueOf(interfaceC1910v5.zzf()));
        }
        if (d10 == null) {
            d10 = new D6(this, interfaceC1910v5);
        }
        R4 r10 = this.f19462e.f7587m;
        C1178s3.l(r10);
        r10.h();
        if (r10.f7063e.remove(d10)) {
            return;
        }
        N2 n10 = r10.f7124a.f7580f;
        C1178s3.m(n10);
        n10.f6998i.a("OnEventListener had not been registered");
    }
}
