package io.flutter.plugins.firebase.analytics;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements OnCompleteListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FlutterFirebaseAnalyticsPlugin f28981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f28982c;

    public /* synthetic */ d(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, Function1 function1, int i10) {
        this.f28980a = i10;
        this.f28981b = flutterFirebaseAnalyticsPlugin;
        this.f28982c = function1;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        switch (this.f28980a) {
            case 0:
                FlutterFirebaseAnalyticsPlugin.getSessionId$lambda$0(this.f28981b, this.f28982c, task);
                break;
            case 1:
                FlutterFirebaseAnalyticsPlugin.setAnalyticsCollectionEnabled$lambda$0(this.f28981b, this.f28982c, task);
                break;
            case 2:
                FlutterFirebaseAnalyticsPlugin.setUserId$lambda$0(this.f28981b, this.f28982c, task);
                break;
            default:
                FlutterFirebaseAnalyticsPlugin.setConsent$lambda$0(this.f28981b, this.f28982c, task);
                break;
        }
    }
}
