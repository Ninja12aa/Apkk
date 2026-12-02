package j5;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import c5.InterfaceC0783a;
import g5.InterfaceC1020n;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: j5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1366a implements InterfaceC0783a, d5.a, InterfaceC1020n {

    /* renamed from: H, reason: collision with root package name */
    public final PackageManager f11380H;

    /* renamed from: L, reason: collision with root package name */
    public ActivityPluginBinding f11381L;

    /* renamed from: M, reason: collision with root package name */
    public HashMap f11382M;

    /* renamed from: Q, reason: collision with root package name */
    public final HashMap f11383Q = new HashMap();

    public C1366a(V0.a aVar) {
        this.f11380H = (PackageManager) aVar.f4558L;
        aVar.f4559M = this;
    }

    public final void a(String str, String str2, boolean z3, io.flutter.plugin.common.a aVar) {
        if (this.f11381L == null) {
            aVar.c("error", "Plugin not bound to an Activity", null);
            return;
        }
        HashMap hashMap = this.f11382M;
        if (hashMap == null) {
            aVar.c("error", "Can not process text actions before calling queryTextActions", null);
            return;
        }
        ResolveInfo resolveInfo = (ResolveInfo) hashMap.get(str);
        if (resolveInfo == null) {
            aVar.c("error", "Text processing activity not found", null);
            return;
        }
        int hashCode = aVar.hashCode();
        this.f11383Q.put(Integer.valueOf(hashCode), aVar);
        Intent intent = new Intent();
        ActivityInfo activityInfo = resolveInfo.activityInfo;
        intent.setClassName(activityInfo.packageName, activityInfo.name);
        intent.setAction("android.intent.action.PROCESS_TEXT");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.PROCESS_TEXT", str2);
        intent.putExtra("android.intent.extra.PROCESS_TEXT_READONLY", z3);
        this.f11381L.f().startActivityForResult(intent, hashCode);
    }

    public final HashMap b() {
        List<ResolveInfo> queryIntentActivities;
        HashMap hashMap = this.f11382M;
        PackageManager packageManager = this.f11380H;
        if (hashMap == null) {
            this.f11382M = new HashMap();
            Intent type = new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain");
            if (Build.VERSION.SDK_INT >= 33) {
                queryIntentActivities = packageManager.queryIntentActivities(type, PackageManager.ResolveInfoFlags.of(0L));
            } else {
                queryIntentActivities = packageManager.queryIntentActivities(type, 0);
            }
            for (ResolveInfo resolveInfo : queryIntentActivities) {
                String str = resolveInfo.activityInfo.name;
                resolveInfo.loadLabel(packageManager).toString();
                this.f11382M.put(str, resolveInfo);
            }
        }
        HashMap hashMap2 = new HashMap();
        for (String str2 : this.f11382M.keySet()) {
            hashMap2.put(str2, ((ResolveInfo) this.f11382M.get(str2)).loadLabel(packageManager).toString());
        }
        return hashMap2;
    }

    @Override // g5.InterfaceC1020n
    public final boolean onActivityResult(int i6, int i7, Intent intent) {
        String str;
        Integer valueOf = Integer.valueOf(i6);
        HashMap hashMap = this.f11383Q;
        if (!hashMap.containsKey(valueOf)) {
            return false;
        }
        if (i7 == -1) {
            str = intent.getStringExtra("android.intent.extra.PROCESS_TEXT");
        } else {
            str = null;
        }
        ((MethodChannel.Result) hashMap.remove(Integer.valueOf(i6))).a(str);
        return true;
    }

    @Override // d5.a
    public final void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        this.f11381L = activityPluginBinding;
        activityPluginBinding.e(this);
    }

    @Override // d5.a
    public final void onDetachedFromActivity() {
        this.f11381L.b(this);
        this.f11381L = null;
    }

    @Override // d5.a
    public final void onDetachedFromActivityForConfigChanges() {
        this.f11381L.b(this);
        this.f11381L = null;
    }

    @Override // d5.a
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        this.f11381L = activityPluginBinding;
        activityPluginBinding.e(this);
    }

    @Override // c5.InterfaceC0783a
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
    }

    @Override // c5.InterfaceC0783a
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
    }
}
