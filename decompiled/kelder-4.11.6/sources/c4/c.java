package c4;

import com.facebook.appevents.AppEventsConstants;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: c, reason: collision with root package name */
    public static final byte[] f6556c;

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f6554a = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 38, 13, 9, 44, 58, 35, 45, 46, 36, 47, 43, 37, 42, 61, 94, 0, 32, 0, 0, 0};

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f6555b = {59, 60, 62, 64, 91, 92, 93, 95, 96, 126, 33, 13, 9, 44, 58, 10, 45, 46, 36, 47, 34, 124, 42, 40, 41, 63, 123, 125, 39, 0};

    /* renamed from: d, reason: collision with root package name */
    public static final byte[] f6557d = new byte[128];

    /* renamed from: e, reason: collision with root package name */
    public static final Charset f6558e = StandardCharsets.ISO_8859_1;

    static {
        int i5 = 0;
        byte[] bArr = new byte[128];
        f6556c = bArr;
        Arrays.fill(bArr, (byte) -1);
        int i6 = 0;
        while (true) {
            byte[] bArr2 = f6554a;
            if (i6 >= bArr2.length) {
                break;
            }
            byte b2 = bArr2[i6];
            if (b2 > 0) {
                f6556c[b2] = (byte) i6;
            }
            i6++;
        }
        Arrays.fill(f6557d, (byte) -1);
        while (true) {
            byte[] bArr3 = f6555b;
            if (i5 >= bArr3.length) {
                return;
            }
            byte b4 = bArr3[i5];
            if (b4 > 0) {
                f6557d[b4] = (byte) i5;
            }
            i5++;
        }
    }

    public static void a(int i5, int i6, StringBuilder sb, byte[] bArr) {
        if (i5 == 1 && i6 == 0) {
            sb.append((char) 913);
        } else if (i5 % 6 == 0) {
            sb.append((char) 924);
        } else {
            sb.append((char) 901);
        }
        int i7 = 0;
        if (i5 >= 6) {
            char[] cArr = new char[5];
            int i8 = 0;
            while (i5 - i8 >= 6) {
                long j = 0;
                for (int i9 = 0; i9 < 6; i9++) {
                    j = (j << 8) + (bArr[i8 + i9] & 255);
                }
                for (int i10 = 0; i10 < 5; i10++) {
                    cArr[i10] = (char) (j % 900);
                    j /= 900;
                }
                for (int i11 = 4; i11 >= 0; i11--) {
                    sb.append(cArr[i11]);
                }
                i8 += 6;
            }
            i7 = i8;
        }
        while (i7 < i5) {
            sb.append((char) (bArr[i7] & 255));
            i7++;
        }
    }

    public static void b(int i5, int i6, String str, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder((i6 / 3) + 1);
        BigInteger valueOf = BigInteger.valueOf(900L);
        BigInteger valueOf2 = BigInteger.valueOf(0L);
        int i7 = 0;
        while (i7 < i6) {
            sb2.setLength(0);
            int min = Math.min(44, i6 - i7);
            StringBuilder sb3 = new StringBuilder(AppEventsConstants.EVENT_PARAM_VALUE_YES);
            int i8 = i5 + i7;
            sb3.append(str.substring(i8, i8 + min));
            BigInteger bigInteger = new BigInteger(sb3.toString());
            do {
                sb2.append((char) bigInteger.mod(valueOf).intValue());
                bigInteger = bigInteger.divide(valueOf);
            } while (!bigInteger.equals(valueOf2));
            for (int length = sb2.length() - 1; length >= 0; length--) {
                sb.append(sb2.charAt(length));
            }
            i7 += min;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00e4 A[EDGE_INSN: B:21:0x00e4->B:22:0x00e4 BREAK  A[LOOP:0: B:2:0x000e->B:16:0x000e], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x000e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int c(java.lang.String r17, int r18, int r19, java.lang.StringBuilder r20, int r21) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c4.c.c(java.lang.String, int, int, java.lang.StringBuilder, int):int");
    }

    public static boolean d(char c6) {
        if (c6 != ' ') {
            return c6 >= 'a' && c6 <= 'z';
        }
        return true;
    }

    public static boolean e(char c6) {
        if (c6 != ' ') {
            return c6 >= 'A' && c6 <= 'Z';
        }
        return true;
    }
}
