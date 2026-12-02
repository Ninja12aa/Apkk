package b;

import O2.AbstractC0221g6;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import r.BinderC1629b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: b.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0729b implements InterfaceC0731d {

    /* renamed from: e, reason: collision with root package name */
    public IBinder f6173e;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f6173e;
    }

    public final boolean c(BinderC1629b binderC1629b, Uri uri, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC0731d.f6175b);
            obtain.writeStrongInterface(binderC1629b);
            AbstractC0221g6.a(obtain, uri);
            AbstractC0221g6.a(obtain, bundle);
            obtain.writeInt(-1);
            boolean z3 = false;
            this.f6173e.transact(4, obtain, obtain2, 0);
            obtain2.readException();
            if (obtain2.readInt() != 0) {
                z3 = true;
            }
            return z3;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final boolean f(BinderC1629b binderC1629b) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC0731d.f6175b);
            obtain.writeStrongInterface(binderC1629b);
            boolean z3 = false;
            this.f6173e.transact(3, obtain, obtain2, 0);
            obtain2.readException();
            if (obtain2.readInt() != 0) {
                z3 = true;
            }
            return z3;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final boolean k() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC0731d.f6175b);
            obtain.writeLong(0L);
            boolean z3 = false;
            this.f6173e.transact(2, obtain, obtain2, 0);
            obtain2.readException();
            if (obtain2.readInt() != 0) {
                z3 = true;
            }
            return z3;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }
}
