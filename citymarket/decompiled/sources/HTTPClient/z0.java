package HTTPClient;

import com.fasterxml.jackson.core.base.GeneratorBase;
import com.google.android.gms.location.places.Place;
import java.net.URL;
import java.util.BitSet;
import java.util.Hashtable;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes.dex */
public class z0 {
    public static final BitSet A;
    public static final BitSet B;
    public static final BitSet C;
    public static final BitSet D;
    public static final BitSet E;
    public static final BitSet F;
    public static final BitSet G;
    private static final char[] H;

    /* renamed from: l, reason: collision with root package name */
    protected static final Hashtable f309l;

    /* renamed from: m, reason: collision with root package name */
    protected static final Hashtable f310m;

    /* renamed from: n, reason: collision with root package name */
    protected static final Hashtable f311n;

    /* renamed from: o, reason: collision with root package name */
    protected static final BitSet f312o;

    /* renamed from: p, reason: collision with root package name */
    protected static final BitSet f313p;

    /* renamed from: q, reason: collision with root package name */
    protected static final BitSet f314q;

    /* renamed from: r, reason: collision with root package name */
    protected static final BitSet f315r;

    /* renamed from: s, reason: collision with root package name */
    protected static final BitSet f316s;

    /* renamed from: t, reason: collision with root package name */
    protected static final BitSet f317t;

    /* renamed from: u, reason: collision with root package name */
    protected static final BitSet f318u;

    /* renamed from: v, reason: collision with root package name */
    protected static final BitSet f319v;

    /* renamed from: w, reason: collision with root package name */
    protected static final BitSet f320w;

    /* renamed from: x, reason: collision with root package name */
    protected static final BitSet f321x;

    /* renamed from: y, reason: collision with root package name */
    protected static final BitSet f322y;

    /* renamed from: z, reason: collision with root package name */
    public static final BitSet f323z;

    /* renamed from: a, reason: collision with root package name */
    protected int f324a;

    /* renamed from: b, reason: collision with root package name */
    protected String f325b;

    /* renamed from: c, reason: collision with root package name */
    protected String f326c;

    /* renamed from: d, reason: collision with root package name */
    protected String f327d;

    /* renamed from: e, reason: collision with root package name */
    protected String f328e;

    /* renamed from: f, reason: collision with root package name */
    protected int f329f;

    /* renamed from: g, reason: collision with root package name */
    protected String f330g;

    /* renamed from: h, reason: collision with root package name */
    protected String f331h;

    /* renamed from: i, reason: collision with root package name */
    protected String f332i;

    /* renamed from: j, reason: collision with root package name */
    protected URL f333j;

    /* renamed from: k, reason: collision with root package name */
    private int f334k;

    static {
        Hashtable hashtable = new Hashtable();
        f309l = hashtable;
        Hashtable hashtable2 = new Hashtable();
        f310m = hashtable2;
        Hashtable hashtable3 = new Hashtable();
        f311n = hashtable3;
        hashtable.put("http", new Integer(80));
        hashtable.put("shttp", new Integer(80));
        hashtable.put("http-ng", new Integer(80));
        hashtable.put("coffee", new Integer(80));
        hashtable.put("https", new Integer(443));
        hashtable.put("ftp", new Integer(21));
        hashtable.put("telnet", new Integer(23));
        hashtable.put("nntp", new Integer(119));
        hashtable.put("news", new Integer(119));
        hashtable.put("snews", new Integer(563));
        hashtable.put("hnews", new Integer(80));
        hashtable.put("smtp", new Integer(25));
        hashtable.put("gopher", new Integer(70));
        hashtable.put("wais", new Integer(210));
        hashtable.put("whois", new Integer(43));
        hashtable.put("whois++", new Integer(63));
        hashtable.put("rwhois", new Integer(4321));
        hashtable.put("imap", new Integer(143));
        hashtable.put("pop", new Integer(110));
        hashtable.put("prospero", new Integer(1525));
        hashtable.put("irc", new Integer(194));
        hashtable.put("ldap", new Integer(389));
        hashtable.put("nfs", new Integer(2049));
        hashtable.put("z39.50r", new Integer(210));
        hashtable.put("z39.50s", new Integer(210));
        hashtable.put("vemmi", new Integer(575));
        hashtable.put("videotex", new Integer(516));
        hashtable.put("cmp", new Integer(829));
        Boolean bool = Boolean.TRUE;
        hashtable2.put("http", bool);
        hashtable2.put("https", bool);
        hashtable2.put("shttp", bool);
        hashtable2.put("coffee", bool);
        hashtable2.put("ftp", bool);
        hashtable2.put("file", bool);
        hashtable2.put("nntp", bool);
        hashtable2.put("news", bool);
        hashtable2.put("snews", bool);
        hashtable2.put("hnews", bool);
        hashtable2.put("imap", bool);
        hashtable2.put("wais", bool);
        hashtable2.put("nfs", bool);
        hashtable2.put("sip", bool);
        hashtable2.put("sips", bool);
        hashtable2.put("sipt", bool);
        hashtable2.put("sipu", bool);
        hashtable3.put("ldap", bool);
        hashtable3.put("irc", bool);
        hashtable3.put("gopher", bool);
        hashtable3.put("videotex", bool);
        hashtable3.put("rwhois", bool);
        hashtable3.put("whois++", bool);
        hashtable3.put("smtp", bool);
        hashtable3.put("telnet", bool);
        hashtable3.put("prospero", bool);
        hashtable3.put("pop", bool);
        hashtable3.put("vemmi", bool);
        hashtable3.put("z39.50r", bool);
        hashtable3.put("z39.50s", bool);
        hashtable3.put("stream", bool);
        hashtable3.put("cmp", bool);
        f312o = new BitSet(128);
        for (int i10 = 48; i10 <= 57; i10++) {
            f312o.set(i10);
        }
        for (int i11 = 65; i11 <= 90; i11++) {
            f312o.set(i11);
        }
        for (int i12 = 97; i12 <= 122; i12++) {
            f312o.set(i12);
        }
        BitSet bitSet = new BitSet(128);
        f313p = bitSet;
        bitSet.set(45);
        bitSet.set(95);
        bitSet.set(46);
        bitSet.set(33);
        bitSet.set(126);
        bitSet.set(42);
        bitSet.set(39);
        bitSet.set(40);
        bitSet.set(41);
        BitSet bitSet2 = new BitSet(128);
        f314q = bitSet2;
        bitSet2.set(59);
        bitSet2.set(47);
        bitSet2.set(63);
        bitSet2.set(58);
        bitSet2.set(64);
        bitSet2.set(38);
        bitSet2.set(61);
        bitSet2.set(43);
        bitSet2.set(36);
        bitSet2.set(44);
        BitSet bitSet3 = new BitSet(128);
        f315r = bitSet3;
        BitSet bitSet4 = f312o;
        bitSet3.or(bitSet4);
        bitSet3.or(bitSet);
        BitSet bitSet5 = new BitSet(128);
        f316s = bitSet5;
        bitSet5.or(bitSet3);
        bitSet5.or(bitSet2);
        bitSet5.set(37);
        BitSet bitSet6 = new BitSet(128);
        f317t = bitSet6;
        bitSet6.or(bitSet3);
        bitSet6.set(37);
        bitSet6.set(58);
        bitSet6.set(64);
        bitSet6.set(38);
        bitSet6.set(61);
        bitSet6.set(43);
        bitSet6.set(36);
        bitSet6.set(44);
        BitSet bitSet7 = new BitSet(128);
        f318u = bitSet7;
        bitSet7.or(bitSet3);
        bitSet7.set(37);
        bitSet7.set(59);
        bitSet7.set(58);
        bitSet7.set(38);
        bitSet7.set(61);
        bitSet7.set(43);
        bitSet7.set(36);
        bitSet7.set(44);
        BitSet bitSet8 = new BitSet(128);
        f319v = bitSet8;
        bitSet8.or(bitSet4);
        bitSet8.set(43);
        bitSet8.set(45);
        bitSet8.set(46);
        BitSet bitSet9 = new BitSet(128);
        f321x = bitSet9;
        bitSet9.or(bitSet5);
        BitSet bitSet10 = new BitSet(128);
        f320w = bitSet10;
        bitSet10.or(bitSet4);
        bitSet10.set(45);
        bitSet10.set(46);
        BitSet bitSet11 = new BitSet(128);
        f322y = bitSet11;
        bitSet11.or(bitSet3);
        bitSet11.set(36);
        bitSet11.set(44);
        bitSet11.set(59);
        bitSet11.set(58);
        bitSet11.set(64);
        bitSet11.set(38);
        bitSet11.set(61);
        bitSet11.set(43);
        BitSet bitSet12 = new BitSet(128);
        f323z = bitSet12;
        bitSet12.set(58);
        BitSet bitSet13 = new BitSet(128);
        A = bitSet13;
        bitSet13.set(64);
        BitSet bitSet14 = new BitSet(128);
        B = bitSet14;
        bitSet14.set(58);
        bitSet14.set(47);
        bitSet14.set(63);
        bitSet14.set(35);
        BitSet bitSet15 = new BitSet(128);
        C = bitSet15;
        bitSet15.set(47);
        bitSet15.set(59);
        bitSet15.set(63);
        bitSet15.set(35);
        BitSet bitSet16 = new BitSet(128);
        D = bitSet16;
        bitSet16.set(35);
        BitSet bitSet17 = new BitSet(128);
        E = bitSet17;
        bitSet17.or(bitSet6);
        bitSet17.set(37);
        bitSet17.set(47);
        bitSet17.set(59);
        BitSet bitSet18 = new BitSet(128);
        F = bitSet18;
        bitSet18.or(bitSet5);
        bitSet18.clear(35);
        BitSet bitSet19 = new BitSet(128);
        G = bitSet19;
        bitSet19.or(bitSet5);
        H = new char[]{PolyshapeWriter.KEY_POINT, PolyshapeWriter.KEY_LINE, PolyshapeWriter.KEY_POLYGON, PolyshapeWriter.KEY_MULTIPOINT, PolyshapeWriter.KEY_CIRCLE, PolyshapeWriter.KEY_BOX, '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    }

    public z0(z0 z0Var, String str) {
        String str2;
        char c10;
        char c11;
        char c12;
        char c13;
        this.f329f = -1;
        this.f333j = null;
        this.f334k = -1;
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        int i10 = 0;
        while (i10 < length && Character.isWhitespace(charArray[i10])) {
            i10++;
        }
        while (length > 0 && Character.isWhitespace(charArray[length - 1])) {
            length--;
        }
        if (i10 < length - 3 && charArray[i10 + 3] == ':' && (((c11 = charArray[i10]) == 'u' || c11 == 'U') && (((c12 = charArray[i10 + 1]) == 'r' || c12 == 'R') && ((c13 = charArray[i10 + 2]) == 'i' || c13 == 'I' || c13 == 'l' || c13 == 'L')))) {
            i10 += 4;
        }
        int i11 = i10;
        while (i11 < length && (c10 = charArray[i11]) != ':' && c10 != '/' && c10 != '?' && c10 != '#') {
            i11++;
        }
        if (i11 < length && charArray[i11] == ':') {
            this.f325b = str.substring(i10, i11).trim().toLowerCase();
            i10 = i11 + 1;
        }
        String str3 = this.f325b;
        if (str3 == null) {
            if (z0Var == null) {
                throw new i0("No scheme found");
            }
            str3 = z0Var.f325b;
        }
        int i12 = x(str3) ? 2 : y(str3) ? 1 : 0;
        this.f324a = i12;
        if (i12 == 0) {
            if (z0Var != null && this.f325b == null) {
                throw new i0("Can't resolve relative URI for scheme " + str3);
            }
            String h10 = h(str.substring(i10), f321x, true);
            this.f326c = h10;
            if (h10.length() <= 0 || this.f326c.charAt(0) != '/') {
                return;
            }
            this.f326c = "%2F" + this.f326c.substring(1);
            return;
        }
        int i13 = i10 + 1;
        if (i13 < length && charArray[i10] == '/' && charArray[i13] == '/') {
            int i14 = i10 + 2;
            int i15 = i14;
            while (i15 < length) {
                char c14 = charArray[i15];
                if (c14 == '/' || c14 == '?' || c14 == '#') {
                    break;
                } else {
                    i15++;
                }
            }
            r(str.substring(i14, i15), str3);
            i10 = i15;
        }
        if (this.f324a == 1) {
            String h11 = h(str.substring(i10), f316s, true);
            this.f330g = h11;
            if (h11.length() > 0 && this.f330g.charAt(0) != '/') {
                this.f330g = '/' + this.f330g;
            }
        } else {
            int i16 = i10;
            while (i16 < length) {
                char c15 = charArray[i16];
                if (c15 == '?' || c15 == '#') {
                    break;
                } else {
                    i16++;
                }
            }
            this.f330g = h(str.substring(i10, i16), E, true);
            if (i16 < length && charArray[i16] == '?') {
                int i17 = i16 + 1;
                int i18 = i17;
                while (i18 < length && charArray[i18] != '#') {
                    i18++;
                }
                this.f331h = h(str.substring(i17, i18), F, true);
                i16 = i18;
            }
            if (i16 < length && charArray[i16] == '#') {
                this.f332i = h(str.substring(i16 + 1, length), G, true);
            }
        }
        if (z0Var != null) {
            String str4 = this.f325b;
            if (str4 == null || str4.equals(z0Var.f325b)) {
                this.f325b = z0Var.f325b;
                if (this.f328e != null) {
                    return;
                }
                this.f327d = z0Var.f327d;
                this.f328e = z0Var.f328e;
                this.f329f = z0Var.f329f;
                if (this.f324a == 1) {
                    return;
                }
                if (this.f330g.length() == 0 && this.f331h == null) {
                    this.f330g = z0Var.f330g;
                    this.f331h = z0Var.f331h;
                    return;
                }
                if (this.f330g.length() == 0 || this.f330g.charAt(0) != '/') {
                    String str5 = z0Var.f330g;
                    int lastIndexOf = str5 != null ? str5.lastIndexOf(47) : -1;
                    if (lastIndexOf < 0) {
                        str2 = '/' + this.f330g;
                    } else {
                        str2 = z0Var.f330g.substring(0, lastIndexOf + 1) + this.f330g;
                    }
                    this.f330g = str2;
                    this.f330g = d(this.f330g);
                }
            }
        }
    }

    private static final boolean a(String str, String str2) {
        return (str == null && str2 == null) || !(str == null || str2 == null || (!str.equals(str2) && !w(str, null).equals(w(str2, null))));
    }

    private static final boolean b(String str, String str2) {
        return (str == null && str2 == null) || !(str == null || str2 == null || (!str.equalsIgnoreCase(str2) && !w(str, null).equalsIgnoreCase(w(str2, null))));
    }

    private final void c(StringBuffer stringBuffer, boolean z10, boolean z11, boolean z12) {
        String str = this.f330g;
        if ((str == null || str.length() == 0) && z10) {
            stringBuffer.append('/');
        }
        String str2 = this.f330g;
        if (str2 != null) {
            if (z12) {
                str2 = w(str2, C);
            }
            stringBuffer.append(str2);
        }
        if (this.f331h != null) {
            stringBuffer.append('?');
            String str3 = this.f331h;
            if (z12) {
                str3 = w(str3, D);
            }
            stringBuffer.append(str3);
        }
        if (this.f332i == null || !z11) {
            return;
        }
        stringBuffer.append('#');
        String str4 = this.f332i;
        if (z12) {
            str4 = w(str4, null);
        }
        stringBuffer.append(str4);
    }

    public static String d(String str) {
        int i10;
        int i11;
        int length = str.length();
        int indexOf = str.indexOf("/.");
        if (indexOf == -1) {
            return str;
        }
        if (indexOf != length - 2) {
            int i12 = indexOf + 2;
            if (str.charAt(i12) != '/') {
                if (str.charAt(i12) != '.') {
                    return str;
                }
                if (indexOf != length - 3 && str.charAt(indexOf + 3) != '/') {
                    return str;
                }
            }
        }
        int length2 = str.length();
        char[] cArr = new char[length2];
        str.getChars(0, length2, cArr, 0);
        int i13 = 1;
        int i14 = 0;
        while (i13 < length) {
            if (cArr[i13] == '.') {
                int i15 = i13 - 1;
                if (cArr[i15] == '/') {
                    if (i13 == length - 1) {
                        i11 = i13 + 1;
                    } else {
                        int i16 = i13 + 1;
                        char c10 = cArr[i16];
                        if (c10 == '/') {
                            i13 = i15;
                            i11 = i16;
                        } else if (c10 == '.' && (i13 == length - 2 || cArr[i13 + 2] == '/')) {
                            if (i13 < i14 + 2) {
                                i14 = i13 + 2;
                            } else {
                                int i17 = i13 - 2;
                                while (i17 > i14 && cArr[i17] != '/') {
                                    i17--;
                                }
                                if (cArr[i17] == '/') {
                                    if (i13 == i10) {
                                        i17++;
                                    }
                                    i11 = i13 + 2;
                                    i13 = i17;
                                }
                            }
                        }
                    }
                    System.arraycopy(cArr, i11, cArr, i13, length - i11);
                    length -= i11 - i13;
                }
            }
            i13++;
        }
        return new String(cArr, 0, length);
    }

    private static final int e(char[] cArr, int i10, int i11, char[] cArr2, int i12, BitSet bitSet, boolean z10) {
        if (i11 >= 0) {
            cArr[i10] = (char) i11;
            i10++;
        }
        for (int i13 = 0; i13 < i10; i13++) {
            if ((bitSet == null || !bitSet.get(cArr[i13])) && !z10) {
                cArr2[i12] = cArr[i13];
                i12++;
            } else {
                i12 = g(cArr2, i12, cArr[i13]);
            }
        }
        return i12;
    }

    public static final int f(String str) {
        Integer num = (Integer) f309l.get(str.trim().toLowerCase());
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    private static final int g(char[] cArr, int i10, int i11) {
        cArr[i10] = '%';
        int i12 = i10 + 2;
        char[] cArr2 = H;
        cArr[i10 + 1] = cArr2[(i11 >> 4) & 15];
        int i13 = i10 + 3;
        cArr[i12] = cArr2[i11 & 15];
        return i13;
    }

    public static String h(String str, BitSet bitSet, boolean z10) {
        return new String(i(str.toCharArray(), bitSet, z10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v16 */
    public static char[] i(char[] cArr, BitSet bitSet, boolean z10) {
        int i10;
        int i11;
        int i12;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < cArr.length; i15++) {
            if (!bitSet.get(cArr[i15])) {
                int i16 = i14 + 2;
                if (z10) {
                    char c10 = cArr[i15];
                    if (c10 >= 128) {
                        i16 = i14 + 5;
                    }
                    if (c10 >= 2048) {
                        i16 += 3;
                    }
                    i14 = i16;
                    if ((c10 & 64512) == 55296 && (i12 = i15 + 1) < cArr.length && (cArr[i12] & 64512) == 56320) {
                        i14 -= 6;
                    }
                } else {
                    i14 = i16;
                }
            }
        }
        if (i14 == 0) {
            return cArr;
        }
        char[] cArr2 = new char[cArr.length + i14];
        int i17 = 0;
        while (i13 < cArr.length) {
            char c11 = cArr[i13];
            boolean z11 = bitSet.get(c11);
            char c12 = c11;
            if (z11) {
                cArr2[i17] = c11;
                i17++;
            } else {
                if (z10) {
                    c12 = c11;
                    if (c11 > 127) {
                        if (c11 <= 2047) {
                            i10 = ((c11 >> 6) & 31) | 192;
                        } else {
                            if ((c11 & 64512) == 55296 && (i11 = i13 + 1) < cArr.length) {
                                char c13 = cArr[i11];
                                if ((c13 & 64512) == 56320) {
                                    int i18 = (((c11 & 1023) << 10) | (c13 & 1023)) + 65536;
                                    i17 = g(cArr2, g(cArr2, g(cArr2, g(cArr2, i17, ((i18 >> 18) & 7) | 240), ((i18 >> 12) & 63) | 128), ((i18 >> 6) & 63) | 128), (i18 & 63) | 128);
                                    i13 = i11;
                                }
                            }
                            i17 = g(cArr2, i17, ((c11 >> '\f') & 15) | 224);
                            i10 = ((c11 >> 6) & 63) | 128;
                        }
                        i17 = g(cArr2, i17, i10);
                        c12 = (c11 & '?') | 128;
                    }
                }
                i17 = g(cArr2, i17, c12);
            }
            i13++;
        }
        return cArr2;
    }

    private static final boolean q(String str) {
        if (str.indexOf(58) < 0) {
            return false;
        }
        for (int i10 = 0; i10 < str.length(); i10++) {
            char charAt = str.charAt(i10);
            if ((charAt < '0' || charAt > '9') && charAt != ':') {
                return false;
            }
        }
        return true;
    }

    private void r(String str, String str2) {
        int i10;
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        int i11 = 0;
        int i12 = 0;
        while (i12 < length && charArray[i12] != '@') {
            i12++;
        }
        if (i12 < length && charArray[i12] == '@') {
            this.f327d = h(str.substring(0, i12), f318u, true);
            i11 = i12 + 1;
        }
        if (i11 >= length || charArray[i11] != '[') {
            i10 = i11;
            while (i10 < length && charArray[i10] != ':') {
                i10++;
            }
            this.f328e = h(str.substring(i11, i10), f316s, true);
        } else {
            int i13 = i11;
            while (i13 < length && charArray[i13] != ']') {
                i13++;
            }
            if (i13 == length) {
                throw new i0("No closing ']' found for opening '[' at position " + i11 + " in authority `" + str + "'");
            }
            this.f328e = str.substring(i11 + 1, i13);
            i10 = i13 + 1;
        }
        if (i10 >= length - 1 || charArray[i10] != ':') {
            return;
        }
        int i14 = i10 + 1;
        try {
            int parseInt = Integer.parseInt(v(str.substring(i14, length), null));
            if (parseInt < 0) {
                throw new NumberFormatException();
            }
            if (parseInt == f(str2)) {
                this.f329f = -1;
            } else {
                this.f329f = parseInt;
            }
        } catch (NumberFormatException unused) {
            throw new i0(str.substring(i14, length) + " is an invalid port number");
        }
    }

    private static final boolean s(String str, String str2) {
        char charAt;
        if (str == null && str2 == null) {
            return true;
        }
        if (str == null || str2 == null) {
            return false;
        }
        if (str.equals(str2)) {
            return true;
        }
        int length = str.length();
        int length2 = str2.length();
        int i10 = 0;
        int i11 = 0;
        while (i10 < length && i11 < length2) {
            int i12 = i10;
            while (i12 < length && (charAt = str.charAt(i12)) != '/' && charAt != ';') {
                i12++;
            }
            int i13 = i11;
            while (i13 < length2) {
                char charAt2 = str2.charAt(i13);
                if (charAt2 == '/' || charAt2 == ';') {
                    break;
                }
                i13++;
            }
            if ((i12 == length && i13 < length2) || ((i13 == length2 && i12 < length) || (i12 < length && i13 < length2 && str.charAt(i12) != str2.charAt(i13)))) {
                return false;
            }
            int i14 = i12 - i10;
            if ((!str.regionMatches(i10, str2, i11, i14) || i14 != i13 - i11) && !w(str.substring(i10, i12), null).equals(w(str2.substring(i11, i13), null))) {
                return false;
            }
            i10 = i12 + 1;
            i11 = i13 + 1;
        }
        return i10 == length && i11 == length2;
    }

    private final String t(boolean z10) {
        StringBuffer stringBuffer = new StringBuffer(100);
        String str = this.f325b;
        if (str != null) {
            if (z10) {
                str = w(str, f323z);
            }
            stringBuffer.append(str);
            stringBuffer.append(':');
        }
        String str2 = this.f326c;
        if (str2 != null) {
            if (z10) {
                str2 = w(str2, null);
            }
            stringBuffer.append(str2);
        } else {
            if (this.f327d != null || this.f328e != null || this.f329f != -1) {
                stringBuffer.append("//");
            }
            String str3 = this.f327d;
            if (str3 != null) {
                if (z10) {
                    str3 = w(str3, A);
                }
                stringBuffer.append(str3);
                stringBuffer.append('@');
            }
            String str4 = this.f328e;
            if (str4 != null) {
                if (str4.indexOf(58) < 0) {
                    String str5 = this.f328e;
                    if (z10) {
                        str5 = w(str5, B);
                    }
                    stringBuffer.append(str5);
                } else {
                    stringBuffer.append('[');
                    stringBuffer.append(this.f328e);
                    stringBuffer.append(']');
                }
            }
            if (this.f329f != -1) {
                stringBuffer.append(':');
                stringBuffer.append(this.f329f);
            }
            c(stringBuffer, false, true, z10);
        }
        return stringBuffer.toString();
    }

    public static final String v(String str, BitSet bitSet) {
        char[] cArr;
        char[] cArr2;
        int i10;
        int i11;
        char[] cArr3;
        int i12;
        int i13;
        char c10;
        int i14;
        int i15;
        if (str != null) {
            char c11 = '%';
            if (str.indexOf(37) != -1) {
                char[] charArray = str.toCharArray();
                char[] cArr4 = new char[charArray.length];
                char[] cArr5 = new char[4];
                char c12 = 0;
                int i16 = -1;
                int i17 = 0;
                int i18 = 0;
                int i19 = 0;
                while (i17 < charArray.length) {
                    char c13 = charArray[i17];
                    if (c13 == c11) {
                        int i20 = i17 + 3;
                        try {
                        } catch (NumberFormatException unused) {
                            i10 = charArray[i17];
                        }
                        if (i20 > charArray.length) {
                            throw new NumberFormatException();
                        }
                        int parseInt = Integer.parseInt(str.substring(i17 + 1, i20), 16);
                        if (parseInt < 0) {
                            throw new NumberFormatException();
                        }
                        i17 += 2;
                        i10 = parseInt;
                        int i21 = i10;
                        int i22 = i17;
                        if (i16 <= 0) {
                            i11 = i18;
                            cArr = cArr5;
                            cArr3 = cArr4;
                            int i23 = i21 & 224;
                            if (i23 == 192 || (i21 & 240) == 224 || (i21 & 248) == 240) {
                                int i24 = i23 == 192 ? 2 : (i21 & 240) == 224 ? 3 : 4;
                                cArr[0] = (char) i21;
                                i16 = i24;
                                i11 = 1;
                            } else {
                                if (bitSet == null || !bitSet.get(i21)) {
                                    i12 = i19 + 1;
                                    cArr3[i19] = (char) i21;
                                } else {
                                    i12 = i19 + 1;
                                    cArr3[i19] = charArray[i22];
                                    i22 -= 2;
                                }
                                i19 = i12;
                            }
                        } else if ((i21 & 192) != 128) {
                            i11 = i18;
                            i19 = e(cArr5, i18, i21, cArr4, i19, bitSet, false);
                            cArr = cArr5;
                            cArr3 = cArr4;
                            i16 = -1;
                        } else {
                            i11 = i18;
                            if (i11 == i16 - 1) {
                                char c14 = cArr5[c12];
                                if ((c14 & 224) == 192) {
                                    i14 = (c14 & 31) << 6;
                                } else {
                                    if ((c14 & 240) == 224) {
                                        i13 = (c14 & 15) << 12;
                                        c10 = cArr5[1];
                                    } else {
                                        i13 = ((c14 & 7) << 18) | ((cArr5[1] & '?') << 12);
                                        c10 = cArr5[2];
                                    }
                                    i14 = i13 | ((c10 & '?') << 6);
                                }
                                int i25 = i14 | (i21 & 63);
                                if (bitSet == null || !bitSet.get(i25)) {
                                    cArr = cArr5;
                                    cArr3 = cArr4;
                                    if (i16 < 4) {
                                        i15 = i19 + 1;
                                        cArr3[i19] = (char) i25;
                                    } else {
                                        int i26 = i25 - 65536;
                                        int i27 = i19 + 1;
                                        cArr3[i19] = (char) ((i26 >> 10) | GeneratorBase.SURR1_FIRST);
                                        i19 += 2;
                                        cArr3[i27] = (char) ((i26 & Place.TYPE_SUBLOCALITY_LEVEL_1) | GeneratorBase.SURR2_FIRST);
                                        i16 = -1;
                                    }
                                } else {
                                    cArr = cArr5;
                                    cArr3 = cArr4;
                                    i15 = e(cArr5, i11, i25, cArr4, i19, null, true);
                                }
                                i19 = i15;
                                i16 = -1;
                            } else {
                                cArr = cArr5;
                                cArr3 = cArr4;
                                cArr[i11] = (char) i21;
                                i11++;
                            }
                        }
                        cArr2 = cArr3;
                        i18 = i11;
                        i17 = i22;
                    } else {
                        int i28 = i18;
                        cArr = cArr5;
                        cArr2 = cArr4;
                        if (i16 > 0) {
                            i19 = e(cArr, i28, c13, cArr2, i19, bitSet, false);
                            i18 = i28;
                            i17 = i17;
                            i16 = -1;
                        } else {
                            cArr2[i19] = c13;
                            i19++;
                            i18 = i28;
                        }
                    }
                    i17++;
                    cArr4 = cArr2;
                    cArr5 = cArr;
                    c11 = '%';
                    c12 = 0;
                }
                int i29 = i18;
                char[] cArr6 = cArr5;
                char[] cArr7 = cArr4;
                if (i16 > 0) {
                    i19 = e(cArr6, i29, -1, cArr7, i19, bitSet, false);
                }
                return new String(cArr7, 0, i19);
            }
        }
        return str;
    }

    private static final String w(String str, BitSet bitSet) {
        try {
            return v(str, bitSet);
        } catch (i0 unused) {
            return str;
        }
    }

    public static boolean x(String str) {
        return f310m.containsKey(str.trim().toLowerCase());
    }

    public static boolean y(String str) {
        return f311n.containsKey(str.trim().toLowerCase());
    }

    public boolean equals(Object obj) {
        String str;
        if (obj instanceof z0) {
            z0 z0Var = (z0) obj;
            if (this.f325b.equals(z0Var.f325b)) {
                return (this.f324a == 0 && a(this.f326c, z0Var.f326c)) || (this.f324a == 1 && a(this.f327d, z0Var.f327d) && b(this.f328e, z0Var.f328e) && this.f329f == z0Var.f329f && a(this.f330g, z0Var.f330g)) || (this.f324a == 2 && a(this.f327d, z0Var.f327d) && b(this.f328e, z0Var.f328e) && this.f329f == z0Var.f329f && s(this.f330g, z0Var.f330g) && a(this.f331h, z0Var.f331h) && a(this.f332i, z0Var.f332i));
            }
            return false;
        }
        if (!(obj instanceof URL)) {
            return false;
        }
        URL url = (URL) obj;
        if (this.f327d != null) {
            str = this.f327d + "@" + this.f328e;
        } else {
            str = this.f328e;
        }
        String m10 = m();
        if (!this.f325b.equalsIgnoreCase(url.getProtocol())) {
            return false;
        }
        if ((this.f324a != 0 || !this.f326c.equals(url.getFile())) && (this.f324a != 1 || !b(str, url.getHost()) || ((this.f329f != url.getPort() && url.getPort() != f(this.f325b)) || !a(m10, url.getFile())))) {
            if (this.f324a != 2 || !b(str, url.getHost())) {
                return false;
            }
            if ((this.f329f != url.getPort() && url.getPort() != f(this.f325b)) || !s(m10, url.getFile()) || !a(this.f332i, url.getRef())) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int hashCode;
        if (this.f334k == -1) {
            String str = this.f325b;
            int hashCode2 = str != null ? w(str, null).hashCode() : 0;
            if (this.f324a == 0) {
                String str2 = this.f326c;
                hashCode = (str2 != null ? w(str2, null).hashCode() : 0) * 7;
            } else {
                String str3 = this.f328e;
                int hashCode3 = (str3 != null ? w(str3, null).toLowerCase().hashCode() : 0) * 7;
                String str4 = this.f330g;
                int hashCode4 = hashCode3 + ((str4 != null ? w(str4, null).hashCode() : 0) * 13);
                String str5 = this.f331h;
                hashCode = ((str5 != null ? w(str5, null).hashCode() : 0) * 17) + hashCode4;
            }
            this.f334k = hashCode2 + hashCode;
        }
        return this.f334k;
    }

    public String j() {
        return this.f332i;
    }

    public String k() {
        return this.f328e;
    }

    public String l() {
        return this.f330g;
    }

    public String m() {
        StringBuilder sb2;
        if (this.f331h == null) {
            return this.f330g;
        }
        if (this.f330g == null) {
            sb2 = new StringBuilder();
        } else {
            sb2 = new StringBuilder();
            sb2.append(this.f330g);
        }
        sb2.append("?");
        sb2.append(this.f331h);
        return sb2.toString();
    }

    public int n() {
        return this.f329f;
    }

    public String o() {
        return this.f331h;
    }

    public String p() {
        return this.f325b;
    }

    public String toString() {
        return t(true);
    }

    public String u() {
        return t(false);
    }

    public z0(String str) {
        this(null, str);
    }

    public z0(String str, String str2, int i10, String str3) {
        this(str, null, str2, i10, str3, null, null);
    }

    public z0(String str, String str2, String str3, int i10, String str4, String str5, String str6) {
        this.f329f = -1;
        this.f333j = null;
        this.f334k = -1;
        if (str == null) {
            throw new i0("missing scheme");
        }
        this.f325b = h(str.trim().toLowerCase(), f319v, true);
        if (str2 != null) {
            this.f327d = h(str2.trim(), f318u, true);
        }
        if (str3 != null) {
            String trim = str3.trim();
            this.f328e = q(trim) ? trim : h(trim, f320w, true);
        }
        if (i10 != f(str)) {
            this.f329f = i10;
        }
        if (str4 != null) {
            this.f330g = h(str4.trim(), E, true);
        }
        if (str5 != null) {
            this.f331h = h(str5.trim(), F, true);
        }
        if (str6 != null) {
            this.f332i = h(str6.trim(), G, true);
        }
        this.f324a = x(str) ? 2 : 1;
    }
}
