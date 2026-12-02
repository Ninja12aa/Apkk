package e1;

import G5.i;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import c5.InterfaceC0783a;
import f5.C0984g;
import g5.InterfaceC1020n;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.d;
import io.sentry.util.q;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: e1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0918a implements InterfaceC0783a, d, d5.a, InterfaceC1020n {

    /* renamed from: M, reason: collision with root package name */
    public static io.flutter.plugin.common.a f7301M;

    /* renamed from: Q, reason: collision with root package name */
    public static C.a f7302Q;

    /* renamed from: H, reason: collision with root package name */
    public MethodChannel f7303H;

    /* renamed from: L, reason: collision with root package name */
    public ActivityPluginBinding f7304L;

    @Override // g5.InterfaceC1020n
    public final boolean onActivityResult(int i6, int i7, Intent intent) {
        io.flutter.plugin.common.a aVar;
        if (i6 == 1001 && (aVar = f7301M) != null) {
            aVar.c("authorization-error/canceled", "The user closed the Custom Tab", null);
            f7301M = null;
            f7302Q = null;
            return false;
        }
        return false;
    }

    @Override // d5.a
    public final void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        i.f("binding", activityPluginBinding);
        this.f7304L = activityPluginBinding;
        activityPluginBinding.e(this);
    }

    @Override // c5.InterfaceC0783a
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        i.f("flutterPluginBinding", flutterPlugin$FlutterPluginBinding);
        MethodChannel methodChannel = new MethodChannel(flutterPlugin$FlutterPluginBinding.f7746b, "com.aboutyou.dart_packages.sign_in_with_apple");
        this.f7303H = methodChannel;
        methodChannel.b(this);
    }

    @Override // d5.a
    public final void onDetachedFromActivity() {
        ActivityPluginBinding activityPluginBinding = this.f7304L;
        if (activityPluginBinding != null) {
            activityPluginBinding.b(this);
        }
        this.f7304L = null;
    }

    @Override // d5.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // c5.InterfaceC0783a
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        i.f("binding", flutterPlugin$FlutterPluginBinding);
        MethodChannel methodChannel = this.f7303H;
        if (methodChannel != null) {
            methodChannel.b(null);
        }
        this.f7303H = null;
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        Activity activity;
        i.f("call", methodCall);
        Object obj = methodCall.f7811b;
        String str = methodCall.f7810a;
        if (str.equals("isAvailable")) {
            ((io.flutter.plugin.common.a) result).a(Boolean.TRUE);
            return;
        }
        if (str.equals("performAuthorizationRequest")) {
            ActivityPluginBinding activityPluginBinding = this.f7304L;
            if (activityPluginBinding != null) {
                activity = activityPluginBinding.f();
            } else {
                activity = null;
            }
            if (activity == null) {
                ((io.flutter.plugin.common.a) result).c("MISSING_ACTIVITY", "Plugin is not attached to an activity", obj);
                return;
            }
            String str2 = (String) methodCall.a("url");
            if (str2 == null) {
                ((io.flutter.plugin.common.a) result).c("MISSING_ARG", "Missing 'url' argument", obj);
                return;
            }
            io.flutter.plugin.common.a aVar = f7301M;
            if (aVar != null) {
                aVar.c("NEW_REQUEST", "A new request came in while this was still pending. The previous request (this one) was then cancelled.", null);
            }
            C.a aVar2 = f7302Q;
            if (aVar2 != null) {
                aVar2.invoke();
            }
            f7301M = (io.flutter.plugin.common.a) result;
            f7302Q = new C.a(2, activity);
            q a6 = new C0984g(3).a();
            Intent intent = (Intent) a6.f10417L;
            intent.setData(Uri.parse(str2));
            activity.startActivityForResult(intent, 1001, (Bundle) a6.f10418M);
            return;
        }
        ((io.flutter.plugin.common.a) result).b();
    }

    @Override // d5.a
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        i.f("binding", activityPluginBinding);
        onAttachedToActivity(activityPluginBinding);
    }
}
