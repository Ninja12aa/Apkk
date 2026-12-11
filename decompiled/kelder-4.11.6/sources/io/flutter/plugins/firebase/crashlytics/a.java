package io.flutter.plugins.firebase.crashlytics;

import java.util.Map;
import k3.C1498k;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f10091S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Map f10092T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ C1498k f10093U;

    public /* synthetic */ a(Map map, C1498k c1498k, int i5) {
        this.f10091S = i5;
        this.f10092T = map;
        this.f10093U = c1498k;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10091S) {
            case 0:
                FlutterFirebaseCrashlyticsPlugin.lambda$log$6(this.f10092T, this.f10093U);
                break;
            case 1:
                FlutterFirebaseCrashlyticsPlugin.lambda$setUserIdentifier$9(this.f10092T, this.f10093U);
                break;
            default:
                FlutterFirebaseCrashlyticsPlugin.lambda$setCustomKey$10(this.f10092T, this.f10093U);
                break;
        }
    }
}
