package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public class SleepSegmentRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<SleepSegmentRequest> CREATOR = new m2.g();

    /* renamed from: b, reason: collision with root package name */
    private final List f7809b;

    /* renamed from: e, reason: collision with root package name */
    private final int f7810e;

    public SleepSegmentRequest(List list, int i6) {
        this.f7809b = list;
        this.f7810e = i6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SleepSegmentRequest)) {
            return false;
        }
        SleepSegmentRequest sleepSegmentRequest = (SleepSegmentRequest) obj;
        if (t1.d.a(this.f7809b, sleepSegmentRequest.f7809b) && this.f7810e == sleepSegmentRequest.f7810e) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return t1.d.b(this.f7809b, Integer.valueOf(this.f7810e));
    }

    public int t0() {
        return this.f7810e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        t1.e.m(parcel);
        int a7 = u1.b.a(parcel);
        u1.b.z(parcel, 1, this.f7809b, false);
        u1.b.m(parcel, 2, t0());
        u1.b.b(parcel, a7);
    }
}
