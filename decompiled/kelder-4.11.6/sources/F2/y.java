package F2;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class y implements IInterface {

    /* renamed from: c, reason: collision with root package name */
    public final IBinder f1631c;

    public y(IBinder iBinder) {
        this.f1631c = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f1631c;
    }

    public final void d(G g2, C0132h c0132h) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            obtain.writeStrongBinder(g2);
            obtain.writeInt(1);
            e3.H.a(c0132h, obtain, 0);
            this.f1631c.transact(46, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }
}
