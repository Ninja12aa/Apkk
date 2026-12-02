package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import t1.z;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@KeepForSdk
@SafeParcelable.Class
/* loaded from: classes.dex */
public class RootTelemetryConfiguration extends AbstractSafeParcelable {

    @NonNull
    @KeepForSdk
    public static final Parcelable.Creator<RootTelemetryConfiguration> CREATOR = new z();

    /* renamed from: b, reason: collision with root package name */
    private final int f7430b;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f7431e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f7432f;

    /* renamed from: g, reason: collision with root package name */
    private final int f7433g;

    /* renamed from: h, reason: collision with root package name */
    private final int f7434h;

    public RootTelemetryConfiguration(int i6, boolean z6, boolean z7, int i7, int i8) {
        this.f7430b = i6;
        this.f7431e = z6;
        this.f7432f = z7;
        this.f7433g = i7;
        this.f7434h = i8;
    }

    public int t0() {
        return this.f7433g;
    }

    public int u0() {
        return this.f7434h;
    }

    public boolean v0() {
        return this.f7431e;
    }

    public boolean w0() {
        return this.f7432f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 1, x0());
        u1.b.c(parcel, 2, v0());
        u1.b.c(parcel, 3, w0());
        u1.b.m(parcel, 4, t0());
        u1.b.m(parcel, 5, u0());
        u1.b.b(parcel, a7);
    }

    public int x0() {
        return this.f7430b;
    }
}
