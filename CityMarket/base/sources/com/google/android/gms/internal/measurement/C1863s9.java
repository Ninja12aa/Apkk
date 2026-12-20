package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.Arrays;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1863s9 extends p291s5.a {
    public static final Parcelable.Creator<C1863s9> CREATOR = new C1880t9();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f18346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C1830q9[] f18348d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TreeMap f18349e = new TreeMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f18350f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f18351g;

    public C1863s9(String str, String str2, C1830q9[] c1830q9Arr, boolean z10, byte[] bArr, long j10) {
        this.f18345a = str;
        this.f18347c = str2;
        this.f18348d = c1830q9Arr;
        this.f18350f = z10;
        this.f18346b = bArr;
        this.f18351g = j10;
        for (C1830q9 c1830q9 : c1830q9Arr) {
            this.f18349e.put(Integer.valueOf(c1830q9.f18271a), c1830q9);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1863s9) {
            C1863s9 c1863s9 = (C1863s9) obj;
            if (X9.a(this.f18345a, c1863s9.f18345a) && X9.a(this.f18347c, c1863s9.f18347c) && this.f18349e.equals(c1863s9.f18349e) && this.f18350f == c1863s9.f18350f && Arrays.equals(this.f18346b, c1863s9.f18346b) && this.f18351g == c1863s9.f18351g) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        TreeMap treeMap = this.f18349e;
        Boolean boolValueOf = Boolean.valueOf(this.f18350f);
        Long lValueOf = Long.valueOf(this.f18351g);
        return Arrays.hashCode(new Object[]{this.f18345a, this.f18347c, treeMap, boolValueOf, this.f18346b, lValueOf});
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Configurations('");
        sb2.append(this.f18345a);
        sb2.append("', '");
        sb2.append(this.f18347c);
        sb2.append("', (");
        Iterator it = this.f18349e.values().iterator();
        while (it.hasNext()) {
            sb2.append((C1830q9) it.next());
            sb2.append(", ");
        }
        sb2.append("), ");
        sb2.append(this.f18350f);
        sb2.append(", ");
        byte[] bArr = this.f18346b;
        sb2.append(bArr == null ? "null" : Base64.encodeToString(bArr, 3));
        sb2.append(", ");
        sb2.append(this.f18351g);
        sb2.append(')');
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.j(parcel, 2, this.f18345a);
        p291s5.c.j(parcel, 3, this.f18347c);
        p291s5.c.m(parcel, 4, this.f18348d, i10);
        p291s5.c.o(parcel, 5, 4);
        parcel.writeInt(this.f18350f ? 1 : 0);
        p291s5.c.b(parcel, 6, this.f18346b);
        p291s5.c.o(parcel, 7, 8);
        parcel.writeLong(this.f18351g);
        p291s5.c.q(iP, parcel);
    }
}
