package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import p2.k;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class PointOfInterest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<PointOfInterest> CREATOR = new k();

    /* renamed from: b, reason: collision with root package name */
    public final LatLng f7940b;

    /* renamed from: e, reason: collision with root package name */
    public final String f7941e;

    /* renamed from: f, reason: collision with root package name */
    public final String f7942f;

    public PointOfInterest(LatLng latLng, String str, String str2) {
        this.f7940b = latLng;
        this.f7941e = str;
        this.f7942f = str2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.t(parcel, 2, this.f7940b, i6, false);
        u1.b.v(parcel, 3, this.f7941e, false);
        u1.b.v(parcel, 4, this.f7942f, false);
        u1.b.b(parcel, a7);
    }
}
