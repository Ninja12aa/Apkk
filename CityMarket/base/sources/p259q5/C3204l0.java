package p259q5;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: renamed from: q5.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3204l0 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f35134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC3202k0 f35135b;

    public C3204l0(AbstractC3202k0 abstractC3202k0) {
        this.f35135b = abstractC3202k0;
    }

    public final synchronized void a() {
        try {
            Context context = this.f35134a;
            if (context != null) {
                context.unregisterReceiver(this);
            }
            this.f35134a = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            this.f35135b.a();
            a();
        }
    }
}
