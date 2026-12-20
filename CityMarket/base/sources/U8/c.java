package U8;

import V8.e;
import android.util.Log;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.net.ssl.SSLException;

/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f8341a = Pattern.compile("^(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)(\\.(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)){3}$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f8342b;

    static {
        String[] strArr = {"ac", "co", "com", "ed", "edu", "go", "gouv", "gov", "info", "lg", "ne", "net", "or", "org"};
        f8342b = strArr;
        Arrays.sort(strArr);
    }

    /* JADX WARN: Code duplicated, block: B:174:0x0311  */
    /* JADX WARN: Code duplicated, block: B:177:0x031e  */
    /* JADX WARN: Code duplicated, block: B:179:0x0329  */
    /* JADX WARN: Code duplicated, block: B:182:0x0331  */
    /* JADX WARN: Code duplicated, block: B:184:0x0337  */
    /* JADX WARN: Code duplicated, block: B:189:0x0344  */
    /* JADX WARN: Code duplicated, block: B:191:0x034a  */
    /* JADX WARN: Code duplicated, block: B:194:0x0351  */
    /* JADX WARN: Code duplicated, block: B:195:0x0353  */
    /* JADX WARN: Code duplicated, block: B:252:0x035e A[EDGE_INSN: B:252:0x035e->B:199:0x035e BREAK  A[LOOP:10: B:155:0x02b2->B:258:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x035c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:? A[LOOP:10: B:155:0x02b2->B:258:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x0339 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x034c A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    public static final void a(String str, X509Certificate x509Certificate) throws SSLException {
        String[] strArr;
        Collection<List<?>> subjectAlternativeNames;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        String str2;
        char[] cArr;
        char c10;
        int i15;
        char c11;
        b bVar = new b(x509Certificate.getSubjectX500Principal());
        bVar.f8336c = 0;
        bVar.f8337d = 0;
        bVar.f8338e = 0;
        bVar.f8339f = 0;
        String str3 = bVar.f8334a;
        bVar.f8340g = str3.toCharArray();
        List listEmptyList = Collections.emptyList();
        String strC = bVar.c();
        if (strC != null) {
            while (true) {
                int i16 = bVar.f8336c;
                int i17 = bVar.f8335b;
                if (i16 >= i17) {
                    break;
                }
                char c12 = bVar.f8340g[i16];
                char c13 = '\\';
                char c14 = ';';
                if (c12 == '\"') {
                    int i18 = i16 + 1;
                    bVar.f8336c = i18;
                    bVar.f8337d = i18;
                    bVar.f8338e = i18;
                    while (true) {
                        int i19 = bVar.f8336c;
                        if (i19 == i17) {
                            throw new IllegalStateException("Unexpected end of DN: ".concat(str3));
                        }
                        char[] cArr2 = bVar.f8340g;
                        char c15 = cArr2[i19];
                        if (c15 == '\"') {
                            bVar.f8336c = i19 + 1;
                            while (true) {
                                int i20 = bVar.f8336c;
                                if (i20 >= i17 || bVar.f8340g[i20] != ' ') {
                                    break;
                                } else {
                                    bVar.f8336c = i20 + 1;
                                }
                            }
                            char[] cArr3 = bVar.f8340g;
                            int i21 = bVar.f8337d;
                            str2 = new String(cArr3, i21, bVar.f8338e - i21);
                            break;
                        }
                        if (c15 == '\\') {
                            cArr2[bVar.f8338e] = bVar.b();
                        } else {
                            cArr2[bVar.f8338e] = c15;
                        }
                        bVar.f8336c++;
                        bVar.f8338e++;
                        c14 = ';';
                    }
                } else if (c12 == '#') {
                    if (i16 + 4 >= i17) {
                        throw new IllegalStateException("Unexpected end of DN: ".concat(str3));
                    }
                    bVar.f8337d = i16;
                    bVar.f8336c = i16 + 1;
                    while (true) {
                        int i22 = bVar.f8336c;
                        if (i22 == i17 || (c10 = (cArr = bVar.f8340g)[i22]) == '+' || c10 == ',' || c10 == ';') {
                            bVar.f8338e = i22;
                            break;
                        }
                        if (c10 == ' ') {
                            bVar.f8338e = i22;
                            bVar.f8336c = i22 + 1;
                            while (true) {
                                int i23 = bVar.f8336c;
                                if (i23 >= i17 || bVar.f8340g[i23] != ' ') {
                                    break;
                                } else {
                                    bVar.f8336c = i23 + 1;
                                }
                            }
                        } else {
                            if (c10 >= 'A' && c10 <= 'F') {
                                cArr[i22] = (char) (c10 + ' ');
                            }
                            bVar.f8336c = i22 + 1;
                        }
                    }
                    int i24 = bVar.f8338e;
                    int i25 = bVar.f8337d;
                    int i26 = i24 - i25;
                    if (i26 < 5 || (i26 & 1) == 0) {
                        throw new IllegalStateException("Unexpected end of DN: ".concat(str3));
                    }
                    int i27 = i26 / 2;
                    byte[] bArr = new byte[i27];
                    int i28 = i25 + 1;
                    for (int i29 = 0; i29 < i27; i29++) {
                        bArr[i29] = (byte) bVar.a(i28);
                        i28 += 2;
                    }
                    str2 = new String(bVar.f8340g, bVar.f8337d, i26);
                } else if (c12 == '+' || c12 == ',' || c12 == ';') {
                    str2 = "";
                } else {
                    bVar.f8337d = i16;
                    bVar.f8338e = i16;
                    while (true) {
                        int i30 = bVar.f8336c;
                        if (i30 >= i17) {
                            char[] cArr4 = bVar.f8340g;
                            int i31 = bVar.f8337d;
                            str2 = new String(cArr4, i31, bVar.f8338e - i31);
                            break;
                        }
                        char[] cArr5 = bVar.f8340g;
                        char c16 = cArr5[i30];
                        if (c16 != ' ') {
                            if (c16 != ';') {
                                if (c16 == c13) {
                                    int i32 = bVar.f8338e;
                                    bVar.f8338e = i32 + 1;
                                    cArr5[i32] = bVar.b();
                                    bVar.f8336c++;
                                } else if (c16 != '+' && c16 != ',') {
                                    int i33 = bVar.f8338e;
                                    bVar.f8338e = i33 + 1;
                                    cArr5[i33] = c16;
                                    bVar.f8336c = i30 + 1;
                                }
                                c13 = '\\';
                            }
                            int i34 = bVar.f8337d;
                            str2 = new String(cArr5, i34, bVar.f8338e - i34);
                            break;
                        }
                        int i35 = bVar.f8338e;
                        bVar.f8339f = i35;
                        bVar.f8336c = i30 + 1;
                        bVar.f8338e = i35 + 1;
                        cArr5[i35] = ' ';
                        while (true) {
                            i15 = bVar.f8336c;
                            if (i15 >= i17) {
                                break;
                            }
                            char[] cArr6 = bVar.f8340g;
                            if (cArr6[i15] != ' ') {
                                break;
                            }
                            int i36 = bVar.f8338e;
                            bVar.f8338e = i36 + 1;
                            cArr6[i36] = ' ';
                            bVar.f8336c = i15 + 1;
                        }
                        if (i15 == i17 || (c11 = bVar.f8340g[i15]) == ',' || c11 == '+' || c11 == ';') {
                            char[] cArr7 = bVar.f8340g;
                            int i37 = bVar.f8337d;
                            str2 = new String(cArr7, i37, bVar.f8339f - i37);
                            break;
                        }
                        c13 = '\\';
                    }
                }
                if ("cn".equalsIgnoreCase(strC)) {
                    if (listEmptyList.isEmpty()) {
                        listEmptyList = new ArrayList();
                    }
                    listEmptyList.add(str2);
                }
                int i38 = bVar.f8336c;
                if (i38 >= i17) {
                    break;
                }
                char c17 = bVar.f8340g[i38];
                if (c17 != ',' && c17 != c14 && c17 != '+') {
                    throw new IllegalStateException("Malformed DN: ".concat(str3));
                }
                bVar.f8336c = i38 + 1;
                strC = bVar.c();
                if (strC == null) {
                    throw new IllegalStateException("Malformed DN: ".concat(str3));
                }
            }
        }
        String[] strArr2 = null;
        if (listEmptyList.isEmpty()) {
            strArr = null;
        } else {
            String[] strArr3 = new String[listEmptyList.size()];
            listEmptyList.toArray(strArr3);
            strArr = strArr3;
        }
        LinkedList linkedList = new LinkedList();
        try {
            subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
        } catch (CertificateParsingException e10) {
            Log.e(e.a(""), "Error parsing certificate.", e10);
            subjectAlternativeNames = null;
        }
        if (subjectAlternativeNames != null) {
            for (List<?> list : subjectAlternativeNames) {
                if (((Integer) list.get(0)).intValue() == 2) {
                    linkedList.add((String) list.get(1));
                }
            }
        }
        if (!linkedList.isEmpty()) {
            strArr2 = new String[linkedList.size()];
            linkedList.toArray(strArr2);
        }
        Arrays.toString(strArr);
        Arrays.toString(strArr2);
        LinkedList linkedList2 = new LinkedList();
        if (strArr == null || strArr.length <= 0) {
            i10 = 0;
        } else {
            i10 = 0;
            String str4 = strArr[0];
            if (str4 != null) {
                linkedList2.add(str4);
            }
        }
        if (strArr2 != null) {
            int length = strArr2.length;
            for (int i39 = i10; i39 < length; i39++) {
                String str5 = strArr2[i39];
                if (str5 != null) {
                    linkedList2.add(str5);
                }
            }
        }
        if (linkedList2.isEmpty()) {
            throw new SSLException(android.support.v4.media.session.c.k("Certificate for <", str, "> doesn't contain CN or DNS subjectAlt"));
        }
        StringBuffer stringBuffer = new StringBuffer();
        String lowerCase = str.trim().toLowerCase(Locale.ENGLISH);
        Iterator it = linkedList2.iterator();
        ?? Equals = i10;
        while (it.hasNext()) {
            String lowerCase2 = ((String) it.next()).toLowerCase(Locale.ENGLISH);
            stringBuffer.append(" <");
            stringBuffer.append(lowerCase2);
            stringBuffer.append('>');
            if (it.hasNext()) {
                stringBuffer.append(" OR");
            }
            if (lowerCase2.startsWith("*.") && lowerCase2.indexOf(46, 2) != -1) {
                int length2 = lowerCase2.length();
                if (length2 >= 7 && length2 <= 9) {
                    int i40 = length2 - 3;
                    if (lowerCase2.charAt(i40) == '.') {
                        if (Arrays.binarySearch(f8342b, lowerCase2.substring(2, i40)) < 0) {
                        }
                        if (Equals != 0) {
                            break;
                            break;
                        }
                    }
                    if (!f8341a.matcher(str).matches()) {
                        Equals = lowerCase.endsWith(lowerCase2.substring(1));
                        if (Equals != 0) {
                            i11 = i10;
                            i12 = i11;
                            while (i11 < lowerCase.length()) {
                                if (lowerCase.charAt(i11) == '.') {
                                    i12++;
                                }
                                i11++;
                            }
                            i13 = i10;
                            i14 = i13;
                            while (i13 < lowerCase2.length()) {
                                if (lowerCase2.charAt(i13) == '.') {
                                    i14++;
                                }
                                i13++;
                            }
                            if (i12 == i14) {
                                Equals = 1;
                            } else {
                                Equals = i10;
                            }
                        }
                    }
                    if (Equals != 0) {
                        break;
                        break;
                    }
                } else {
                    if (!f8341a.matcher(str).matches()) {
                        Equals = lowerCase.endsWith(lowerCase2.substring(1));
                        if (Equals != 0) {
                            i11 = i10;
                            i12 = i11;
                            while (i11 < lowerCase.length()) {
                                if (lowerCase.charAt(i11) == '.') {
                                    i12++;
                                }
                                i11++;
                            }
                            i13 = i10;
                            i14 = i13;
                            while (i13 < lowerCase2.length()) {
                                if (lowerCase2.charAt(i13) == '.') {
                                    i14++;
                                }
                                i13++;
                            }
                            if (i12 == i14) {
                                Equals = 1;
                            } else {
                                Equals = i10;
                            }
                        }
                    }
                    if (Equals != 0) {
                        break;
                    }
                }
            }
            Equals = lowerCase.equals(lowerCase2);
            if (Equals != 0) {
                break;
                break;
            }
        }
        if (Equals != 0) {
            return;
        }
        throw new SSLException("hostname in certificate didn't match: <" + str + "> !=" + ((Object) stringBuffer));
    }
}
