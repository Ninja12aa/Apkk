package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zzk extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzk> CREATOR = new s();

    /* renamed from: b, reason: collision with root package name */
    Bundle f7492b;

    /* renamed from: e, reason: collision with root package name */
    Feature[] f7493e;

    /* renamed from: f, reason: collision with root package name */
    int f7494f;

    /* renamed from: g, reason: collision with root package name */
    ConnectionTelemetryConfiguration f7495g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzk(Bundle bundle, Feature[] featureArr, int i6, ConnectionTelemetryConfiguration connectionTelemetryConfiguration) {
        this.f7492b = bundle;
        this.f7493e = featureArr;
        this.f7494f = i6;
        this.f7495g = connectionTelemetryConfiguration;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.e(parcel, 1, this.f7492b, false);
        u1.b.y(parcel, 2, this.f7493e, i6, false);
        u1.b.m(parcel, 3, this.f7494f);
        u1.b.t(parcel, 4, this.f7495g, i6, false);
        u1.b.b(parcel, a7);
    }
}
