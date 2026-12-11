package J2;

import F2.C;
import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import e3.H;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class a extends G2.a {
    public static final Parcelable.Creator<a> CREATOR = new H(26);

    /* renamed from: S, reason: collision with root package name */
    public final ArrayList f2156S;

    /* renamed from: T, reason: collision with root package name */
    public final boolean f2157T;

    /* renamed from: U, reason: collision with root package name */
    public final String f2158U;

    /* renamed from: V, reason: collision with root package name */
    public final String f2159V;

    public a(ArrayList arrayList, boolean z2, String str, String str2) {
        C.h(arrayList);
        this.f2156S = arrayList;
        this.f2157T = z2;
        this.f2158U = str;
        this.f2159V = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f2157T == aVar.f2157T && C.l(this.f2156S, aVar.f2156S) && C.l(this.f2158U, aVar.f2158U) && C.l(this.f2159V, aVar.f2159V);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f2157T), this.f2156S, this.f2158U, this.f2159V});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.j(parcel, 1, this.f2156S);
        AbstractC0359z.k(parcel, 2, 4);
        parcel.writeInt(this.f2157T ? 1 : 0);
        AbstractC0359z.h(parcel, 3, this.f2158U);
        AbstractC0359z.h(parcel, 4, this.f2159V);
        AbstractC0359z.m(parcel, l6);
    }
}
