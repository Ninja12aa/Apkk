package V9;

import android.content.Context;
import androidx.annotation.NonNull;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OneSignalPlugin.java */
/* JADX INFO: loaded from: classes3.dex */
public class h extends V9.a implements FlutterPlugin, MethodChannel.MethodCallHandler, ActivityAware {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f8589e = 0;

    /* JADX INFO: compiled from: OneSignalPlugin.java */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodCall f8590a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MethodChannel.Result f8591b;

        public a(MethodCall methodCall, MethodChannel.Result result) {
            this.f8590a = methodCall;
            this.f8591b = result;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i10 = h.f8589e;
            h hVar = h.this;
            hVar.getClass();
            MethodCall methodCall = this.f8590a;
            boolean zContentEquals = methodCall.method.contentEquals("OneSignal#initialize");
            MethodChannel.Result result = this.f8591b;
            if (zContentEquals) {
                String appId = (String) methodCall.argument("appId");
                Context context = hVar.f8555a;
                p025b9.f fVar = p025b9.f.f16367a;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(appId, "appId");
                p025b9.f.f16367a.getClass();
                p025b9.f.c().j(context, appId);
                hVar.p(null, result);
                return;
            }
            if (methodCall.method.contentEquals("OneSignal#consentRequired")) {
                boolean zBooleanValue = ((Boolean) methodCall.argument("required")).booleanValue();
                p025b9.f.f16367a.getClass();
                p025b9.f.c().c(zBooleanValue);
                hVar.p(null, result);
                return;
            }
            if (methodCall.method.contentEquals("OneSignal#consentGiven")) {
                boolean zBooleanValue2 = ((Boolean) methodCall.argument("granted")).booleanValue();
                p025b9.f.f16367a.getClass();
                p025b9.f.c().k(zBooleanValue2);
                hVar.p(null, result);
                return;
            }
            if (methodCall.method.contentEquals("OneSignal#login")) {
                String externalId = (String) methodCall.argument("externalId");
                p025b9.f fVar2 = p025b9.f.f16367a;
                Intrinsics.checkNotNullParameter(externalId, "externalId");
                p025b9.f.f16367a.getClass();
                p025b9.f.c().h(externalId);
                hVar.p(null, result);
                return;
            }
            if (!methodCall.method.contentEquals("OneSignal#loginWithJWT")) {
                if (!methodCall.method.contentEquals("OneSignal#logout")) {
                    hVar.o(result);
                    return;
                }
                p025b9.f.f16367a.getClass();
                p025b9.f.c().b();
                hVar.p(null, result);
                return;
            }
            String externalId2 = (String) methodCall.argument("externalId");
            String str = (String) methodCall.argument("jwt");
            p025b9.f fVar3 = p025b9.f.f16367a;
            Intrinsics.checkNotNullParameter(externalId2, "externalId");
            p025b9.f.f16367a.getClass();
            p025b9.f.c().e(externalId2, str);
            hVar.p(null, result);
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onAttachedToActivity(@NonNull ActivityPluginBinding activityPluginBinding) {
        this.f8555a = activityPluginBinding.getActivity();
        s();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        this.f8555a = applicationContext;
        this.f8557c = binaryMessenger;
        p041c9.k.f16548a = "flutter";
        p041c9.k.f16549b = "050703";
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "OneSignal");
        this.f8556b = methodChannel;
        methodChannel.setMethodCallHandler(this);
        d.s(binaryMessenger);
        f.s(binaryMessenger);
        k.s(binaryMessenger);
        e eVarT = e.t();
        eVarT.k(binaryMessenger, "OneSignal#inappmessages", eVarT);
        l lVarS = l.s();
        lVarS.k(binaryMessenger, "OneSignal#user", lVarS);
        i iVarS = i.s();
        iVarS.k(binaryMessenger, "OneSignal#pushsubscription", iVarS);
        g gVarS = g.s();
        gVarS.k(binaryMessenger, "OneSignal#notifications", gVarS);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivity() {
        g gVarS = g.s();
        gVarS.getClass();
        p025b9.f.f16367a.getClass();
        if (p025b9.f.c().a()) {
            p025b9.f.b().e(gVarS);
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivityForConfigChanges() {
        g gVarS = g.s();
        gVarS.getClass();
        p025b9.f.f16367a.getClass();
        if (p025b9.f.c().a()) {
            p025b9.f.b().e(gVarS);
        }
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        g gVarS = g.s();
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        if (binaryMessenger == null) {
            gVarS.getClass();
        } else if (binaryMessenger != gVarS.f8557c) {
            return;
        }
        p025b9.f.f16367a.getClass();
        if (p025b9.f.c().a()) {
            p025b9.f.b().e(gVarS);
        }
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        q(result, new a(methodCall, result));
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onReattachedToActivityForConfigChanges(@NonNull ActivityPluginBinding activityPluginBinding) {
        this.f8555a = activityPluginBinding.getActivity();
        s();
    }

    public final void s() {
        g gVarS = g.s();
        gVarS.m(this.f8557c, "OneSignal#notifications", gVarS);
        if (gVarS.f8583g) {
            p025b9.f.f16367a.getClass();
            if (p025b9.f.c().a()) {
                p025b9.f.b().e(gVarS);
                p025b9.f.b().f(gVarS);
            }
        }
        l lVarS = l.s();
        lVarS.m(this.f8557c, "OneSignal#user", lVarS);
        i iVarS = i.s();
        iVarS.m(this.f8557c, "OneSignal#pushsubscription", iVarS);
        e eVarT = e.t();
        eVarT.m(this.f8557c, "OneSignal#inappmessages", eVarT);
    }
}
