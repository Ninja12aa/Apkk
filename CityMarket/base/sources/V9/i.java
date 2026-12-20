package V9;

import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import org.json.JSONException;

/* JADX INFO: compiled from: OneSignalPushSubscription.java */
/* JADX INFO: loaded from: classes3.dex */
public class i extends V9.a implements MethodChannel.MethodCallHandler, p028bc.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static i f8593e;

    /* JADX INFO: compiled from: OneSignalPushSubscription.java */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodCall f8594a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MethodChannel.Result f8595b;

        public a(MethodCall methodCall, MethodChannel.Result result) {
            this.f8594a = methodCall;
            this.f8595b = result;
        }

        @Override // java.lang.Runnable
        public final void run() {
            i iVar = i.f8593e;
            i iVar2 = i.this;
            iVar2.getClass();
            MethodCall methodCall = this.f8594a;
            boolean zContentEquals = methodCall.method.contentEquals("OneSignal#optIn");
            MethodChannel.Result result = this.f8595b;
            if (zContentEquals) {
                p025b9.f.e().l().b();
                iVar2.p(null, result);
                return;
            }
            if (methodCall.method.contentEquals("OneSignal#optOut")) {
                p025b9.f.e().l().e();
                iVar2.p(null, result);
                return;
            }
            if (methodCall.method.contentEquals("OneSignal#pushSubscriptionId")) {
                iVar2.p(p025b9.f.e().l().getId(), result);
                return;
            }
            if (methodCall.method.contentEquals("OneSignal#pushSubscriptionToken")) {
                iVar2.p(p025b9.f.e().l().a(), result);
                return;
            }
            if (methodCall.method.contentEquals("OneSignal#pushSubscriptionOptedIn")) {
                iVar2.p(Boolean.valueOf(p025b9.f.e().l().f()), result);
            } else {
                if (!methodCall.method.contentEquals("OneSignal#lifecycleInit")) {
                    iVar2.o(result);
                    return;
                }
                p025b9.f.e().l().c(iVar2);
                p025b9.f.e().l().d(iVar2);
                iVar2.p(null, result);
            }
        }
    }

    private i() {
    }

    public static i s() {
        if (f8593e == null) {
            f8593e = new i();
        }
        return f8593e;
    }

    @Override // p028bc.c
    public final void b(p028bc.f fVar) {
        try {
            HashMap map = new HashMap();
            map.put("current", j.h(fVar.f16387b));
            map.put("previous", j.h(fVar.f16386a));
            l("OneSignal#onPushSubscriptionChange", map);
        } catch (JSONException e10) {
            e10.getStackTrace();
            S9.a.c("Encountered an error attempting to convert PushSubscriptionChangedState object to hash map:" + e10.toString(), null);
        }
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        q(result, new a(methodCall, result));
    }
}
