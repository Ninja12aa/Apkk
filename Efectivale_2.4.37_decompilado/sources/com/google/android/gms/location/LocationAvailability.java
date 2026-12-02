package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class LocationAvailability extends AbstractSafeParcelable implements ReflectedParcelable {

    /* renamed from: b, reason: collision with root package name */
    private final int f7747b;

    /* renamed from: e, reason: collision with root package name */
    private final int f7748e;

    /* renamed from: f, reason: collision with root package name */
    private final long f7749f;

    /* renamed from: g, reason: collision with root package name */
    int f7750g;

    /* renamed from: h, reason: collision with root package name */
    private final zzac[] f7751h;

    /* renamed from: i, reason: collision with root package name */
    public static final LocationAvailability f7745i = new LocationAvailability(0, 1, 1, 0, null, true);

    /* renamed from: j, reason: collision with root package name */
    public static final LocationAvailability f7746j = new LocationAvailability(1000, 1, 1, 0, null, false);

    @NonNull
    public static final Parcelable.Creator<LocationAvailability> CREATOR = new i();

    /* JADX INFO: Access modifiers changed from: package-private */
    public LocationAvailability(int i6, int i7, int i8, long j6, zzac[] zzacVarArr, boolean z6) {
        this.f7750g = i6 < 1000 ? 0 : 1000;
        this.f7747b = i7;
        this.f7748e = i8;
        this.f7749f = j6;
        this.f7751h = zzacVarArr;
    }

    public boolean equals(Object obj) {
        if (obj instanceof LocationAvailability) {
            LocationAvailability locationAvailability = (LocationAvailability) obj;
            if (this.f7747b == locationAvailability.f7747b && this.f7748e == locationAvailability.f7748e && this.f7749f == locationAvailability.f7749f && this.f7750g == locationAvailability.f7750g && Arrays.equals(this.f7751h, locationAvailability.f7751h)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return t1.d.b(Integer.valueOf(this.f7750g));
    }

    public boolean t0() {
        if (this.f7750g < 1000) {
            return true;
        }
        return false;
    }

    public String toString() {
        return "LocationAvailability[" + t0() + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 1, this.f7747b);
        u1.b.m(parcel, 2, this.f7748e);
        u1.b.q(parcel, 3, this.f7749f);
        u1.b.m(parcel, 4, this.f7750g);
        u1.b.y(parcel, 5, this.f7751h, i6, false);
        u1.b.c(parcel, 6, t0());
        u1.b.b(parcel, a7);
    }
}
