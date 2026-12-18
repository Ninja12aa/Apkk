package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import p2.r;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class Tile extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<Tile> CREATOR = new r();

    /* renamed from: b, reason: collision with root package name */
    public final int f7995b;

    /* renamed from: e, reason: collision with root package name */
    public final int f7996e;

    /* renamed from: f, reason: collision with root package name */
    public final byte[] f7997f;

    public Tile(int i6, int i7, byte[] bArr) {
        this.f7995b = i6;
        this.f7996e = i7;
        this.f7997f = bArr;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 2, this.f7995b);
        u1.b.m(parcel, 3, this.f7996e);
        u1.b.g(parcel, 4, this.f7997f, false);
        u1.b.b(parcel, a7);
    }
}
