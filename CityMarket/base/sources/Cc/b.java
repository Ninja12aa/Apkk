package Cc;

import io.flutter.plugins.firebase.crashlytics.FlutterFirebaseCrashlyticsPlugin;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f1052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f1053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FlutterFirebaseCrashlyticsPlugin f1054d;

    public /* synthetic */ b(String str, Function1 function1, FlutterFirebaseCrashlyticsPlugin flutterFirebaseCrashlyticsPlugin, int i10) {
        this.f1051a = i10;
        this.f1052b = str;
        this.f1053c = function1;
        this.f1054d = flutterFirebaseCrashlyticsPlugin;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1051a) {
            case 0:
                FlutterFirebaseCrashlyticsPlugin.setUserIdentifier$lambda$0(this.f1052b, this.f1053c, this.f1054d);
                break;
            default:
                FlutterFirebaseCrashlyticsPlugin.log$lambda$0(this.f1052b, this.f1053c, this.f1054d);
                break;
        }
    }
}
