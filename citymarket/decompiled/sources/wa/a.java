package wa;

import aa.k;
import com.medallia.digital.mobilesdk.j3;
import ha.q;
import ha.r;
import java.net.IDN;
import java.net.InetAddress;
import java.util.Locale;
import kb.f;

/* loaded from: classes3.dex */
public abstract class a {
    private static final boolean a(String str) {
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = str.charAt(i10);
            if (k.h(charAt, 31) <= 0 || k.h(charAt, j3.f23712d) >= 0 || r.Q(" #%/:?@[\\]", charAt, 0, false, 6, null) != -1) {
                return true;
            }
        }
        return false;
    }

    private static final boolean b(String str, int i10, int i11, byte[] bArr, int i12) {
        int i13 = i12;
        while (i10 < i11) {
            if (i13 == bArr.length) {
                return false;
            }
            if (i13 != i12) {
                if (str.charAt(i10) != '.') {
                    return false;
                }
                i10++;
            }
            int i14 = i10;
            int i15 = 0;
            while (i14 < i11) {
                char charAt = str.charAt(i14);
                if (k.h(charAt, 48) < 0 || k.h(charAt, 57) > 0) {
                    break;
                }
                if ((i15 == 0 && i10 != i14) || (i15 = ((i15 * 10) + charAt) - 48) > 255) {
                    return false;
                }
                i14++;
            }
            if (i14 - i10 == 0) {
                return false;
            }
            bArr[i13] = (byte) i15;
            i13++;
            i10 = i14;
        }
        return i13 == i12 + 4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0097, code lost:
    
        if (r13 == 16) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0099, code lost:
    
        if (r14 != (-1)) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x009b, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x009c, code lost:
    
        r0 = r13 - r14;
        java.lang.System.arraycopy(r9, r14, r9, 16 - r0, r0);
        java.util.Arrays.fill(r9, r14, (16 - r13) + r14, (byte) 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ae, code lost:
    
        return java.net.InetAddress.getByAddress(r9);
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final InetAddress c(String str, int i10, int i11) {
        boolean A;
        boolean A2;
        int i12;
        boolean A3;
        byte[] bArr = new byte[16];
        int i13 = i10;
        int i14 = 0;
        int i15 = -1;
        int i16 = -1;
        while (true) {
            if (i13 < i11) {
                if (i14 != 16) {
                    int i17 = i13 + 2;
                    if (i17 <= i11) {
                        A3 = q.A(str, "::", i13, false, 4, null);
                        if (A3) {
                            if (i15 != -1) {
                                return null;
                            }
                            i14 += 2;
                            if (i17 == i11) {
                                i15 = i14;
                                break;
                            }
                            i16 = i17;
                            i15 = i14;
                            i13 = i16;
                            int i18 = 0;
                            while (i13 < i11) {
                                int E = c.E(str.charAt(i13));
                                if (E == -1) {
                                    break;
                                }
                                i18 = (i18 << 4) + E;
                                i13++;
                            }
                            i12 = i13 - i16;
                            if (i12 == 0 || i12 > 4) {
                                break;
                            }
                            int i19 = i14 + 1;
                            bArr[i14] = (byte) ((i18 >>> 8) & j3.f23711c);
                            i14 += 2;
                            bArr[i19] = (byte) (i18 & j3.f23711c);
                        }
                    }
                    if (i14 != 0) {
                        A = q.A(str, ":", i13, false, 4, null);
                        if (A) {
                            i13++;
                        } else {
                            A2 = q.A(str, ".", i13, false, 4, null);
                            if (!A2 || !b(str, i16, i11, bArr, i14 - 2)) {
                                return null;
                            }
                            i14 += 2;
                        }
                    }
                    i16 = i13;
                    i13 = i16;
                    int i182 = 0;
                    while (i13 < i11) {
                    }
                    i12 = i13 - i16;
                    if (i12 == 0) {
                        break;
                    }
                    break;
                }
                return null;
            }
            break;
        }
        return null;
    }

    private static final String d(byte[] bArr) {
        int i10 = -1;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i12 < bArr.length) {
            int i14 = i12;
            while (i14 < 16 && bArr[i14] == 0 && bArr[i14 + 1] == 0) {
                i14 += 2;
            }
            int i15 = i14 - i12;
            if (i15 > i13 && i15 >= 4) {
                i10 = i12;
                i13 = i15;
            }
            i12 = i14 + 2;
        }
        f fVar = new f();
        while (i11 < bArr.length) {
            if (i11 == i10) {
                fVar.writeByte(58);
                i11 += i13;
                if (i11 == 16) {
                    fVar.writeByte(58);
                }
            } else {
                if (i11 > 0) {
                    fVar.writeByte(58);
                }
                fVar.p0((c.b(bArr[i11], j3.f23711c) << 8) | c.b(bArr[i11 + 1], j3.f23711c));
                i11 += 2;
            }
        }
        return fVar.F();
    }

    public static final String e(String str) {
        boolean G;
        int length;
        k.f(str, "$this$toCanonicalHost");
        int i10 = 0;
        G = r.G(str, ":", false, 2, null);
        if (!G) {
            try {
                String ascii = IDN.toASCII(str);
                k.e(ascii, "IDN.toASCII(host)");
                Locale locale = Locale.US;
                k.e(locale, "Locale.US");
                if (ascii == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                String lowerCase = ascii.toLowerCase(locale);
                k.e(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                if (lowerCase.length() != 0 && !a(lowerCase)) {
                    return lowerCase;
                }
                return null;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        if (q.B(str, "[", false, 2, null) && q.m(str, "]", false, 2, null)) {
            i10 = 1;
            length = str.length() - 1;
        } else {
            length = str.length();
        }
        InetAddress c10 = c(str, i10, length);
        if (c10 == null) {
            return null;
        }
        byte[] address = c10.getAddress();
        if (address.length == 16) {
            k.e(address, "address");
            return d(address);
        }
        if (address.length == 4) {
            return c10.getHostAddress();
        }
        throw new AssertionError("Invalid IPv6 address: '" + str + '\'');
    }
}
