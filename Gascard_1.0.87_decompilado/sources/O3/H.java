package O3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class H extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public I f3181a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I f3182b;

    public H(I i6, I i7) {
        this.f3182b = i6;
        this.f3181a = i7;
    }

    public final void a() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Connectivity change received registered");
        }
        this.f3182b.f3186H.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    @Override // android.content.BroadcastReceiver
    public final synchronized void onReceive(Context context, Intent intent) {
        try {
            I i6 = this.f3181a;
            if (i6 == null) {
                return;
            }
            if (!i6.d()) {
                return;
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
            }
            I i7 = this.f3181a;
            i7.f3189Q.f3178f.schedule(i7, 0L, TimeUnit.SECONDS);
            context.unregisterReceiver(this);
            this.f3181a = null;
        } catch (Throwable th) {
            throw th;
        }
    }
}
