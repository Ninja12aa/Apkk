package M1;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: M1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0129a implements IInterface {

    /* renamed from: e, reason: collision with root package name */
    public final IBinder f2041e;

    public C0129a(IBinder iBinder) {
        this.f2041e = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f2041e;
    }

    public final String c() {
        Parcel obtain = Parcel.obtain();
        G5.i.e("obtain()", obtain);
        Parcel obtain2 = Parcel.obtain();
        G5.i.e("obtain()", obtain2);
        try {
            obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
            this.f2041e.transact(1, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readString();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final boolean f() {
        Parcel obtain = Parcel.obtain();
        G5.i.e("obtain()", obtain);
        Parcel obtain2 = Parcel.obtain();
        G5.i.e("obtain()", obtain2);
        try {
            obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
            boolean z3 = true;
            obtain.writeInt(1);
            this.f2041e.transact(2, obtain, obtain2, 0);
            obtain2.readException();
            if (obtain2.readInt() == 0) {
                z3 = false;
            }
            return z3;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }
}
