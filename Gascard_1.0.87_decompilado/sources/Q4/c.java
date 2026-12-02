package Q4;

import G5.i;
import H.C0079i;
import O2.I7;
import android.content.Context;
import c5.InterfaceC0783a;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodChannel;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c implements InterfaceC0783a, d5.a {

    /* renamed from: H, reason: collision with root package name */
    public C0079i f3871H;

    /* renamed from: L, reason: collision with root package name */
    public d f3872L;

    /* renamed from: M, reason: collision with root package name */
    public MethodChannel f3873M;

    @Override // d5.a
    public final void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        i.f("binding", activityPluginBinding);
        d dVar = this.f3872L;
        if (dVar != null) {
            activityPluginBinding.e(dVar);
            C0079i c0079i = this.f3871H;
            if (c0079i != null) {
                c0079i.f1327L = activityPluginBinding.f();
                return;
            } else {
                i.i("share");
                throw null;
            }
        }
        i.i("manager");
        throw null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, Q4.d] */
    /* JADX WARN: Type inference failed for: r1v3, types: [H.i, java.lang.Object] */
    @Override // c5.InterfaceC0783a
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        i.f("binding", flutterPlugin$FlutterPluginBinding);
        this.f3873M = new MethodChannel(flutterPlugin$FlutterPluginBinding.f7746b, "dev.fluttercommunity.plus/share");
        Context context = flutterPlugin$FlutterPluginBinding.f7745a;
        i.e("getApplicationContext(...)", context);
        ?? obj = new Object();
        obj.f3875L = new AtomicBoolean(true);
        this.f3872L = obj;
        i.f("context", context);
        i.f("manager", obj);
        ?? obj2 = new Object();
        obj2.f1326H = context;
        obj2.f1327L = null;
        obj2.f1328M = obj;
        obj2.f1329Q = I7.b(new C.a(1, (Object) obj2));
        obj2.f1330X = I7.b(new b(0));
        this.f3871H = obj2;
        d dVar = this.f3872L;
        if (dVar != null) {
            a aVar = new a(obj2, dVar);
            MethodChannel methodChannel = this.f3873M;
            if (methodChannel != null) {
                methodChannel.b(aVar);
                return;
            } else {
                i.i("methodChannel");
                throw null;
            }
        }
        i.i("manager");
        throw null;
    }

    @Override // d5.a
    public final void onDetachedFromActivity() {
        C0079i c0079i = this.f3871H;
        if (c0079i != null) {
            c0079i.f1327L = null;
        } else {
            i.i("share");
            throw null;
        }
    }

    @Override // d5.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // c5.InterfaceC0783a
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        i.f("binding", flutterPlugin$FlutterPluginBinding);
        MethodChannel methodChannel = this.f3873M;
        if (methodChannel != null) {
            methodChannel.b(null);
        } else {
            i.i("methodChannel");
            throw null;
        }
    }

    @Override // d5.a
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        i.f("binding", activityPluginBinding);
        onAttachedToActivity(activityPluginBinding);
    }
}
