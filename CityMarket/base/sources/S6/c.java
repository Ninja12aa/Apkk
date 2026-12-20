package S6;

/* JADX INFO: compiled from: PercentEscaper.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final char[] f7858c = {'+'};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final char[] f7859d = "0123456789ABCDEF".toCharArray();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f7860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean[] f7861b;

    public c(String str, boolean z10) {
        if (str.matches(".*[0-9A-Za-z].*")) {
            throw new IllegalArgumentException("Alphanumeric characters are always 'safe' and should not be explicitly specified");
        }
        if (z10 && str.contains(" ")) {
            throw new IllegalArgumentException("plusForSpace cannot be specified when space is a 'safe' character");
        }
        if (str.contains("%")) {
            throw new IllegalArgumentException("The '%' character cannot be specified as 'safe'");
        }
        this.f7860a = z10;
        char[] charArray = str.toCharArray();
        int iMax = 122;
        for (char c10 : charArray) {
            iMax = Math.max((int) c10, iMax);
        }
        boolean[] zArr = new boolean[iMax + 1];
        for (int i10 = 48; i10 <= 57; i10++) {
            zArr[i10] = true;
        }
        for (int i11 = 65; i11 <= 90; i11++) {
            zArr[i11] = true;
        }
        for (int i12 = 97; i12 <= 122; i12++) {
            zArr[i12] = true;
        }
        for (char c11 : charArray) {
            zArr[c11] = true;
        }
        this.f7861b = zArr;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:55:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:58:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:60:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:62:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:65:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d4  */
    public final String a(String str) {
        int codePoint;
        char[] cArr;
        int i10;
        int i11;
        int i12;
        int i13;
        char cCharAt;
        int i14;
        int i15;
        int length;
        char[] cArr2;
        int length2 = str.length();
        int i16 = 0;
        while (i16 < length2) {
            char cCharAt2 = str.charAt(i16);
            boolean[] zArr = this.f7861b;
            if (cCharAt2 >= zArr.length || !zArr[cCharAt2]) {
                int length3 = str.length();
                char[] cArr3 = d.f7862a.get();
                int i17 = 0;
                int length4 = 0;
                while (i16 < length3) {
                    if (i16 >= length3) {
                        throw new IndexOutOfBoundsException("Index exceeds specified range");
                    }
                    int i18 = i16 + 1;
                    char cCharAt3 = str.charAt(i16);
                    if (cCharAt3 >= 55296 && cCharAt3 <= 57343) {
                        if (cCharAt3 > 56319) {
                            codePoint = cCharAt3;
                            codePoint = cCharAt3;
                            throw new IllegalArgumentException("Unexpected low surrogate character '" + cCharAt3 + "' with value " + ((int) cCharAt3) + " at index " + i16);
                        }
                        if (i18 == length3) {
                            codePoint = -cCharAt3;
                        } else {
                            char cCharAt4 = str.charAt(i18);
                            if (!Character.isLowSurrogate(cCharAt4)) {
                                throw new IllegalArgumentException("Expected low surrogate but got char '" + cCharAt4 + "' with value " + ((int) cCharAt4) + " at index " + i18);
                            }
                            codePoint = Character.toCodePoint(cCharAt3, cCharAt4);
                        }
                    }
                    if (codePoint < 0) {
                        throw new IllegalArgumentException("Trailing high surrogate at end of input");
                    }
                    if (codePoint < zArr.length && zArr[codePoint]) {
                        cArr = null;
                    } else if (codePoint == 32 && this.f7860a) {
                        cArr = f7858c;
                    } else {
                        char[] cArr4 = f7859d;
                        if (codePoint <= 127) {
                            cArr = new char[]{'%', cArr4[codePoint >>> 4], cArr4[codePoint & 15]};
                        } else if (codePoint <= 2047) {
                            cArr = new char[]{'%', cArr4[(codePoint >>> 10) | 12], cArr4[(codePoint >>> 6) & 15], '%', cArr4[(3 & (codePoint >>> 4)) | 8], cArr4[codePoint & 15]};
                            i10 = 1;
                            i11 = 2;
                        } else if (codePoint <= 65535) {
                            cArr = new char[]{'%', 'E', cArr4[codePoint >>> 12], '%', cArr4[((codePoint >>> 10) & 3) | 8], cArr4[(codePoint >>> 6) & 15], '%', cArr4[((codePoint >>> 4) & 3) | 8], cArr4[codePoint & 15]};
                            i11 = 2;
                            i10 = 1;
                        } else {
                            if (codePoint > 1114111) {
                                throw new IllegalArgumentException(Dc.a.k(codePoint, "Invalid unicode character value "));
                            }
                            i10 = 1;
                            cArr = new char[]{'%', 'F', cArr4[(codePoint >>> 18) & 7], '%', cArr4[((codePoint >>> 16) & 3) | 8], cArr4[(codePoint >>> 12) & 15], '%', cArr4[((codePoint >>> 10) & 3) | 8], cArr4[(codePoint >>> 6) & 15], '%', cArr4[((codePoint >>> 4) & 3) | 8], cArr4[codePoint & 15]};
                            i11 = 2;
                        }
                        if (Character.isSupplementaryCodePoint(codePoint)) {
                            i12 = i11;
                        } else {
                            i12 = i10;
                        }
                        i13 = i12 + i16;
                        if (cArr != null) {
                            i14 = i16 - i17;
                            i15 = length4 + i14;
                            length = cArr.length + i15;
                            if (cArr3.length < length) {
                                cArr2 = new char[((length + length3) - i16) + 32];
                                if (length4 > 0) {
                                    System.arraycopy(cArr3, 0, cArr2, 0, length4);
                                }
                                cArr3 = cArr2;
                            }
                            if (i14 > 0) {
                                str.getChars(i17, i16, cArr3, length4);
                                length4 = i15;
                            }
                            if (cArr.length > 0) {
                                System.arraycopy(cArr, 0, cArr3, length4, cArr.length);
                                length4 += cArr.length;
                            }
                            i17 = i13;
                        }
                        i16 = i13;
                        while (i16 < length3) {
                            cCharAt = str.charAt(i16);
                            if (cCharAt >= zArr.length || !zArr[cCharAt]) {
                                break;
                            }
                            i16++;
                        }
                    }
                    i11 = 2;
                    i10 = 1;
                    if (Character.isSupplementaryCodePoint(codePoint)) {
                        i12 = i11;
                    } else {
                        i12 = i10;
                    }
                    i13 = i12 + i16;
                    if (cArr != null) {
                        i14 = i16 - i17;
                        i15 = length4 + i14;
                        length = cArr.length + i15;
                        if (cArr3.length < length) {
                            cArr2 = new char[((length + length3) - i16) + 32];
                            if (length4 > 0) {
                                System.arraycopy(cArr3, 0, cArr2, 0, length4);
                            }
                            cArr3 = cArr2;
                        }
                        if (i14 > 0) {
                            str.getChars(i17, i16, cArr3, length4);
                            length4 = i15;
                        }
                        if (cArr.length > 0) {
                            System.arraycopy(cArr, 0, cArr3, length4, cArr.length);
                            length4 += cArr.length;
                        }
                        i17 = i13;
                    }
                    i16 = i13;
                    while (i16 < length3) {
                        cCharAt = str.charAt(i16);
                        if (cCharAt >= zArr.length) {
                            break;
                        }
                        break;
                        break;
                    }
                }
                int i19 = length3 - i17;
                if (i19 > 0) {
                    int i20 = i19 + length4;
                    if (cArr3.length < i20) {
                        char[] cArr5 = new char[i20];
                        if (length4 > 0) {
                            System.arraycopy(cArr3, 0, cArr5, 0, length4);
                        }
                        cArr3 = cArr5;
                    }
                    str.getChars(i17, length3, cArr3, length4);
                    length4 = i20;
                }
                return new String(cArr3, 0, length4);
            }
            i16++;
        }
        return str;
    }
}
