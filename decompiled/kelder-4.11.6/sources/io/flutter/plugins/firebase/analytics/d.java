package io.flutter.plugins.firebase.analytics;

import java.util.Map;
import k3.C1498k;

/* loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f10067S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ FlutterFirebaseAnalyticsPlugin f10068T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Map f10069U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ C1498k f10070V;

    public /* synthetic */ d(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, Map map, C1498k c1498k) {
        this.f10067S = 1;
        this.f10068T = flutterFirebaseAnalyticsPlugin;
        this.f10069U = map;
        this.f10070V = c1498k;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10067S) {
            case 0:
                FlutterFirebaseAnalyticsPlugin.handleLogEvent$lambda$3(this.f10069U, this.f10068T, this.f10070V);
                break;
            case 1:
                FlutterFirebaseAnalyticsPlugin.handleSetDefaultEventParameters$lambda$10(this.f10068T, this.f10069U, this.f10070V);
                break;
            default:
                FlutterFirebaseAnalyticsPlugin.handleSetConsent$lambda$9(this.f10069U, this.f10068T, this.f10070V);
                break;
        }
    }

    public /* synthetic */ d(Map map, FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, C1498k c1498k, int i5) {
        this.f10067S = i5;
        this.f10069U = map;
        this.f10068T = flutterFirebaseAnalyticsPlugin;
        this.f10070V = c1498k;
    }
}
