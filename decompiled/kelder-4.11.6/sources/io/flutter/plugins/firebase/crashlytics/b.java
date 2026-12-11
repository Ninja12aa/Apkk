package io.flutter.plugins.firebase.crashlytics;

import k3.C1498k;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f10094S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ FlutterFirebaseCrashlyticsPlugin f10095T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ C1498k f10096U;

    public /* synthetic */ b(FlutterFirebaseCrashlyticsPlugin flutterFirebaseCrashlyticsPlugin, C1498k c1498k, int i5) {
        this.f10094S = i5;
        this.f10095T = flutterFirebaseCrashlyticsPlugin;
        this.f10096U = c1498k;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10094S) {
            case 0:
                this.f10095T.lambda$checkForUnsentReports$0(this.f10096U);
                break;
            default:
                this.f10095T.lambda$didCrashOnPreviousExecution$3(this.f10096U);
                break;
        }
    }
}
