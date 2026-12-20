package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1876t5 extends O4 implements InterfaceC1910v5 {
    public C1876t5(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1910v5
    public final void I(String str, String str2, Bundle bundle, long j10) {
        Parcel parcelM3 = M3();
        parcelM3.writeString(str);
        parcelM3.writeString(str2);
        Q4.b(parcelM3, bundle);
        parcelM3.writeLong(j10);
        T3(1, parcelM3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1910v5
    public final int zzf() {
        Parcel parcelL = l(2, M3());
        int i10 = parcelL.readInt();
        parcelL.recycle();
        return i10;
    }
}
