package wb;

import com.fasterxml.jackson.core.JsonFactory;
import com.google.common.base.Ascii;
import java.io.File;
import java.io.UnsupportedEncodingException;
import org.apache.commons.io.IOUtils;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private static boolean[] f35504a = new boolean[128];

    /* renamed from: b, reason: collision with root package name */
    private static char[] f35505b = new char[128];

    /* renamed from: c, reason: collision with root package name */
    private static char[] f35506c = new char[128];

    /* renamed from: d, reason: collision with root package name */
    private static char[] f35507d = {PolyshapeWriter.KEY_POINT, PolyshapeWriter.KEY_LINE, PolyshapeWriter.KEY_POLYGON, PolyshapeWriter.KEY_MULTIPOINT, PolyshapeWriter.KEY_CIRCLE, PolyshapeWriter.KEY_BOX, '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            f35504a[i10] = true;
            char[] cArr = f35505b;
            char[] cArr2 = f35507d;
            cArr[i10] = cArr2[i10 >> 4];
            f35506c[i10] = cArr2[i10 & 15];
        }
        f35504a[127] = true;
        f35505b[127] = '7';
        f35506c[127] = 'F';
        char[] cArr3 = {PolyshapeWriter.KEY_SEPERATOR, '<', '>', '#', '%', JsonFactory.DEFAULT_QUOTE_CHAR, '{', '}', '|', IOUtils.DIR_SEPARATOR_WINDOWS, '^', '~', '[', ']', '`'};
        for (int i11 = 0; i11 < 15; i11++) {
            char c10 = cArr3[i11];
            f35504a[c10] = true;
            char[] cArr4 = f35505b;
            char[] cArr5 = f35507d;
            cArr4[c10] = cArr5[c10 >> 4];
            f35506c[c10] = cArr5[c10 & 15];
        }
    }

    public static String a(String str) {
        char c10;
        char charAt;
        char c11;
        char upperCase;
        if (str == null) {
            return null;
        }
        String replace = str.replace(File.separatorChar, '/');
        int length = replace.length();
        StringBuffer stringBuffer = new StringBuffer(length * 3);
        stringBuffer.append("file://");
        if (length >= 2 && replace.charAt(1) == ':' && (upperCase = Character.toUpperCase(replace.charAt(0))) >= 'A' && upperCase <= 'Z') {
            stringBuffer.append('/');
        }
        int i10 = 0;
        while (i10 < length && (charAt = replace.charAt(i10)) < 128) {
            if (f35504a[charAt]) {
                stringBuffer.append('%');
                stringBuffer.append(f35505b[charAt]);
                c11 = f35506c[charAt];
            } else {
                c11 = charAt;
            }
            stringBuffer.append(c11);
            i10++;
        }
        if (i10 < length) {
            try {
                for (byte b10 : replace.substring(i10).getBytes("UTF-8")) {
                    if (b10 < 0) {
                        int i11 = b10 + Ascii.NUL;
                        stringBuffer.append('%');
                        stringBuffer.append(f35507d[i11 >> 4]);
                        c10 = f35507d[i11 & 15];
                    } else if (f35504a[b10]) {
                        stringBuffer.append('%');
                        stringBuffer.append(f35505b[b10]);
                        c10 = f35506c[b10];
                    } else {
                        c10 = (char) b10;
                    }
                    stringBuffer.append(c10);
                }
            } catch (UnsupportedEncodingException unused) {
                return replace;
            }
        }
        return stringBuffer.toString();
    }
}
