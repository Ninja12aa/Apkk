package f1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.work.l;

/* loaded from: classes.dex */
public abstract class c extends d {

    /* renamed from: h, reason: collision with root package name */
    private static final String f27755h = l.f("BrdcstRcvrCnstrntTrckr");

    /* renamed from: g, reason: collision with root package name */
    private final BroadcastReceiver f27756g;

    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                c.this.h(context, intent);
            }
        }
    }

    public c(Context context, j1.a aVar) {
        super(context, aVar);
        this.f27756g = new a();
    }

    @Override // f1.d
    public void e() {
        l.c().a(f27755h, String.format("%s: registering receiver", getClass().getSimpleName()), new Throwable[0]);
        this.f27760b.registerReceiver(this.f27756g, g());
    }

    @Override // f1.d
    public void f() {
        l.c().a(f27755h, String.format("%s: unregistering receiver", getClass().getSimpleName()), new Throwable[0]);
        this.f27760b.unregisterReceiver(this.f27756g);
    }

    public abstract IntentFilter g();

    public abstract void h(Context context, Intent intent);
}
