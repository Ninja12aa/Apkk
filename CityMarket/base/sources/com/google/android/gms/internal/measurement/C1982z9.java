package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.Arrays;
import p275r5.C3247p;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.z9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1982z9 extends p291s5.a implements Comparable<C1982z9> {
    public static final Parcelable.Creator<C1982z9> CREATOR = new A9();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f18545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f18546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f18547d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f18548e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f18549f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f18550g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f18551h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f18552i;

    public C1982z9(String str, long j10, boolean z10, double d10, String str2, byte[] bArr, int i10, int i11, int i12) {
        this.f18544a = str;
        this.f18545b = j10;
        this.f18546c = z10;
        this.f18547d = d10;
        this.f18548e = str2;
        this.f18549f = bArr;
        this.f18550g = i10;
        this.f18551h = i11;
        this.f18552i = i12;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x009c, code lost:
    
        if (r3 != false) goto L28;
     */
    @Override // java.lang.Comparable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int compareTo(com.google.android.gms.internal.measurement.C1982z9 r9) {
        /*
            r8 = this;
            com.google.android.gms.internal.measurement.z9 r9 = (com.google.android.gms.internal.measurement.C1982z9) r9
            java.lang.String r0 = r9.f18544a
            java.lang.String r1 = r8.f18544a
            int r0 = r1.compareTo(r0)
            if (r0 == 0) goto Le
            goto Laa
        Le:
            r0 = 0
            r1 = -1
            r2 = 1
            int r3 = r9.f18550g
            int r4 = r8.f18550g
            if (r4 >= r3) goto L19
            r3 = r1
            goto L1e
        L19:
            if (r4 == r3) goto L1d
            r3 = r2
            goto L1e
        L1d:
            r3 = r0
        L1e:
            if (r3 == 0) goto L23
            r0 = r3
            goto Laa
        L23:
            if (r4 == r2) goto L9f
            r3 = 2
            if (r4 == r3) goto L95
            r3 = 3
            if (r4 == r3) goto L8c
            r3 = 4
            if (r4 == r3) goto L7a
            r3 = 5
            if (r4 != r3) goto L5f
            byte[] r3 = r8.f18549f
            byte[] r9 = r9.f18549f
            if (r3 != r9) goto L39
            goto Laa
        L39:
            if (r3 != 0) goto L3e
        L3b:
            r0 = r1
            goto Laa
        L3e:
            if (r9 != 0) goto L43
        L40:
            r0 = r2
            goto Laa
        L43:
            r4 = r0
        L44:
            int r5 = r9.length
            int r6 = r3.length
            int r7 = java.lang.Math.min(r6, r5)
            if (r4 >= r7) goto L58
            r5 = r3[r4]
            r6 = r9[r4]
            int r5 = r5 - r6
            if (r5 == 0) goto L55
            r0 = r5
            goto Laa
        L55:
            int r4 = r4 + 1
            goto L44
        L58:
            if (r6 >= r5) goto L5b
            goto L3b
        L5b:
            if (r6 == r5) goto Laa
            r1 = r2
            goto L3b
        L5f:
            java.lang.AssertionError r9 = new java.lang.AssertionError
            java.lang.String r0 = java.lang.String.valueOf(r4)
            int r0 = r0.length()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r0 = r0 + 20
            r1.<init>(r0)
            java.lang.String r0 = "Invalid enum value: "
            java.lang.String r0 = p183l7.h.i(r1, r0, r4)
            r9.<init>(r0)
            throw r9
        L7a:
            java.lang.String r3 = r8.f18548e
            java.lang.String r9 = r9.f18548e
            if (r3 != r9) goto L81
            goto Laa
        L81:
            if (r3 != 0) goto L84
            goto L3b
        L84:
            if (r9 != 0) goto L87
            goto L40
        L87:
            int r0 = r3.compareTo(r9)
            goto Laa
        L8c:
            double r0 = r8.f18547d
            double r2 = r9.f18547d
            int r0 = java.lang.Double.compare(r0, r2)
            goto Laa
        L95:
            boolean r9 = r9.f18546c
            boolean r3 = r8.f18546c
            if (r3 != r9) goto L9c
            goto Laa
        L9c:
            if (r3 == 0) goto L3b
            goto L40
        L9f:
            long r3 = r8.f18545b
            long r5 = r9.f18545b
            int r9 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r9 >= 0) goto La8
            goto L3b
        La8:
            if (r9 != 0) goto L40
        Laa:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C1982z9.compareTo(java.lang.Object):int");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1982z9) {
            C1982z9 c1982z9 = (C1982z9) obj;
            if (X9.a(this.f18544a, c1982z9.f18544a)) {
                int i10 = c1982z9.f18550g;
                int i11 = this.f18550g;
                if (i11 == i10 && this.f18551h == c1982z9.f18551h && this.f18552i == c1982z9.f18552i) {
                    if (i11 == 1) {
                        return this.f18545b == c1982z9.f18545b;
                    }
                    if (i11 == 2) {
                        return this.f18546c == c1982z9.f18546c;
                    }
                    if (i11 == 3) {
                        return this.f18547d == c1982z9.f18547d;
                    }
                    if (i11 == 4) {
                        return X9.a(this.f18548e, c1982z9.f18548e);
                    }
                    if (i11 == 5) {
                        return Arrays.equals(this.f18549f, c1982z9.f18549f);
                    }
                    throw new AssertionError(p183l7.h.i(new StringBuilder(String.valueOf(i11).length() + 20), "Invalid enum value: ", i11));
                }
            }
        }
        return false;
    }

    public final void t(StringBuilder sb2) {
        sb2.append("Flag(");
        String str = this.f18544a;
        sb2.append(str);
        sb2.append(", ");
        int i10 = this.f18550g;
        if (i10 == 1) {
            sb2.append(this.f18545b);
        } else if (i10 == 2) {
            sb2.append(this.f18546c);
        } else if (i10 == 3) {
            sb2.append(this.f18547d);
        } else if (i10 == 4) {
            sb2.append('\'');
            String str2 = this.f18548e;
            C3247p.h(str2);
            sb2.append(str2);
            sb2.append('\'');
        } else {
            if (i10 != 5) {
                StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 16 + String.valueOf(i10).length());
                sb3.append("Invalid type: ");
                sb3.append(str);
                sb3.append(", ");
                sb3.append(i10);
                throw new AssertionError(sb3.toString());
            }
            sb2.append('\'');
            byte[] bArr = this.f18549f;
            C3247p.h(bArr);
            sb2.append(Base64.encodeToString(bArr, 3));
            sb2.append('\'');
        }
        sb2.append(", ");
        sb2.append(i10);
        sb2.append(", ");
        sb2.append(this.f18551h);
        sb2.append(", ");
        sb2.append(this.f18552i);
        sb2.append(')');
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        t(sb2);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.f18544a;
        boolean z10 = str == null;
        int iP = p291s5.c.p(20293, parcel);
        if (!z10) {
            p291s5.c.j(parcel, 2, str);
        }
        long j10 = this.f18545b;
        if (j10 != 0) {
            p291s5.c.o(parcel, 3, 8);
            parcel.writeLong(j10);
        }
        if (this.f18546c) {
            p291s5.c.o(parcel, 4, 4);
            parcel.writeInt(1);
        }
        double d10 = this.f18547d;
        if (d10 != 0.0d) {
            p291s5.c.o(parcel, 5, 8);
            parcel.writeDouble(d10);
        }
        String str2 = this.f18548e;
        if (str2 != null) {
            p291s5.c.j(parcel, 6, str2);
        }
        byte[] bArr = this.f18549f;
        if (bArr != null) {
            p291s5.c.b(parcel, 7, bArr);
        }
        int i11 = this.f18550g;
        if (i11 != 0) {
            p291s5.c.o(parcel, 8, 4);
            parcel.writeInt(i11);
        }
        int i12 = this.f18551h;
        if (i12 != 0) {
            p291s5.c.o(parcel, 9, 4);
            parcel.writeInt(i12);
        }
        int i13 = this.f18552i;
        if (i13 != 0) {
            p291s5.c.o(parcel, 10, 4);
            parcel.writeInt(i13);
        }
        p291s5.c.q(iP, parcel);
    }
}
