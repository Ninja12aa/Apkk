package J2;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.util.Log;
import g5.C0764g;
import j5.C0869g;
import java.util.ArrayDeque;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import l5.C0978a;
import org.apache.tika.pipes.PipesClient;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final /* synthetic */ class A implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3469a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3470b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3471c;

    public /* synthetic */ A(int i9, Object obj, Object obj2) {
        this.f3469a = i9;
        this.f3470b = obj;
        this.f3471c = obj2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String str;
        ServiceInfo serviceInfo;
        String str2;
        int i9;
        ComponentName startService;
        Integer lambda$restart$1;
        switch (this.f3469a) {
            case 0:
                A0.l lVar = (A0.l) this.f3470b;
                CountDownLatch countDownLatch = (CountDownLatch) lVar.f51c;
                try {
                    lVar.f50b = ((q2.q) this.f3471c).call();
                } finally {
                    if (countDownLatch != null) {
                        countDownLatch.countDown();
                    }
                }
            case 1:
                Context context = (Context) this.f3470b;
                Intent intent = (Intent) this.f3471c;
                J5.B q4 = J5.B.q();
                q4.getClass();
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Starting service");
                }
                ((ArrayDeque) q4.f3833e).offer(intent);
                Intent intent2 = new Intent("com.google.firebase.MESSAGING_EVENT");
                intent2.setPackage(context.getPackageName());
                synchronized (q4) {
                    try {
                        str = (String) q4.f3830b;
                        if (str == null) {
                            ResolveInfo resolveService = context.getPackageManager().resolveService(intent2, 0);
                            if (resolveService != null && (serviceInfo = resolveService.serviceInfo) != null) {
                                if (context.getPackageName().equals(serviceInfo.packageName) && (str2 = serviceInfo.name) != null) {
                                    if (str2.startsWith(".")) {
                                        q4.f3830b = context.getPackageName() + serviceInfo.name;
                                    } else {
                                        q4.f3830b = serviceInfo.name;
                                    }
                                    str = (String) q4.f3830b;
                                }
                                Log.e("FirebaseMessaging", "Error resolving target intent service, skipping classname enforcement. Resolved service was: " + serviceInfo.packageName + "/" + serviceInfo.name);
                                str = null;
                            }
                            Log.e("FirebaseMessaging", "Failed to resolve target intent service, skipping classname enforcement");
                            str = null;
                        }
                    } finally {
                    }
                }
                if (str != null) {
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Restricting intent to a specific service: ".concat(str));
                    }
                    intent2.setClassName(context.getPackageName(), str);
                }
                try {
                    if (q4.t(context)) {
                        startService = J5.N.c(context, intent2);
                    } else {
                        startService = context.startService(intent2);
                        Log.d("FirebaseMessaging", "Missing wake lock permission, service start may be delayed");
                    }
                    if (startService == null) {
                        Log.e("FirebaseMessaging", "Error while delivering the message: ServiceIntent not found.");
                        i9 = 404;
                    } else {
                        i9 = -1;
                    }
                } catch (IllegalStateException e9) {
                    Log.e("FirebaseMessaging", "Failed to start service while in background: " + e9);
                    i9 = 402;
                } catch (SecurityException e10) {
                    Log.e("FirebaseMessaging", "Error while delivering the message to the serviceIntent", e10);
                    i9 = 401;
                }
                return Integer.valueOf(i9);
            case 2:
                g5.E e11 = (g5.E) this.f3470b;
                e11.getClass();
                l5.i iVar = (l5.i) this.f3471c;
                C0764g c0764g = iVar.f14189a;
                C0869g c0869g = e11.f12137a;
                o5.s sVar = null;
                C0764g c0764g2 = c0764g;
                boolean z8 = false;
                while (true) {
                    if (c0869g.isEmpty()) {
                        g5.t tVar = (g5.t) e11.f12137a.w(c0764g);
                        if (tVar == null) {
                            tVar = new g5.t(e11.f12143g);
                            e11.f12137a = e11.f12137a.B(c0764g, tVar);
                        } else if (sVar == null) {
                            sVar = tVar.c(C0764g.f12192d);
                        }
                        C0978a c0978a = new C0978a(new o5.m(sVar != null ? sVar : o5.k.f14683e, iVar.f14190b.f14187g), sVar != null, false);
                        g5.M m = e11.f12138b;
                        m.getClass();
                        return tVar.f(iVar, new b5.m(18, (Object) c0764g, (Object) m, false), c0978a).f14193c.j();
                    }
                    g5.t tVar2 = (g5.t) c0869g.f13393a;
                    if (tVar2 != null) {
                        if (sVar == null) {
                            sVar = tVar2.c(c0764g2);
                        }
                        z8 = z8 || tVar2.g();
                    }
                    c0869g = c0869g.x(c0764g2.isEmpty() ? o5.c.b(StringUtils.EMPTY) : c0764g2.z());
                    c0764g2 = c0764g2.C();
                }
                break;
            default:
                lambda$restart$1 = ((PipesClient) this.f3470b).lambda$restart$1((i8.c) this.f3471c);
                return lambda$restart$1;
        }
    }
}
