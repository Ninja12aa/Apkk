package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import t1.b0;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@KeepForSdk
@SafeParcelable.Class
/* loaded from: classes.dex */
public class ConnectionTelemetryConfiguration extends AbstractSafeParcelable {

    @NonNull
    @KeepForSdk
    public static final Parcelable.Creator<ConnectionTelemetryConfiguration> CREATOR = new b0();

    /* renamed from: b, reason: collision with root package name */
    private final RootTelemetryConfiguration f7398b;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f7399e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f7400f;

    /* renamed from: g, reason: collision with root package name */
    private final int[] f7401g;

    /* renamed from: h, reason: collision with root package name */
    private final int f7402h;

    /* renamed from: i, reason: collision with root package name */
    private final int[] f7403i;

    public ConnectionTelemetryConfiguration(RootTelemetryConfiguration rootTelemetryConfiguration, boolean z6, boolean z7, int[] iArr, int i6, int[] iArr2) {
        this.f7398b = rootTelemetryConfiguration;
        this.f7399e = z6;
        this.f7400f = z7;
        this.f7401g = iArr;
        this.f7402h = i6;
        this.f7403i = iArr2;
    }

    public int t0() {
        return this.f7402h;
    }

    public int[] u0() {
        return this.f7401g;
    }

    public int[] v0() {
        return this.f7403i;
    }

    public boolean w0() {
        return this.f7399e;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.t(parcel, 1, this.f7398b, i6, false);
        u1.b.c(parcel, 2, w0());
        u1.b.c(parcel, 3, x0());
        u1.b.n(parcel, 4, u0(), false);
        u1.b.m(parcel, 5, t0());
        u1.b.n(parcel, 6, v0(), false);
        u1.b.b(parcel, a7);
    }

    public boolean x0() {
        return this.f7400f;
    }

    public final RootTelemetryConfiguration y0() {
        return this.f7398b;
    }
}
