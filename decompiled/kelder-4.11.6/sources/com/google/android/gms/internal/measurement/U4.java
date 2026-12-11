package com.google.android.gms.internal.measurement;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.TreeMap;

/* loaded from: classes.dex */
public final class U4 extends G2.a implements Comparable {
    public static final Parcelable.Creator<U4> CREATOR = new C0856i3(2);

    /* renamed from: S, reason: collision with root package name */
    public final int f7139S;

    /* renamed from: T, reason: collision with root package name */
    public final Y4[] f7140T;

    /* renamed from: U, reason: collision with root package name */
    public final String[] f7141U;

    /* renamed from: V, reason: collision with root package name */
    public final TreeMap f7142V = new TreeMap();

    public U4(int i5, Y4[] y4Arr, String[] strArr) {
        this.f7139S = i5;
        this.f7140T = y4Arr;
        for (Y4 y42 : y4Arr) {
            this.f7142V.put(y42.f7206S, y42);
        }
        this.f7141U = strArr;
        if (strArr != null) {
            Arrays.sort(strArr);
        }
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return this.f7139S - ((U4) obj).f7139S;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof U4)) {
            return false;
        }
        U4 u42 = (U4) obj;
        return this.f7139S == u42.f7139S && AbstractC0823f0.b(this.f7142V, u42.f7142V) && Arrays.equals(this.f7141U, u42.f7141U);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Configuration(");
        sb.append(this.f7139S);
        sb.append(", (");
        Iterator it = this.f7142V.values().iterator();
        while (it.hasNext()) {
            sb.append((Y4) it.next());
            sb.append(", ");
        }
        sb.append("), (");
        String[] strArr = this.f7141U;
        if (strArr != null) {
            for (String str : strArr) {
                sb.append(str);
                sb.append(", ");
            }
        } else {
            sb.append("null");
        }
        sb.append("))");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.k(parcel, 2, 4);
        parcel.writeInt(this.f7139S);
        AbstractC0359z.i(parcel, 3, this.f7140T, i5);
        String[] strArr = this.f7141U;
        if (strArr != null) {
            int l7 = AbstractC0359z.l(parcel, 4);
            parcel.writeStringArray(strArr);
            AbstractC0359z.m(parcel, l7);
        }
        AbstractC0359z.m(parcel, l6);
    }
}
