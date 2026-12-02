package O2;

import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.x0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0384x0 {
    public static int a(float[] fArr, int[] iArr, byte[] bArr) {
        Arrays.fill(bArr, (byte) 0);
        int i6 = Integer.MAX_VALUE;
        for (int i7 = 0; i7 < 6; i7++) {
            int ceil = (int) Math.ceil(fArr[i7]);
            iArr[i7] = ceil;
            if (i6 > ceil) {
                Arrays.fill(bArr, (byte) 0);
                i6 = ceil;
            }
            if (i6 == ceil) {
                bArr[i7] = (byte) (bArr[i7] + 1);
            }
        }
        return i6;
    }

    public static void b(char c6) {
        String hexString = Integer.toHexString(c6);
        throw new IllegalArgumentException("Illegal character: " + c6 + " (0x" + ("0000".substring(0, 4 - hexString.length()) + hexString) + ')');
    }

    public static boolean c(char c6) {
        if (c6 >= '0' && c6 <= '9') {
            return true;
        }
        return false;
    }

    public static boolean d(char c6) {
        if (c6 >= 128 && c6 <= 255) {
            return true;
        }
        return false;
    }

    public static boolean e(char c6) {
        if (c6 != '\r' && c6 != '*' && c6 != '>' && c6 != ' ') {
            if (c6 < '0' || c6 > '9') {
                if (c6 < 'A' || c6 > 'Z') {
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0193, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01a9, code lost:
    
        return 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01b3, code lost:
    
        return 3;
     */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01f0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x016c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int f(CharSequence charSequence, int i6, int i7) {
        float[] fArr;
        int i8;
        if (i6 >= charSequence.length()) {
            return i7;
        }
        float f2 = 2.0f;
        int i9 = 5;
        float f6 = 1.0f;
        int i10 = 2;
        if (i7 == 0) {
            fArr = new float[]{0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.25f};
        } else {
            fArr = new float[6];
            fArr[0] = 1.0f;
            fArr[1] = 2.0f;
            fArr[2] = 2.0f;
            fArr[3] = 2.0f;
            fArr[4] = 2.0f;
            fArr[5] = 2.25f;
            fArr[i7] = 0.0f;
        }
        int i11 = 0;
        while (true) {
            int i12 = i6 + i11;
            if (i12 == charSequence.length()) {
                byte[] bArr = new byte[6];
                int[] iArr = new int[6];
                int a6 = a(fArr, iArr, bArr);
                int i13 = 0;
                for (int i14 = 0; i14 < 6; i14++) {
                    i13 += bArr[i14];
                }
                if (iArr[0] != a6) {
                    if (i13 == 1 && bArr[i9] > 0) {
                        return i9;
                    }
                    if (i13 != 1 || bArr[4] <= 0) {
                        if (i13 == 1 && bArr[i10] > 0) {
                            return i10;
                        }
                        if (i13 != 1 || bArr[3] <= 0) {
                            break;
                        }
                    }
                }
            } else {
                char charAt = charSequence.charAt(i12);
                i11++;
                if (c(charAt)) {
                    fArr[0] = fArr[0] + 0.5f;
                } else if (d(charAt)) {
                    float ceil = (float) Math.ceil(fArr[0]);
                    fArr[0] = ceil;
                    fArr[0] = ceil + f2;
                } else {
                    float ceil2 = (float) Math.ceil(fArr[0]);
                    fArr[0] = ceil2;
                    fArr[0] = ceil2 + f6;
                }
                int i15 = i9;
                float f7 = f6;
                if (charAt != ' ' && (charAt < '0' || charAt > '9')) {
                    i8 = i10;
                    if (charAt < 'A' || charAt > 'Z') {
                        if (d(charAt)) {
                            fArr[1] = fArr[1] + 2.6666667f;
                        } else {
                            fArr[1] = fArr[1] + 1.3333334f;
                        }
                        if (charAt == ' ' && ((charAt < '0' || charAt > '9') && (charAt < 'a' || charAt > 'z'))) {
                            if (d(charAt)) {
                                fArr[i8] = fArr[i8] + 2.6666667f;
                            } else {
                                fArr[i8] = fArr[i8] + 1.3333334f;
                            }
                        } else {
                            fArr[i8] = fArr[i8] + 0.6666667f;
                        }
                        if (!e(charAt)) {
                            fArr[3] = fArr[3] + 0.6666667f;
                        } else if (d(charAt)) {
                            fArr[3] = fArr[3] + 4.3333335f;
                        } else {
                            fArr[3] = fArr[3] + 3.3333333f;
                        }
                        if (charAt < ' ' && charAt <= '^') {
                            fArr[4] = fArr[4] + 0.75f;
                        } else if (!d(charAt)) {
                            fArr[4] = fArr[4] + 4.25f;
                        } else {
                            fArr[4] = fArr[4] + 3.25f;
                        }
                        fArr[i15] = fArr[i15] + f7;
                        if (i11 < 4) {
                            int[] iArr2 = new int[6];
                            byte[] bArr2 = new byte[6];
                            a(fArr, iArr2, bArr2);
                            int i16 = 0;
                            for (int i17 = 0; i17 < 6; i17++) {
                                i16 += bArr2[i17];
                            }
                            int i18 = iArr2[0];
                            int i19 = iArr2[i15];
                            if (i18 < i19 && i18 < iArr2[1] && i18 < iArr2[i8] && i18 < iArr2[3] && i18 < iArr2[4]) {
                                break;
                            }
                            if (i19 >= i18) {
                                byte b6 = bArr2[1];
                                byte b7 = bArr2[i8];
                                byte b8 = bArr2[3];
                                byte b9 = bArr2[4];
                                if (b6 + b7 + b8 + b9 != 0) {
                                    if (i16 == 1 && b9 > 0) {
                                        break;
                                    }
                                    if (i16 == 1 && b7 > 0) {
                                        return i8;
                                    }
                                    if (i16 == 1 && b8 > 0) {
                                        break;
                                    }
                                    int i20 = iArr2[1];
                                    int i21 = i20 + 1;
                                    if (i21 < i18 && i21 < i19 && i21 < iArr2[4] && i21 < iArr2[i8]) {
                                        int i22 = iArr2[3];
                                        if (i20 < i22) {
                                            break;
                                        }
                                        if (i20 == i22) {
                                            for (int i23 = i6 + i11 + 1; i23 < charSequence.length(); i23++) {
                                                char charAt2 = charSequence.charAt(i23);
                                                if (charAt2 == '\r' || charAt2 == '*' || charAt2 == '>') {
                                                    return 3;
                                                }
                                                if (!e(charAt2)) {
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    return i15;
                                }
                            } else {
                                return i15;
                            }
                        }
                        i9 = i15;
                        f6 = f7;
                        i10 = i8;
                        f2 = 2.0f;
                    }
                } else {
                    i8 = i10;
                }
                fArr[1] = fArr[1] + 0.6666667f;
                if (charAt == ' ') {
                }
                fArr[i8] = fArr[i8] + 0.6666667f;
                if (!e(charAt)) {
                }
                if (charAt < ' ') {
                }
                if (!d(charAt)) {
                }
                fArr[i15] = fArr[i15] + f7;
                if (i11 < 4) {
                }
                i9 = i15;
                f6 = f7;
                i10 = i8;
                f2 = 2.0f;
            }
        }
        return 1;
    }
}
