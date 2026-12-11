package C2;

import B.C0009c0;
import F2.C;
import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import e3.H;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class d extends G2.a {
    public static final Parcelable.Creator<d> CREATOR = new H(2);

    /* renamed from: S, reason: collision with root package name */
    public final String f814S;

    /* renamed from: T, reason: collision with root package name */
    public final int f815T;

    /* renamed from: U, reason: collision with root package name */
    public final long f816U;

    /* renamed from: V, reason: collision with root package name */
    public final boolean f817V;

    public d(String str, int i5, long j, boolean z2) {
        this.f814S = str;
        this.f815T = i5;
        this.f816U = j;
        this.f817V = z2;
    }

    public final long a() {
        long j = this.f816U;
        return j == -1 ? this.f815T : j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (C.l(this.f814S, dVar.f814S) && a() == dVar.a() && this.f817V == dVar.f817V) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f814S, Long.valueOf(a()), Boolean.valueOf(this.f817V)});
    }

    public final String toString() {
        C0009c0 c0009c0 = new C0009c0(this);
        c0009c0.l(this.f814S, Constants.NAME);
        c0009c0.l(Long.valueOf(a()), "version");
        c0009c0.l(Boolean.valueOf(this.f817V), "is_fully_rolled_out");
        return c0009c0.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.h(parcel, 1, this.f814S);
        AbstractC0359z.k(parcel, 2, 4);
        parcel.writeInt(this.f815T);
        long a3 = a();
        AbstractC0359z.k(parcel, 3, 8);
        parcel.writeLong(a3);
        AbstractC0359z.k(parcel, 4, 4);
        parcel.writeInt(this.f817V ? 1 : 0);
        AbstractC0359z.m(parcel, l6);
    }

    public d(String str, long j) {
        this(str, -1, j, false);
    }
}
