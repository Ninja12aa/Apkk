package hc;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.google.common.primitives.UnsignedBytes;
import com.medallia.digital.mobilesdk.o2;
import java.io.IOException;
import java.io.Serializable;
import java.util.Locale;

/* loaded from: classes3.dex */
public class r implements Serializable {

    /* renamed from: i, reason: collision with root package name */
    private static final byte[] f28803i = new byte[128];

    /* renamed from: a, reason: collision with root package name */
    private String f28804a;

    /* renamed from: b, reason: collision with root package name */
    private String f28805b;

    /* renamed from: c, reason: collision with root package name */
    private String f28806c;

    /* renamed from: d, reason: collision with root package name */
    private int f28807d;

    /* renamed from: e, reason: collision with root package name */
    private String f28808e;

    /* renamed from: f, reason: collision with root package name */
    private String f28809f;

    /* renamed from: g, reason: collision with root package name */
    private String f28810g;

    /* renamed from: h, reason: collision with root package name */
    private String f28811h;

    public static class a extends IOException {
        public a() {
        }

        public a(String str) {
            super(str);
        }
    }

    static {
        for (int i10 = 48; i10 <= 57; i10++) {
            byte[] bArr = f28803i;
            bArr[i10] = (byte) (bArr[i10] | 96);
        }
        for (int i11 = 65; i11 <= 70; i11++) {
            byte[] bArr2 = f28803i;
            bArr2[i11] = (byte) (bArr2[i11] | 80);
            int i12 = i11 + 32;
            bArr2[i12] = (byte) (bArr2[i12] | 80);
        }
        for (int i13 = 71; i13 <= 90; i13++) {
            byte[] bArr3 = f28803i;
            bArr3[i13] = (byte) (bArr3[i13] | Ascii.DLE);
            int i14 = i13 + 32;
            bArr3[i14] = (byte) (bArr3[i14] | Ascii.DLE);
        }
        byte[] bArr4 = f28803i;
        byte b10 = (byte) (bArr4[59] | 1);
        bArr4[59] = b10;
        byte b11 = (byte) (bArr4[47] | 1);
        bArr4[47] = b11;
        bArr4[63] = (byte) (bArr4[63] | 1);
        byte b12 = (byte) (bArr4[58] | 1);
        bArr4[58] = b12;
        byte b13 = (byte) (bArr4[64] | 1);
        bArr4[64] = b13;
        byte b14 = (byte) (bArr4[38] | 1);
        bArr4[38] = b14;
        byte b15 = (byte) (bArr4[61] | 1);
        bArr4[61] = b15;
        byte b16 = (byte) (bArr4[43] | 1);
        bArr4[43] = b16;
        byte b17 = (byte) (bArr4[36] | 1);
        bArr4[36] = b17;
        byte b18 = (byte) (bArr4[44] | 1);
        bArr4[44] = b18;
        bArr4[91] = (byte) (bArr4[91] | 1);
        bArr4[93] = (byte) (bArr4[93] | 1);
        byte b19 = (byte) (bArr4[45] | 2);
        bArr4[45] = b19;
        bArr4[95] = (byte) (bArr4[95] | 2);
        byte b20 = (byte) (bArr4[46] | 2);
        bArr4[46] = b20;
        bArr4[33] = (byte) (bArr4[33] | 2);
        bArr4[126] = (byte) (bArr4[126] | 2);
        bArr4[42] = (byte) (bArr4[42] | 2);
        bArr4[39] = (byte) (bArr4[39] | 2);
        bArr4[40] = (byte) (bArr4[40] | 2);
        bArr4[41] = (byte) (bArr4[41] | 2);
        byte b21 = (byte) (b16 | 4);
        bArr4[43] = b21;
        bArr4[45] = (byte) (b19 | 4);
        bArr4[46] = (byte) (b20 | 4);
        byte b22 = (byte) (b10 | 8);
        bArr4[59] = b22;
        byte b23 = (byte) (b12 | 8);
        bArr4[58] = b23;
        byte b24 = (byte) (b14 | 8);
        bArr4[38] = b24;
        byte b25 = (byte) (b15 | 8);
        bArr4[61] = b25;
        byte b26 = (byte) (b21 | 8);
        bArr4[43] = b26;
        byte b27 = (byte) (b17 | 8);
        bArr4[36] = b27;
        byte b28 = (byte) (b18 | 8);
        bArr4[44] = b28;
        bArr4[59] = (byte) (b22 | UnsignedBytes.MAX_POWER_OF_TWO);
        bArr4[47] = (byte) (b11 | UnsignedBytes.MAX_POWER_OF_TWO);
        bArr4[58] = (byte) (b23 | UnsignedBytes.MAX_POWER_OF_TWO);
        bArr4[64] = (byte) (b13 | UnsignedBytes.MAX_POWER_OF_TWO);
        bArr4[38] = (byte) (b24 | UnsignedBytes.MAX_POWER_OF_TWO);
        bArr4[61] = (byte) (b25 | UnsignedBytes.MAX_POWER_OF_TWO);
        bArr4[43] = (byte) (b26 | UnsignedBytes.MAX_POWER_OF_TWO);
        bArr4[36] = (byte) (b27 | UnsignedBytes.MAX_POWER_OF_TWO);
        bArr4[44] = (byte) (b28 | UnsignedBytes.MAX_POWER_OF_TWO);
    }

    public r(r rVar, String str) {
        this.f28804a = null;
        this.f28805b = null;
        this.f28806c = null;
        this.f28807d = -1;
        this.f28808e = null;
        this.f28809f = null;
        this.f28810g = null;
        this.f28811h = null;
        l(rVar, str);
    }

    private static boolean A(char c10) {
        return c10 <= '~' && (f28803i[c10] & 178) != 0;
    }

    private static boolean B(char c10) {
        return c10 <= 'z' && (f28803i[c10] & 52) != 0;
    }

    private static boolean D(char c10) {
        return c10 <= '~' && (f28803i[c10] & 51) != 0;
    }

    private static boolean E(String str) {
        if (str == null) {
            return false;
        }
        int length = str.length();
        int i10 = 0;
        while (i10 < length) {
            char charAt = str.charAt(i10);
            if (charAt == '%') {
                int i11 = i10 + 2;
                if (i11 >= length || !z(str.charAt(i10 + 1)) || !z(str.charAt(i11))) {
                    return false;
                }
                i10 = i11;
            } else if (!D(charAt)) {
                return false;
            }
            i10++;
        }
        return true;
    }

    private static boolean F(char c10) {
        return c10 <= 'z' && (f28803i[c10] & 58) != 0;
    }

    private boolean G(String str) {
        int length = str.length();
        int i10 = 0;
        while (i10 < length) {
            char charAt = str.charAt(i10);
            if (charAt == '%') {
                int i11 = i10 + 2;
                if (i11 >= length || !z(str.charAt(i10 + 1)) || !z(str.charAt(i11))) {
                    return false;
                }
                i10 = i11;
            } else if (!A(charAt)) {
                return false;
            }
            i10++;
        }
        return true;
    }

    private boolean H(String str, int i10, String str2) {
        if (!I(str) || i10 < -1 || i10 > 65535) {
            return false;
        }
        if (str2 != null) {
            int length = str2.length();
            int i11 = 0;
            while (i11 < length) {
                char charAt = str2.charAt(i11);
                if (charAt == '%') {
                    int i12 = i11 + 2;
                    if (i12 >= length || !z(str2.charAt(i11 + 1)) || !z(str2.charAt(i12))) {
                        return false;
                    }
                    i11 = i12;
                } else if (!F(charAt)) {
                    return false;
                }
                i11++;
            }
        }
        return true;
    }

    public static boolean I(String str) {
        int length;
        if (str == null || (length = str.length()) == 0) {
            return false;
        }
        if (str.startsWith("[")) {
            return L(str);
        }
        if (str.startsWith(".") || str.startsWith("-") || str.endsWith("-")) {
            return false;
        }
        int lastIndexOf = str.lastIndexOf(46);
        if (str.endsWith(".")) {
            lastIndexOf = str.substring(0, lastIndexOf).lastIndexOf(46);
        }
        int i10 = lastIndexOf + 1;
        if (i10 < length && x(str.charAt(i10))) {
            return K(str);
        }
        if (length > 255) {
            return false;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            char charAt = str.charAt(i12);
            if (charAt == '.') {
                if (!s(str.charAt(i12 - 1))) {
                    return false;
                }
                int i13 = i12 + 1;
                if (i13 < length && !s(str.charAt(i13))) {
                    return false;
                }
                i11 = 0;
            } else if ((!s(charAt) && charAt != '-') || (i11 = i11 + 1) > 63) {
                return false;
            }
        }
        return true;
    }

    public static boolean K(String str) {
        int i10;
        int length = str.length();
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13++) {
            char charAt = str.charAt(i13);
            if (charAt == '.') {
                if ((i13 > 0 && !x(str.charAt(i13 - 1))) || (((i10 = i13 + 1) < length && !x(str.charAt(i10))) || (i11 = i11 + 1) > 3)) {
                    return false;
                }
                i12 = 0;
            } else {
                if (!x(charAt) || (i12 = i12 + 1) > 3) {
                    return false;
                }
                if (i12 == 3) {
                    char charAt2 = str.charAt(i13 - 2);
                    char charAt3 = str.charAt(i13 - 1);
                    if (charAt2 >= '2' && (charAt2 != '2' || (charAt3 >= '5' && (charAt3 != '5' || charAt > '5')))) {
                        return false;
                    }
                } else {
                    continue;
                }
            }
        }
        return i11 == 3;
    }

    public static boolean L(String str) {
        int[] iArr;
        int M;
        int M2;
        int length = str.length();
        int i10 = length - 1;
        if (length <= 2 || str.charAt(0) != '[' || str.charAt(i10) != ']' || (M = M(str, 1, i10, (iArr = new int[1]))) == -1) {
            return false;
        }
        if (M == i10) {
            return iArr[0] == 8;
        }
        int i11 = M + 1;
        if (i11 >= i10 || str.charAt(M) != ':') {
            return false;
        }
        if (str.charAt(i11) != ':') {
            return iArr[0] == 6 && K(str.substring(i11, i10));
        }
        int i12 = iArr[0] + 1;
        iArr[0] = i12;
        if (i12 > 8) {
            return false;
        }
        int i13 = M + 2;
        if (i13 != i10 && (M2 = M(str, i13, i10, iArr)) != i10) {
            if (M2 == -1) {
                return false;
            }
            if (iArr[0] > i12) {
                M2++;
            }
            if (!K(str.substring(M2, i10))) {
                return false;
            }
        }
        return true;
    }

    private static int M(String str, int i10, int i11, int[] iArr) {
        int i12;
        int i13 = 0;
        for (int i14 = i10; i14 < i11; i14++) {
            char charAt = str.charAt(i14);
            if (charAt == ':') {
                if (i13 > 0) {
                    int i15 = iArr[0] + 1;
                    iArr[0] = i15;
                    if (i15 > 8) {
                        return -1;
                    }
                }
                if (i13 == 0 || ((i12 = i14 + 1) < i11 && str.charAt(i12) == ':')) {
                    return i14;
                }
                i13 = 0;
            } else {
                if (!z(charAt)) {
                    if (charAt != '.' || i13 >= 4 || i13 <= 0 || iArr[0] > 6) {
                        return -1;
                    }
                    int i16 = i14 - i13;
                    int i17 = i16 - 1;
                    return i17 >= i10 ? i17 : i16;
                }
                i13++;
                if (i13 > 4) {
                    return -1;
                }
            }
        }
        if (i13 > 0) {
            int i18 = iArr[0] + 1;
            iArr[0] = i18;
            if (i18 <= 8) {
                return i11;
            }
        }
        return -1;
    }

    private void k(r rVar) {
        this.f28804a = rVar.h();
        this.f28805b = rVar.j();
        this.f28806c = rVar.c();
        this.f28807d = rVar.e();
        this.f28808e = rVar.g();
        this.f28809f = rVar.d();
        this.f28810g = rVar.f();
        this.f28811h = rVar.b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ad, code lost:
    
        if (n(r13.substring(r2, r3)) != false) goto L60;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void l(r rVar, String str) {
        int i10 = 0;
        int length = str != null ? str.length() : 0;
        if (rVar == null && length == 0) {
            throw new a("Cannot initialize URI with empty parameters.");
        }
        if (length == 0) {
            k(rVar);
            return;
        }
        int indexOf = str.indexOf(58);
        if (indexOf != -1) {
            int i11 = indexOf - 1;
            int lastIndexOf = str.lastIndexOf(47, i11);
            int lastIndexOf2 = str.lastIndexOf(63, i11);
            int lastIndexOf3 = str.lastIndexOf(35, i11);
            if (indexOf != 0 && lastIndexOf == -1 && lastIndexOf2 == -1 && lastIndexOf3 == -1) {
                p(str);
                i10 = this.f28804a.length() + 1;
                if (indexOf == length - 1 || str.charAt(indexOf + 1) == '#') {
                    throw new a("Scheme specific part cannot be empty.");
                }
            } else if (indexOf == 0 || (rVar == null && lastIndexOf3 != 0)) {
                throw new a("No scheme found in URI.");
            }
        } else if (rVar == null && str.indexOf(35) != 0) {
            throw new a("No scheme found in URI.");
        }
        int i12 = i10 + 1;
        if (i12 < length && str.charAt(i10) == '/' && str.charAt(i12) == '/') {
            int i13 = i10 + 2;
            int i14 = i13;
            while (i14 < length) {
                char charAt = str.charAt(i14);
                if (charAt == '/' || charAt == '?' || charAt == '#') {
                    break;
                } else {
                    i14++;
                }
            }
            this.f28806c = "";
            i10 = i14;
        }
        o(str, i10);
        if (rVar != null) {
            a(rVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b7, code lost:
    
        if (n(r14.substring(r15, r3)) != false) goto L65;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m(r rVar, String str, boolean z10) {
        int i10 = 0;
        int length = str != null ? str.length() : 0;
        if (rVar == null && length == 0) {
            if (!z10) {
                throw new a("Cannot initialize URI with empty parameters.");
            }
            this.f28809f = "";
            return;
        }
        if (length == 0) {
            k(rVar);
            return;
        }
        int indexOf = str.indexOf(58);
        if (indexOf != -1) {
            int i11 = indexOf - 1;
            int lastIndexOf = str.lastIndexOf(47, i11);
            int lastIndexOf2 = str.lastIndexOf(63, i11);
            int lastIndexOf3 = str.lastIndexOf(35, i11);
            if (indexOf != 0 && lastIndexOf == -1 && lastIndexOf2 == -1 && lastIndexOf3 == -1) {
                p(str);
                i10 = this.f28804a.length() + 1;
                if (indexOf == length - 1 || str.charAt(indexOf + 1) == '#') {
                    throw new a("Scheme specific part cannot be empty.");
                }
            } else if (indexOf == 0 || (rVar == null && lastIndexOf3 != 0 && !z10)) {
                throw new a("No scheme found in URI.");
            }
        } else if (rVar == null && str.indexOf(35) != 0 && !z10) {
            throw new a("No scheme found in URI.");
        }
        int i12 = i10 + 1;
        if (i12 < length && str.charAt(i10) == '/' && str.charAt(i12) == '/') {
            int i13 = i10 + 2;
            int i14 = i13;
            while (i14 < length) {
                char charAt = str.charAt(i14);
                if (charAt == '/' || charAt == '?' || charAt == '#') {
                    break;
                } else {
                    i14++;
                }
            }
            this.f28806c = "";
            i10 = i14;
        }
        o(str, i10);
        if (rVar != null) {
            a(rVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x004f, code lost:
    
        if (r6 != r0) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0064 A[LOOP:1: B:25:0x0062->B:26:0x0064, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0071 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean n(String str) {
        String str2;
        int i10;
        int i11;
        boolean z10;
        String substring;
        int i12;
        String substring2;
        int length = str.length();
        int i13 = -1;
        if (str.indexOf(64, 0) != -1) {
            int i14 = 0;
            while (i14 < length && str.charAt(i14) != '@') {
                i14++;
            }
            str2 = str.substring(0, i14);
            i10 = i14 + 1;
        } else {
            str2 = null;
            i10 = 0;
        }
        if (i10 < length) {
            if (str.charAt(i10) == '[') {
                int indexOf = str.indexOf(93, i10);
                if (indexOf == -1) {
                    indexOf = length;
                }
                i11 = indexOf + 1;
                if (i11 >= length || str.charAt(i11) != ':') {
                    i11 = length;
                }
                z10 = true;
            } else {
                i11 = str.lastIndexOf(58, length);
                if (i11 <= i10) {
                    i11 = length;
                }
            }
            substring = str.substring(i10, i11);
            if (substring.length() > 0 && z10) {
                int i15 = i11 + 1;
                i12 = i15;
                while (i12 < length) {
                    i12++;
                }
                substring2 = str.substring(i15, i12);
                if (substring2.length() > 0) {
                    try {
                        int parseInt = Integer.parseInt(substring2);
                        if (parseInt == -1) {
                            parseInt--;
                        }
                        i13 = parseInt;
                    } catch (NumberFormatException unused) {
                        i13 = -2;
                    }
                }
            }
            if (H(substring, i13, str2)) {
                if (!G(str)) {
                    return false;
                }
                this.f28808e = str;
                return true;
            }
            this.f28806c = substring;
            this.f28807d = i13;
            this.f28805b = str2;
            return true;
        }
        i11 = i10;
        z10 = false;
        substring = str.substring(i10, i11);
        if (substring.length() > 0) {
            int i152 = i11 + 1;
            i12 = i152;
            while (i12 < length) {
            }
            substring2 = str.substring(i152, i12);
            if (substring2.length() > 0) {
            }
        }
        if (H(substring, i13, str2)) {
        }
    }

    private void o(String str, int i10) {
        int i11;
        if (str == null) {
            throw new a("Cannot initialize path from null string!");
        }
        int length = str.length();
        char c10 = 0;
        if (i10 >= length) {
            i11 = i10;
        } else if (h() != null && str.charAt(i10) != '/') {
            i11 = i10;
            while (i11 < length) {
                c10 = str.charAt(i11);
                if (c10 == '?' || c10 == '#') {
                    break;
                }
                if (c10 == '%') {
                    int i12 = i11 + 2;
                    if (i12 >= length || !z(str.charAt(i11 + 1)) || !z(str.charAt(i12))) {
                        throw new a("Opaque part contains invalid escape sequence!");
                    }
                    i11 = i12;
                } else if (!D(c10)) {
                    throw new a("Opaque part contains invalid character: " + c10);
                }
                i11++;
            }
        } else {
            i11 = i10;
            while (true) {
                if (i11 >= length) {
                    break;
                }
                c10 = str.charAt(i11);
                if (c10 == '%') {
                    int i13 = i11 + 2;
                    if (i13 >= length || !z(str.charAt(i11 + 1)) || !z(str.charAt(i13))) {
                        break;
                    } else {
                        i11 = i13;
                    }
                } else if (!A(c10)) {
                    if (c10 != '?' && c10 != '#') {
                        throw new a("Path contains invalid character: " + c10);
                    }
                }
                i11++;
            }
            throw new a("Path contains invalid escape sequence!");
        }
        this.f28809f = str.substring(i10, i11);
        if (c10 == '?') {
            int i14 = i11 + 1;
            int i15 = i14;
            while (i15 < length) {
                c10 = str.charAt(i15);
                if (c10 == '#') {
                    break;
                }
                if (c10 == '%') {
                    int i16 = i15 + 2;
                    if (i16 >= length || !z(str.charAt(i15 + 1)) || !z(str.charAt(i16))) {
                        throw new a("Query string contains invalid escape sequence!");
                    }
                    i15 = i16;
                } else if (!D(c10)) {
                    throw new a("Query string contains invalid character: " + c10);
                }
                i15++;
            }
            this.f28810g = str.substring(i14, i15);
            i11 = i15;
        }
        if (c10 == '#') {
            int i17 = i11 + 1;
            int i18 = i17;
            while (i18 < length) {
                char charAt = str.charAt(i18);
                if (charAt == '%') {
                    int i19 = i18 + 2;
                    if (i19 >= length || !z(str.charAt(i18 + 1)) || !z(str.charAt(i19))) {
                        throw new a("Fragment contains invalid escape sequence!");
                    }
                    i18 = i19;
                } else if (!D(charAt)) {
                    throw new a("Fragment contains invalid character: " + charAt);
                }
                i18++;
            }
            this.f28811h = str.substring(i17, i18);
        }
    }

    private void p(String str) {
        int length = str.length();
        int i10 = 0;
        while (i10 < length) {
            char charAt = str.charAt(i10);
            if (charAt == ':' || charAt == '/' || charAt == '?' || charAt == '#') {
                break;
            } else {
                i10++;
            }
        }
        String substring = str.substring(0, i10);
        if (substring.length() == 0) {
            throw new a("No scheme found in URI.");
        }
        S(substring);
    }

    private static boolean r(char c10) {
        return (c10 >= 'a' && c10 <= 'z') || (c10 >= 'A' && c10 <= 'Z');
    }

    private static boolean s(char c10) {
        return c10 <= 'z' && (f28803i[c10] & 48) != 0;
    }

    public static boolean t(String str) {
        if (str == null || str.trim().length() == 0 || !r(str.charAt(0))) {
            return false;
        }
        int length = str.length();
        for (int i10 = 1; i10 < length; i10++) {
            if (!B(str.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    private static boolean x(char c10) {
        return c10 >= '0' && c10 <= '9';
    }

    private static boolean z(char c10) {
        return c10 <= 'f' && (f28803i[c10] & SignedBytes.MAX_POWER_OF_TWO) != 0;
    }

    public void N(String str) {
        if (str == null) {
            str = null;
        } else {
            if (!y()) {
                throw new a("Fragment can only be set for a generic URI!");
            }
            if (d() == null) {
                throw new a("Fragment cannot be set when path is null!");
            }
            if (!E(str)) {
                throw new a("Fragment contains invalid character!");
            }
        }
        this.f28811h = str;
    }

    public void O(String str) {
        if (str != null && str.length() != 0) {
            if (!I(str)) {
                throw new a("Host is not a well formed address!");
            }
            this.f28806c = str;
            this.f28808e = null;
            return;
        }
        if (str != null) {
            this.f28808e = null;
        }
        this.f28806c = str;
        this.f28805b = null;
        this.f28807d = -1;
    }

    public void P(String str) {
        if (str != null) {
            o(str, 0);
            return;
        }
        this.f28809f = null;
        this.f28810g = null;
        this.f28811h = null;
    }

    public void Q(int i10) {
        if (i10 < 0 || i10 > 65535) {
            if (i10 != -1) {
                throw new a("Invalid port number!");
            }
        } else if (this.f28806c == null) {
            throw new a("Port cannot be set when host is null!");
        }
        this.f28807d = i10;
    }

    public void R(String str) {
        if (str == null) {
            str = null;
        } else {
            if (!y()) {
                throw new a("Query string can only be set for a generic URI!");
            }
            if (d() == null) {
                throw new a("Query string cannot be set when path is null!");
            }
            if (!E(str)) {
                throw new a("Query string contains invalid character!");
            }
        }
        this.f28810g = str;
    }

    public void S(String str) {
        if (str == null) {
            throw new a("Cannot set scheme from null string!");
        }
        if (!t(str)) {
            throw new a("The scheme is not conformant.");
        }
        this.f28804a = str.toLowerCase(Locale.ENGLISH);
    }

    public void T(String str) {
        if (str == null) {
            this.f28805b = null;
            return;
        }
        if (this.f28806c == null) {
            throw new a("Userinfo cannot be set when host is null!");
        }
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = str.charAt(i10);
            if (charAt == '%') {
                int i11 = i10 + 2;
                if (i11 >= length || !z(str.charAt(i10 + 1)) || !z(str.charAt(i11))) {
                    throw new a("Userinfo contains invalid escape sequence!");
                }
            } else if (!F(charAt)) {
                throw new a("Userinfo contains invalid character:" + charAt);
            }
        }
        this.f28805b = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x00b0, code lost:
    
        if (r8.f28809f.length() > 0) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(r rVar) {
        int lastIndexOf;
        if (this.f28809f.length() == 0 && this.f28804a == null && this.f28806c == null && this.f28808e == null) {
            this.f28804a = rVar.h();
            this.f28805b = rVar.j();
            this.f28806c = rVar.c();
            this.f28807d = rVar.e();
            this.f28808e = rVar.g();
            this.f28809f = rVar.d();
            if (this.f28810g == null) {
                this.f28810g = rVar.f();
                if (this.f28811h == null) {
                    this.f28811h = rVar.b();
                    return;
                }
                return;
            }
            return;
        }
        if (this.f28804a == null) {
            this.f28804a = rVar.h();
            if (this.f28806c == null && this.f28808e == null) {
                this.f28805b = rVar.j();
                this.f28806c = rVar.c();
                this.f28807d = rVar.e();
                this.f28808e = rVar.g();
                int length = this.f28809f.length();
                String str = o2.f23978c;
                if (length <= 0 || !this.f28809f.startsWith(o2.f23978c)) {
                    String d10 = rVar.d();
                    if (d10 != null && d10.length() > 0) {
                        int lastIndexOf2 = d10.lastIndexOf(47);
                        if (lastIndexOf2 != -1) {
                            str = d10.substring(0, lastIndexOf2 + 1);
                        }
                        str = "";
                    }
                    String concat = str.concat(this.f28809f);
                    while (true) {
                        int indexOf = concat.indexOf("/./");
                        if (indexOf == -1) {
                            break;
                        } else {
                            concat = concat.substring(0, indexOf + 1).concat(concat.substring(indexOf + 3));
                        }
                    }
                    if (concat.endsWith("/.")) {
                        concat = concat.substring(0, concat.length() - 1);
                    }
                    int i10 = 1;
                    while (true) {
                        int indexOf2 = concat.indexOf("/../", i10);
                        if (indexOf2 <= 0) {
                            break;
                        }
                        String substring = concat.substring(0, concat.indexOf("/../"));
                        int lastIndexOf3 = substring.lastIndexOf(47);
                        if (lastIndexOf3 == -1 || substring.substring(lastIndexOf3).equals("..")) {
                            i10 = indexOf2 + 4;
                        } else {
                            concat = concat.substring(0, lastIndexOf3 + 1).concat(concat.substring(indexOf2 + 4));
                            i10 = lastIndexOf3;
                        }
                    }
                    if (concat.endsWith("/..") && (lastIndexOf = concat.substring(0, concat.length() - 3).lastIndexOf(47)) != -1) {
                        concat = concat.substring(0, lastIndexOf + 1);
                    }
                    this.f28809f = concat;
                }
            }
        }
    }

    public String b() {
        return this.f28811h;
    }

    public String c() {
        return this.f28806c;
    }

    public String d() {
        return this.f28809f;
    }

    public int e() {
        return this.f28807d;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        String str7 = this.f28804a;
        if (!(str7 == null && rVar.f28804a == null) && (str7 == null || (str = rVar.f28804a) == null || !str7.equals(str))) {
            return false;
        }
        String str8 = this.f28805b;
        if (!(str8 == null && rVar.f28805b == null) && (str8 == null || (str2 = rVar.f28805b) == null || !str8.equals(str2))) {
            return false;
        }
        String str9 = this.f28806c;
        if ((!(str9 == null && rVar.f28806c == null) && (str9 == null || (str3 = rVar.f28806c) == null || !str9.equals(str3))) || this.f28807d != rVar.f28807d) {
            return false;
        }
        String str10 = this.f28809f;
        if (!(str10 == null && rVar.f28809f == null) && (str10 == null || (str4 = rVar.f28809f) == null || !str10.equals(str4))) {
            return false;
        }
        String str11 = this.f28810g;
        if (!(str11 == null && rVar.f28810g == null) && (str11 == null || (str5 = rVar.f28810g) == null || !str11.equals(str5))) {
            return false;
        }
        String str12 = this.f28811h;
        if (str12 == null && rVar.f28811h == null) {
            return true;
        }
        return (str12 == null || (str6 = rVar.f28811h) == null || !str12.equals(str6)) ? false : true;
    }

    public String f() {
        return this.f28810g;
    }

    public String g() {
        return this.f28808e;
    }

    public String h() {
        return this.f28804a;
    }

    public String i() {
        StringBuffer stringBuffer = new StringBuffer();
        if (this.f28806c != null || this.f28808e != null) {
            stringBuffer.append("//");
            if (this.f28806c != null) {
                String str = this.f28805b;
                if (str != null) {
                    stringBuffer.append(str);
                    stringBuffer.append('@');
                }
                stringBuffer.append(this.f28806c);
                if (this.f28807d != -1) {
                    stringBuffer.append(':');
                    stringBuffer.append(this.f28807d);
                }
            } else {
                stringBuffer.append(this.f28808e);
            }
        }
        String str2 = this.f28809f;
        if (str2 != null) {
            stringBuffer.append(str2);
        }
        if (this.f28810g != null) {
            stringBuffer.append('?');
            stringBuffer.append(this.f28810g);
        }
        if (this.f28811h != null) {
            stringBuffer.append('#');
            stringBuffer.append(this.f28811h);
        }
        return stringBuffer.toString();
    }

    public String j() {
        return this.f28805b;
    }

    public boolean q() {
        return this.f28804a != null;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        String str = this.f28804a;
        if (str != null) {
            stringBuffer.append(str);
            stringBuffer.append(':');
        }
        stringBuffer.append(i());
        return stringBuffer.toString();
    }

    public boolean y() {
        return this.f28806c != null;
    }

    public r(r rVar, String str, boolean z10) {
        this.f28804a = null;
        this.f28805b = null;
        this.f28806c = null;
        this.f28807d = -1;
        this.f28808e = null;
        this.f28809f = null;
        this.f28810g = null;
        this.f28811h = null;
        m(rVar, str, z10);
    }

    public r(String str) {
        this((r) null, str);
    }

    public r(String str, String str2, String str3, int i10, String str4, String str5, String str6) {
        this.f28804a = null;
        this.f28805b = null;
        this.f28806c = null;
        this.f28807d = -1;
        this.f28808e = null;
        this.f28809f = null;
        this.f28810g = null;
        this.f28811h = null;
        if (str == null || str.trim().length() == 0) {
            throw new a("Scheme is required!");
        }
        if (str3 == null) {
            if (str2 != null) {
                throw new a("Userinfo may not be specified if host is not specified!");
            }
            if (i10 != -1) {
                throw new a("Port may not be specified if host is not specified!");
            }
        }
        if (str4 != null) {
            if (str4.indexOf(63) != -1 && str5 != null) {
                throw new a("Query string cannot be specified in path and query string!");
            }
            if (str4.indexOf(35) != -1 && str6 != null) {
                throw new a("Fragment cannot be specified in both the path and fragment!");
            }
        }
        S(str);
        O(str3);
        Q(i10);
        T(str2);
        P(str4);
        R(str5);
        N(str6);
    }

    public r(String str, String str2, String str3, String str4, String str5) {
        this(str, null, str2, -1, str3, str4, str5);
    }

    public r(String str, boolean z10) {
        this(null, str, z10);
    }
}
