package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2344x extends p291s5.a {
    public static final Parcelable.Creator<C2344x> CREATOR = new C2251e0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19351b;

    public C2344x(String str, String str2) {
        this.f19350a = str;
        this.f19351b = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.j(parcel, 1, this.f19350a);
        p291s5.c.j(parcel, 2, this.f19351b);
        p291s5.c.q(iP, parcel);
    }
}
