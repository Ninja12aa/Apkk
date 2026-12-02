package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class LocationSettingsResult extends AbstractSafeParcelable implements Result {

    @NonNull
    public static final Parcelable.Creator<LocationSettingsResult> CREATOR = new m2.b();

    /* renamed from: b, reason: collision with root package name */
    private final Status f7787b;

    /* renamed from: e, reason: collision with root package name */
    private final LocationSettingsStates f7788e;

    public LocationSettingsResult(Status status, LocationSettingsStates locationSettingsStates) {
        this.f7787b = status;
        this.f7788e = locationSettingsStates;
    }

    @Override // com.google.android.gms.common.api.Result
    public Status d0() {
        return this.f7787b;
    }

    public LocationSettingsStates t0() {
        return this.f7788e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.t(parcel, 1, d0(), i6, false);
        u1.b.t(parcel, 2, t0(), i6, false);
        u1.b.b(parcel, a7);
    }
}
