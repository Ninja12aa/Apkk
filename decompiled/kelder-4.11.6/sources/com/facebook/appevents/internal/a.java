package com.facebook.appevents.internal;

import android.content.Context;
import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import io.flutter.plugins.firebase.analytics.FlutterFirebaseAnalyticsPlugin;
import k3.C1498k;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f6692S = 0;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ long f6693T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f6694U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ Object f6695V;

    public /* synthetic */ a(long j, String str, Context context) {
        this.f6693T = j;
        this.f6694U = str;
        this.f6695V = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6692S) {
            case 0:
                ActivityLifecycleTracker.onActivityResumed$lambda$3(this.f6693T, (String) this.f6694U, (Context) this.f6695V);
                break;
            case 1:
                ((CrashlyticsCore) this.f6695V).lambda$log$2(this.f6693T, (String) this.f6694U);
                break;
            default:
                FlutterFirebaseAnalyticsPlugin.handleSetSessionTimeoutDuration$lambda$6((FlutterFirebaseAnalyticsPlugin) this.f6694U, this.f6693T, (C1498k) this.f6695V);
                break;
        }
    }

    public /* synthetic */ a(CrashlyticsCore crashlyticsCore, long j, String str) {
        this.f6695V = crashlyticsCore;
        this.f6693T = j;
        this.f6694U = str;
    }

    public /* synthetic */ a(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, long j, C1498k c1498k) {
        this.f6694U = flutterFirebaseAnalyticsPlugin;
        this.f6693T = j;
        this.f6695V = c1498k;
    }
}
