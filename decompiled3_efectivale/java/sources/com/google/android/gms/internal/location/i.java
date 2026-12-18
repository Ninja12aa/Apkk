package com.google.android.gms.internal.location;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class i extends Binder implements IInterface {
    /* JADX INFO: Access modifiers changed from: protected */
    public i(String str) {
        attachInterface(this, str);
    }

    protected abstract boolean O(int i6, Parcel parcel, Parcel parcel2, int i7);

    @Override // android.os.Binder
    public final boolean onTransact(int i6, Parcel parcel, Parcel parcel2, int i7) {
        if (i6 > 16777215) {
            if (super.onTransact(i6, parcel, parcel2, i7)) {
                return true;
            }
        } else {
            parcel.enforceInterface(getInterfaceDescriptor());
        }
        return O(i6, parcel, parcel2, i7);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
