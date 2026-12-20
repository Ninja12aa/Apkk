package V9;

import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: compiled from: OneSignalSession.java */
/* JADX INFO: loaded from: classes3.dex */
public class k extends V9.a implements MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static k f8597e;

    /* JADX INFO: compiled from: OneSignalSession.java */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodCall f8598a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MethodChannel.Result f8599b;

        public a(MethodCall methodCall, MethodChannel.Result result) {
            this.f8598a = methodCall;
            this.f8599b = result;
        }

        @Override // java.lang.Runnable
        public final void run() {
            k kVar = k.f8597e;
            k kVar2 = k.this;
            kVar2.getClass();
            MethodCall methodCall = this.f8598a;
            boolean zContentEquals = methodCall.method.contentEquals("OneSignal#addOutcome");
            MethodChannel.Result result = this.f8599b;
            if (zContentEquals) {
                String str = (String) methodCall.arguments;
                if (str == null || str.isEmpty()) {
                    kVar2.n(result, "addOutcome() name must not be null or empty");
                    return;
                }
                p025b9.f.f16367a.getClass();
                p025b9.f.c().d().a(str);
                kVar2.p(null, result);
                return;
            }
            if (methodCall.method.contentEquals("OneSignal#addUniqueOutcome")) {
                String str2 = (String) methodCall.arguments;
                if (str2 == null || str2.isEmpty()) {
                    kVar2.n(result, "sendUniqueOutcome() name must not be null or empty");
                    return;
                }
                p025b9.f.f16367a.getClass();
                p025b9.f.c().d().c(str2);
                kVar2.p(null, result);
                return;
            }
            if (!methodCall.method.contentEquals("OneSignal#addOutcomeWithValue")) {
                kVar2.o(result);
                return;
            }
            String str3 = (String) methodCall.argument("outcome_name");
            Double d10 = (Double) methodCall.argument("outcome_value");
            if (str3 == null || str3.isEmpty()) {
                kVar2.n(result, "sendOutcomeWithValue() name must not be null or empty");
            } else {
                if (d10 == null) {
                    kVar2.n(result, "sendOutcomeWithValue() value must not be null");
                    return;
                }
                p025b9.f.f16367a.getClass();
                p025b9.f.c().d().b(str3, d10.floatValue());
                kVar2.p(null, result);
            }
        }
    }

    private k() {
    }

    public static void s(BinaryMessenger binaryMessenger) {
        if (f8597e == null) {
            f8597e = new k();
        }
        k kVar = f8597e;
        kVar.f8557c = binaryMessenger;
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "OneSignal#session");
        kVar.f8556b = methodChannel;
        methodChannel.setMethodCallHandler(kVar);
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        q(result, new a(methodCall, result));
    }
}
