package io.flutter.plugins.firebase.analytics;

import R4.l;
import k3.AbstractC1497j;
import k3.InterfaceC1491d;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements InterfaceC1491d {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f10064S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ FlutterFirebaseAnalyticsPlugin f10065T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ l f10066U;

    public /* synthetic */ c(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, l lVar, int i5) {
        this.f10064S = i5;
        this.f10065T = flutterFirebaseAnalyticsPlugin;
        this.f10066U = lVar;
    }

    @Override // k3.InterfaceC1491d
    public final void onComplete(AbstractC1497j abstractC1497j) {
        switch (this.f10064S) {
            case 0:
                FlutterFirebaseAnalyticsPlugin.setConsent$lambda$19(this.f10065T, this.f10066U, abstractC1497j);
                break;
            case 1:
                FlutterFirebaseAnalyticsPlugin.setDefaultEventParameters$lambda$20(this.f10065T, this.f10066U, abstractC1497j);
                break;
            case 2:
                FlutterFirebaseAnalyticsPlugin.resetAnalyticsData$lambda$17(this.f10065T, this.f10066U, abstractC1497j);
                break;
            case 3:
                FlutterFirebaseAnalyticsPlugin.logEvent$lambda$13(this.f10065T, this.f10066U, abstractC1497j);
                break;
            case 4:
                FlutterFirebaseAnalyticsPlugin.getSessionId$lambda$22(this.f10065T, this.f10066U, abstractC1497j);
                break;
            case 5:
                FlutterFirebaseAnalyticsPlugin.setUserProperty$lambda$15(this.f10065T, this.f10066U, abstractC1497j);
                break;
            case 6:
                FlutterFirebaseAnalyticsPlugin.setAnalyticsCollectionEnabled$lambda$16(this.f10065T, this.f10066U, abstractC1497j);
                break;
            case 7:
                FlutterFirebaseAnalyticsPlugin.setUserId$lambda$14(this.f10065T, this.f10066U, abstractC1497j);
                break;
            case 8:
                FlutterFirebaseAnalyticsPlugin.setSessionTimeoutDuration$lambda$18(this.f10065T, this.f10066U, abstractC1497j);
                break;
            default:
                FlutterFirebaseAnalyticsPlugin.getAppInstanceId$lambda$21(this.f10065T, this.f10066U, abstractC1497j);
                break;
        }
    }
}
