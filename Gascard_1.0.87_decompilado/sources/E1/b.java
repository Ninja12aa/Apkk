package E1;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b implements ServiceConnection {
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        G5.i.f("name", componentName);
        G5.i.f("service", iBinder);
        AtomicBoolean atomicBoolean = e.f791a;
        Context a6 = t1.s.a();
        q qVar = q.f874a;
        Object obj = null;
        if (!R1.a.b(q.class)) {
            try {
                obj = q.f874a.h(a6, "com.android.vending.billing.IInAppBillingService$Stub", "asInterface", null, new Object[]{iBinder});
            } catch (Throwable th) {
                R1.a.a(th, q.class);
            }
        }
        e.f797g = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        G5.i.f("name", componentName);
    }
}
