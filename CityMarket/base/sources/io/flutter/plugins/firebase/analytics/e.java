package io.flutter.plugins.firebase.analytics;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements OnCompleteListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FlutterFirebaseAnalyticsPlugin f28984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f28985c;

    public /* synthetic */ e(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, Function1 function1, int i10) {
        this.f28983a = i10;
        this.f28984b = flutterFirebaseAnalyticsPlugin;
        this.f28985c = function1;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        switch (this.f28983a) {
            case 0:
                FlutterFirebaseAnalyticsPlugin.setDefaultEventParameters$lambda$0(this.f28984b, this.f28985c, task);
                break;
            case 1:
                FlutterFirebaseAnalyticsPlugin.logEvent$lambda$0(this.f28984b, this.f28985c, task);
                break;
            case 2:
                FlutterFirebaseAnalyticsPlugin.setUserProperty$lambda$0(this.f28984b, this.f28985c, task);
                break;
            default:
                FlutterFirebaseAnalyticsPlugin.setSessionTimeoutDuration$lambda$0(this.f28984b, this.f28985c, task);
                break;
        }
    }
}
