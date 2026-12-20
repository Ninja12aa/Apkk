package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1897u9 extends p291s5.a {
    public static final Parcelable.Creator<C1897u9> CREATOR = new C1914v9();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f18410a;

    public C1897u9(byte[] bArr) {
        this.f18410a = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.b(parcel, 2, this.f18410a);
        p291s5.c.q(iP, parcel);
    }
}
