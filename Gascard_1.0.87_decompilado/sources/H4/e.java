package H4;

import com.google.android.libraries.barhopper.RecognitionOptions;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f1428a = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 38, 13, 9, 44, 58, 35, 45, 46, 36, 47, 43, 37, 42, 61, 94, 0, 32, 0, 0, 0};

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f1429b = {59, 60, 62, 64, 91, 92, 93, 95, 96, 126, 33, 13, 9, 44, 58, 10, 45, 46, 36, 47, 34, 124, 42, 40, 41, 63, 123, 125, 39, 0};

    /* renamed from: c, reason: collision with root package name */
    public static final byte[] f1430c;

    /* renamed from: d, reason: collision with root package name */
    public static final byte[] f1431d;

    /* renamed from: e, reason: collision with root package name */
    public static final Charset f1432e;

    static {
        byte[] bArr = new byte[RecognitionOptions.ITF];
        f1430c = bArr;
        f1431d = new byte[RecognitionOptions.ITF];
        f1432e = StandardCharsets.ISO_8859_1;
        Arrays.fill(bArr, (byte) -1);
        int i6 = 0;
        int i7 = 0;
        while (true) {
            byte[] bArr2 = f1428a;
            if (i7 >= bArr2.length) {
                break;
            }
            byte b6 = bArr2[i7];
            if (b6 > 0) {
                f1430c[b6] = (byte) i7;
            }
            i7++;
        }
        Arrays.fill(f1431d, (byte) -1);
        while (true) {
            byte[] bArr3 = f1429b;
            if (i6 < bArr3.length) {
                byte b7 = bArr3[i6];
                if (b7 > 0) {
                    f1431d[b7] = (byte) i6;
                }
                i6++;
            } else {
                return;
            }
        }
    }

    public static void a(byte[] bArr, int i6, int i7, StringBuilder sb) {
        if (i6 == 1 && i7 == 0) {
            sb.append((char) 913);
        } else if (i6 % 6 == 0) {
            sb.append((char) 924);
        } else {
            sb.append((char) 901);
        }
        int i8 = 0;
        if (i6 >= 6) {
            char[] cArr = new char[5];
            int i9 = 0;
            while (i6 - i9 >= 6) {
                long j = 0;
                for (int i10 = 0; i10 < 6; i10++) {
                    j = (j << 8) + (bArr[i9 + i10] & 255);
                }
                for (int i11 = 0; i11 < 5; i11++) {
                    cArr[i11] = (char) (j % 900);
                    j /= 900;
                }
                for (int i12 = 4; i12 >= 0; i12--) {
                    sb.append(cArr[i12]);
                }
                i9 += 6;
            }
            i8 = i9;
        }
        while (i8 < i6) {
            sb.append((char) (bArr[i8] & 255));
            i8++;
        }
    }

    public static void b(int i6, int i7, String str, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder((i7 / 3) + 1);
        BigInteger valueOf = BigInteger.valueOf(900L);
        BigInteger valueOf2 = BigInteger.valueOf(0L);
        int i8 = 0;
        while (i8 < i7) {
            sb2.setLength(0);
            int min = Math.min(44, i7 - i8);
            StringBuilder sb3 = new StringBuilder("1");
            int i9 = i6 + i8;
            sb3.append(str.substring(i9, i9 + min));
            BigInteger bigInteger = new BigInteger(sb3.toString());
            do {
                sb2.append((char) bigInteger.mod(valueOf).intValue());
                bigInteger = bigInteger.divide(valueOf);
            } while (!bigInteger.equals(valueOf2));
            for (int length = sb2.length() - 1; length >= 0; length--) {
                sb.append(sb2.charAt(length));
            }
            i8 += min;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00e6 A[EDGE_INSN: B:21:0x00e6->B:22:0x00e6 BREAK  A[LOOP:0: B:2:0x000e->B:16:0x000e], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x000e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int c(String str, int i6, int i7, StringBuilder sb, int i8) {
        char charAt;
        StringBuilder sb2 = new StringBuilder(i7);
        int i9 = i8;
        int i10 = 0;
        while (true) {
            int i11 = i6 + i10;
            char charAt2 = str.charAt(i11);
            byte[] bArr = f1430c;
            byte[] bArr2 = f1431d;
            if (i9 != 0) {
                if (i9 != 1) {
                    if (i9 != 2) {
                        if (bArr2[charAt2] != -1) {
                            sb2.append((char) bArr2[charAt2]);
                        } else {
                            sb2.append((char) 29);
                            i9 = 0;
                        }
                    } else {
                        byte b6 = bArr[charAt2];
                        if (b6 != -1) {
                            sb2.append((char) b6);
                        } else if (e(charAt2)) {
                            sb2.append((char) 28);
                            i9 = 0;
                        } else if (d(charAt2)) {
                            sb2.append((char) 27);
                            i9 = 1;
                        } else {
                            int i12 = i11 + 1;
                            if (i12 < i7 && bArr2[str.charAt(i12)] != -1) {
                                sb2.append((char) 25);
                                i9 = 3;
                            } else {
                                sb2.append((char) 29);
                                sb2.append((char) bArr2[charAt2]);
                            }
                        }
                    }
                } else if (d(charAt2)) {
                    if (charAt2 == ' ') {
                        sb2.append((char) 26);
                    } else {
                        sb2.append((char) (charAt2 - 'a'));
                    }
                } else if (e(charAt2)) {
                    sb2.append((char) 27);
                    sb2.append((char) (charAt2 - 'A'));
                } else if (bArr[charAt2] != -1) {
                    sb2.append((char) 28);
                    i9 = 2;
                } else {
                    sb2.append((char) 29);
                    sb2.append((char) bArr2[charAt2]);
                }
                i10++;
                if (i10 < i7) {
                    break;
                }
            } else {
                if (e(charAt2)) {
                    if (charAt2 == ' ') {
                        sb2.append((char) 26);
                    } else {
                        sb2.append((char) (charAt2 - 'A'));
                    }
                } else if (d(charAt2)) {
                    sb2.append((char) 27);
                    i9 = 1;
                } else if (bArr[charAt2] != -1) {
                    sb2.append((char) 28);
                    i9 = 2;
                } else {
                    sb2.append((char) 29);
                    sb2.append((char) bArr2[charAt2]);
                }
                i10++;
                if (i10 < i7) {
                }
            }
        }
        int length = sb2.length();
        char c6 = 0;
        for (int i13 = 0; i13 < length; i13++) {
            if (i13 % 2 != 0) {
                charAt = (char) (sb2.charAt(i13) + (c6 * 30));
                sb.append(charAt);
            } else {
                charAt = sb2.charAt(i13);
            }
            c6 = charAt;
        }
        if (length % 2 != 0) {
            sb.append((char) ((c6 * 30) + 29));
        }
        return i9;
    }

    public static boolean d(char c6) {
        if (c6 != ' ') {
            if (c6 < 'a' || c6 > 'z') {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean e(char c6) {
        if (c6 != ' ') {
            if (c6 < 'A' || c6 > 'Z') {
                return false;
            }
            return true;
        }
        return true;
    }
}
