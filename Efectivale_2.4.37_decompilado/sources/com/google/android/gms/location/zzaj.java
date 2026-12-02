package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@ShowFirstParty
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class zzaj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaj> CREATOR = new m2.i();

    /* renamed from: b, reason: collision with root package name */
    private final int f7815b;

    /* renamed from: e, reason: collision with root package name */
    private final int f7816e;

    /* renamed from: f, reason: collision with root package name */
    private final int f7817f;

    /* renamed from: g, reason: collision with root package name */
    private final int f7818g;

    public zzaj(int i6, int i7, int i8, int i9) {
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        if (i6 >= 0 && i6 <= 23) {
            z6 = true;
        } else {
            z6 = false;
        }
        t1.e.r(z6, "Start hour must be in range [0, 23].");
        if (i7 >= 0 && i7 <= 59) {
            z7 = true;
        } else {
            z7 = false;
        }
        t1.e.r(z7, "Start minute must be in range [0, 59].");
        if (i8 >= 0 && i8 <= 23) {
            z8 = true;
        } else {
            z8 = false;
        }
        t1.e.r(z8, "End hour must be in range [0, 23].");
        if (i9 >= 0 && i9 <= 59) {
            z9 = true;
        } else {
            z9 = false;
        }
        t1.e.r(z9, "End minute must be in range [0, 59].");
        t1.e.r(((i6 + i7) + i8) + i9 > 0, "Parameters can't be all 0.");
        this.f7815b = i6;
        this.f7816e = i7;
        this.f7817f = i8;
        this.f7818g = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzaj)) {
            return false;
        }
        zzaj zzajVar = (zzaj) obj;
        if (this.f7815b == zzajVar.f7815b && this.f7816e == zzajVar.f7816e && this.f7817f == zzajVar.f7817f && this.f7818g == zzajVar.f7818g) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return t1.d.b(Integer.valueOf(this.f7815b), Integer.valueOf(this.f7816e), Integer.valueOf(this.f7817f), Integer.valueOf(this.f7818g));
    }

    public final String toString() {
        return "UserPreferredSleepWindow [startHour=" + this.f7815b + ", startMinute=" + this.f7816e + ", endHour=" + this.f7817f + ", endMinute=" + this.f7818g + "]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        t1.e.m(parcel);
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 1, this.f7815b);
        u1.b.m(parcel, 2, this.f7816e);
        u1.b.m(parcel, 3, this.f7817f);
        u1.b.m(parcel, 4, this.f7818g);
        u1.b.b(parcel, a7);
    }
}
