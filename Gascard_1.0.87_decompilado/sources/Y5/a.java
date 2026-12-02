package Y5;

import A.j;
import A2.f;
import B.AbstractC0025m0;
import G5.i;
import O2.AbstractC0291n6;
import Q2.g;
import V4.D;
import X2.AbstractC0648a;
import android.app.Activity;
import android.content.Intent;
import c5.InterfaceC0783a;
import g5.InterfaceC1012f;
import g5.InterfaceC1020n;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a implements InterfaceC0783a, d, d5.a, InterfaceC1020n {

    /* renamed from: H, reason: collision with root package name */
    public Activity f5293H;

    /* renamed from: L, reason: collision with root package name */
    public g f5294L;

    /* JADX WARN: Type inference failed for: r1v0, types: [X2.D, java.lang.Object] */
    public final boolean a() {
        g gVar = this.f5294L;
        if (gVar != null) {
            ?? obj = new Object();
            obj.f5042H = 2;
            D b6 = D.b();
            b6.f4676c = new Q3.c(15, (Object) obj);
            b6.f4677d = new s2.d[]{AbstractC0648a.f5074h};
            b6.f4674a = false;
            b6.f4675b = 7289;
            Integer num = (Integer) AbstractC0291n6.a(gVar.d(0, b6.a()));
            if (num == null || num.intValue() != 0) {
                return false;
            }
            return true;
        }
        i.i("walletClient");
        throw null;
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [X2.m, java.lang.Object] */
    public final void b(String str, long j) {
        Activity activity = this.f5293H;
        if (activity != null) {
            g gVar = this.f5294L;
            if (gVar != null) {
                ?? obj = new Object();
                obj.f5131H = str;
                Q2.i iVar = new Q2.i(activity, (int) j);
                D b6 = D.b();
                b6.f4676c = new Q2.e(obj, iVar, 0);
                b6.f4677d = new s2.d[]{AbstractC0648a.f5090y};
                b6.f4674a = false;
                b6.f4675b = 7288;
                gVar.d(0, b6.a()).j(new f(14, iVar));
                return;
            }
            i.i("walletClient");
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [X2.m, java.lang.Object] */
    public final void c(String str, long j) {
        Activity activity = this.f5293H;
        if (activity != null) {
            g gVar = this.f5294L;
            if (gVar != null) {
                ?? obj = new Object();
                obj.f5132L = str;
                Q2.i iVar = new Q2.i(activity, (int) j);
                D b6 = D.b();
                b6.f4676c = new Q2.e(obj, iVar, 1);
                b6.f4677d = new s2.d[]{AbstractC0648a.f5091z};
                b6.f4674a = false;
                b6.f4675b = 7295;
                gVar.d(0, b6.a()).j(new j(16, iVar));
                return;
            }
            i.i("walletClient");
            throw null;
        }
    }

    @Override // g5.InterfaceC1020n
    public final boolean onActivityResult(int i6, int i7, Intent intent) {
        if (i7 == 2 && intent != null) {
            System.out.print((Object) AbstractC0025m0.C("ERROR ON GOOGLE WALLET SAVE : ", intent.getStringExtra("extra_api_error_message")));
            return true;
        }
        System.out.print((Object) ("ADD TO GOOGLE WALLET SUCCEED : " + i7 + " " + intent));
        return true;
    }

    @Override // d5.a
    public final void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        i.f("binding", activityPluginBinding);
        this.f5293H = activityPluginBinding.f();
        activityPluginBinding.e(this);
    }

    @Override // c5.InterfaceC0783a
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        i.f("flutterPluginBinding", flutterPlugin$FlutterPluginBinding);
        InterfaceC1012f interfaceC1012f = flutterPlugin$FlutterPluginBinding.f7746b;
        i.e("getBinaryMessenger(...)", interfaceC1012f);
        c.a(d.f5299T, interfaceC1012f, this);
        i.e("getApplicationContext(...)", flutterPlugin$FlutterPluginBinding.f7745a);
    }

    @Override // d5.a
    public final void onDetachedFromActivity() {
        this.f5293H = null;
    }

    @Override // c5.InterfaceC0783a
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        i.f("binding", flutterPlugin$FlutterPluginBinding);
        InterfaceC1012f interfaceC1012f = flutterPlugin$FlutterPluginBinding.f7746b;
        i.e("getBinaryMessenger(...)", interfaceC1012f);
        c.a(d.f5299T, interfaceC1012f, null);
    }

    @Override // d5.a
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        i.f("binding", activityPluginBinding);
        this.f5293H = activityPluginBinding.f();
        activityPluginBinding.e(this);
    }

    @Override // d5.a
    public final void onDetachedFromActivityForConfigChanges() {
    }
}
