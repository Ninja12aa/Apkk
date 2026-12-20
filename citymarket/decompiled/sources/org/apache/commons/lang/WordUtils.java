package org.apache.commons.lang;

/* loaded from: classes3.dex */
public class WordUtils {
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0040, code lost:
    
        if (r5 != r3.length()) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String abbreviate(String str, int i10, int i11, String str2) {
        if (str == null) {
            return null;
        }
        if (str.length() == 0) {
            return "";
        }
        if (i10 > str.length()) {
            i10 = str.length();
        }
        if (i11 == -1 || i11 > str.length()) {
            i11 = str.length();
        }
        if (i11 < i10) {
            i11 = i10;
        }
        StringBuffer stringBuffer = new StringBuffer();
        int indexOf = StringUtils.indexOf(str, " ", i10);
        if (indexOf == -1) {
            stringBuffer.append(str.substring(0, i11));
        } else {
            stringBuffer.append(indexOf > i11 ? str.substring(0, i11) : str.substring(0, indexOf));
        }
        stringBuffer.append(StringUtils.defaultString(str2));
        return stringBuffer.toString();
    }

    public static String capitalize(String str) {
        return capitalize(str, null);
    }

    public static String capitalizeFully(String str) {
        return capitalizeFully(str, null);
    }

    public static String initials(String str) {
        return initials(str, null);
    }

    private static boolean isDelimiter(char c10, char[] cArr) {
        if (cArr == null) {
            return Character.isWhitespace(c10);
        }
        for (char c11 : cArr) {
            if (c10 == c11) {
                return true;
            }
        }
        return false;
    }

    public static String swapCase(String str) {
        int length;
        if (str == null || (length = str.length()) == 0) {
            return str;
        }
        StringBuffer stringBuffer = new StringBuffer(length);
        boolean z10 = true;
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = str.charAt(i10);
            stringBuffer.append((Character.isUpperCase(charAt) || Character.isTitleCase(charAt)) ? Character.toLowerCase(charAt) : Character.isLowerCase(charAt) ? z10 ? Character.toTitleCase(charAt) : Character.toUpperCase(charAt) : charAt);
            z10 = Character.isWhitespace(charAt);
        }
        return stringBuffer.toString();
    }

    public static String uncapitalize(String str) {
        return uncapitalize(str, null);
    }

    public static String wrap(String str, int i10) {
        return wrap(str, i10, null, false);
    }

    public static String capitalize(String str, char[] cArr) {
        int length = cArr == null ? -1 : cArr.length;
        if (str == null || str.length() == 0 || length == 0) {
            return str;
        }
        int length2 = str.length();
        StringBuffer stringBuffer = new StringBuffer(length2);
        boolean z10 = true;
        for (int i10 = 0; i10 < length2; i10++) {
            char charAt = str.charAt(i10);
            if (isDelimiter(charAt, cArr)) {
                stringBuffer.append(charAt);
                z10 = true;
            } else if (z10) {
                stringBuffer.append(Character.toTitleCase(charAt));
                z10 = false;
            } else {
                stringBuffer.append(charAt);
            }
        }
        return stringBuffer.toString();
    }

    public static String capitalizeFully(String str, char[] cArr) {
        return (str == null || str.length() == 0 || (cArr == null ? -1 : cArr.length) == 0) ? str : capitalize(str.toLowerCase(), cArr);
    }

    public static String initials(String str, char[] cArr) {
        if (str == null || str.length() == 0) {
            return str;
        }
        if (cArr != null && cArr.length == 0) {
            return "";
        }
        int length = str.length();
        char[] cArr2 = new char[(length / 2) + 1];
        int i10 = 0;
        boolean z10 = true;
        for (int i11 = 0; i11 < length; i11++) {
            char charAt = str.charAt(i11);
            if (isDelimiter(charAt, cArr)) {
                z10 = true;
            } else if (z10) {
                cArr2[i10] = charAt;
                i10++;
                z10 = false;
            }
        }
        return new String(cArr2, 0, i10);
    }

    public static String uncapitalize(String str, char[] cArr) {
        int length = cArr == null ? -1 : cArr.length;
        if (str == null || str.length() == 0 || length == 0) {
            return str;
        }
        int length2 = str.length();
        StringBuffer stringBuffer = new StringBuffer(length2);
        boolean z10 = true;
        for (int i10 = 0; i10 < length2; i10++) {
            char charAt = str.charAt(i10);
            if (isDelimiter(charAt, cArr)) {
                stringBuffer.append(charAt);
                z10 = true;
            } else if (z10) {
                stringBuffer.append(Character.toLowerCase(charAt));
                z10 = false;
            } else {
                stringBuffer.append(charAt);
            }
        }
        return stringBuffer.toString();
    }

    public static String wrap(String str, int i10, String str2, boolean z10) {
        if (str == null) {
            return null;
        }
        if (str2 == null) {
            str2 = SystemUtils.LINE_SEPARATOR;
        }
        if (i10 < 1) {
            i10 = 1;
        }
        int length = str.length();
        StringBuffer stringBuffer = new StringBuffer(length + 32);
        int i11 = 0;
        while (length - i11 > i10) {
            if (str.charAt(i11) == ' ') {
                i11++;
            } else {
                int i12 = i10 + i11;
                int lastIndexOf = str.lastIndexOf(32, i12);
                if (lastIndexOf >= i11) {
                    stringBuffer.append(str.substring(i11, lastIndexOf));
                    stringBuffer.append(str2);
                    i11 = lastIndexOf + 1;
                } else {
                    if (z10) {
                        stringBuffer.append(str.substring(i11, i12));
                        stringBuffer.append(str2);
                    } else {
                        int indexOf = str.indexOf(32, i12);
                        if (indexOf >= 0) {
                            stringBuffer.append(str.substring(i11, indexOf));
                            stringBuffer.append(str2);
                            i12 = indexOf + 1;
                        } else {
                            stringBuffer.append(str.substring(i11));
                            i11 = length;
                        }
                    }
                    i11 = i12;
                }
            }
        }
        stringBuffer.append(str.substring(i11));
        return stringBuffer.toString();
    }
}
