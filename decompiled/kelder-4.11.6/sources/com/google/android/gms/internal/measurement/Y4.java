package com.google.android.gms.internal.measurement;

import B.AbstractC0020i;
import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class Y4 extends G2.a implements Comparable {
    public static final Parcelable.Creator<Y4> CREATOR = new C0856i3(6);

    /* renamed from: S, reason: collision with root package name */
    public final String f7206S;

    /* renamed from: T, reason: collision with root package name */
    public final long f7207T;

    /* renamed from: U, reason: collision with root package name */
    public final boolean f7208U;

    /* renamed from: V, reason: collision with root package name */
    public final double f7209V;

    /* renamed from: W, reason: collision with root package name */
    public final String f7210W;

    /* renamed from: X, reason: collision with root package name */
    public final byte[] f7211X;

    /* renamed from: Y, reason: collision with root package name */
    public final int f7212Y;

    /* renamed from: Z, reason: collision with root package name */
    public final int f7213Z;

    /* renamed from: a0, reason: collision with root package name */
    public final int f7214a0;

    public Y4(String str, long j, boolean z2, double d4, String str2, byte[] bArr, int i5, int i6, int i7) {
        this.f7206S = str;
        this.f7207T = j;
        this.f7208U = z2;
        this.f7209V = d4;
        this.f7210W = str2;
        this.f7211X = bArr;
        this.f7212Y = i5;
        this.f7213Z = i6;
        this.f7214a0 = i7;
    }

    public final void a(StringBuilder sb) {
        sb.append("Flag(");
        String str = this.f7206S;
        sb.append(str);
        sb.append(", ");
        int i5 = this.f7212Y;
        if (i5 == 1) {
            sb.append(this.f7207T);
        } else if (i5 == 2) {
            sb.append(this.f7208U);
        } else if (i5 == 3) {
            sb.append(this.f7209V);
        } else if (i5 == 4) {
            sb.append("'");
            String str2 = this.f7210W;
            F2.C.h(str2);
            sb.append(str2);
            sb.append("'");
        } else {
            if (i5 != 5) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 16 + String.valueOf(i5).length());
                sb2.append("Invalid type: ");
                sb2.append(str);
                sb2.append(", ");
                sb2.append(i5);
                throw new AssertionError(sb2.toString());
            }
            sb.append("'");
            byte[] bArr = this.f7211X;
            F2.C.h(bArr);
            sb.append(Base64.encodeToString(bArr, 3));
            sb.append("'");
        }
        sb.append(", ");
        sb.append(i5);
        sb.append(", ");
        sb.append(this.f7213Z);
        sb.append(", ");
        sb.append(this.f7214a0);
        sb.append(")");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a5 A[RETURN] */
    @Override // java.lang.Comparable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int compareTo(java.lang.Object r9) {
        /*
            r8 = this;
            com.google.android.gms.internal.measurement.Y4 r9 = (com.google.android.gms.internal.measurement.Y4) r9
            java.lang.String r0 = r9.f7206S
            java.lang.String r1 = r8.f7206S
            int r0 = r1.compareTo(r0)
            if (r0 == 0) goto Ld
            return r0
        Ld:
            r0 = 0
            r1 = -1
            r2 = 1
            int r3 = r9.f7212Y
            int r4 = r8.f7212Y
            if (r4 >= r3) goto L18
            r3 = r1
            goto L1d
        L18:
            if (r4 == r3) goto L1c
            r3 = r2
            goto L1d
        L1c:
            r3 = r0
        L1d:
            if (r3 == 0) goto L20
            return r3
        L20:
            if (r4 == r2) goto L99
            r3 = 2
            if (r4 == r3) goto L8f
            r3 = 3
            if (r4 == r3) goto L86
            r3 = 4
            if (r4 == r3) goto L74
            r3 = 5
            if (r4 != r3) goto L59
            byte[] r3 = r8.f7211X
            byte[] r9 = r9.f7211X
            if (r3 != r9) goto L36
            goto La4
        L36:
            if (r3 != 0) goto L3a
            goto La1
        L3a:
            if (r9 != 0) goto L3e
            goto La5
        L3e:
            r4 = r0
        L3f:
            int r5 = r9.length
            int r6 = r3.length
            int r7 = java.lang.Math.min(r6, r5)
            if (r4 >= r7) goto L52
            r5 = r3[r4]
            r6 = r9[r4]
            int r5 = r5 - r6
            if (r5 == 0) goto L4f
            return r5
        L4f:
            int r4 = r4 + 1
            goto L3f
        L52:
            if (r6 >= r5) goto L55
            return r1
        L55:
            if (r6 == r5) goto L58
            return r2
        L58:
            return r0
        L59:
            java.lang.AssertionError r9 = new java.lang.AssertionError
            java.lang.String r0 = java.lang.String.valueOf(r4)
            int r0 = r0.length()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r0 = r0 + 20
            r1.<init>(r0)
            java.lang.String r0 = "Invalid enum value: "
            java.lang.String r0 = B.AbstractC0020i.l(r1, r0, r4)
            r9.<init>(r0)
            throw r9
        L74:
            java.lang.String r3 = r8.f7210W
            java.lang.String r9 = r9.f7210W
            if (r3 != r9) goto L7b
            goto La4
        L7b:
            if (r3 != 0) goto L7e
            goto La1
        L7e:
            if (r9 != 0) goto L81
            goto La5
        L81:
            int r9 = r3.compareTo(r9)
            return r9
        L86:
            double r0 = r8.f7209V
            double r2 = r9.f7209V
            int r9 = java.lang.Double.compare(r0, r2)
            return r9
        L8f:
            boolean r9 = r9.f7208U
            boolean r3 = r8.f7208U
            if (r3 != r9) goto L96
            goto La4
        L96:
            if (r3 == 0) goto La1
            goto La5
        L99:
            long r3 = r8.f7207T
            long r5 = r9.f7207T
            int r9 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r9 >= 0) goto La2
        La1:
            return r1
        La2:
            if (r9 != 0) goto La5
        La4:
            return r0
        La5:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.Y4.compareTo(java.lang.Object):int");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Y4) {
            Y4 y42 = (Y4) obj;
            if (AbstractC0823f0.b(this.f7206S, y42.f7206S)) {
                int i5 = y42.f7212Y;
                int i6 = this.f7212Y;
                if (i6 == i5 && this.f7213Z == y42.f7213Z && this.f7214a0 == y42.f7214a0) {
                    if (i6 == 1) {
                        return this.f7207T == y42.f7207T;
                    }
                    if (i6 == 2) {
                        return this.f7208U == y42.f7208U;
                    }
                    if (i6 == 3) {
                        return this.f7209V == y42.f7209V;
                    }
                    if (i6 == 4) {
                        return AbstractC0823f0.b(this.f7210W, y42.f7210W);
                    }
                    if (i6 == 5) {
                        return Arrays.equals(this.f7211X, y42.f7211X);
                    }
                    throw new AssertionError(AbstractC0020i.l(new StringBuilder(String.valueOf(i6).length() + 20), "Invalid enum value: ", i6));
                }
            }
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        a(sb);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        String str = this.f7206S;
        boolean z2 = str == null;
        int l6 = AbstractC0359z.l(parcel, 20293);
        if (!z2) {
            AbstractC0359z.h(parcel, 2, str);
        }
        long j = this.f7207T;
        if (j != 0) {
            AbstractC0359z.k(parcel, 3, 8);
            parcel.writeLong(j);
        }
        if (this.f7208U) {
            AbstractC0359z.k(parcel, 4, 4);
            parcel.writeInt(1);
        }
        double d4 = this.f7209V;
        if (d4 != 0.0d) {
            AbstractC0359z.k(parcel, 5, 8);
            parcel.writeDouble(d4);
        }
        String str2 = this.f7210W;
        if (str2 != null) {
            AbstractC0359z.h(parcel, 6, str2);
        }
        byte[] bArr = this.f7211X;
        if (bArr != null) {
            AbstractC0359z.b(parcel, 7, bArr);
        }
        int i6 = this.f7212Y;
        if (i6 != 0) {
            AbstractC0359z.k(parcel, 8, 4);
            parcel.writeInt(i6);
        }
        int i7 = this.f7213Z;
        if (i7 != 0) {
            AbstractC0359z.k(parcel, 9, 4);
            parcel.writeInt(i7);
        }
        int i8 = this.f7214a0;
        if (i8 != 0) {
            AbstractC0359z.k(parcel, 10, 4);
            parcel.writeInt(i8);
        }
        AbstractC0359z.m(parcel, l6);
    }
}
