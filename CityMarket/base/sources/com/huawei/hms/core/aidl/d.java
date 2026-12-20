package com.huawei.hms.core.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: IAIDLCallback.java */
/* JADX INFO: loaded from: classes.dex */
public interface d extends IInterface {

    /* JADX INFO: compiled from: IAIDLCallback.java */
    public static abstract class a extends Binder implements d {
        static final int TRANSACTION_call = 1;

        /* JADX INFO: renamed from: com.huawei.hms.core.aidl.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IAIDLCallback.java */
        public static class C0280a implements d {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final IBinder f22849e;

            public C0280a(IBinder iBinder) {
                this.f22849e = iBinder;
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f22849e;
            }

            @Override // com.huawei.hms.core.aidl.d
            public final void call(c cVar) {
                throw null;
            }
        }

        public a() {
            attachInterface(this, "com.huawei.hms.core.aidl.IAIDLCallback");
        }

        public static d asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.huawei.hms.core.aidl.IAIDLCallback");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof d)) ? new C0280a(iBinder) : (d) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface("com.huawei.hms.core.aidl.IAIDLCallback");
            }
            if (i10 == 1598968902) {
                parcel2.writeString("com.huawei.hms.core.aidl.IAIDLCallback");
                return true;
            }
            if (i10 != 1) {
                return super.onTransact(i10, parcel, parcel2, i11);
            }
            call(parcel.readInt() != 0 ? c.CREATOR.createFromParcel(parcel) : null);
            return true;
        }
    }

    void call(c cVar);
}
