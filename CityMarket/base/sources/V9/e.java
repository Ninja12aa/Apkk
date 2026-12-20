package V9;

import X9.C1278b;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;

/* JADX INFO: compiled from: OneSignalInAppMessages.java */
/* JADX INFO: loaded from: classes3.dex */
public class e extends V9.a implements MethodChannel.MethodCallHandler, W9.b, W9.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static e f8572e;

    /* JADX INFO: compiled from: OneSignalInAppMessages.java */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodCall f8573a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MethodChannel.Result f8574b;

        public a(MethodCall methodCall, MethodChannel.Result result) {
            this.f8573a = methodCall;
            this.f8574b = result;
        }

        @Override // java.lang.Runnable
        public final void run() {
            e eVar = e.f8572e;
            e eVar2 = e.this;
            eVar2.getClass();
            MethodCall methodCall = this.f8573a;
            boolean zContentEquals = methodCall.method.contentEquals("OneSignal#addTrigger");
            MethodChannel.Result result = this.f8574b;
            if (zContentEquals) {
                eVar2.s(methodCall, result);
                return;
            }
            if (methodCall.method.contentEquals("OneSignal#addTriggers")) {
                eVar2.s(methodCall, result);
                return;
            }
            if (methodCall.method.contentEquals("OneSignal#removeTrigger")) {
                p025b9.f.a().p((String) methodCall.arguments);
                eVar2.p(null, result);
                return;
            }
            if (methodCall.method.contentEquals("OneSignal#removeTriggers")) {
                try {
                    p025b9.f.a().e((Collection) methodCall.arguments);
                    eVar2.p(null, result);
                    return;
                } catch (ClassCastException e10) {
                    eVar2.n(result, "Remove triggers for keys failed with error: " + e10.getMessage() + "\n" + e10.getStackTrace());
                    return;
                }
            }
            if (methodCall.method.contentEquals("OneSignal#clearTriggers")) {
                p025b9.f.a().r();
                eVar2.p(null, result);
                return;
            }
            if (methodCall.method.contentEquals("OneSignal#arePaused")) {
                eVar2.p(Boolean.valueOf(p025b9.f.a().D()), result);
                return;
            }
            if (methodCall.method.contentEquals("OneSignal#paused")) {
                p025b9.f.a().y(((Boolean) methodCall.arguments).booleanValue());
                eVar2.p(null, result);
            } else {
                if (!methodCall.method.contentEquals("OneSignal#lifecycleInit")) {
                    eVar2.o(result);
                    return;
                }
                p025b9.f.a().w(eVar2);
                p025b9.f.a().C(eVar2);
                p025b9.f.a().c(eVar2);
                p025b9.f.a().b(eVar2);
                eVar2.p(null, result);
            }
        }
    }

    private e() {
    }

    public static e t() {
        if (f8572e == null) {
            f8572e = new e();
        }
        return f8572e;
    }

    @Override // W9.c
    public final void a(X9.e eVar) {
        try {
            HashMap map = new HashMap();
            map.put("message", j.b(eVar.f9655a));
            l("OneSignal#onDidDismissInAppMessage", map);
        } catch (JSONException e10) {
            e10.getStackTrace();
            S9.a.c("Encountered an error attempting to convert IInAppMessageDidDismissEvent object to hash map:" + e10.toString(), null);
        }
    }

    @Override // W9.c
    public final void d(X9.e eVar) {
        try {
            HashMap map = new HashMap();
            map.put("message", j.b(eVar.f9655a));
            l("OneSignal#onDidDisplayInAppMessage", map);
        } catch (JSONException e10) {
            e10.getStackTrace();
            S9.a.c("Encountered an error attempting to convert IInAppMessageDidDisplayEvent object to hash map:" + e10.toString(), null);
        }
    }

    @Override // W9.b
    public final void f(C1278b c1278b) {
        try {
            l("OneSignal#onClickInAppMessage", j.a(c1278b));
        } catch (JSONException e10) {
            e10.getStackTrace();
            S9.a.c("Encountered an error attempting to convert IInAppMessageClickEvent object to hash map:" + e10.toString(), null);
        }
    }

    @Override // W9.c
    public final void g(X9.e eVar) {
        try {
            HashMap map = new HashMap();
            map.put("message", j.b(eVar.f9655a));
            l("OneSignal#onWillDismissInAppMessage", map);
        } catch (JSONException e10) {
            e10.getStackTrace();
            S9.a.c("Encountered an error attempting to convert IInAppMessageWillDismissEvent object to hash map:" + e10.toString(), null);
        }
    }

    @Override // W9.c
    public final void h(X9.e eVar) {
        try {
            HashMap map = new HashMap();
            map.put("message", j.b(eVar.f9655a));
            l("OneSignal#onWillDisplayInAppMessage", map);
        } catch (JSONException e10) {
            e10.getStackTrace();
            S9.a.c("Encountered an error attempting to convert IInAppMessageWillDisplayEvent object to hash map:" + e10.toString(), null);
        }
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        q(result, new a(methodCall, result));
    }

    public final void s(MethodCall methodCall, MethodChannel.Result result) {
        try {
            p025b9.f.a().d((Map) methodCall.arguments);
            p(null, result);
        } catch (ClassCastException e10) {
            n(result, "Add triggers failed with error: " + e10.getMessage() + "\n" + e10.getStackTrace());
        }
    }
}
