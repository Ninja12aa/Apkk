package v2;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import n2.C1483f;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class u implements IInterface {

    /* renamed from: e, reason: collision with root package name */
    public final IBinder f13828e;

    public u(IBinder iBinder) {
        this.f13828e = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f13828e;
    }

    public final void c(z zVar, C1843e c1843e) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            obtain.writeStrongBinder(zVar);
            obtain.writeInt(1);
            C1483f.a(c1843e, obtain, 0);
            this.f13828e.transact(46, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }
}
