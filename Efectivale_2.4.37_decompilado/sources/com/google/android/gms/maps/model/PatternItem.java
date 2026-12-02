package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public class PatternItem extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<PatternItem> CREATOR = new p2.j();

    /* renamed from: b, reason: collision with root package name */
    private final int f7938b;

    /* renamed from: e, reason: collision with root package name */
    private final Float f7939e;

    public PatternItem(int i6, Float f6) {
        boolean z6 = true;
        if (i6 != 1 && (f6 == null || f6.floatValue() < 0.0f)) {
            z6 = false;
        }
        t1.e.b(z6, "Invalid PatternItem: type=" + i6 + " length=" + f6);
        this.f7938b = i6;
        this.f7939e = f6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PatternItem)) {
            return false;
        }
        PatternItem patternItem = (PatternItem) obj;
        if (this.f7938b == patternItem.f7938b && t1.d.a(this.f7939e, patternItem.f7939e)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return t1.d.b(Integer.valueOf(this.f7938b), this.f7939e);
    }

    public String toString() {
        return "[PatternItem: type=" + this.f7938b + " length=" + this.f7939e + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 2, this.f7938b);
        u1.b.k(parcel, 3, this.f7939e, false);
        u1.b.b(parcel, a7);
    }
}
