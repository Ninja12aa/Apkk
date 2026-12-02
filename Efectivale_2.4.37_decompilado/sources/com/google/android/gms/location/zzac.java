package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@ShowFirstParty
@SafeParcelable.Class
@Deprecated
/* loaded from: classes.dex */
public final class zzac extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzac> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    public final int f7811b;

    /* renamed from: e, reason: collision with root package name */
    public final int f7812e;

    /* renamed from: f, reason: collision with root package name */
    public final long f7813f;

    /* renamed from: g, reason: collision with root package name */
    public final long f7814g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzac(int i6, int i7, long j6, long j7) {
        this.f7811b = i6;
        this.f7812e = i7;
        this.f7813f = j6;
        this.f7814g = j7;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzac) {
            zzac zzacVar = (zzac) obj;
            if (this.f7811b == zzacVar.f7811b && this.f7812e == zzacVar.f7812e && this.f7813f == zzacVar.f7813f && this.f7814g == zzacVar.f7814g) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return t1.d.b(Integer.valueOf(this.f7812e), Integer.valueOf(this.f7811b), Long.valueOf(this.f7814g), Long.valueOf(this.f7813f));
    }

    public final String toString() {
        return "NetworkLocationStatus: Wifi status: " + this.f7811b + " Cell status: " + this.f7812e + " elapsed time NS: " + this.f7814g + " system time ms: " + this.f7813f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 1, this.f7811b);
        u1.b.m(parcel, 2, this.f7812e);
        u1.b.q(parcel, 3, this.f7813f);
        u1.b.q(parcel, 4, this.f7814g);
        u1.b.b(parcel, a7);
    }
}
