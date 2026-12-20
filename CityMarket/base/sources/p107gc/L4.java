package p107gc;

import p246p8.a;

/* JADX INFO: loaded from: classes3.dex */
public class L4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27865b;

    public L4(byte[] bArr) {
        this.f27864a = 0;
        if (bArr.length != 4) {
            throw new IllegalArgumentException("byte array is not an encoded finite field");
        }
        int iB = 2;
        int i10 = ((bArr[3] & 255) << 24) | (bArr[0] & 255) | ((bArr[1] & 255) << 8) | ((bArr[2] & 255) << 16);
        this.f27865b = i10;
        if (i10 != 0) {
            int iA = C2813t.a(i10) >>> 1;
            for (int i11 = 0; i11 < iA; i11++) {
                iB = C2813t.b(iB, iB, i10);
                int i12 = iB ^ 2;
                int i13 = i10;
                while (i13 != 0) {
                    int iM = C2813t.m(i12, i13);
                    i12 = i13;
                    i13 = iM;
                }
                if (i12 == 1) {
                }
            }
            this.f27864a = C2813t.a(this.f27865b);
            return;
        }
        throw new IllegalArgumentException("byte array is not an encoded finite field");
    }

    public final int a(int i10) {
        int i11 = (1 << this.f27864a) - 2;
        if (i11 == 0) {
            return 1;
        }
        if (i10 == 0) {
            return 0;
        }
        if (i10 == 1) {
            return 1;
        }
        if (i11 < 0) {
            i10 = a(i10);
            i11 = -i11;
        }
        int iB = 1;
        while (i11 != 0) {
            int i12 = i11 & 1;
            int i13 = this.f27865b;
            if (i12 == 1) {
                iB = C2813t.b(iB, i10, i13);
            }
            i10 = C2813t.b(i10, i10, i13);
            i11 >>>= 1;
        }
        return iB;
    }

    public final boolean b(int i10) {
        int i11 = this.f27864a;
        if (i11 == 31) {
            return i10 >= 0;
        }
        return i10 >= 0 && i10 < (1 << i11);
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof L4)) {
            L4 l9 = (L4) obj;
            if (this.f27864a == l9.f27864a && this.f27865b == l9.f27865b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f27865b;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("Finite Field GF(2^");
        sb2.append(this.f27864a);
        sb2.append(") = GF(2)[X]/<");
        int i10 = this.f27865b;
        if (i10 == 0) {
            str = "0";
        } else {
            String str2 = ((byte) (i10 & 1)) == 1 ? "1" : "";
            int i11 = i10 >>> 1;
            int i12 = 1;
            while (i11 != 0) {
                if (((byte) (i11 & 1)) == 1) {
                    str2 = str2 + "+x^" + i12;
                }
                i11 >>>= 1;
                i12++;
            }
            str = str2;
        }
        return a.h(str, "> ", sb2);
    }
}
