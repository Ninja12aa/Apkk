package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.zat;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zai extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zai> CREATOR = new d();

    /* renamed from: b, reason: collision with root package name */
    final int f8939b;

    /* renamed from: e, reason: collision with root package name */
    final zat f8940e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zai(int i6, zat zatVar) {
        this.f8939b = i6;
        this.f8940e = zatVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 1, this.f8939b);
        u1.b.t(parcel, 2, this.f8940e, i6, false);
        u1.b.b(parcel, a7);
    }
}
