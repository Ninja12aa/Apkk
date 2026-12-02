package t3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e extends BroadcastReceiver {

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicReference f13047b = new AtomicReference();

    /* renamed from: a, reason: collision with root package name */
    public final Context f13048a;

    public e(Context context) {
        this.f13048a = context;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        synchronized (f.f13049k) {
            try {
                Iterator it = ((Y.e) f.f13050l.values()).iterator();
                while (it.hasNext()) {
                    ((f) it.next()).g();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f13048a.unregisterReceiver(this);
    }
}
