package com.google.android.gms.internal.measurement;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class X4 extends G2.a {
    public static final Parcelable.Creator<X4> CREATOR = new C0856i3(5);

    /* renamed from: S, reason: collision with root package name */
    public final String f7186S;

    /* renamed from: T, reason: collision with root package name */
    public final byte[] f7187T;

    /* renamed from: U, reason: collision with root package name */
    public final byte[][] f7188U;

    /* renamed from: V, reason: collision with root package name */
    public final byte[][] f7189V;

    /* renamed from: W, reason: collision with root package name */
    public final byte[][] f7190W;

    /* renamed from: X, reason: collision with root package name */
    public final byte[][] f7191X;

    /* renamed from: Y, reason: collision with root package name */
    public final int[] f7192Y;

    /* renamed from: Z, reason: collision with root package name */
    public final byte[][] f7193Z;

    /* renamed from: a0, reason: collision with root package name */
    public final int[] f7194a0;

    /* renamed from: b0, reason: collision with root package name */
    public final byte[][] f7195b0;

    public X4(String str, byte[] bArr, byte[][] bArr2, byte[][] bArr3, byte[][] bArr4, byte[][] bArr5, int[] iArr, byte[][] bArr6, int[] iArr2, byte[][] bArr7) {
        this.f7186S = str;
        this.f7187T = bArr;
        this.f7188U = bArr2;
        this.f7189V = bArr3;
        this.f7190W = bArr4;
        this.f7191X = bArr5;
        this.f7192Y = iArr;
        this.f7193Z = bArr6;
        this.f7194a0 = iArr2;
        this.f7195b0 = bArr7;
    }

    public static void a(StringBuilder sb, String str, byte[][] bArr) {
        sb.append(str);
        sb.append("=");
        if (bArr == null) {
            sb.append("null");
            return;
        }
        sb.append("(");
        boolean z2 = true;
        int i5 = 0;
        while (i5 < bArr.length) {
            byte[] bArr2 = bArr[i5];
            if (!z2) {
                sb.append(", ");
            }
            sb.append("'");
            F2.C.h(bArr2);
            sb.append(Base64.encodeToString(bArr2, 3));
            sb.append("'");
            i5++;
            z2 = false;
        }
        sb.append(")");
    }

    public static Set c(byte[][] bArr) {
        int length;
        if (bArr == null || (length = bArr.length) == 0) {
            return Collections.EMPTY_SET;
        }
        HashSet b2 = Y2.X.b(length);
        for (byte[] bArr2 : bArr) {
            F2.C.h(bArr2);
            b2.add(Base64.encodeToString(bArr2, 3));
        }
        return b2;
    }

    public static List f(int[] iArr) {
        if (iArr == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(iArr.length >> 1);
        for (int i5 = 0; i5 < iArr.length; i5 += 2) {
            arrayList.add(new C0788b5(iArr[i5], iArr[i5 + 1]));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public final Set b() {
        ArrayList arrayList = new ArrayList();
        byte[][] bArr = this.f7193Z;
        if (bArr != null) {
            Collections.addAll(arrayList, bArr);
        }
        byte[] bArr2 = this.f7187T;
        if (bArr2 != null) {
            arrayList.add(bArr2);
        }
        return c((byte[][]) arrayList.toArray(new byte[0][]));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.HashSet] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.HashSet] */
    public final boolean equals(Object obj) {
        Object obj2;
        Object obj3;
        int length;
        int length2;
        if (obj instanceof X4) {
            X4 x42 = (X4) obj;
            if (AbstractC0823f0.b(this.f7186S, x42.f7186S) && AbstractC0823f0.b(b(), x42.b()) && AbstractC0823f0.b(c(this.f7188U), c(x42.f7188U)) && AbstractC0823f0.b(c(this.f7189V), c(x42.f7189V)) && AbstractC0823f0.b(c(this.f7190W), c(x42.f7190W)) && AbstractC0823f0.b(c(this.f7191X), c(x42.f7191X))) {
                int[] iArr = this.f7192Y;
                if (iArr == null || (length2 = iArr.length) == 0) {
                    obj2 = Collections.EMPTY_SET;
                } else {
                    obj2 = Y2.X.b(length2);
                    for (int i5 : iArr) {
                        obj2.add(Integer.valueOf(i5));
                    }
                }
                int[] iArr2 = x42.f7192Y;
                if (iArr2 == null || (length = iArr2.length) == 0) {
                    obj3 = Collections.EMPTY_SET;
                } else {
                    obj3 = Y2.X.b(length);
                    for (int i6 : iArr2) {
                        obj3.add(Integer.valueOf(i6));
                    }
                }
                if (AbstractC0823f0.b(obj2, obj3) && AbstractC0823f0.b(f(this.f7194a0), f(x42.f7194a0)) && AbstractC0823f0.b(c(this.f7195b0), c(x42.f7195b0))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExperimentTokens");
        sb.append("(");
        String str = this.f7186S;
        sb.append(str == null ? "null" : AbstractC1781v.f(new StringBuilder(str.length() + 2), "'", str, "'"));
        sb.append(", direct==");
        byte[] bArr = this.f7187T;
        if (bArr == null) {
            sb.append("null");
        } else {
            sb.append("'");
            sb.append(Base64.encodeToString(bArr, 3));
            sb.append("'");
        }
        sb.append(", ");
        a(sb, "GAIA=", this.f7188U);
        sb.append(", ");
        a(sb, "PSEUDO=", this.f7189V);
        sb.append(", ");
        a(sb, "ALWAYS=", this.f7190W);
        sb.append(", ");
        a(sb, "OTHER=", this.f7191X);
        sb.append(", weak=");
        sb.append(Arrays.toString(this.f7192Y));
        sb.append(", ");
        a(sb, "directs=", this.f7193Z);
        sb.append(", genDims=");
        sb.append(Arrays.toString(f(this.f7194a0).toArray()));
        sb.append(", ");
        a(sb, "external=", this.f7195b0);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.h(parcel, 2, this.f7186S);
        AbstractC0359z.b(parcel, 3, this.f7187T);
        AbstractC0359z.c(parcel, 4, this.f7188U);
        AbstractC0359z.c(parcel, 5, this.f7189V);
        AbstractC0359z.c(parcel, 6, this.f7190W);
        AbstractC0359z.c(parcel, 7, this.f7191X);
        AbstractC0359z.f(parcel, 8, this.f7192Y);
        AbstractC0359z.c(parcel, 9, this.f7193Z);
        AbstractC0359z.f(parcel, 10, this.f7194a0);
        AbstractC0359z.c(parcel, 11, this.f7195b0);
        AbstractC0359z.m(parcel, l6);
    }
}
