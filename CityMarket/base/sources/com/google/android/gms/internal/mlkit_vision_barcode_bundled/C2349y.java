package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2349y extends p291s5.a {
    public static final Parcelable.Creator<C2349y> CREATOR = new C2256f0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19356c;

    public C2349y(String str, String str2, int i10) {
        this.f19354a = str;
        this.f19355b = str2;
        this.f19356c = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.j(parcel, 1, this.f19354a);
        p291s5.c.j(parcel, 2, this.f19355b);
        p291s5.c.o(parcel, 3, 4);
        parcel.writeInt(this.f19356c);
        p291s5.c.q(iP, parcel);
    }
}
