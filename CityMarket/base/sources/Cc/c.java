package Cc;

import io.flutter.plugins.firebase.crashlytics.FlutterFirebaseCrashlyticsPlugin;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f1056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FlutterFirebaseCrashlyticsPlugin f1057c;

    public /* synthetic */ c(Function1 function1, FlutterFirebaseCrashlyticsPlugin flutterFirebaseCrashlyticsPlugin, int i10) {
        this.f1055a = i10;
        this.f1056b = function1;
        this.f1057c = flutterFirebaseCrashlyticsPlugin;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1055a) {
            case 0:
                FlutterFirebaseCrashlyticsPlugin.deleteUnsentReports$lambda$0(this.f1056b, this.f1057c);
                break;
            case 1:
                FlutterFirebaseCrashlyticsPlugin.checkForUnsentReports$lambda$0(this.f1056b, this.f1057c);
                break;
            default:
                FlutterFirebaseCrashlyticsPlugin.didCrashOnPreviousExecution$lambda$0(this.f1056b, this.f1057c);
                break;
        }
    }
}
