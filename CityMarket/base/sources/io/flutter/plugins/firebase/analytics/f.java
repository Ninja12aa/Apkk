package io.flutter.plugins.firebase.analytics;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements OnCompleteListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FlutterFirebaseAnalyticsPlugin f28987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f28988c;

    public /* synthetic */ f(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, Function1 function1, int i10) {
        this.f28986a = i10;
        this.f28987b = flutterFirebaseAnalyticsPlugin;
        this.f28988c = function1;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        switch (this.f28986a) {
            case 0:
                FlutterFirebaseAnalyticsPlugin.resetAnalyticsData$lambda$0(this.f28987b, this.f28988c, task);
                break;
            default:
                FlutterFirebaseAnalyticsPlugin.getAppInstanceId$lambda$0(this.f28987b, this.f28988c, task);
                break;
        }
    }
}
