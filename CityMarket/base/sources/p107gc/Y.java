package p107gc;

import B.l;
import androidx.camera.camera2.pipe.internal.j;
import com.medallia.digital.mobilesdk.C2606t1;

/* JADX INFO: loaded from: classes3.dex */
public class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f28097a;

    public Y(byte[] bArr) {
        int i10;
        if (bArr.length <= 4) {
            throw new IllegalArgumentException("invalid encoding");
        }
        int iC = C2813t.c(0, bArr);
        int i11 = iC - 1;
        int i12 = K0.f27816a;
        if (i11 == 0) {
            i10 = 1;
        } else {
            i10 = 0;
            for (i11 = i11 < 0 ? -i11 : i11; i11 > 0; i11 >>>= 8) {
                i10++;
            }
        }
        if (bArr.length != (iC * i10) + 4) {
            throw new IllegalArgumentException("invalid encoding");
        }
        this.f28097a = new int[iC];
        for (int i13 = 0; i13 < iC; i13++) {
            int[] iArr = this.f28097a;
            int i14 = (i13 * i10) + 4;
            int i15 = 0;
            for (int i16 = i10 - 1; i16 >= 0; i16--) {
                i15 |= (bArr[i14 + i16] & C2606t1.f25309c) << (i16 * 8);
            }
            iArr[i13] = i15;
        }
        int[] iArr2 = this.f28097a;
        int length = iArr2.length;
        boolean[] zArr = new boolean[length];
        for (int i17 : iArr2) {
            if (i17 < 0 || i17 >= length || zArr[i17]) {
                throw new IllegalArgumentException("invalid encoding");
            }
            zArr[i17] = true;
        }
    }

    public final byte[] a() {
        int i10;
        int[] iArr = this.f28097a;
        int length = iArr.length;
        int i11 = length - 1;
        int i12 = K0.f27816a;
        if (i11 == 0) {
            i10 = 1;
        } else {
            if (i11 < 0) {
                i11 = -i11;
            }
            i10 = 0;
            while (i11 > 0) {
                i10++;
                i11 >>>= 8;
            }
        }
        byte[] bArr = new byte[(length * i10) + 4];
        C2813t.j(length, 0, bArr);
        for (int i13 = 0; i13 < length; i13++) {
            int i14 = iArr[i13];
            int i15 = (i13 * i10) + 4;
            for (int i16 = i10 - 1; i16 >= 0; i16--) {
                bArr[i15 + i16] = (byte) (i14 >>> (i16 * 8));
            }
        }
        return bArr;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Y) {
            return C2813t.k(this.f28097a, ((Y) obj).f28097a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f28097a.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[");
        int[] iArr = this.f28097a;
        sb2.append(iArr[0]);
        String string = sb2.toString();
        for (int i10 = 1; i10 < iArr.length; i10++) {
            StringBuilder sbL = l.l(string, ", ");
            sbL.append(iArr[i10]);
            string = sbL.toString();
        }
        return j.l(string, "]");
    }
}
