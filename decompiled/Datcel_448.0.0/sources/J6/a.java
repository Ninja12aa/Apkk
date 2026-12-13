package J6;

import A0.l;
import V6.b;
import Z6.f;
import Z6.r;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import kotlin.jvm.internal.k;

/* loaded from: classes.dex */
public final class a implements b {

    /* renamed from: a, reason: collision with root package name */
    public r f3981a;

    @Override // V6.b
    public final void onAttachedToEngine(V6.a binding) {
        k.f(binding, "binding");
        f fVar = binding.f7108c;
        k.e(fVar, "getBinaryMessenger(...)");
        Context context = binding.f7106a;
        k.e(context, "getApplicationContext(...)");
        this.f3981a = new r(fVar, "dev.fluttercommunity.plus/device_info");
        PackageManager packageManager = context.getPackageManager();
        k.e(packageManager, "getPackageManager(...)");
        Object systemService = context.getSystemService("activity");
        k.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        l lVar = new l(13, packageManager, (ActivityManager) systemService);
        r rVar = this.f3981a;
        if (rVar != null) {
            rVar.b(lVar);
        } else {
            k.k("methodChannel");
            throw null;
        }
    }

    @Override // V6.b
    public final void onDetachedFromEngine(V6.a binding) {
        k.f(binding, "binding");
        r rVar = this.f3981a;
        if (rVar != null) {
            rVar.b(null);
        } else {
            k.k("methodChannel");
            throw null;
        }
    }
}
