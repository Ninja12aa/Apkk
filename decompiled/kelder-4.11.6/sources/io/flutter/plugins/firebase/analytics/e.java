package io.flutter.plugins.firebase.analytics;

import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import io.flutter.plugins.firebase.crashlytics.FlutterFirebaseCrashlyticsPlugin;
import io.flutter.plugins.firebase.performance.FlutterFirebasePerformancePlugin;
import k3.C1498k;

/* loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f10071S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ C1498k f10072T;

    public /* synthetic */ e(int i5, C1498k c1498k) {
        this.f10071S = i5;
        this.f10072T = c1498k;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10071S) {
            case 0:
                FlutterFirebaseAnalyticsPlugin.getPluginConstantsForFirebaseApp$lambda$0(this.f10072T);
                break;
            case 1:
                FlutterFirebaseAnalyticsPlugin.didReinitializeFirebaseCore$lambda$1(this.f10072T);
                break;
            case 2:
                FlutterFirebasePluginRegistry.lambda$didReinitializeFirebaseCore$1(this.f10072T);
                break;
            case 3:
                FlutterFirebaseCrashlyticsPlugin.lambda$deleteUnsentReports$2(this.f10072T);
                break;
            case 4:
                FlutterFirebaseCrashlyticsPlugin.lambda$sendUnsentReports$7(this.f10072T);
                break;
            case 5:
                FlutterFirebaseCrashlyticsPlugin.lambda$didReinitializeFirebaseCore$13(this.f10072T);
                break;
            case 6:
                FlutterFirebasePerformancePlugin.didReinitializeFirebaseCore$lambda$14(this.f10072T);
                break;
            default:
                FlutterFirebasePerformancePlugin.getPluginConstantsForFirebaseApp$lambda$13(this.f10072T);
                break;
        }
    }
}
