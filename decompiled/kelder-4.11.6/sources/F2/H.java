package F2;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import java.util.Objects;

/* loaded from: classes.dex */
public final class H implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final int f1499a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC0129e f1500b;

    public H(AbstractC0129e abstractC0129e, int i5) {
        Objects.requireNonNull(abstractC0129e);
        this.f1500b = abstractC0129e;
        this.f1499a = i5;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        int i5;
        int i6;
        AbstractC0129e abstractC0129e = this.f1500b;
        if (iBinder == null) {
            synchronized (abstractC0129e.f1539g) {
                i5 = abstractC0129e.f1545n;
            }
            if (i5 == 3) {
                abstractC0129e.f1553v = true;
                i6 = 5;
            } else {
                i6 = 4;
            }
            F f6 = abstractC0129e.f1538f;
            f6.sendMessage(f6.obtainMessage(i6, abstractC0129e.f1555x.get(), 16));
            return;
        }
        synchronized (abstractC0129e.f1540h) {
            try {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                abstractC0129e.f1541i = (queryLocalInterface == null || !(queryLocalInterface instanceof y)) ? new y(iBinder) : (y) queryLocalInterface;
            } catch (Throwable th) {
                throw th;
            }
        }
        AbstractC0129e abstractC0129e2 = this.f1500b;
        int i7 = this.f1499a;
        abstractC0129e2.getClass();
        J j = new J(abstractC0129e2, 0, null);
        F f7 = abstractC0129e2.f1538f;
        f7.sendMessage(f7.obtainMessage(7, i7, -1, j));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        AbstractC0129e abstractC0129e = this.f1500b;
        synchronized (abstractC0129e.f1540h) {
            abstractC0129e.f1541i = null;
        }
        AbstractC0129e abstractC0129e2 = this.f1500b;
        int i5 = this.f1499a;
        F f6 = abstractC0129e2.f1538f;
        f6.sendMessage(f6.obtainMessage(6, i5, 1));
    }
}
