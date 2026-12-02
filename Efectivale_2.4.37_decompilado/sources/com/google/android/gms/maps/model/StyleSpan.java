package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import p2.q;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class StyleSpan extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<StyleSpan> CREATOR = new q();

    /* renamed from: b, reason: collision with root package name */
    private final StrokeStyle f7993b;

    /* renamed from: e, reason: collision with root package name */
    private final double f7994e;

    public StyleSpan(StrokeStyle strokeStyle, double d6) {
        if (d6 > 0.0d) {
            this.f7993b = strokeStyle;
            this.f7994e = d6;
            return;
        }
        throw new IllegalArgumentException("A style must be applied to some segments on a polyline.");
    }

    public double t0() {
        return this.f7994e;
    }

    public StrokeStyle u0() {
        return this.f7993b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.t(parcel, 2, u0(), i6, false);
        u1.b.h(parcel, 3, t0());
        u1.b.b(parcel, a7);
    }
}
