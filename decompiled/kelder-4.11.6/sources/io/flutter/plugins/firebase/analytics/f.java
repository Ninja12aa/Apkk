package io.flutter.plugins.firebase.analytics;

import k3.C1498k;

/* loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f10073S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ FlutterFirebaseAnalyticsPlugin f10074T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ C1498k f10075U;

    public /* synthetic */ f(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, C1498k c1498k) {
        this.f10073S = 1;
        this.f10074T = flutterFirebaseAnalyticsPlugin;
        this.f10075U = c1498k;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10073S) {
            case 0:
                FlutterFirebaseAnalyticsPlugin.handleGetAppInstanceId$lambda$11(this.f10075U, this.f10074T);
                break;
            case 1:
                FlutterFirebaseAnalyticsPlugin.handleResetAnalyticsData$lambda$8(this.f10074T, this.f10075U);
                break;
            default:
                FlutterFirebaseAnalyticsPlugin.handleGetSessionId$lambda$2(this.f10075U, this.f10074T);
                break;
        }
    }

    public /* synthetic */ f(C1498k c1498k, FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, int i5) {
        this.f10073S = i5;
        this.f10075U = c1498k;
        this.f10074T = flutterFirebaseAnalyticsPlugin;
    }
}
