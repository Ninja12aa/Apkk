package m4;

import N1.C0160a;
import android.app.Application;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.text.TextUtils;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.concurrent.ArrayBlockingQueue;
import l4.C1561c;

/* loaded from: classes.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public static final c4.a f10985a = new c4.a(m.class.getCanonicalName(), C1561c.f10729h, 4);

    public static H0.o a(Application application) {
        c4.a aVar = f10985a;
        try {
            application.getPackageManager().getPackageInfo("com.android.vending", 0);
        } catch (PackageManager.NameNotFoundException unused) {
            aVar.d("Google play service not installed", new Object[0]);
        }
        Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
        intent.setPackage("com.google.android.gms");
        C1.c cVar = new C1.c();
        try {
            try {
                if (!application.bindService(intent, cVar, 1)) {
                    aVar.d("Failed to detect google play identifier service on this phone", new Object[0]);
                    return new H0.o(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING, 3);
                }
                try {
                    C0160a c0160a = new C0160a((IBinder) ((ArrayBlockingQueue) cVar.f769b).take(), 1);
                    String d4 = C0160a.d(c0160a);
                    C0160a.e(c0160a);
                    return TextUtils.isEmpty(d4) ? new H0.o(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING, 3) : new H0.o(d4, 3);
                } catch (InterruptedException unused2) {
                    throw new IllegalStateException("Exception trying to retrieve GMS connection");
                }
            } catch (Exception e6) {
                aVar.c("remote exception", new Object[0], e6);
                application.unbindService(cVar);
                return new H0.o(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING, 3);
            }
        } finally {
            application.unbindService(cVar);
        }
    }
}
