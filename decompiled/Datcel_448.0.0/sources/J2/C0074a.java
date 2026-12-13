package J2;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: J2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0074a implements IInterface {

    /* renamed from: a, reason: collision with root package name */
    public final IBinder f3540a;

    public C0074a(IBinder iBinder) {
        this.f3540a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f3540a;
    }

    public final String d() {
        Parcel obtain = Parcel.obtain();
        kotlin.jvm.internal.k.e(obtain, "obtain()");
        Parcel obtain2 = Parcel.obtain();
        kotlin.jvm.internal.k.e(obtain2, "obtain()");
        try {
            obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
            this.f3540a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readString();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final boolean e() {
        Parcel obtain = Parcel.obtain();
        kotlin.jvm.internal.k.e(obtain, "obtain()");
        Parcel obtain2 = Parcel.obtain();
        kotlin.jvm.internal.k.e(obtain2, "obtain()");
        try {
            obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
            obtain.writeInt(1);
            this.f3540a.transact(2, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt() != 0;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }
}
