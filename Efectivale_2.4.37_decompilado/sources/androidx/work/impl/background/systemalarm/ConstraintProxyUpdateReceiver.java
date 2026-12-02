package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.work.i;
import androidx.work.impl.background.systemalarm.ConstraintProxy;
import androidx.work.impl.utils.e;
import k0.g;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class ConstraintProxyUpdateReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    static final String f5008a = i.f("ConstrntProxyUpdtRecvr");

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Intent f5009b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ Context f5010e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ BroadcastReceiver.PendingResult f5011f;

        a(Intent intent, Context context, BroadcastReceiver.PendingResult pendingResult) {
            this.f5009b = intent;
            this.f5010e = context;
            this.f5011f = pendingResult;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                boolean booleanExtra = this.f5009b.getBooleanExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", false);
                boolean booleanExtra2 = this.f5009b.getBooleanExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", false);
                boolean booleanExtra3 = this.f5009b.getBooleanExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", false);
                boolean booleanExtra4 = this.f5009b.getBooleanExtra("KEY_NETWORK_STATE_PROXY_ENABLED", false);
                i.c().a(ConstraintProxyUpdateReceiver.f5008a, String.format("Updating proxies: BatteryNotLowProxy enabled (%s), BatteryChargingProxy enabled (%s), StorageNotLowProxy (%s), NetworkStateProxy enabled (%s)", Boolean.valueOf(booleanExtra), Boolean.valueOf(booleanExtra2), Boolean.valueOf(booleanExtra3), Boolean.valueOf(booleanExtra4)), new Throwable[0]);
                e.a(this.f5010e, ConstraintProxy.BatteryNotLowProxy.class, booleanExtra);
                e.a(this.f5010e, ConstraintProxy.BatteryChargingProxy.class, booleanExtra2);
                e.a(this.f5010e, ConstraintProxy.StorageNotLowProxy.class, booleanExtra3);
                e.a(this.f5010e, ConstraintProxy.NetworkStateProxy.class, booleanExtra4);
            } finally {
                this.f5011f.finish();
            }
        }
    }

    public static Intent a(Context context, boolean z6, boolean z7, boolean z8, boolean z9) {
        Intent intent = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
        intent.setComponent(new ComponentName(context, (Class<?>) ConstraintProxyUpdateReceiver.class));
        intent.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", z6).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z7).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z8).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", z9);
        return intent;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String str;
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        if (!"androidx.work.impl.background.systemalarm.UpdateProxies".equals(str)) {
            i.c().a(f5008a, String.format("Ignoring unknown action %s", str), new Throwable[0]);
        } else {
            g.m(context).r().b(new a(intent, context, goAsync()));
        }
    }
}
