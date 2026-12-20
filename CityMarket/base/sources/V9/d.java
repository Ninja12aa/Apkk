package V9;

import com.onesignal.debug.LogLevel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: compiled from: OneSignalDebug.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends a implements MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static d f8571e;

    private d() {
    }

    public static void s(BinaryMessenger binaryMessenger) {
        if (f8571e == null) {
            f8571e = new d();
        }
        d dVar = f8571e;
        dVar.f8557c = binaryMessenger;
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "OneSignal#debug");
        dVar.f8556b = methodChannel;
        methodChannel.setMethodCallHandler(dVar);
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        if (methodCall.method.contentEquals("OneSignal#setLogLevel")) {
            try {
                LogLevel logLevelFromInt = LogLevel.fromInt(((Integer) methodCall.argument("logLevel")).intValue());
                p025b9.f.f16367a.getClass();
                p025b9.f.c().getF35341e().b(logLevelFromInt);
                p(null, result);
                return;
            } catch (ClassCastException e10) {
                n(result, "failed with error: " + e10.getMessage() + "\n" + e10.getStackTrace());
                return;
            }
        }
        if (!methodCall.method.contentEquals("OneSignal#setAlertLevel")) {
            o(result);
            return;
        }
        try {
            LogLevel logLevelFromInt2 = LogLevel.fromInt(((Integer) methodCall.argument("visualLevel")).intValue());
            p025b9.f.f16367a.getClass();
            p025b9.f.c().getF35341e().a(logLevelFromInt2);
            p(null, result);
        } catch (ClassCastException e11) {
            n(result, "failed with error: " + e11.getMessage() + "\n" + e11.getStackTrace());
        }
    }
}
