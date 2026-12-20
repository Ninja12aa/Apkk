package com.huawei.hms.core.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: IAIDLInvoke.java */
/* JADX INFO: loaded from: classes.dex */
public interface e extends IInterface {

    /* JADX INFO: compiled from: IAIDLInvoke.java */
    public static abstract class a extends Binder implements e {

        /* JADX INFO: renamed from: com.huawei.hms.core.aidl.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IAIDLInvoke.java */
        public static class C0281a implements e {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final IBinder f22850e;

            public C0281a(IBinder iBinder) {
                this.f22850e = iBinder;
            }

            @Override // com.huawei.hms.core.aidl.e
            public final void F3(c cVar, d dVar) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.hms.core.aidl.IAIDLInvoke");
                    parcelObtain.writeInt(1);
                    cVar.writeToParcel(parcelObtain, 0);
                    parcelObtain.writeStrongInterface(dVar);
                    this.f22850e.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.huawei.hms.core.aidl.e
            public final void J1() {
                throw null;
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f22850e;
            }
        }

        public a() {
            attachInterface(this, "com.huawei.hms.core.aidl.IAIDLInvoke");
        }

        public static e l(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.huawei.hms.core.aidl.IAIDLInvoke");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof e)) ? new C0281a(iBinder) : (e) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface("com.huawei.hms.core.aidl.IAIDLInvoke");
            }
            if (i10 == 1598968902) {
                parcel2.writeString("com.huawei.hms.core.aidl.IAIDLInvoke");
                return true;
            }
            if (i10 == 1) {
                c cVarCreateFromParcel = parcel.readInt() != 0 ? c.CREATOR.createFromParcel(parcel) : null;
                J1();
                throw null;
            }
            if (i10 != 2) {
                return super.onTransact(i10, parcel, parcel2, i11);
            }
            F3(parcel.readInt() != 0 ? c.CREATOR.createFromParcel(parcel) : null, d.a.asInterface(parcel.readStrongBinder()));
            return true;
        }
    }

    void F3(c cVar, d dVar);

    void J1();
}
