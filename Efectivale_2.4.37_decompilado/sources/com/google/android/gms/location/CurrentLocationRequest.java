package com.google.android.gms.location;

import a2.q;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.location.a0;
import com.google.android.gms.internal.location.zzd;
import m2.p;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
/* loaded from: classes.dex */
public final class CurrentLocationRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<CurrentLocationRequest> CREATOR = new e();

    /* renamed from: b, reason: collision with root package name */
    private final long f7719b;

    /* renamed from: e, reason: collision with root package name */
    private final int f7720e;

    /* renamed from: f, reason: collision with root package name */
    private final int f7721f;

    /* renamed from: g, reason: collision with root package name */
    private final long f7722g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f7723h;

    /* renamed from: i, reason: collision with root package name */
    private final int f7724i;

    /* renamed from: j, reason: collision with root package name */
    private final String f7725j;

    /* renamed from: k, reason: collision with root package name */
    private final WorkSource f7726k;

    /* renamed from: l, reason: collision with root package name */
    private final zzd f7727l;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CurrentLocationRequest(long j6, int i6, int i7, long j7, boolean z6, int i8, String str, WorkSource workSource, zzd zzdVar) {
        boolean z7 = true;
        if (Build.VERSION.SDK_INT >= 30 && str != null) {
            z7 = false;
        }
        t1.e.a(z7);
        this.f7719b = j6;
        this.f7720e = i6;
        this.f7721f = i7;
        this.f7722g = j7;
        this.f7723h = z6;
        this.f7724i = i8;
        this.f7725j = str;
        this.f7726k = workSource;
        this.f7727l = zzdVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CurrentLocationRequest)) {
            return false;
        }
        CurrentLocationRequest currentLocationRequest = (CurrentLocationRequest) obj;
        if (this.f7719b != currentLocationRequest.f7719b || this.f7720e != currentLocationRequest.f7720e || this.f7721f != currentLocationRequest.f7721f || this.f7722g != currentLocationRequest.f7722g || this.f7723h != currentLocationRequest.f7723h || this.f7724i != currentLocationRequest.f7724i || !t1.d.a(this.f7725j, currentLocationRequest.f7725j) || !t1.d.a(this.f7726k, currentLocationRequest.f7726k) || !t1.d.a(this.f7727l, currentLocationRequest.f7727l)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return t1.d.b(Long.valueOf(this.f7719b), Integer.valueOf(this.f7720e), Integer.valueOf(this.f7721f), Long.valueOf(this.f7722g));
    }

    public long t0() {
        return this.f7722g;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("CurrentLocationRequest[");
        sb.append(m2.d.b(this.f7721f));
        if (this.f7719b != Long.MAX_VALUE) {
            sb.append(", maxAge=");
            a0.b(this.f7719b, sb);
        }
        if (this.f7722g != Long.MAX_VALUE) {
            sb.append(", duration=");
            sb.append(this.f7722g);
            sb.append("ms");
        }
        if (this.f7720e != 0) {
            sb.append(", ");
            sb.append(p.b(this.f7720e));
        }
        if (this.f7723h) {
            sb.append(", bypass");
        }
        if (this.f7724i != 0) {
            sb.append(", ");
            sb.append(m2.h.a(this.f7724i));
        }
        if (this.f7725j != null) {
            sb.append(", moduleId=");
            sb.append(this.f7725j);
        }
        if (!q.d(this.f7726k)) {
            sb.append(", workSource=");
            sb.append(this.f7726k);
        }
        if (this.f7727l != null) {
            sb.append(", impersonation=");
            sb.append(this.f7727l);
        }
        sb.append(']');
        return sb.toString();
    }

    public int u0() {
        return this.f7720e;
    }

    public long v0() {
        return this.f7719b;
    }

    public int w0() {
        return this.f7721f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.q(parcel, 1, v0());
        u1.b.m(parcel, 2, u0());
        u1.b.m(parcel, 3, w0());
        u1.b.q(parcel, 4, t0());
        u1.b.c(parcel, 5, this.f7723h);
        u1.b.t(parcel, 6, this.f7726k, i6, false);
        u1.b.m(parcel, 7, this.f7724i);
        u1.b.v(parcel, 8, this.f7725j, false);
        u1.b.t(parcel, 9, this.f7727l, i6, false);
        u1.b.b(parcel, a7);
    }
}
