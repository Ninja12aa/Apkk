package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class LocationSettingsStates extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<LocationSettingsStates> CREATOR = new m2.c();

    /* renamed from: b, reason: collision with root package name */
    private final boolean f7789b;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f7790e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f7791f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f7792g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f7793h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f7794i;

    public LocationSettingsStates(boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11) {
        this.f7789b = z6;
        this.f7790e = z7;
        this.f7791f = z8;
        this.f7792g = z9;
        this.f7793h = z10;
        this.f7794i = z11;
    }

    public boolean t0() {
        return this.f7794i;
    }

    public boolean u0() {
        return this.f7791f;
    }

    public boolean v0() {
        return this.f7792g;
    }

    public boolean w0() {
        return this.f7789b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.c(parcel, 1, w0());
        u1.b.c(parcel, 2, y0());
        u1.b.c(parcel, 3, u0());
        u1.b.c(parcel, 4, v0());
        u1.b.c(parcel, 5, x0());
        u1.b.c(parcel, 6, t0());
        u1.b.b(parcel, a7);
    }

    public boolean x0() {
        return this.f7793h;
    }

    public boolean y0() {
        return this.f7790e;
    }
}
