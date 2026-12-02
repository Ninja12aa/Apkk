package okhttp3.internal;

import kotlin.Metadata;
import kotlin.collections.g;
import kotlin.text.j;
import kotlin.text.l;
import okhttp3.internal.idn.IdnaMappingTableInstanceKt;
import okhttp3.internal.idn.Punycode;
import okio.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class _HostnamesCommonKt {

    @NotNull
    private static final j VERIFY_AS_IP_ADDRESS = new j("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    public static final boolean canParseAsIpAddress(@NotNull String str) {
        h.f(str, "<this>");
        return VERIFY_AS_IP_ADDRESS.b(str);
    }

    @NotNull
    public static final byte[] canonicalizeInetAddress(@NotNull byte[] bArr) {
        h.f(bArr, "address");
        if (isMappedIpv4Address(bArr)) {
            return g.x(bArr, v5.d.i(12, 16));
        }
        return bArr;
    }

    public static final boolean containsInvalidHostnameAsciiCodes(@NotNull String str) {
        h.f(str, "<this>");
        int length = str.length();
        for (int i6 = 0; i6 < length; i6++) {
            char charAt = str.charAt(i6);
            if (h.h(charAt, 31) <= 0 || h.h(charAt, 127) >= 0 || l.R(" #%/:?@[\\]", charAt, 0, false, 6, null) != -1) {
                return true;
            }
        }
        return false;
    }

    public static final boolean containsInvalidLabelLengths(@NotNull String str) {
        int i6;
        h.f(str, "<this>");
        int length = str.length();
        if (1 <= length && length < 254) {
            int i7 = 0;
            while (true) {
                String str2 = str;
                int R = l.R(str2, '.', i7, false, 4, null);
                if (R == -1) {
                    i6 = str2.length() - i7;
                } else {
                    i6 = R - i7;
                }
                if (1 > i6 || i6 >= 64) {
                    break;
                }
                if (R == -1 || R == str2.length() - 1) {
                    break;
                }
                i7 = R + 1;
                str = str2;
            }
            return false;
        }
        return true;
    }

    public static final boolean decodeIpv4Suffix(@NotNull String str, int i6, int i7, @NotNull byte[] bArr, int i8) {
        h.f(str, "input");
        h.f(bArr, "address");
        int i9 = i8;
        while (i6 < i7) {
            if (i9 == bArr.length) {
                return false;
            }
            if (i9 != i8) {
                if (str.charAt(i6) != '.') {
                    return false;
                }
                i6++;
            }
            int i10 = i6;
            int i11 = 0;
            while (i10 < i7) {
                char charAt = str.charAt(i10);
                if (h.h(charAt, 48) < 0 || h.h(charAt, 57) > 0) {
                    break;
                }
                if ((i11 == 0 && i6 != i10) || (i11 = ((i11 * 10) + charAt) - 48) > 255) {
                    return false;
                }
                i10++;
            }
            if (i10 - i6 == 0) {
                return false;
            }
            bArr[i9] = (byte) i11;
            i9++;
            i6 = i10;
        }
        if (i9 != i8 + 4) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0095, code lost:
    
        if (r11 == 16) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0097, code lost:
    
        if (r12 != (-1)) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0099, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x009a, code lost:
    
        kotlin.collections.g.d(r8, r8, 16 - (r11 - r12), r12, r11);
        kotlin.collections.g.j(r8, (byte) 0, r12, (16 - r11) + r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a6, code lost:
    
        return r8;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006b  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final byte[] decodeIpv6(@NotNull String str, int i6, int i7) {
        int i8;
        String str2 = str;
        h.f(str2, "input");
        byte[] bArr = new byte[16];
        int i9 = i6;
        int i10 = 0;
        int i11 = -1;
        int i12 = -1;
        while (true) {
            if (i9 < i7) {
                if (i10 == 16) {
                    return null;
                }
                int i13 = i9 + 2;
                if (i13 <= i7 && l.B(str2, "::", i9, false, 4, null)) {
                    if (i11 != -1) {
                        return null;
                    }
                    i10 += 2;
                    if (i13 == i7) {
                        i11 = i10;
                        break;
                    }
                    str2 = str;
                    i11 = i10;
                    i12 = i13;
                    int i14 = 0;
                    i9 = i12;
                    while (i9 < i7) {
                    }
                    i8 = i9 - i12;
                    if (i8 == 0) {
                        break;
                    }
                    break;
                }
                if (i10 != 0) {
                    if (l.B(str, ":", i9, false, 4, null)) {
                        i9++;
                    } else {
                        if (!l.B(str, ".", i9, false, 4, null) || !decodeIpv4Suffix(str, i12, i7, bArr, i10 - 2)) {
                            return null;
                        }
                        i10 += 2;
                    }
                }
                str2 = str;
                i12 = i9;
                int i142 = 0;
                i9 = i12;
                while (i9 < i7) {
                    int parseHexDigit = _UtilCommonKt.parseHexDigit(str2.charAt(i9));
                    if (parseHexDigit == -1) {
                        break;
                    }
                    i142 = (i142 << 4) + parseHexDigit;
                    i9++;
                }
                i8 = i9 - i12;
                if (i8 == 0 || i8 > 4) {
                    break;
                }
                int i15 = i10 + 1;
                bArr[i10] = (byte) ((i142 >>> 8) & 255);
                i10 += 2;
                bArr[i15] = (byte) (i142 & 255);
            } else {
                break;
            }
        }
        return null;
    }

    @Nullable
    public static final String idnToAscii(@NotNull String str) {
        h.f(str, "host");
        e H = new e().H(str);
        e eVar = new e();
        while (!H.u()) {
            if (!IdnaMappingTableInstanceKt.getIDNA_MAPPING_TABLE().map(H.M(), eVar)) {
                return null;
            }
        }
        H.H(_NormalizeJvmKt.normalizeNfc(eVar.w0()));
        Punycode punycode = Punycode.INSTANCE;
        String decode = punycode.decode(H.w0());
        if (decode == null || !h.a(decode, _NormalizeJvmKt.normalizeNfc(decode))) {
            return null;
        }
        return punycode.encode(decode);
    }

    @NotNull
    public static final String inet4AddressToAscii(@NotNull byte[] bArr) {
        h.f(bArr, "address");
        if (bArr.length == 4) {
            return new e().o0(_UtilCommonKt.and(bArr[0], 255)).writeByte(46).o0(_UtilCommonKt.and(bArr[1], 255)).writeByte(46).o0(_UtilCommonKt.and(bArr[2], 255)).writeByte(46).o0(_UtilCommonKt.and(bArr[3], 255)).w0();
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    @NotNull
    public static final String inet6AddressToAscii(@NotNull byte[] bArr) {
        h.f(bArr, "address");
        int i6 = -1;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i8 < bArr.length) {
            int i10 = i8;
            while (i10 < 16 && bArr[i10] == 0 && bArr[i10 + 1] == 0) {
                i10 += 2;
            }
            int i11 = i10 - i8;
            if (i11 > i9 && i11 >= 4) {
                i6 = i8;
                i9 = i11;
            }
            i8 = i10 + 2;
        }
        e eVar = new e();
        while (i7 < bArr.length) {
            if (i7 == i6) {
                eVar.writeByte(58);
                i7 += i9;
                if (i7 == 16) {
                    eVar.writeByte(58);
                }
            } else {
                if (i7 > 0) {
                    eVar.writeByte(58);
                }
                eVar.P((_UtilCommonKt.and(bArr[i7], 255) << 8) | _UtilCommonKt.and(bArr[i7 + 1], 255));
                i7 += 2;
            }
        }
        return eVar.w0();
    }

    private static final boolean isMappedIpv4Address(byte[] bArr) {
        if (bArr.length != 16) {
            return false;
        }
        for (int i6 = 0; i6 < 10; i6++) {
            if (bArr[i6] != 0) {
                return false;
            }
        }
        if (bArr[10] != -1 || bArr[11] != -1) {
            return false;
        }
        return true;
    }

    @Nullable
    public static final String toCanonicalHost(@NotNull String str) {
        byte[] decodeIpv6;
        h.f(str, "<this>");
        if (l.H(str, ":", false, 2, null)) {
            if (l.C(str, "[", false, 2, null) && l.q(str, "]", false, 2, null)) {
                decodeIpv6 = decodeIpv6(str, 1, str.length() - 1);
            } else {
                decodeIpv6 = decodeIpv6(str, 0, str.length());
            }
            if (decodeIpv6 == null) {
                return null;
            }
            byte[] canonicalizeInetAddress = canonicalizeInetAddress(decodeIpv6);
            if (canonicalizeInetAddress.length == 16) {
                return inet6AddressToAscii(canonicalizeInetAddress);
            }
            if (canonicalizeInetAddress.length == 4) {
                return inet4AddressToAscii(canonicalizeInetAddress);
            }
            throw new AssertionError("Invalid IPv6 address: '" + str + '\'');
        }
        String idnToAscii = idnToAscii(str);
        if (idnToAscii == null || idnToAscii.length() == 0 || containsInvalidHostnameAsciiCodes(idnToAscii) || containsInvalidLabelLengths(idnToAscii)) {
            return null;
        }
        return idnToAscii;
    }
}
