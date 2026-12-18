package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class zzaw extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaw> CREATOR = new u();

    /* renamed from: b, reason: collision with root package name */
    public final String f8900b;

    /* renamed from: e, reason: collision with root package name */
    public final zzau f8901e;

    /* renamed from: f, reason: collision with root package name */
    public final String f8902f;

    /* renamed from: g, reason: collision with root package name */
    public final long f8903g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzaw(zzaw zzawVar, long j6) {
        t1.e.m(zzawVar);
        this.f8900b = zzawVar.f8900b;
        this.f8901e = zzawVar.f8901e;
        this.f8902f = zzawVar.f8902f;
        this.f8903g = j6;
    }

    public final String toString() {
        return "origin=" + this.f8902f + ",name=" + this.f8900b + ",params=" + String.valueOf(this.f8901e);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        u.a(this, parcel, i6);
    }

    public zzaw(String str, zzau zzauVar, String str2, long j6) {
        this.f8900b = str;
        this.f8901e = zzauVar;
        this.f8902f = str2;
        this.f8903g = j6;
    }
}
