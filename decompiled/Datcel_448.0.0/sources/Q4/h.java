package Q4;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import x.C1426d;

/* loaded from: classes.dex */
public final class h extends BroadcastReceiver {

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicReference f5445b = new AtomicReference();

    /* renamed from: a, reason: collision with root package name */
    public final Context f5446a;

    public h(Context context) {
        this.f5446a = context;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        synchronized (i.f5447k) {
            try {
                Iterator it = ((C1426d) i.l.values()).iterator();
                while (it.hasNext()) {
                    ((i) it.next()).i();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f5446a.unregisterReceiver(this);
    }
}
