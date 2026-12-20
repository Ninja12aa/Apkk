package p107gc;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Arrays;
import net.jcip.annotations.Immutable;

/* JADX INFO: loaded from: classes3.dex */
@Immutable
public class Q4 implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27951a;

    public Q4(String str) {
        if (str == null) {
            throw new IllegalArgumentException("The Base64 value must not be null");
        }
        this.f27951a = str;
    }

    public final byte[] a() {
        String str = this.f27951a;
        if (str == null || str.isEmpty()) {
            return new byte[0];
        }
        byte[] bytes = str.getBytes(C2760k.f28305a);
        int length = bytes.length;
        byte[] bArr = new byte[(length * 6) >> 3];
        int i10 = 0;
        int i11 = 0;
        while (i10 < bytes.length) {
            int i12 = 0;
            int i13 = 0;
            while (i12 < 4 && i10 < length) {
                int i14 = i10 + 1;
                byte b10 = bytes[i10];
                int iD = X4.d(b10, 64) & X4.e(b10, 91);
                int iD2 = X4.d(b10, 96) & X4.e(b10, 123);
                int iD3 = X4.d(b10, 47) & X4.e(b10, 58);
                int iA = X4.a(b10, 43) | X4.a(b10, 45);
                int iA2 = X4.a(b10, 47) | X4.a(b10, 95);
                byte[] bArr2 = bytes;
                int iB = X4.b(iD2, b10 - 71, 0) | X4.b(iD, b10 - 65, 0) | X4.b(iD3, b10 + 4, 0) | X4.b(iA, 62, 0) | X4.b(iA2, 63, 0) | X4.b(iD | iD2 | iD3 | iA | iA2, 0, -1);
                if (iB >= 0) {
                    i13 |= iB << (18 - (i12 * 6));
                    i12++;
                }
                i10 = i14;
                bytes = bArr2;
            }
            bytes = bytes;
            if (i12 >= 2) {
                int i15 = i11 + 1;
                bArr[i11] = (byte) (i13 >> 16);
                if (i12 >= 3) {
                    int i16 = i11 + 2;
                    bArr[i15] = (byte) (i13 >> 8);
                    if (i12 >= 4) {
                        i11 += 3;
                        bArr[i16] = (byte) i13;
                    } else {
                        i11 = i16;
                    }
                } else {
                    i11 = i15;
                }
            }
        }
        return Arrays.copyOf(bArr, i11);
    }

    public final BigInteger b() {
        return new BigInteger(1, a());
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof Q4)) {
            if (this.f27951a.equals(obj.toString())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f27951a.hashCode();
    }

    public final String toString() {
        return this.f27951a;
    }
}
