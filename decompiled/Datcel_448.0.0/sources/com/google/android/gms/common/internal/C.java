package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class C implements InterfaceC0580o {

    /* renamed from: a, reason: collision with root package name */
    public final IBinder f10105a;

    public C(IBinder iBinder) {
        this.f10105a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f10105a;
    }

    public final void d(H h9, C0575j c0575j) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            obtain.writeStrongBinder(h9.asBinder());
            obtain.writeInt(1);
            X4.I.a(c0575j, obtain, 0);
            this.f10105a.transact(46, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }
}
