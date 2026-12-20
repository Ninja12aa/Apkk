package V9;

import com.onesignal.common.threading.F;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import p316te.C;
import p316te.X;

/* JADX INFO: compiled from: OneSignalLocation.java */
/* JADX INFO: loaded from: classes3.dex */
public class f extends V9.a implements MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static f f8576e;

    /* JADX INFO: compiled from: OneSignalLocation.java */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodCall f8577a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MethodChannel.Result f8578b;

        public a(MethodCall methodCall, MethodChannel.Result result) {
            this.f8577a = methodCall;
            this.f8578b = result;
        }

        @Override // java.lang.Runnable
        public final void run() {
            f fVar = f.f8576e;
            f fVar2 = f.this;
            fVar2.getClass();
            MethodCall methodCall = this.f8577a;
            boolean zContentEquals = methodCall.method.contentEquals("OneSignal#requestPermission");
            MethodChannel.Result result = this.f8578b;
            if (zContentEquals) {
                try {
                    p025b9.f.f16367a.getClass();
                    p280ra.a location = p025b9.f.c().getLocation();
                    int i10 = p025b9.b.f16364a;
                    C c10 = F.c();
                    if (c10 == null) {
                        c10 = X.f36277a;
                    }
                    location.a(new p025b9.a(c10));
                } catch (Throwable th) {
                    S9.a.c("OneSignal location module is not available. Add the location dependency to use OneSignal.Location.", th);
                }
                fVar2.p(null, result);
                return;
            }
            if (methodCall.method.contentEquals("OneSignal#setShared")) {
                try {
                    p025b9.f.f16367a.getClass();
                    p025b9.f.c().getLocation().b(((Boolean) methodCall.arguments).booleanValue());
                } catch (Throwable th2) {
                    S9.a.c("OneSignal location module is not available. Add the location dependency to use OneSignal.Location.", th2);
                }
                fVar2.p(null, result);
                return;
            }
            if (!methodCall.method.contentEquals("OneSignal#isShared")) {
                fVar2.o(result);
                return;
            }
            try {
                p025b9.f.f16367a.getClass();
                fVar2.p(Boolean.valueOf(p025b9.f.c().getLocation().getF35852f()), result);
            } catch (Throwable th3) {
                S9.a.c("OneSignal location module is not available. Add the location dependency to use OneSignal.Location.", th3);
                fVar2.p(Boolean.FALSE, result);
            }
        }
    }

    private f() {
    }

    public static void s(BinaryMessenger binaryMessenger) {
        if (f8576e == null) {
            f8576e = new f();
        }
        f fVar = f8576e;
        fVar.f8557c = binaryMessenger;
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "OneSignal#location");
        fVar.f8556b = methodChannel;
        methodChannel.setMethodCallHandler(fVar);
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        q(result, new a(methodCall, result));
    }
}
