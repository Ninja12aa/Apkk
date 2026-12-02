package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import p2.p;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class StreetViewSource extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<StreetViewSource> CREATOR = new p();

    /* renamed from: e, reason: collision with root package name */
    public static final StreetViewSource f7980e = new StreetViewSource(0);

    /* renamed from: f, reason: collision with root package name */
    public static final StreetViewSource f7981f = new StreetViewSource(1);

    /* renamed from: b, reason: collision with root package name */
    private final int f7982b;

    public StreetViewSource(int i6) {
        this.f7982b = i6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof StreetViewSource) && this.f7982b == ((StreetViewSource) obj).f7982b) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return t1.d.b(Integer.valueOf(this.f7982b));
    }

    public String toString() {
        String str;
        int i6 = this.f7982b;
        if (i6 != 0) {
            if (i6 != 1) {
                str = String.format("UNKNOWN(%s)", Integer.valueOf(i6));
            } else {
                str = "OUTDOOR";
            }
        } else {
            str = "DEFAULT";
        }
        return String.format("StreetViewSource:%s", str);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 2, this.f7982b);
        u1.b.b(parcel, a7);
    }
}
