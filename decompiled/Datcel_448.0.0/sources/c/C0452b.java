package c;

import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import u.BinderC1274b;

/* renamed from: c.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0452b implements InterfaceC0454d {

    /* renamed from: a, reason: collision with root package name */
    public IBinder f9480a;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f9480a;
    }

    public final boolean d(BinderC1274b binderC1274b, Uri uri, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC0454d.f9482h);
            obtain.writeStrongInterface(binderC1274b);
            t2.c.E(obtain, uri);
            t2.c.E(obtain, bundle);
            obtain.writeInt(-1);
            this.f9480a.transact(4, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt() != 0;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final boolean e(BinderC1274b binderC1274b) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC0454d.f9482h);
            obtain.writeStrongInterface(binderC1274b);
            this.f9480a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt() != 0;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final boolean g() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC0454d.f9482h);
            obtain.writeLong(0L);
            this.f9480a.transact(2, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt() != 0;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }
}
