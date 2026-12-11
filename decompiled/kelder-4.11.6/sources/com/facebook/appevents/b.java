package com.facebook.appevents;

import H1.F;
import I.j;
import android.hardware.camera2.CameraDevice;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.appevents.cloudbridge.AppEventsConversionsAPITransformerWebRequests;
import com.facebook.appevents.codeless.CodelessMatcher;
import com.google.firebase.installations.FirebaseInstallations;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import e.k;
import e.o;
import g3.C;
import io.flutter.plugin.platform.PlatformViewsController;
import j4.C1478e;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import k4.C1509e;
import l4.C1560b;
import l4.C1561c;
import s2.h;
import t2.C1748h;
import u.AbstractC1781v;
import u.C1785z;
import u.M;
import u.RunnableC1783x;
import u.e0;
import u.w0;
import v.C1805n;
import v0.e;
import z3.q;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f6673S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f6674T;

    public /* synthetic */ b(int i5, Object obj) {
        this.f6673S = i5;
        this.f6674T = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6673S) {
            case 0:
                AppEventQueue.flush$lambda$2((FlushReason) this.f6674T);
                return;
            case 1:
                UserDataStore.setUserDataAndHash$lambda$1((Bundle) this.f6674T);
                return;
            case 2:
                AppEventsConversionsAPITransformerWebRequests.transformGraphRequestAndSendToCAPIGEndPoint$lambda$0((F) this.f6674T);
                return;
            case 3:
                CodelessMatcher.startTracking$lambda$1((CodelessMatcher) this.f6674T);
                return;
            case 4:
                ((FirebaseInstallations) this.f6674T).lambda$getId$1();
                return;
            case 5:
                k kVar = (k) this.f6674T;
                Runnable runnable = kVar.f8479T;
                if (runnable != null) {
                    runnable.run();
                    kVar.f8479T = null;
                    return;
                }
                return;
            case 6:
                o.a((o) this.f6674T);
                return;
            case 7:
                ((PlatformViewsController) this.f6674T).lambda$onEndFrame$3();
                return;
            case 8:
                break;
            case 9:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.f6674T;
                try {
                    C1560b c1560b = C1561c.f10733m;
                    if (!TextUtils.isEmpty(c1560b == null ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING : c1560b.f10714c) && !TextUtils.isEmpty(C1561c.b())) {
                        atomicBoolean.set(true);
                        Log.d("TikTokBusinessSdk", "Initialization success");
                        return;
                    }
                    Log.d("TikTokBusinessSdk", "Initialization fail: ".concat("Invalid appId or tiktokAppId"));
                    return;
                } catch (Throwable th) {
                    th.printStackTrace();
                    return;
                }
            case 10:
                ((Z3.b) this.f6674T).getClass();
                return;
            case 11:
                h hVar = (h) this.f6674T;
                hVar.getClass();
                ((C1748h) hVar.f11745d).k(new k2.b(4, hVar));
                return;
            case 12:
                C1785z c1785z = (C1785z) this.f6674T;
                c1785z.m0 = false;
                c1785z.f12183l0 = false;
                c1785z.t("OpenCameraConfigAndClose is done, state: ".concat(AbstractC1781v.k(c1785z.f12194z0)), null);
                int j = AbstractC1781v.j(c1785z.f12194z0);
                if (j == 1 || j == 4) {
                    e.g(c1785z.f12176e0.isEmpty(), null);
                    c1785z.u();
                    return;
                } else {
                    if (j != 6) {
                        c1785z.t("OpenCameraConfigAndClose finished while in state: ".concat(AbstractC1781v.k(c1785z.f12194z0)), null);
                        return;
                    }
                    int i5 = c1785z.f12174c0;
                    if (i5 == 0) {
                        c1785z.J(false);
                        return;
                    } else {
                        c1785z.t("OpenCameraConfigAndClose in error: ".concat(C1785z.v(i5)), null);
                        c1785z.f12171Z.b();
                        return;
                    }
                }
            case 13:
                ((CameraDevice) this.f6674T).close();
                return;
            case 14:
                RunnableC1783x runnableC1783x = (RunnableC1783x) this.f6674T;
                if (runnableC1783x.f12148T) {
                    return;
                }
                e.g(runnableC1783x.f12149U.f12156f.f12194z0 == 7 || runnableC1783x.f12149U.f12156f.f12194z0 == 6, null);
                if (runnableC1783x.f12149U.c()) {
                    runnableC1783x.f12149U.f12156f.I(true);
                    return;
                } else {
                    runnableC1783x.f12149U.f12156f.J(true);
                    return;
                }
            case 15:
                ((M) this.f6674T).f11896i.c();
                return;
            case 16:
                ((j) this.f6674T).b();
                return;
            case 17:
                e0 e0Var = (e0) this.f6674T;
                synchronized (e0Var.f11946a) {
                    if (e0Var.f11947b.isEmpty()) {
                        return;
                    }
                    try {
                        e0Var.i(e0Var.f11947b);
                        return;
                    } finally {
                        e0Var.f11947b.clear();
                    }
                }
            case IWLAN_VALUE:
                for (w0 w0Var : (LinkedHashSet) this.f6674T) {
                    w0Var.getClass();
                    w0Var.c(w0Var);
                }
                return;
            case LTE_CA_VALUE:
                ((C1805n) this.f6674T).f12231b.onCameraAccessPrioritiesChanged();
                return;
            case 20:
                ((z3.j) this.f6674T).sendEmptyMessage(1);
                return;
            default:
                ((q) this.f6674T).sendEmptyMessage(1);
                return;
        }
        while (true) {
            C1478e c1478e = (C1478e) this.f6674T;
            ArrayList arrayList = c1478e.f10297f;
            if (arrayList.isEmpty() || c1478e.f10302l != null) {
                return;
            }
            ((C1509e) arrayList.get(0)).f10526a.run();
            arrayList.remove(0);
        }
    }

    public /* synthetic */ b(C c6, AtomicBoolean atomicBoolean) {
        this.f6673S = 9;
        this.f6674T = atomicBoolean;
    }
}
