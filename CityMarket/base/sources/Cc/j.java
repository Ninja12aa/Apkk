package Cc;

import W5.C1246k;
import io.flutter.plugins.firebase.analytics.FlutterFirebaseAnalyticsPlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import io.flutter.plugins.firebase.crashlytics.FlutterFirebaseCrashlyticsPlugin;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1246k f1079b;

    public /* synthetic */ j(int i10, C1246k c1246k) {
        this.f1078a = i10;
        this.f1079b = c1246k;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1078a) {
            case 0:
                FlutterFirebaseCrashlyticsPlugin.didReinitializeFirebaseCore$lambda$0(this.f1079b);
                break;
            case 1:
                FlutterFirebaseAnalyticsPlugin.getPluginConstantsForFirebaseApp$lambda$0(this.f1079b);
                break;
            default:
                FlutterFirebasePluginRegistry.lambda$didReinitializeFirebaseCore$1(this.f1079b);
                break;
        }
    }
}
