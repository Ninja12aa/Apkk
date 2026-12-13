package F2;

import J2.AbstractC0087n;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import q2.s;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f2245a = new f();

    /* renamed from: b, reason: collision with root package name */
    public static Boolean f2246b;

    public final Intent a(Context context) {
        if (!O2.a.b(this)) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null) {
                    Intent intent = new Intent("ReceiverService");
                    intent.setPackage("com.facebook.katana");
                    if (packageManager.resolveService(intent, 0) != null && AbstractC0087n.a(context, "com.facebook.katana")) {
                        return intent;
                    }
                    Intent intent2 = new Intent("ReceiverService");
                    intent2.setPackage("com.facebook.wakizashi");
                    if (packageManager.resolveService(intent2, 0) != null) {
                        if (AbstractC0087n.a(context, "com.facebook.wakizashi")) {
                            return intent2;
                        }
                    }
                }
            } catch (Throwable th) {
                O2.a.a(th, this);
                return null;
            }
        }
        return null;
    }

    public final int b(int i9, String str, List list) {
        if (O2.a.b(this)) {
            return 0;
        }
        try {
            Context a2 = s.a();
            Intent a4 = a(a2);
            int i10 = 2;
            if (a4 == null) {
                return 2;
            }
            e eVar = new e();
            try {
                if (!a2.bindService(a4, eVar, 1)) {
                    return 3;
                }
                try {
                    eVar.f2243a.await(5L, TimeUnit.SECONDS);
                    IBinder iBinder = eVar.f2244b;
                    if (iBinder != null) {
                        S2.c d4 = S2.b.d(iBinder);
                        Bundle a6 = d.a(i9, str, list);
                        if (a6 != null) {
                            ((S2.a) d4).g(a6);
                            a6.toString();
                        }
                        i10 = 1;
                    }
                    a2.unbindService(eVar);
                    return i10;
                } catch (RemoteException unused) {
                    s sVar = s.f15565a;
                    a2.unbindService(eVar);
                    return 3;
                } catch (InterruptedException unused2) {
                    s sVar2 = s.f15565a;
                    a2.unbindService(eVar);
                    return 3;
                }
            } catch (Throwable th) {
                a2.unbindService(eVar);
                s sVar3 = s.f15565a;
                throw th;
            }
        } catch (Throwable th2) {
            O2.a.a(th2, this);
            return 0;
        }
    }
}
