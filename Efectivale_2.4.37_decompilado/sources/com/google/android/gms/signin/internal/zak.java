package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.zav;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zak extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zak> CREATOR = new e();

    /* renamed from: b, reason: collision with root package name */
    final int f8941b;

    /* renamed from: e, reason: collision with root package name */
    private final ConnectionResult f8942e;

    /* renamed from: f, reason: collision with root package name */
    private final zav f8943f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zak(int i6, ConnectionResult connectionResult, zav zavVar) {
        this.f8941b = i6;
        this.f8942e = connectionResult;
        this.f8943f = zavVar;
    }

    public final ConnectionResult t0() {
        return this.f8942e;
    }

    public final zav u0() {
        return this.f8943f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 1, this.f8941b);
        u1.b.t(parcel, 2, this.f8942e, i6, false);
        u1.b.t(parcel, 3, this.f8943f, i6, false);
        u1.b.b(parcel, a7);
    }
}
