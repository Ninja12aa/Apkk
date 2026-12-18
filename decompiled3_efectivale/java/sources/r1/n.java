package r1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class n extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    Context f14497a;

    /* renamed from: b, reason: collision with root package name */
    private final m f14498b;

    public n(m mVar) {
        this.f14498b = mVar;
    }

    public final void a(Context context) {
        this.f14497a = context;
    }

    public final synchronized void b() {
        try {
            Context context = this.f14497a;
            if (context != null) {
                context.unregisterReceiver(this);
            }
            this.f14497a = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String str;
        Uri data = intent.getData();
        if (data != null) {
            str = data.getSchemeSpecificPart();
        } else {
            str = null;
        }
        if ("com.google.android.gms".equals(str)) {
            this.f14498b.a();
            b();
        }
    }
}
