package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2319s extends p291s5.a {
    public static final Parcelable.Creator<C2319s> CREATOR = new M();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f19318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f19319d;

    public C2319s(int i10, String str, String str2, String str3) {
        this.f19316a = i10;
        this.f19317b = str;
        this.f19318c = str2;
        this.f19319d = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.o(parcel, 1, 4);
        parcel.writeInt(this.f19316a);
        p291s5.c.j(parcel, 2, this.f19317b);
        p291s5.c.j(parcel, 3, this.f19318c);
        p291s5.c.j(parcel, 4, this.f19319d);
        p291s5.c.q(iP, parcel);
    }
}
