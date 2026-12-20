package HTTPClient;

import com.google.api.client.http.HttpStatusCodes;
import java.util.BitSet;
import java.util.Hashtable;
import java.util.StringTokenizer;
import java.util.Vector;
import org.apache.commons.io.IOUtils;

/* loaded from: classes.dex */
public abstract class b1 {

    /* renamed from: a, reason: collision with root package name */
    private static final BitSet f54a;

    /* renamed from: b, reason: collision with root package name */
    private static final BitSet f55b;

    /* renamed from: c, reason: collision with root package name */
    private static final Object f56c;

    /* renamed from: d, reason: collision with root package name */
    private static final Object f57d;

    static {
        BitSet bitSet = new BitSet(128);
        f54a = bitSet;
        f55b = new BitSet(128);
        f56c = new Object();
        f57d = new Object();
        bitSet.set(40);
        bitSet.set(41);
        bitSet.set(60);
        bitSet.set(62);
        bitSet.set(64);
        bitSet.set(44);
        bitSet.set(59);
        bitSet.set(58);
        bitSet.set(92);
        bitSet.set(34);
        bitSet.set(47);
        bitSet.set(91);
        bitSet.set(93);
        bitSet.set(63);
        bitSet.set(61);
        bitSet.set(123);
        bitSet.set(125);
        bitSet.set(32);
        bitSet.set(9);
        for (int i10 = 32; i10 < 127; i10++) {
            f55b.set(i10);
        }
        f55b.xor(f54a);
    }

    public static final String a(Vector vector) {
        StringBuffer stringBuffer = new StringBuffer(HttpStatusCodes.STATUS_CODE_OK);
        int size = vector.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((u) vector.elementAt(i10)).a(stringBuffer);
            stringBuffer.append(", ");
        }
        stringBuffer.setLength(stringBuffer.length() - 2);
        return stringBuffer.toString();
    }

    static final int[] b(byte[] bArr) {
        int[] iArr = {0, 1, 0, 1, 0, 1};
        int i10 = 0;
        while (i10 < bArr.length) {
            int i11 = i10 + 1;
            int i12 = i11;
            while (i12 < bArr.length && bArr[i10] != bArr[i12]) {
                i12++;
            }
            if (i12 < bArr.length) {
                int i13 = i12 - i10;
                int i14 = iArr[1];
                if (i13 > i14) {
                    iArr[4] = iArr[2];
                    iArr[5] = iArr[3];
                    iArr[2] = iArr[0];
                    iArr[3] = i14;
                    iArr[0] = i10;
                    iArr[1] = i13;
                } else {
                    int i15 = iArr[3];
                    if (i13 > i15) {
                        iArr[4] = iArr[2];
                        iArr[5] = i15;
                        iArr[2] = i10;
                        iArr[3] = i13;
                    } else if (i13 > i15) {
                        iArr[4] = i10;
                        iArr[5] = i13;
                    }
                }
            }
            i10 = i11;
        }
        iArr[1] = iArr[1] + iArr[0];
        iArr[3] = iArr[3] + iArr[2];
        iArr[5] = iArr[5] + iArr[4];
        return iArr;
    }

    public static final String c(String str) {
        int i10;
        if (str.indexOf(92) == -1) {
            return str;
        }
        char[] charArray = str.toCharArray();
        int i11 = 0;
        for (int i12 = 0; i12 < charArray.length; i12++) {
            if (charArray[i12] == '\\' && (i10 = i12 + 1) < charArray.length) {
                System.arraycopy(charArray, i10, charArray, i12, (charArray.length - i12) - 1);
                i11++;
            }
        }
        return new String(charArray, 0, charArray.length - i11);
    }

    static final int d(char[] cArr, int i10) {
        int length = cArr.length;
        while (i10 < length && !Character.isWhitespace(cArr[i10])) {
            i10++;
        }
        return i10;
    }

    static final int e(byte[] bArr, int[] iArr, byte[] bArr2, int i10, int i11) {
        int i12 = iArr[0];
        int i13 = iArr[1];
        int i14 = i13 - i12;
        int i15 = iArr[2];
        int i16 = iArr[3];
        int i17 = i16 - i15;
        int i18 = iArr[4];
        int i19 = iArr[5];
        int i20 = i19 - i18;
        loop0: while (bArr.length + i10 <= i11) {
            if (bArr[i13] == bArr2[i10 + i13]) {
                if (bArr[i12] == bArr2[i10 + i12]) {
                    for (int i21 = 0; i21 < bArr.length; i21++) {
                        if (bArr[i21] == bArr2[i10 + i21]) {
                        }
                    }
                    break loop0;
                }
                i10 += i14;
            } else {
                i10 = bArr[i16] == bArr2[i10 + i16] ? i10 + i17 : bArr[i19] == bArr2[i10 + i19] ? i10 + i20 : i10 + 1;
            }
        }
        if (bArr.length + i10 > i11) {
            return -1;
        }
        return i10;
    }

    public static final u f(Vector vector, String str) {
        int indexOf = vector.indexOf(new u(str));
        if (indexOf == -1) {
            return null;
        }
        return (u) vector.elementAt(indexOf);
    }

    static final Hashtable g(Hashtable hashtable, Object obj) {
        Hashtable hashtable2;
        synchronized (hashtable) {
            try {
                hashtable2 = (Hashtable) hashtable.get(obj);
                if (hashtable2 == null) {
                    hashtable2 = new Hashtable();
                    hashtable.put(obj, hashtable2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return hashtable2;
    }

    public static final String h(String str, String str2) {
        h0[] c10 = ((u) l(str2).firstElement()).c();
        for (int i10 = 0; i10 < c10.length; i10++) {
            if (c10[i10].a().equalsIgnoreCase(str)) {
                return c10[i10].b();
            }
        }
        return null;
    }

    public static final String i(String str) {
        int length = str.length();
        int indexOf = str.indexOf(35);
        if (indexOf != -1) {
            length = indexOf;
        }
        int indexOf2 = str.indexOf(63);
        if (indexOf2 != -1 && indexOf2 < length) {
            length = indexOf2;
        }
        int indexOf3 = str.indexOf(59);
        if (indexOf3 != -1 && indexOf3 < length) {
            length = indexOf3;
        }
        return str.substring(0, length);
    }

    public static final boolean j(String str, String str2) {
        if (str == null) {
            return false;
        }
        return l(str).contains(new u(str2));
    }

    static final boolean k(String str) {
        int length = str.length();
        int i10 = 0;
        while (i10 < length && f55b.get(str.charAt(i10))) {
            i10++;
        }
        return i10 < length;
    }

    public static final Vector l(String str) {
        return m(str, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004f, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0136, code lost:
    
        throw new HTTPClient.i0("Bad header format: '" + r20 + "'\nEmpty parameter name at position " + r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0139, code lost:
    
        r8 = r6;
        r6 = r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Vector m(String str, boolean z10) {
        String str2;
        char c10;
        int i10;
        String str3;
        if (str == null) {
            return null;
        }
        char[] charArray = str.toCharArray();
        Vector vector = new Vector();
        int length = charArray.length;
        int i11 = 1;
        int[] iArr = new int[1];
        int i12 = 0;
        int i13 = -1;
        boolean z11 = true;
        int i14 = 0;
        loop0: while (true) {
            char c11 = ',';
            if (!z11) {
                i13 = w(charArray, i14);
                if (i13 == length) {
                    break;
                }
                if (charArray[i13] != ',') {
                    throw new i0("Bad header format: '" + str + "'\nExpected \",\" at position " + i13);
                }
            }
            i14 = w(charArray, i13 + i11);
            if (i14 == length) {
                break;
            }
            char c12 = charArray[i14];
            if (c12 == ',') {
                i13 = i14;
            } else {
                char c13 = '=';
                if (c12 == '=' || c12 == ';' || c12 == '\"') {
                    break;
                }
                int i15 = i14 + 1;
                while (i15 < length && !Character.isWhitespace(charArray[i15])) {
                    char c14 = charArray[i15];
                    if (c14 == '=' || c14 == ',' || c14 == ';') {
                        break;
                    }
                    i15++;
                }
                String str4 = new String(charArray, i14, i15 - i14);
                int w10 = w(charArray, i15);
                if (w10 >= length || charArray[w10] != '=') {
                    str2 = null;
                } else {
                    iArr[i12] = w10 + 1;
                    str2 = n(charArray, iArr, str, z10);
                    w10 = iArr[i12];
                }
                h0[] h0VarArr = new h0[i12];
                while (true) {
                    int w11 = w(charArray, w10);
                    if (w11 == length || charArray[w11] != ';') {
                        break;
                    }
                    w10 = w(charArray, w11 + 1);
                    if (w10 == length || (c10 = charArray[w10]) == c11) {
                        break;
                    }
                    if (c10 != ';') {
                        if (c10 == c13 || c10 == '\"') {
                            break loop0;
                        }
                        int i16 = w10 + 1;
                        while (i16 < length && !Character.isWhitespace(charArray[i16])) {
                            char c15 = charArray[i16];
                            if (c15 == c13 || c15 == c11 || c15 == ';') {
                                break;
                            }
                            i16++;
                        }
                        String str5 = new String(charArray, w10, i16 - w10);
                        int w12 = w(charArray, i16);
                        if (w12 >= length || charArray[w12] != c13) {
                            i10 = w12;
                            str3 = null;
                        } else {
                            iArr[0] = w12 + 1;
                            str3 = n(charArray, iArr, str, z10);
                            i10 = iArr[0];
                        }
                        h0VarArr = u(h0VarArr, h0VarArr.length + 1);
                        h0VarArr[h0VarArr.length - 1] = new h0(str5, str3);
                        w10 = i10;
                        c13 = '=';
                        c11 = ',';
                    }
                    vector.addElement(new u(str4, str2, h0VarArr));
                    i13 = w10;
                    i14 = r8;
                    i11 = 1;
                    i12 = 0;
                }
                int i17 = w10;
                vector.addElement(new u(str4, str2, h0VarArr));
                i13 = w10;
                i14 = i17;
                i11 = 1;
                i12 = 0;
            }
            z11 = false;
        }
        throw new i0("Bad header format: '" + str + "'\nEmpty element name at position " + i14);
    }

    private static String n(char[] cArr, int[] iArr, String str, boolean z10) {
        int i10;
        String str2;
        int i11 = iArr[0];
        int length = cArr.length;
        int w10 = w(cArr, i11);
        if (w10 >= length || cArr[w10] != '\"') {
            i10 = w10;
            while (i10 < length && !Character.isWhitespace(cArr[i10])) {
                char c10 = cArr[i10];
                if (c10 == ',' || c10 == ';') {
                    break;
                }
                i10++;
            }
            str2 = new String(cArr, w10, i10 - w10);
        } else {
            int i12 = w10 + 1;
            char[] cArr2 = null;
            int i13 = i12;
            int i14 = i13;
            int i15 = 0;
            while (i13 < length) {
                char c11 = cArr[i13];
                if (c11 == '\"') {
                    break;
                }
                if (c11 == '\\') {
                    if (z10) {
                        if (cArr2 == null) {
                            cArr2 = new char[cArr.length];
                        }
                        int i16 = i13 - i14;
                        System.arraycopy(cArr, i14, cArr2, i15, i16);
                        i15 += i16;
                        i13++;
                        i14 = i13;
                    } else {
                        i13++;
                    }
                }
                i13++;
            }
            if (i13 == length) {
                throw new i0("Bad header format: '" + str + "'\nClosing <\"> for quoted-string starting at position " + w10 + " not found");
            }
            if (cArr2 != null) {
                int i17 = i13 - i14;
                System.arraycopy(cArr, i14, cArr2, i15, i17);
                str2 = new String(cArr2, 0, i15 + i17);
            } else {
                str2 = new String(cArr, i12, i13 - i12);
            }
            i10 = i13 + 1;
        }
        iArr[0] = i10;
        return str2;
    }

    public static final String o(String str, String str2) {
        char[] charArray = str2.toCharArray();
        int i10 = 0;
        while (i10 < charArray.length && str.indexOf(charArray[i10]) == -1) {
            i10++;
        }
        if (i10 == charArray.length) {
            return str;
        }
        int length = str.length();
        char[] cArr = new char[length * 2];
        str.getChars(0, length, cArr, 0);
        int i11 = 0;
        while (i11 < length) {
            if (str2.indexOf(cArr[i11], 0) != -1) {
                if (length == cArr.length) {
                    cArr = q(cArr, str.length() + length);
                }
                int i12 = i11 + 1;
                System.arraycopy(cArr, i11, cArr, i12, length - i11);
                length++;
                cArr[i11] = IOUtils.DIR_SEPARATOR_WINDOWS;
                i11 = i12;
            }
            i11++;
        }
        return new String(cArr, 0, length);
    }

    static final byte[] p(byte[] bArr, int i10) {
        byte[] bArr2 = new byte[i10];
        if (bArr.length < i10) {
            i10 = bArr.length;
        }
        System.arraycopy(bArr, 0, bArr2, 0, i10);
        return bArr2;
    }

    static final char[] q(char[] cArr, int i10) {
        char[] cArr2 = new char[i10];
        if (cArr.length < i10) {
            i10 = cArr.length;
        }
        System.arraycopy(cArr, 0, cArr2, 0, i10);
        return cArr2;
    }

    static final int[] r(int[] iArr, int i10) {
        int[] iArr2 = new int[i10];
        if (iArr.length < i10) {
            i10 = iArr.length;
        }
        System.arraycopy(iArr, 0, iArr2, 0, i10);
        return iArr2;
    }

    static final c[] s(c[] cVarArr, int i10) {
        c[] cVarArr2 = new c[i10];
        if (cVarArr.length < i10) {
            i10 = cVarArr.length;
        }
        System.arraycopy(cVarArr, 0, cVarArr2, 0, i10);
        return cVarArr2;
    }

    static final l[] t(l[] lVarArr, int i10) {
        l[] lVarArr2 = new l[i10];
        if (lVarArr.length < i10) {
            i10 = lVarArr.length;
        }
        System.arraycopy(lVarArr, 0, lVarArr2, 0, i10);
        return lVarArr2;
    }

    static final h0[] u(h0[] h0VarArr, int i10) {
        h0[] h0VarArr2 = new h0[i10];
        if (h0VarArr.length < i10) {
            i10 = h0VarArr.length;
        }
        System.arraycopy(h0VarArr, 0, h0VarArr2, 0, i10);
        return h0VarArr2;
    }

    static final String[] v(String[] strArr, int i10) {
        String[] strArr2 = new String[i10];
        if (strArr.length < i10) {
            i10 = strArr.length;
        }
        System.arraycopy(strArr, 0, strArr2, 0, i10);
        return strArr2;
    }

    static final int w(char[] cArr, int i10) {
        int length = cArr.length;
        while (i10 < length && Character.isWhitespace(cArr[i10])) {
            i10++;
        }
        return i10;
    }

    static final int x(char[] cArr, int i10) {
        int length = cArr.length;
        while (i10 < length && f55b.get(cArr[i10])) {
            i10++;
        }
        return i10;
    }

    static String[] y(String str) {
        if (str == null) {
            return new String[0];
        }
        StringTokenizer stringTokenizer = new StringTokenizer(str, "|");
        int countTokens = stringTokenizer.countTokens();
        String[] strArr = new String[countTokens];
        for (int i10 = 0; i10 < countTokens; i10++) {
            strArr[i10] = stringTokenizer.nextToken().trim();
        }
        return strArr;
    }
}
