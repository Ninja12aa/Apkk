package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.IAccountAccessor;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zav extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zav> CREATOR = new g();

    /* renamed from: b, reason: collision with root package name */
    final int f7482b;

    /* renamed from: e, reason: collision with root package name */
    final IBinder f7483e;

    /* renamed from: f, reason: collision with root package name */
    private final ConnectionResult f7484f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f7485g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f7486h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zav(int i6, IBinder iBinder, ConnectionResult connectionResult, boolean z6, boolean z7) {
        this.f7482b = i6;
        this.f7483e = iBinder;
        this.f7484f = connectionResult;
        this.f7485g = z6;
        this.f7486h = z7;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zav)) {
            return false;
        }
        zav zavVar = (zav) obj;
        if (!this.f7484f.equals(zavVar.f7484f) || !t1.d.a(u0(), zavVar.u0())) {
            return false;
        }
        return true;
    }

    public final ConnectionResult t0() {
        return this.f7484f;
    }

    public final IAccountAccessor u0() {
        IBinder iBinder = this.f7483e;
        if (iBinder == null) {
            return null;
        }
        return IAccountAccessor.a.D0(iBinder);
    }

    public final boolean v0() {
        return this.f7485g;
    }

    public final boolean w0() {
        return this.f7486h;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 1, this.f7482b);
        u1.b.l(parcel, 2, this.f7483e, false);
        u1.b.t(parcel, 3, this.f7484f, i6, false);
        u1.b.c(parcel, 4, this.f7485g);
        u1.b.c(parcel, 5, this.f7486h);
        u1.b.b(parcel, a7);
    }
}
