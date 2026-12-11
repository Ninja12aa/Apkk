package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.measurement.c3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractBinderC0796c3 extends K2 implements InterfaceC0806d3 {
    public AbstractBinderC0796c3() {
        super("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.K2
    public final boolean d(int i5, Parcel parcel, Parcel parcel2) {
        if (i5 != 1) {
            if (i5 != 2) {
                return false;
            }
            int b2 = b();
            parcel2.writeNoException();
            parcel2.writeInt(b2);
            return true;
        }
        String readString = parcel.readString();
        String readString2 = parcel.readString();
        Bundle bundle = (Bundle) L2.a(parcel, Bundle.CREATOR);
        long readLong = parcel.readLong();
        L2.d(parcel);
        k(readString, readString2, bundle, readLong);
        parcel2.writeNoException();
        return true;
    }
}
