package W1;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class a implements c {

    /* renamed from: c, reason: collision with root package name */
    public IBinder f3569c;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f3569c;
    }

    public final int d(Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.facebook.ppml.receiver.IReceiverService");
            obtain.writeInt(1);
            bundle.writeToParcel(obtain, 0);
            this.f3569c.transact(1, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }
}
