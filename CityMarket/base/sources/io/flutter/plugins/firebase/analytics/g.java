package io.flutter.plugins.firebase.analytics;

import W5.C1246k;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28989a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FlutterFirebaseAnalyticsPlugin f28990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1246k f28991c;

    public /* synthetic */ g(C1246k c1246k, FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin) {
        this.f28991c = c1246k;
        this.f28990b = flutterFirebaseAnalyticsPlugin;
    }

    public /* synthetic */ g(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, C1246k c1246k) {
        this.f28990b = flutterFirebaseAnalyticsPlugin;
        this.f28991c = c1246k;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f28989a) {
            case 0:
                FlutterFirebaseAnalyticsPlugin.handleGetAppInstanceId$lambda$0(this.f28991c, this.f28990b);
                break;
            default:
                FlutterFirebaseAnalyticsPlugin.handleResetAnalyticsData$lambda$0(this.f28990b, this.f28991c);
                break;
        }
    }
}
