package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
@Deprecated
/* loaded from: classes.dex */
public final class zzak extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzak> CREATOR = new k();

    /* renamed from: b, reason: collision with root package name */
    final int f7491b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzak(int i6) {
        this.f7491b = i6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int i7 = this.f7491b;
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 1, i7);
        u1.b.b(parcel, a7);
    }
}
