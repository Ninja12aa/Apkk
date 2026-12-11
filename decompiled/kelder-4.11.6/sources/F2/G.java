package F2;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* loaded from: classes.dex */
public final class G extends R2.b {

    /* renamed from: d, reason: collision with root package name */
    public AbstractC0129e f1497d;

    /* renamed from: e, reason: collision with root package name */
    public final int f1498e;

    public G(AbstractC0129e abstractC0129e, int i5) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", 1);
        this.f1497d = abstractC0129e;
        this.f1498e = i5;
    }

    @Override // R2.b
    public final boolean K(int i5, Parcel parcel, Parcel parcel2) {
        if (i5 == 1) {
            int readInt = parcel.readInt();
            IBinder readStrongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) T2.h.a(parcel, Bundle.CREATOR);
            T2.h.c(parcel);
            C.i(this.f1497d, "onPostInitComplete can be called only once per call to getRemoteService");
            AbstractC0129e abstractC0129e = this.f1497d;
            abstractC0129e.getClass();
            I i6 = new I(abstractC0129e, readInt, readStrongBinder, bundle);
            F f6 = abstractC0129e.f1538f;
            f6.sendMessage(f6.obtainMessage(1, this.f1498e, -1, i6));
            this.f1497d = null;
        } else if (i5 == 2) {
            parcel.readInt();
            T2.h.c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i5 != 3) {
                return false;
            }
            int readInt2 = parcel.readInt();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            K k6 = (K) T2.h.a(parcel, K.CREATOR);
            T2.h.c(parcel);
            AbstractC0129e abstractC0129e2 = this.f1497d;
            C.i(abstractC0129e2, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            C.h(k6);
            abstractC0129e2.f1554w = k6;
            if (abstractC0129e2.u()) {
                C0131g c0131g = k6.f1507V;
                C0139o b2 = C0139o.b();
                C0140p c0140p = c0131g == null ? null : c0131g.f1558S;
                synchronized (b2) {
                    if (c0140p == null) {
                        c0140p = C0139o.f1595c;
                    } else {
                        C0140p c0140p2 = (C0140p) b2.f1596a;
                        if (c0140p2 != null) {
                            if (c0140p2.f1597S < c0140p.f1597S) {
                            }
                        }
                    }
                    b2.f1596a = c0140p;
                }
            }
            Bundle bundle2 = k6.f1504S;
            C.i(this.f1497d, "onPostInitComplete can be called only once per call to getRemoteService");
            AbstractC0129e abstractC0129e3 = this.f1497d;
            abstractC0129e3.getClass();
            I i7 = new I(abstractC0129e3, readInt2, readStrongBinder2, bundle2);
            F f7 = abstractC0129e3.f1538f;
            f7.sendMessage(f7.obtainMessage(1, this.f1498e, -1, i7));
            this.f1497d = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
