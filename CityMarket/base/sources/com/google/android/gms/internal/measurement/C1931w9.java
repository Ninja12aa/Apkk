package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import p275r5.C3247p;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.w9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1931w9 extends p291s5.a {
    public static final Parcelable.Creator<C1931w9> CREATOR = new C1948x9();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f18448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[][] f18449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[][] f18450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[][] f18451e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[][] f18452f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f18453g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[][] f18454h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f18455i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final byte[][] f18456j;

    static {
        byte[][] bArr = new byte[0][];
        new C1931w9("", null, bArr, bArr, bArr, bArr, null, null, null, null);
    }

    public C1931w9(String str, byte[] bArr, byte[][] bArr2, byte[][] bArr3, byte[][] bArr4, byte[][] bArr5, int[] iArr, byte[][] bArr6, int[] iArr2, byte[][] bArr7) {
        this.f18447a = str;
        this.f18448b = bArr;
        this.f18449c = bArr2;
        this.f18450d = bArr3;
        this.f18451e = bArr4;
        this.f18452f = bArr5;
        this.f18453g = iArr;
        this.f18454h = bArr6;
        this.f18455i = iArr2;
        this.f18456j = bArr7;
    }

    public static void t(StringBuilder sb2, String str, byte[][] bArr) {
        sb2.append(str);
        sb2.append('=');
        if (bArr == null) {
            sb2.append("null");
            return;
        }
        sb2.append('(');
        boolean z10 = true;
        int i10 = 0;
        while (i10 < bArr.length) {
            byte[] bArr2 = bArr[i10];
            if (!z10) {
                sb2.append(", ");
            }
            sb2.append('\'');
            C3247p.h(bArr2);
            sb2.append(Base64.encodeToString(bArr2, 3));
            sb2.append('\'');
            i10++;
            z10 = false;
        }
        sb2.append(')');
    }

    public static Set x(byte[][] bArr) {
        int length;
        if (bArr == null || (length = bArr.length) == 0) {
            return Collections.emptySet();
        }
        HashSet hashSetA = com.google.common.collect.b0.a(length);
        for (byte[] bArr2 : bArr) {
            C3247p.h(bArr2);
            hashSetA.add(Base64.encodeToString(bArr2, 3));
        }
        return hashSetA;
    }

    public static Set y(int[] iArr) {
        int length;
        if (iArr == null || (length = iArr.length) == 0) {
            return Collections.emptySet();
        }
        HashSet hashSetA = com.google.common.collect.b0.a(length);
        for (int i10 : iArr) {
            hashSetA.add(Integer.valueOf(i10));
        }
        return hashSetA;
    }

    public static List z(int[] iArr) {
        if (iArr == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(iArr.length >> 1);
        for (int i10 = 0; i10 < iArr.length; i10 += 2) {
            arrayList.add(new F9(iArr[i10], iArr[i10 + 1]));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1931w9) {
            C1931w9 c1931w9 = (C1931w9) obj;
            if (X9.a(this.f18447a, c1931w9.f18447a) && X9.a(v(), c1931w9.v()) && X9.a(x(this.f18449c), x(c1931w9.f18449c)) && X9.a(x(this.f18450d), x(c1931w9.f18450d)) && X9.a(x(this.f18451e), x(c1931w9.f18451e)) && X9.a(x(this.f18452f), x(c1931w9.f18452f)) && X9.a(y(this.f18453g), y(c1931w9.f18453g)) && X9.a(z(this.f18455i), z(c1931w9.f18455i)) && X9.a(x(this.f18456j), x(c1931w9.f18456j))) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        String string;
        StringBuilder sb2 = new StringBuilder("ExperimentTokens");
        sb2.append('(');
        String str = this.f18447a;
        if (str == null) {
            string = "null";
        } else {
            StringBuilder sb3 = new StringBuilder(str.length() + 2);
            sb3.append('\'');
            sb3.append(str);
            sb3.append('\'');
            string = sb3.toString();
        }
        sb2.append(string);
        sb2.append(", direct==");
        byte[] bArr = this.f18448b;
        if (bArr == null) {
            sb2.append("null");
        } else {
            sb2.append('\'');
            sb2.append(Base64.encodeToString(bArr, 3));
            sb2.append('\'');
        }
        sb2.append(", ");
        t(sb2, "GAIA=", this.f18449c);
        sb2.append(", ");
        t(sb2, "PSEUDO=", this.f18450d);
        sb2.append(", ");
        t(sb2, "ALWAYS=", this.f18451e);
        sb2.append(", ");
        t(sb2, "OTHER=", this.f18452f);
        sb2.append(", weak=");
        sb2.append(Arrays.toString(this.f18453g));
        sb2.append(", ");
        t(sb2, "directs=", this.f18454h);
        sb2.append(", genDims=");
        sb2.append(Arrays.toString(z(this.f18455i).toArray()));
        sb2.append(", ");
        t(sb2, "external=", this.f18456j);
        sb2.append(')');
        return sb2.toString();
    }

    public final Set v() {
        ArrayList arrayList = new ArrayList();
        byte[][] bArr = this.f18454h;
        if (bArr != null) {
            Collections.addAll(arrayList, bArr);
        }
        byte[] bArr2 = this.f18448b;
        if (bArr2 != null) {
            arrayList.add(bArr2);
        }
        return x((byte[][]) arrayList.toArray(new byte[0][]));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.j(parcel, 2, this.f18447a);
        p291s5.c.b(parcel, 3, this.f18448b);
        p291s5.c.c(parcel, 4, this.f18449c);
        p291s5.c.c(parcel, 5, this.f18450d);
        p291s5.c.c(parcel, 6, this.f18451e);
        p291s5.c.c(parcel, 7, this.f18452f);
        p291s5.c.f(parcel, 8, this.f18453g);
        p291s5.c.c(parcel, 9, this.f18454h);
        p291s5.c.f(parcel, 10, this.f18455i);
        p291s5.c.c(parcel, 11, this.f18456j);
        p291s5.c.q(iP, parcel);
    }
}
