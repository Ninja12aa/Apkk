package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2329u extends p291s5.a {
    public static final Parcelable.Creator<C2329u> CREATOR = new C2231a0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f19331c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f19332d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f19333e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f19334f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f19335g;

    public C2329u(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f19329a = str;
        this.f19330b = str2;
        this.f19331c = str3;
        this.f19332d = str4;
        this.f19333e = str5;
        this.f19334f = str6;
        this.f19335g = str7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.j(parcel, 1, this.f19329a);
        p291s5.c.j(parcel, 2, this.f19330b);
        p291s5.c.j(parcel, 3, this.f19331c);
        p291s5.c.j(parcel, 4, this.f19332d);
        p291s5.c.j(parcel, 5, this.f19333e);
        p291s5.c.j(parcel, 6, this.f19334f);
        p291s5.c.j(parcel, 7, this.f19335g);
        p291s5.c.q(iP, parcel);
    }
}
