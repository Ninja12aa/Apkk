package org.apache.commons.lang;

import org.apache.commons.lang.text.StrBuilder;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public class CharSetUtils {
    public static int count(String str, String str2) {
        if (StringUtils.isEmpty(str) || StringUtils.isEmpty(str2)) {
            return 0;
        }
        return count(str, new String[]{str2});
    }

    public static String delete(String str, String str2) {
        return (StringUtils.isEmpty(str) || StringUtils.isEmpty(str2)) ? str : delete(str, new String[]{str2});
    }

    public static CharSet evaluateSet(String[] strArr) {
        if (strArr == null) {
            return null;
        }
        return new CharSet(strArr);
    }

    public static String keep(String str, String str2) {
        if (str == null) {
            return null;
        }
        return (str.length() == 0 || StringUtils.isEmpty(str2)) ? "" : keep(str, new String[]{str2});
    }

    private static String modify(String str, String[] strArr, boolean z10) {
        CharSet charSet = CharSet.getInstance(strArr);
        StrBuilder strBuilder = new StrBuilder(str.length());
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (charSet.contains(charArray[i10]) == z10) {
                strBuilder.append(charArray[i10]);
            }
        }
        return strBuilder.toString();
    }

    public static String squeeze(String str, String str2) {
        return (StringUtils.isEmpty(str) || StringUtils.isEmpty(str2)) ? str : squeeze(str, new String[]{str2});
    }

    public static String translate(String str, String str2, String str3) {
        char c10;
        if (StringUtils.isEmpty(str)) {
            return str;
        }
        StrBuilder strBuilder = new StrBuilder(str.length());
        char[] charArray = str.toCharArray();
        char[] charArray2 = str3.toCharArray();
        int length = charArray.length;
        int length2 = str3.length() - 1;
        for (int i10 = 0; i10 < length; i10++) {
            int indexOf = str2.indexOf(charArray[i10]);
            if (indexOf != -1) {
                if (indexOf > length2) {
                    indexOf = length2;
                }
                c10 = charArray2[indexOf];
            } else {
                c10 = charArray[i10];
            }
            strBuilder.append(c10);
        }
        return strBuilder.toString();
    }

    public static int count(String str, String[] strArr) {
        if (StringUtils.isEmpty(str) || ArrayUtils.isEmpty(strArr)) {
            return 0;
        }
        CharSet charSet = CharSet.getInstance(strArr);
        int i10 = 0;
        for (char c10 : str.toCharArray()) {
            if (charSet.contains(c10)) {
                i10++;
            }
        }
        return i10;
    }

    public static String delete(String str, String[] strArr) {
        return (StringUtils.isEmpty(str) || ArrayUtils.isEmpty(strArr)) ? str : modify(str, strArr, false);
    }

    public static String keep(String str, String[] strArr) {
        if (str == null) {
            return null;
        }
        return (str.length() == 0 || ArrayUtils.isEmpty(strArr)) ? "" : modify(str, strArr, true);
    }

    public static String squeeze(String str, String[] strArr) {
        if (StringUtils.isEmpty(str) || ArrayUtils.isEmpty(strArr)) {
            return str;
        }
        CharSet charSet = CharSet.getInstance(strArr);
        StrBuilder strBuilder = new StrBuilder(str.length());
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        char c10 = PolyshapeWriter.KEY_SEPERATOR;
        for (int i10 = 0; i10 < length; i10++) {
            char c11 = charArray[i10];
            if (!charSet.contains(c11) || c11 != c10 || i10 == 0) {
                strBuilder.append(c11);
                c10 = c11;
            }
        }
        return strBuilder.toString();
    }
}
