package r1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class n extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    Context f14500a;

    /* renamed from: b, reason: collision with root package name */
    private final m f14501b;

    public n(m mVar) {
        this.f14501b = mVar;
    }

    public final void a(Context context) {
        this.f14500a = context;
    }

    public final synchronized void b() {
        try {
            Context context = this.f14500a;
            if (context != null) {
                context.unregisterReceiver(this);
            }
            this.f14500a = null;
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
            this.f14501b.a();
            b();
        }
    }
}
