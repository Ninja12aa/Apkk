package A3;

import android.app.Application;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f95a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MethodCall f96b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MethodChannel.Result f97c;

    public /* synthetic */ b(e eVar, MethodCall methodCall, MethodChannel.Result result) {
        this.f95a = eVar;
        this.f96b = methodCall;
        this.f97c = result;
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Throwable th = (Throwable) obj2;
        e eVar = this.f95a;
        MethodChannel.Result result = this.f97c;
        if (th != null) {
            eVar.f106c.post(new c(0, result, th));
        } else {
            String str = this.f96b.method;
            eVar.getClass();
            if (Intrinsics.a(str, "android.setupFromCache")) {
                eVar.f105b.invoke(Boolean.TRUE);
                p225o3.b.f33839a.getClass();
                Application application = eVar.f104a;
                o3.b.a.b(application);
                p225o3.c.f33842b.getClass();
                o3.c.a.b(application);
            }
            eVar.f106c.post(new d(0, result, obj));
        }
        return Unit.f31176a;
    }
}
