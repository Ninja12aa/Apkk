package org.apache.commons.lang;

import java.math.BigDecimal;
import java.math.BigInteger;

/* loaded from: classes3.dex */
public final class NumberUtils {
    public static int compare(double d10, double d11) {
        if (d10 < d11) {
            return -1;
        }
        if (d10 > d11) {
            return 1;
        }
        long doubleToLongBits = Double.doubleToLongBits(d10);
        long doubleToLongBits2 = Double.doubleToLongBits(d11);
        if (doubleToLongBits == doubleToLongBits2) {
            return 0;
        }
        return doubleToLongBits < doubleToLongBits2 ? -1 : 1;
    }

    public static BigDecimal createBigDecimal(String str) {
        return new BigDecimal(str);
    }

    public static BigInteger createBigInteger(String str) {
        return new BigInteger(str);
    }

    public static Double createDouble(String str) {
        return Double.valueOf(str);
    }

    public static Float createFloat(String str) {
        return Float.valueOf(str);
    }

    public static Integer createInteger(String str) {
        return Integer.decode(str);
    }

    public static Long createLong(String str) {
        return Long.valueOf(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ef, code lost:
    
        if (r1 == 'l') goto L59;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Number createNumber(String str) {
        String substring;
        String str2;
        String str3 = null;
        if (str == null) {
            return null;
        }
        if (str.length() == 0) {
            throw new NumberFormatException("\"\" is not a valid number.");
        }
        boolean z10 = false;
        if (str.length() == 1 && !Character.isDigit(str.charAt(0))) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(str);
            stringBuffer.append(" is not a valid number.");
            throw new NumberFormatException(stringBuffer.toString());
        }
        if (str.startsWith("--")) {
            return null;
        }
        if (str.startsWith("0x") || str.startsWith("-0x")) {
            return createInteger(str);
        }
        char charAt = str.charAt(str.length() - 1);
        int indexOf = str.indexOf(46);
        int indexOf2 = str.indexOf(101) + str.indexOf(69);
        int i10 = indexOf2 + 1;
        if (indexOf > -1) {
            if (i10 <= -1) {
                str2 = str.substring(indexOf + 1);
            } else {
                if (i10 < indexOf) {
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append(str);
                    stringBuffer2.append(" is not a valid number.");
                    throw new NumberFormatException(stringBuffer2.toString());
                }
                str2 = str.substring(indexOf + 1, i10);
            }
            substring = str.substring(0, indexOf);
        } else {
            substring = i10 > -1 ? str.substring(0, i10) : str;
            str2 = null;
        }
        if (Character.isDigit(charAt)) {
            if (i10 > -1 && i10 < str.length() - 1) {
                str3 = str.substring(indexOf2 + 2, str.length());
            }
            if (str2 == null && str3 == null) {
                try {
                    try {
                        return createInteger(str);
                    } catch (NumberFormatException unused) {
                        return createBigInteger(str);
                    }
                } catch (NumberFormatException unused2) {
                    return createLong(str);
                }
            }
            if (isAllZeros(substring) && isAllZeros(str3)) {
                z10 = true;
            }
            try {
                Float createFloat = createFloat(str);
                if (!createFloat.isInfinite()) {
                    if (createFloat.floatValue() != 0.0f || z10) {
                        return createFloat;
                    }
                }
            } catch (NumberFormatException unused3) {
            }
            try {
                Double createDouble = createDouble(str);
                if (!createDouble.isInfinite()) {
                    if (createDouble.doubleValue() != 0.0d || z10) {
                        return createDouble;
                    }
                }
            } catch (NumberFormatException unused4) {
            }
            return createBigDecimal(str);
        }
        if (i10 > -1 && i10 < str.length() - 1) {
            str3 = str.substring(indexOf2 + 2, str.length() - 1);
        }
        String substring2 = str.substring(0, str.length() - 1);
        boolean z11 = isAllZeros(substring) && isAllZeros(str3);
        if (charAt != 'D') {
            if (charAt != 'F') {
                if (charAt != 'L') {
                    if (charAt != 'd') {
                        if (charAt != 'f') {
                        }
                    }
                }
                if (str2 == null && str3 == null && ((substring2.charAt(0) == '-' && isDigits(substring2.substring(1))) || isDigits(substring2))) {
                    try {
                        return createLong(substring2);
                    } catch (NumberFormatException unused5) {
                        return createBigInteger(substring2);
                    }
                }
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append(str);
                stringBuffer3.append(" is not a valid number.");
                throw new NumberFormatException(stringBuffer3.toString());
            }
            try {
                Float createFloat2 = createFloat(substring2);
                if (!createFloat2.isInfinite()) {
                    if (createFloat2.floatValue() != 0.0f || z11) {
                        return createFloat2;
                    }
                }
            } catch (NumberFormatException unused6) {
            }
        }
        try {
            Double createDouble2 = createDouble(substring2);
            if (!createDouble2.isInfinite()) {
                if (createDouble2.floatValue() != 0.0d || z11) {
                    return createDouble2;
                }
            }
        } catch (NumberFormatException unused7) {
        }
        try {
            return createBigDecimal(substring2);
        } catch (NumberFormatException unused8) {
            StringBuffer stringBuffer4 = new StringBuffer();
            stringBuffer4.append(str);
            stringBuffer4.append(" is not a valid number.");
            throw new NumberFormatException(stringBuffer4.toString());
        }
    }

    private static boolean isAllZeros(String str) {
        if (str == null) {
            return true;
        }
        for (int length = str.length() - 1; length >= 0; length--) {
            if (str.charAt(length) != '0') {
                return false;
            }
        }
        return str.length() > 0;
    }

    public static boolean isDigits(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        for (int i10 = 0; i10 < str.length(); i10++) {
            if (!Character.isDigit(str.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x00c2, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0061, code lost:
    
        if (r3 >= r0.length) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0063, code lost:
    
        r0 = r0[r3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0065, code lost:
    
        if (r0 < '0') goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0067, code lost:
    
        if (r0 > '9') goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0069, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x006a, code lost:
    
        if (r0 == 'e') goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x006c, code lost:
    
        if (r0 != 'E') goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x006f, code lost:
    
        if (r11 != false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0073, code lost:
    
        if (r0 == 'd') goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0077, code lost:
    
        if (r0 == 'D') goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0079, code lost:
    
        if (r0 == 'f') goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x007b, code lost:
    
        if (r0 != r7) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x007d, code lost:
    
        return r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0080, code lost:
    
        if (r0 == 'l') goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0084, code lost:
    
        if (r0 != 'L') goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0087, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0088, code lost:
    
        if (r12 == false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x008a, code lost:
    
        if (r13 != false) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x008c, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x008e, code lost:
    
        if (r11 != false) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0090, code lost:
    
        if (r12 == false) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0092, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x00ac, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean isNumber(String str) {
        if (StringUtils.isEmpty(str)) {
            return false;
        }
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        boolean z10 = true;
        int i10 = charArray[0] == '-' ? 1 : 0;
        int i11 = i10 + 1;
        char c10 = 'F';
        if (length > i11 && charArray[i10] == '0' && charArray[i11] == 'x') {
            int i12 = i10 + 2;
            if (i12 == length) {
                return false;
            }
            while (i12 < charArray.length) {
                char c11 = charArray[i12];
                if ((c11 < '0' || c11 > '9') && ((c11 < 'a' || c11 > 'f') && (c11 < 'A' || c11 > 'F'))) {
                    return false;
                }
                i12++;
            }
            return true;
        }
        int i13 = length - 1;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        while (true) {
            if (i10 < i13 || (i10 < length && z11 && !z12)) {
                char c12 = charArray[i10];
                if (c12 >= '0' && c12 <= '9') {
                    z11 = false;
                    z12 = true;
                } else if (c12 == '.') {
                    if (z14 || z13) {
                        break;
                    }
                    z14 = true;
                } else if (c12 != 'e' && c12 != 'E') {
                    if (c12 != '+' && c12 != '-') {
                        return false;
                    }
                    z11 = false;
                    z12 = false;
                } else {
                    if (z13 || !z12) {
                        return false;
                    }
                    z11 = true;
                    z13 = true;
                }
                i10++;
                z10 = true;
                c10 = 'F';
            }
        }
    }

    public static int maximum(int i10, int i11, int i12) {
        if (i11 > i10) {
            i10 = i11;
        }
        return i12 > i10 ? i12 : i10;
    }

    public static int minimum(int i10, int i11, int i12) {
        if (i11 < i10) {
            i10 = i11;
        }
        return i12 < i10 ? i12 : i10;
    }

    public static int stringToInt(String str) {
        return stringToInt(str, 0);
    }

    public static int compare(float f10, float f11) {
        if (f10 < f11) {
            return -1;
        }
        if (f10 > f11) {
            return 1;
        }
        int floatToIntBits = Float.floatToIntBits(f10);
        int floatToIntBits2 = Float.floatToIntBits(f11);
        if (floatToIntBits == floatToIntBits2) {
            return 0;
        }
        return floatToIntBits < floatToIntBits2 ? -1 : 1;
    }

    public static long maximum(long j10, long j11, long j12) {
        if (j11 > j10) {
            j10 = j11;
        }
        return j12 > j10 ? j12 : j10;
    }

    public static long minimum(long j10, long j11, long j12) {
        if (j11 < j10) {
            j10 = j11;
        }
        return j12 < j10 ? j12 : j10;
    }

    public static int stringToInt(String str, int i10) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return i10;
        }
    }
}
