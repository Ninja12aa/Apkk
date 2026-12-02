package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import t1.d;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@KeepForSdk
@SafeParcelable.Class
/* loaded from: classes.dex */
public class Feature extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<Feature> CREATOR = new p1.g();

    /* renamed from: b, reason: collision with root package name */
    private final String f7026b;

    /* renamed from: e, reason: collision with root package name */
    private final int f7027e;

    /* renamed from: f, reason: collision with root package name */
    private final long f7028f;

    public Feature(String str, int i6, long j6) {
        this.f7026b = str;
        this.f7027e = i6;
        this.f7028f = j6;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Feature) {
            Feature feature = (Feature) obj;
            if (((t0() != null && t0().equals(feature.t0())) || (t0() == null && feature.t0() == null)) && u0() == feature.u0()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return t1.d.b(t0(), Long.valueOf(u0()));
    }

    public String t0() {
        return this.f7026b;
    }

    public final String toString() {
        d.a c7 = t1.d.c(this);
        c7.a("name", t0());
        c7.a("version", Long.valueOf(u0()));
        return c7.toString();
    }

    public long u0() {
        long j6 = this.f7028f;
        if (j6 == -1) {
            return this.f7027e;
        }
        return j6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.v(parcel, 1, t0(), false);
        u1.b.m(parcel, 2, this.f7027e);
        u1.b.q(parcel, 3, u0());
        u1.b.b(parcel, a7);
    }

    public Feature(String str, long j6) {
        this.f7026b = str;
        this.f7028f = j6;
        this.f7027e = -1;
    }
}
