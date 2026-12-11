package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.measurement.b3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0786b3 extends R2.a implements InterfaceC0806d3 {
    public C0786b3(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy", 5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0806d3
    public final int b() {
        Parcel J5 = J(K(), 2);
        int readInt = J5.readInt();
        J5.recycle();
        return readInt;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0806d3
    public final void k(String str, String str2, Bundle bundle, long j) {
        Parcel K5 = K();
        K5.writeString(str);
        K5.writeString(str2);
        L2.b(K5, bundle);
        K5.writeLong(j);
        M(K5, 1);
    }
}
