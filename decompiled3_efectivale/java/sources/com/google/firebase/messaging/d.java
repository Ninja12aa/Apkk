package com.google.firebase.messaging;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.google.firebase.messaging.b;
import com.onesignal.OneSignalDbContract;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
class d {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f11036a;

    /* renamed from: b, reason: collision with root package name */
    private final Context f11037b;

    /* renamed from: c, reason: collision with root package name */
    private final j0 f11038c;

    public d(Context context, j0 j0Var, Executor executor) {
        this.f11036a = executor;
        this.f11037b = context;
        this.f11038c = j0Var;
    }

    private boolean b() {
        if (((KeyguardManager) this.f11037b.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            return false;
        }
        if (!a2.m.f()) {
            SystemClock.sleep(10L);
        }
        int myPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) this.f11037b.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses != null) {
            Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ActivityManager.RunningAppProcessInfo next = it.next();
                if (next.pid == myPid) {
                    if (next.importance == 100) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private void c(b.a aVar) {
        ((NotificationManager) this.f11037b.getSystemService(OneSignalDbContract.NotificationTable.TABLE_NAME)).notify(aVar.f11018b, aVar.f11019c, aVar.f11017a.b());
    }

    private f0 d() {
        f0 j6 = f0.j(this.f11038c.p("gcm.n.image"));
        if (j6 != null) {
            j6.y(this.f11036a);
        }
        return j6;
    }

    private void e(NotificationCompat.d dVar, f0 f0Var) {
        if (f0Var == null) {
            return;
        }
        try {
            Bitmap bitmap = (Bitmap) com.google.android.gms.tasks.f.b(f0Var.m(), 5L, TimeUnit.SECONDS);
            dVar.t(bitmap);
            dVar.C(new NotificationCompat.a().i(bitmap).h(null));
        } catch (InterruptedException unused) {
            Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
            f0Var.close();
            Thread.currentThread().interrupt();
        } catch (ExecutionException e6) {
            Log.w("FirebaseMessaging", "Failed to download image: ".concat(String.valueOf(e6.getCause())));
        } catch (TimeoutException unused2) {
            Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
            f0Var.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a() {
        if (this.f11038c.a("gcm.n.noui")) {
            return true;
        }
        if (b()) {
            return false;
        }
        f0 d6 = d();
        b.a d7 = b.d(this.f11037b, this.f11038c);
        e(d7.f11017a, d6);
        c(d7);
        return true;
    }
}
