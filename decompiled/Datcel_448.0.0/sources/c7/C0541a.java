package c7;

import R2.C;
import V6.b;
import Y6.i;
import Z6.q;
import Z6.t;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import java.util.HashMap;
import java.util.List;
import l0.AbstractActivityC0918A;
import org.apache.tika.mime.MimeTypes;
import q.f1;

/* renamed from: c7.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0541a implements b, W6.a, t {

    /* renamed from: a, reason: collision with root package name */
    public final PackageManager f9851a;

    /* renamed from: b, reason: collision with root package name */
    public W6.b f9852b;

    /* renamed from: c, reason: collision with root package name */
    public HashMap f9853c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f9854d = new HashMap();

    public C0541a(C c3) {
        this.f9851a = (PackageManager) c3.f5717b;
        c3.f5718c = this;
    }

    public final void a(String str, String str2, boolean z8, i iVar) {
        if (this.f9852b == null) {
            iVar.a(null, "error", "Plugin not bound to an Activity");
            return;
        }
        HashMap hashMap = this.f9853c;
        if (hashMap == null) {
            iVar.a(null, "error", "Can not process text actions before calling queryTextActions");
            return;
        }
        ResolveInfo resolveInfo = (ResolveInfo) hashMap.get(str);
        if (resolveInfo == null) {
            iVar.a(null, "error", "Text processing activity not found");
            return;
        }
        int hashCode = iVar.hashCode();
        this.f9854d.put(Integer.valueOf(hashCode), iVar);
        Intent intent = new Intent();
        ActivityInfo activityInfo = resolveInfo.activityInfo;
        intent.setClassName(activityInfo.packageName, activityInfo.name);
        intent.setAction("android.intent.action.PROCESS_TEXT");
        intent.setType(MimeTypes.PLAIN_TEXT);
        intent.putExtra("android.intent.extra.PROCESS_TEXT", str2);
        intent.putExtra("android.intent.extra.PROCESS_TEXT_READONLY", z8);
        ((AbstractActivityC0918A) ((f1) this.f9852b).f15288a).startActivityForResult(intent, hashCode);
    }

    public final HashMap b() {
        List<ResolveInfo> queryIntentActivities;
        PackageManager.ResolveInfoFlags of;
        HashMap hashMap = this.f9853c;
        PackageManager packageManager = this.f9851a;
        if (hashMap == null) {
            this.f9853c = new HashMap();
            Intent type = new Intent().setAction("android.intent.action.PROCESS_TEXT").setType(MimeTypes.PLAIN_TEXT);
            if (Build.VERSION.SDK_INT >= 33) {
                of = PackageManager.ResolveInfoFlags.of(0L);
                queryIntentActivities = packageManager.queryIntentActivities(type, of);
            } else {
                queryIntentActivities = packageManager.queryIntentActivities(type, 0);
            }
            for (ResolveInfo resolveInfo : queryIntentActivities) {
                String str = resolveInfo.activityInfo.name;
                resolveInfo.loadLabel(packageManager).toString();
                this.f9853c.put(str, resolveInfo);
            }
        }
        HashMap hashMap2 = new HashMap();
        for (String str2 : this.f9853c.keySet()) {
            hashMap2.put(str2, ((ResolveInfo) this.f9853c.get(str2)).loadLabel(packageManager).toString());
        }
        return hashMap2;
    }

    @Override // Z6.t
    public final boolean onActivityResult(int i9, int i10, Intent intent) {
        HashMap hashMap = this.f9854d;
        if (!hashMap.containsKey(Integer.valueOf(i9))) {
            return false;
        }
        ((q) hashMap.remove(Integer.valueOf(i9))).c(i10 == -1 ? intent.getStringExtra("android.intent.extra.PROCESS_TEXT") : null);
        return true;
    }

    @Override // W6.a
    public final void onAttachedToActivity(W6.b bVar) {
        this.f9852b = bVar;
        ((f1) bVar).a(this);
    }

    @Override // W6.a
    public final void onDetachedFromActivity() {
        ((f1) this.f9852b).i(this);
        this.f9852b = null;
    }

    @Override // W6.a
    public final void onDetachedFromActivityForConfigChanges() {
        ((f1) this.f9852b).i(this);
        this.f9852b = null;
    }

    @Override // W6.a
    public final void onReattachedToActivityForConfigChanges(W6.b bVar) {
        this.f9852b = bVar;
        ((f1) bVar).a(this);
    }

    @Override // V6.b
    public final void onAttachedToEngine(V6.a aVar) {
    }

    @Override // V6.b
    public final void onDetachedFromEngine(V6.a aVar) {
    }
}
