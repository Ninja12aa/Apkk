package hc;

import com.fasterxml.jackson.core.base.GeneratorBase;
import com.google.common.primitives.SignedBytes;
import com.google.common.primitives.UnsignedBytes;
import com.medallia.digital.mobilesdk.j3;
import java.util.Arrays;

/* loaded from: classes3.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    private static final byte[] f28812a;

    static {
        byte[] bArr = new byte[65536];
        f28812a = bArr;
        Arrays.fill(bArr, 1, 9, (byte) 17);
        bArr[9] = 35;
        bArr[10] = 3;
        Arrays.fill(bArr, 11, 13, (byte) 17);
        bArr[13] = 3;
        Arrays.fill(bArr, 14, 32, (byte) 17);
        bArr[32] = 35;
        Arrays.fill(bArr, 33, 38, (byte) 33);
        bArr[38] = 1;
        Arrays.fill(bArr, 39, 45, (byte) 33);
        Arrays.fill(bArr, 45, 47, (byte) -87);
        bArr[47] = 33;
        Arrays.fill(bArr, 48, 58, (byte) -87);
        bArr[58] = 45;
        bArr[59] = 33;
        bArr[60] = 1;
        Arrays.fill(bArr, 61, 65, (byte) 33);
        Arrays.fill(bArr, 65, 91, (byte) -19);
        Arrays.fill(bArr, 91, 93, (byte) 33);
        bArr[93] = 1;
        bArr[94] = 33;
        bArr[95] = -19;
        bArr[96] = 33;
        Arrays.fill(bArr, 97, 123, (byte) -19);
        Arrays.fill(bArr, 123, j3.f23712d, (byte) 33);
        Arrays.fill(bArr, j3.f23712d, 133, (byte) 17);
        bArr[133] = 35;
        Arrays.fill(bArr, 134, 160, (byte) 17);
        Arrays.fill(bArr, 160, 183, (byte) 33);
        bArr[183] = -87;
        Arrays.fill(bArr, 184, 192, (byte) 33);
        Arrays.fill(bArr, 192, 215, (byte) -19);
        bArr[215] = 33;
        Arrays.fill(bArr, 216, 247, (byte) -19);
        bArr[247] = 33;
        Arrays.fill(bArr, 248, 768, (byte) -19);
        Arrays.fill(bArr, 768, 880, (byte) -87);
        Arrays.fill(bArr, 880, 894, (byte) -19);
        bArr[894] = 33;
        Arrays.fill(bArr, 895, 8192, (byte) -19);
        Arrays.fill(bArr, 8192, 8204, (byte) 33);
        Arrays.fill(bArr, 8204, 8206, (byte) -19);
        Arrays.fill(bArr, 8206, 8232, (byte) 33);
        bArr[8232] = 35;
        Arrays.fill(bArr, 8233, 8255, (byte) 33);
        Arrays.fill(bArr, 8255, 8257, (byte) -87);
        Arrays.fill(bArr, 8257, 8304, (byte) 33);
        Arrays.fill(bArr, 8304, 8592, (byte) -19);
        Arrays.fill(bArr, 8592, 11264, (byte) 33);
        Arrays.fill(bArr, 11264, 12272, (byte) -19);
        Arrays.fill(bArr, 12272, 12289, (byte) 33);
        Arrays.fill(bArr, 12289, GeneratorBase.SURR1_FIRST, (byte) -19);
        Arrays.fill(bArr, 57344, 63744, (byte) 33);
        Arrays.fill(bArr, 63744, 64976, (byte) -19);
        Arrays.fill(bArr, 64976, 65008, (byte) 33);
        Arrays.fill(bArr, 65008, 65534, (byte) -19);
    }

    public static boolean a(int i10) {
        return (i10 < 65536 && (f28812a[i10] & 32) != 0) || (65536 <= i10 && i10 <= 1114111);
    }

    public static boolean b(int i10) {
        return (i10 < 65536 && (f28812a[i10] & 48) != 0) || (65536 <= i10 && i10 <= 1114111);
    }

    public static boolean c(int i10) {
        return !j(i10);
    }

    public static boolean d(int i10) {
        return (i10 < 65536 && (f28812a[i10] & UnsignedBytes.MAX_POWER_OF_TWO) != 0) || (65536 <= i10 && i10 < 983040);
    }

    public static boolean e(int i10) {
        return (i10 < 65536 && (f28812a[i10] & SignedBytes.MAX_POWER_OF_TWO) != 0) || (65536 <= i10 && i10 < 983040);
    }

    public static boolean f(int i10) {
        return (i10 < 65536 && (f28812a[i10] & 8) != 0) || (i10 >= 65536 && i10 < 983040);
    }

    public static boolean g(int i10) {
        return 55296 <= i10 && i10 <= 56191;
    }

    public static boolean h(int i10) {
        return (i10 < 65536 && (f28812a[i10] & 4) != 0) || (65536 <= i10 && i10 < 983040);
    }

    public static boolean i(int i10) {
        return i10 < 65536 && (f28812a[i10] & 2) != 0;
    }

    public static boolean j(int i10) {
        if (i10 >= 65536 || (f28812a[i10] & 1) == 0) {
            return 65536 <= i10 && i10 <= 1114111;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x000e, code lost:
    
        if ((r1 & com.google.common.base.Ascii.DLE) == 0) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean k(int i10) {
        if (i10 < 65536) {
            byte b10 = f28812a[i10];
            if ((b10 & 1) != 0) {
            }
        }
        return 65536 <= i10 && i10 <= 1114111;
    }

    public static boolean l(String str) {
        int i10;
        int length = str.length();
        if (length == 0) {
            return false;
        }
        char charAt = str.charAt(0);
        if (!e(charAt)) {
            if (length > 1 && g(charAt)) {
                char charAt2 = str.charAt(1);
                i10 = (u.e(charAt2) && e(u.u(charAt, charAt2))) ? 2 : 1;
            }
            return false;
        }
        while (i10 < length) {
            char charAt3 = str.charAt(i10);
            if (!d(charAt3)) {
                i10++;
                if (i10 < length && g(charAt3)) {
                    char charAt4 = str.charAt(i10);
                    if (u.e(charAt4) && d(u.u(charAt3, charAt4))) {
                    }
                }
                return false;
            }
            i10++;
        }
        return true;
    }

    public static boolean m(String str) {
        int i10;
        int length = str.length();
        if (length == 0) {
            return false;
        }
        char charAt = str.charAt(0);
        if (!h(charAt)) {
            if (length > 1 && g(charAt)) {
                char charAt2 = str.charAt(1);
                i10 = (u.e(charAt2) && h(u.u(charAt, charAt2))) ? 2 : 1;
            }
            return false;
        }
        while (i10 < length) {
            char charAt3 = str.charAt(i10);
            if (!f(charAt3)) {
                i10++;
                if (i10 < length && g(charAt3)) {
                    char charAt4 = str.charAt(i10);
                    if (u.e(charAt4) && f(u.u(charAt3, charAt4))) {
                    }
                }
                return false;
            }
            i10++;
        }
        return true;
    }

    public static boolean n(String str) {
        int length = str.length();
        if (length == 0) {
            return false;
        }
        int i10 = 0;
        while (i10 < length) {
            char charAt = str.charAt(i10);
            if (!f(charAt)) {
                i10++;
                if (i10 < length && g(charAt)) {
                    char charAt2 = str.charAt(i10);
                    if (u.e(charAt2) && f(u.u(charAt, charAt2))) {
                    }
                }
                return false;
            }
            i10++;
        }
        return true;
    }
}
