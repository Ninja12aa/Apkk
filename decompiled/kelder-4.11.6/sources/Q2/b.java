package Q2;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class b implements d, IInterface {

    /* renamed from: c, reason: collision with root package name */
    public final IBinder f2944c;

    public b(IBinder iBinder) {
        this.f2944c = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f2944c;
    }

    public final Parcel d(Parcel parcel, int i5) {
        Parcel obtain = Parcel.obtain();
        try {
            try {
                this.f2944c.transact(i5, parcel, obtain, 0);
                obtain.readException();
                return obtain;
            } catch (RuntimeException e6) {
                obtain.recycle();
                throw e6;
            }
        } finally {
            parcel.recycle();
        }
    }
}
