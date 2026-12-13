package J5;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class K extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public L f3868a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ L f3869b;

    public K(L l, L l8) {
        this.f3869b = l;
        this.f3868a = l8;
    }

    public final void a() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Connectivity change received registered");
        }
        L l = this.f3869b;
        l.f3873a.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    @Override // android.content.BroadcastReceiver
    public final synchronized void onReceive(Context context, Intent intent) {
        try {
            L l = this.f3868a;
            if (l == null) {
                return;
            }
            if (l.d()) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                }
                L l8 = this.f3868a;
                l8.f3876d.f3865f.schedule(l8, 0L, TimeUnit.SECONDS);
                context.unregisterReceiver(this);
                this.f3868a = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
