package org.apache.tika.utils;

import java.util.List;

/* loaded from: classes.dex */
public class StringUtils {
    public static final String EMPTY = "";
    static int PAD_LIMIT = 10000;
    public static final String SPACE = " ";

    public static boolean isBlank(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        int i9 = 0;
        while (i9 < length) {
            int codePointAt = str.codePointAt(i9);
            if (!Character.isWhitespace(codePointAt)) {
                return false;
            }
            i9 += Character.charCount(codePointAt);
        }
        return true;
    }

    public static boolean isEmpty(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    public static String joinWith(String str, List<String> list) {
        if (list.size() == 0) {
            return EMPTY;
        }
        StringBuilder sb = new StringBuilder();
        int i9 = 0;
        for (String str2 : list) {
            int i10 = i9 + 1;
            if (i9 > 0) {
                sb.append(str);
            }
            sb.append(str2);
            i9 = i10;
        }
        return sb.toString();
    }

    public static String leftPad(String str, int i9, String str2) {
        if (str == null) {
            return null;
        }
        if (isEmpty(str2)) {
            str2 = SPACE;
        }
        int length = str2.length();
        int length2 = i9 - str.length();
        if (length2 <= 0) {
            return str;
        }
        if (length == 1 && length2 <= PAD_LIMIT) {
            return leftPad(str, i9, str2.charAt(0));
        }
        if (length2 == length) {
            return str2.concat(str);
        }
        if (length2 < length) {
            return str2.substring(0, length2).concat(str);
        }
        char[] cArr = new char[length2];
        char[] charArray = str2.toCharArray();
        for (int i10 = 0; i10 < length2; i10++) {
            cArr[i10] = charArray[i10 % length];
        }
        return new String(cArr).concat(str);
    }

    public static String repeat(char c3, int i9) {
        if (i9 <= 0) {
            return EMPTY;
        }
        char[] cArr = new char[i9];
        for (int i10 = i9 - 1; i10 >= 0; i10--) {
            cArr[i10] = c3;
        }
        return new String(cArr);
    }

    public static String repeat(String str, int i9) {
        if (str == null) {
            return null;
        }
        if (i9 <= 0) {
            return EMPTY;
        }
        int length = str.length();
        if (i9 == 1 || length == 0) {
            return str;
        }
        if (length == 1 && i9 <= PAD_LIMIT) {
            return repeat(str.charAt(0), i9);
        }
        int i10 = length * i9;
        if (length == 1) {
            return repeat(str.charAt(0), i9);
        }
        if (length != 2) {
            StringBuilder sb = new StringBuilder(i10);
            for (int i11 = 0; i11 < i9; i11++) {
                sb.append(str);
            }
            return sb.toString();
        }
        char charAt = str.charAt(0);
        char charAt2 = str.charAt(1);
        char[] cArr = new char[i10];
        for (int i12 = (i9 * 2) - 2; i12 >= 0; i12 -= 2) {
            cArr[i12] = charAt;
            cArr[i12 + 1] = charAt2;
        }
        return new String(cArr);
    }

    public static String leftPad(String str, int i9, char c3) {
        if (str == null) {
            return null;
        }
        int length = i9 - str.length();
        if (length <= 0) {
            return str;
        }
        if (length > PAD_LIMIT) {
            return leftPad(str, i9, String.valueOf(c3));
        }
        return repeat(c3, length).concat(str);
    }
}
