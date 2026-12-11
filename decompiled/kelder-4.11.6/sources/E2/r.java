package E2;

import B.C0009c0;
import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import r3.I;

/* loaded from: classes.dex */
public final class r extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public Context f1385a;

    /* renamed from: b, reason: collision with root package name */
    public final C0009c0 f1386b;

    public r(C0009c0 c0009c0) {
        this.f1386b = c0009c0;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            C0009c0 c0009c0 = this.f1386b;
            k kVar = (k) ((I) c0009c0.f193U).f11624U;
            kVar.f1356U.set(null);
            R2.f fVar = kVar.f1360Y.f1346n;
            fVar.sendMessage(fVar.obtainMessage(3));
            AlertDialog alertDialog = (AlertDialog) c0009c0.f192T;
            if (alertDialog.isShowing()) {
                alertDialog.dismiss();
            }
            synchronized (this) {
                try {
                    Context context2 = this.f1385a;
                    if (context2 != null) {
                        context2.unregisterReceiver(this);
                    }
                    this.f1385a = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
