package O3;

import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.LocationManager;
import android.net.Uri;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessaging;
import g5.C1013g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class B extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3154a;

    /* renamed from: b, reason: collision with root package name */
    public Object f3155b;

    /* renamed from: c, reason: collision with root package name */
    public Object f3156c;

    public void a() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Connectivity change received registered");
        }
        IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        C c6 = (C) this.f3155b;
        if (c6 != null) {
            Context context = c6.f3159M.f7090b;
            this.f3156c = context;
            context.registerReceiver(this, intentFilter);
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String str;
        switch (this.f3154a) {
            case 0:
                C c6 = (C) this.f3155b;
                if (c6 != null && c6.a()) {
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                    }
                    C c7 = (C) this.f3155b;
                    c7.f3159M.getClass();
                    FirebaseMessaging.b(c7, 0L);
                    Context context2 = (Context) this.f3156c;
                    if (context2 != null) {
                        context2.unregisterReceiver(this);
                    }
                    this.f3155b = null;
                    return;
                }
                return;
            case 1:
                C1013g c1013g = (C1013g) this.f3155b;
                if ("android.location.PROVIDERS_CHANGED".equals(intent.getAction())) {
                    LocationManager locationManager = (LocationManager) context.getSystemService("location");
                    boolean isProviderEnabled = locationManager.isProviderEnabled("gps");
                    boolean isProviderEnabled2 = locationManager.isProviderEnabled("network");
                    if (!isProviderEnabled && !isProviderEnabled2) {
                        n1.r rVar = (n1.r) this.f3156c;
                        if (rVar == null || rVar == n1.r.enabled) {
                            n1.r rVar2 = n1.r.disabled;
                            this.f3156c = rVar2;
                            c1013g.b(Integer.valueOf(rVar2.ordinal()));
                            return;
                        }
                        return;
                    }
                    n1.r rVar3 = (n1.r) this.f3156c;
                    if (rVar3 == null || rVar3 == n1.r.disabled) {
                        n1.r rVar4 = n1.r.enabled;
                        this.f3156c = rVar4;
                        c1013g.b(Integer.valueOf(rVar4.ordinal()));
                        return;
                    }
                    return;
                }
                return;
            default:
                Uri data = intent.getData();
                if (data != null) {
                    str = data.getSchemeSpecificPart();
                } else {
                    str = null;
                }
                if ("com.google.android.gms".equals(str)) {
                    io.sentry.util.q qVar = (io.sentry.util.q) this.f3155b;
                    u2.r rVar5 = (u2.r) ((K.h) qVar.f10418M).f1611M;
                    rVar5.f13549M.set(null);
                    I2.e eVar = rVar5.f13553Z.f13532n;
                    eVar.sendMessage(eVar.obtainMessage(3));
                    AlertDialog alertDialog = (AlertDialog) qVar.f10417L;
                    if (alertDialog.isShowing()) {
                        alertDialog.dismiss();
                    }
                    synchronized (this) {
                        try {
                            Context context3 = (Context) this.f3156c;
                            if (context3 != null) {
                                context3.unregisterReceiver(this);
                            }
                            this.f3156c = null;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ B(int i6, Object obj) {
        this.f3154a = i6;
        this.f3155b = obj;
    }
}
