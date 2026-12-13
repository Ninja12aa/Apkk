package p4;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import o4.BinderC1039i;
import o4.BinderC1040j;

/* loaded from: classes.dex */
public final class f implements h, IInterface {

    /* renamed from: a, reason: collision with root package name */
    public final IBinder f14921a;

    public f(IBinder iBinder) {
        this.f14921a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f14921a;
    }

    @Override // p4.h
    public final void c(String str, Bundle bundle, BinderC1039i binderC1039i) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.play.core.appupdate.protocol.IAppUpdateService");
        obtain.writeString(str);
        int i9 = e.f14920a;
        obtain.writeInt(1);
        bundle.writeToParcel(obtain, 0);
        obtain.writeStrongBinder(binderC1039i);
        try {
            this.f14921a.transact(3, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // p4.h
    public final void h(String str, Bundle bundle, BinderC1040j binderC1040j) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.play.core.appupdate.protocol.IAppUpdateService");
        obtain.writeString(str);
        int i9 = e.f14920a;
        obtain.writeInt(1);
        bundle.writeToParcel(obtain, 0);
        obtain.writeStrongBinder(binderC1040j);
        try {
            this.f14921a.transact(2, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
