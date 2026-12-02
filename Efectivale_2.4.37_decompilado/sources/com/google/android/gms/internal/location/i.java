package com.google.android.gms.internal.location;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
