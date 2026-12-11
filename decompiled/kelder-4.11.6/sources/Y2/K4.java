package Y2;

import java.net.IDN;
import java.net.InetAddress;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class K4 {
    /* JADX WARN: Removed duplicated region for block: B:14:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.net.InetAddress a(int r17, java.lang.String r18, int r19) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y2.K4.a(int, java.lang.String, int):java.net.InetAddress");
    }

    public static final String b(String str) {
        char c6;
        int i5;
        char c7 = 2;
        int i6 = 1;
        int i7 = 0;
        if (!a5.o.c(str, ":")) {
            try {
                String ascii = IDN.toASCII(str);
                kotlin.jvm.internal.l.e(ascii, "toASCII(host)");
                Locale US = Locale.US;
                kotlin.jvm.internal.l.e(US, "US");
                String lowerCase = ascii.toLowerCase(US);
                kotlin.jvm.internal.l.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                if (lowerCase.length() == 0) {
                    return null;
                }
                int length = lowerCase.length();
                for (int i8 = 0; i8 < length; i8++) {
                    char charAt = lowerCase.charAt(i8);
                    if (kotlin.jvm.internal.l.h(charAt, 31) <= 0 || kotlin.jvm.internal.l.h(charAt, 127) >= 0 || a5.o.f(" #%/:?@[\\]", charAt, 0, 6) != -1) {
                        return null;
                    }
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        InetAddress a3 = (a5.o.o(str, "[") && str.endsWith("]")) ? a(1, str, str.length() - 1) : a(0, str, str.length());
        if (a3 == null) {
            return null;
        }
        byte[] address = a3.getAddress();
        if (address.length != 16) {
            if (address.length == 4) {
                return a3.getHostAddress();
            }
            throw new AssertionError("Invalid IPv6 address: '" + str + '\'');
        }
        int i9 = 0;
        int i10 = 0;
        int i11 = -1;
        while (i9 < address.length) {
            int i12 = i9;
            while (i12 < 16 && address[i12] == 0 && address[i12 + 1] == 0) {
                i12 += 2;
            }
            int i13 = i12 - i9;
            if (i13 > i10 && i13 >= 4) {
                i11 = i9;
                i10 = i13;
            }
            i9 = i12 + 2;
        }
        x5.a aVar = new x5.a();
        while (i7 < address.length) {
            if (i7 == i11) {
                aVar.n(58);
                i7 += i10;
                if (i7 == 16) {
                    aVar.n(58);
                }
            } else {
                if (i7 > 0) {
                    aVar.n(58);
                }
                byte b2 = address[i7];
                int i14 = w5.a.f12382a;
                long j = ((b2 & 255) << 8) | (address[i7 + 1] & 255);
                if (j == 0) {
                    aVar.n(48);
                    c6 = c7;
                    i5 = i6;
                } else {
                    long j6 = (j >>> i6) | j;
                    long j7 = j6 | (j6 >>> c7);
                    long j8 = j7 | (j7 >>> 4);
                    long j9 = j8 | (j8 >>> 8);
                    long j10 = j9 | (j9 >>> 16);
                    long j11 = j10 | (j10 >>> 32);
                    long j12 = j11 - ((j11 >>> i6) & 6148914691236517205L);
                    long j13 = ((j12 >>> c7) & 3689348814741910323L) + (j12 & 3689348814741910323L);
                    long j14 = ((j13 >>> 4) + j13) & 1085102592571150095L;
                    long j15 = j14 + (j14 >>> 8);
                    long j16 = j15 + (j15 >>> 16);
                    int i15 = (int) ((((j16 & 63) + ((j16 >>> 32) & 63)) + 3) / 4);
                    x5.c k6 = aVar.k(i15);
                    int i16 = k6.f12623c;
                    int i17 = (i16 + i15) - i6;
                    while (i17 >= i16) {
                        k6.f12621a[i17] = y5.a.f12671a[(int) (j & 15)];
                        j >>>= 4;
                        i17--;
                        c7 = c7;
                        i6 = i6;
                    }
                    c6 = c7;
                    i5 = i6;
                    k6.f12623c += i15;
                    aVar.f12616T += i15;
                }
                i7 += 2;
                c7 = c6;
                i6 = i5;
            }
        }
        return aVar.i();
    }
}
