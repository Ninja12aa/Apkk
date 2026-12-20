package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1830q9 extends p291s5.a implements Comparable<C1830q9> {
    public static final Parcelable.Creator<C1830q9> CREATOR = new C1846r9();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1982z9[] f18272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String[] f18273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TreeMap f18274d = new TreeMap();

    public C1830q9(int i10, C1982z9[] c1982z9Arr, String[] strArr) {
        this.f18271a = i10;
        this.f18272b = c1982z9Arr;
        for (C1982z9 c1982z9 : c1982z9Arr) {
            this.f18274d.put(c1982z9.f18544a, c1982z9);
        }
        this.f18273c = strArr;
        if (strArr != null) {
            Arrays.sort(strArr);
        }
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(C1830q9 c1830q9) {
        return this.f18271a - c1830q9.f18271a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1830q9) {
            C1830q9 c1830q9 = (C1830q9) obj;
            if (this.f18271a == c1830q9.f18271a && X9.a(this.f18274d, c1830q9.f18274d) && Arrays.equals(this.f18273c, c1830q9.f18273c)) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Configuration(");
        sb2.append(this.f18271a);
        sb2.append(", (");
        Iterator it = this.f18274d.values().iterator();
        while (it.hasNext()) {
            sb2.append((C1982z9) it.next());
            sb2.append(", ");
        }
        sb2.append("), (");
        String[] strArr = this.f18273c;
        if (strArr != null) {
            for (String str : strArr) {
                sb2.append(str);
                sb2.append(", ");
            }
        } else {
            sb2.append("null");
        }
        sb2.append("))");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.o(parcel, 2, 4);
        parcel.writeInt(this.f18271a);
        p291s5.c.m(parcel, 3, this.f18272b, i10);
        p291s5.c.k(parcel, 4, this.f18273c);
        p291s5.c.q(iP, parcel);
    }
}
