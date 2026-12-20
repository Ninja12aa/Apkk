package p076ec;

import com.google.firebase.crashlytics.internal.common.A;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.Locale;
import p091fc.d;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MethodCall f26962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f26963c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MethodChannel.Result f26964d;

    public /* synthetic */ o(f fVar, MethodCall methodCall, MethodChannel.Result result) {
        this.f26961a = 1;
        this.f26962b = methodCall;
        this.f26963c = fVar;
        this.f26964d = result;
    }

    public /* synthetic */ o(MethodCall methodCall, MethodChannel.Result result, f fVar, int i10) {
        this.f26961a = i10;
        this.f26962b = methodCall;
        this.f26964d = result;
        this.f26963c = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f fVar = this.f26963c;
        MethodChannel.Result result = this.f26964d;
        MethodCall methodCall = this.f26962b;
        switch (this.f26961a) {
            case 0:
                HashMap map = u.f26988c;
                d dVar = new d(methodCall, result);
                fVar.l(dVar, new b(fVar, dVar, 0));
                break;
            case 1:
                HashMap map2 = u.f26988c;
                try {
                    fVar.f26933i.setLocale(Locale.forLanguageTag((String) methodCall.argument("locale")));
                    result.success(null);
                } catch (Exception e10) {
                    result.error("sqlite_error", "Error calling setLocale: " + e10.getMessage(), null);
                    return;
                }
                break;
            default:
                HashMap map3 = u.f26988c;
                d dVar2 = new d(methodCall, result);
                fVar.l(dVar2, new A(5, fVar, dVar2));
                break;
        }
    }
}
