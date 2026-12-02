package I1;

import M1.AbstractC0143o;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import t1.s;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final g f1467a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static Boolean f1468b;

    public final Intent a(Context context) {
        if (!R1.a.b(this)) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null) {
                    Intent intent = new Intent("ReceiverService");
                    intent.setPackage("com.facebook.katana");
                    if (packageManager.resolveService(intent, 0) != null && AbstractC0143o.a(context, "com.facebook.katana")) {
                        return intent;
                    }
                    Intent intent2 = new Intent("ReceiverService");
                    intent2.setPackage("com.facebook.wakizashi");
                    if (packageManager.resolveService(intent2, 0) != null) {
                        if (AbstractC0143o.a(context, "com.facebook.wakizashi")) {
                            return intent2;
                        }
                    }
                }
            } catch (Throwable th) {
                R1.a.a(th, this);
                return null;
            }
        }
        return null;
    }

    public final f b(d dVar, String str, List list) {
        f fVar;
        if (R1.a.b(this)) {
            return null;
        }
        try {
            f fVar2 = f.SERVICE_NOT_AVAILABLE;
            Context a6 = s.a();
            Intent a7 = a(a6);
            if (a7 != null) {
                e eVar = new e();
                try {
                    if (a6.bindService(a7, eVar, 1)) {
                        try {
                            try {
                                eVar.f1465a.await(5L, TimeUnit.SECONDS);
                                IBinder iBinder = eVar.f1466b;
                                if (iBinder != null) {
                                    V1.c c6 = V1.b.c(iBinder);
                                    Bundle a8 = c.a(dVar, str, list);
                                    if (a8 != null) {
                                        ((V1.a) c6).c(a8);
                                        a8.toString();
                                    }
                                    fVar2 = f.OPERATION_SUCCESS;
                                }
                                a6.unbindService(eVar);
                                return fVar2;
                            } catch (InterruptedException unused) {
                                fVar = f.SERVICE_ERROR;
                                s sVar = s.f12996a;
                                a6.unbindService(eVar);
                                return fVar;
                            }
                        } catch (RemoteException unused2) {
                            fVar = f.SERVICE_ERROR;
                            s sVar2 = s.f12996a;
                            a6.unbindService(eVar);
                            return fVar;
                        }
                    }
                    return f.SERVICE_ERROR;
                } catch (Throwable th) {
                    a6.unbindService(eVar);
                    s sVar3 = s.f12996a;
                    throw th;
                }
            }
            return fVar2;
        } catch (Throwable th2) {
            R1.a.a(th2, this);
            return null;
        }
    }
}
