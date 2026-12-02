package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class zzg extends AbstractSafeParcelable implements Result {

    /* renamed from: b, reason: collision with root package name */
    private final Status f7701b;

    /* renamed from: e, reason: collision with root package name */
    public static final zzg f7700e = new zzg(Status.f7060i);
    public static final Parcelable.Creator<zzg> CREATOR = new o0();

    public zzg(Status status) {
        this.f7701b = status;
    }

    @Override // com.google.android.gms.common.api.Result
    public final Status d0() {
        return this.f7701b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.t(parcel, 1, this.f7701b, i6, false);
        u1.b.b(parcel, a7);
    }
}
