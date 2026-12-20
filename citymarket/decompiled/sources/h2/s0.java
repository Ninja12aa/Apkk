package h2;

import com.genexus.android.websockets.WebSocketClient;
import com.google.android.gms.auth.api.credentials.CredentialsApi;
import com.medallia.digital.mobilesdk.o2;
import java.io.PrintStream;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Hashtable;
import java.util.Locale;
import java.util.TimeZone;
import org.apache.commons.codec.language.Soundex;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes.dex */
public class s0 {
    private static Hashtable K = new Hashtable();
    private String A;
    public int B;
    private String C;
    private Locale D;
    private t0 E;
    private char F;
    private boolean G;
    public String H;
    public String I;
    public String J;

    /* renamed from: a, reason: collision with root package name */
    private v6.p f28538a;

    /* renamed from: b, reason: collision with root package name */
    private v6.p f28539b;

    /* renamed from: c, reason: collision with root package name */
    private v6.p f28540c;

    /* renamed from: d, reason: collision with root package name */
    private v6.p f28541d;

    /* renamed from: e, reason: collision with root package name */
    private v6.p f28542e;

    /* renamed from: f, reason: collision with root package name */
    private v6.p f28543f;

    /* renamed from: g, reason: collision with root package name */
    private v6.p f28544g;

    /* renamed from: h, reason: collision with root package name */
    private v6.p f28545h;

    /* renamed from: i, reason: collision with root package name */
    private v6.p f28546i;

    /* renamed from: j, reason: collision with root package name */
    private v6.p f28547j;

    /* renamed from: k, reason: collision with root package name */
    private v6.p f28548k;

    /* renamed from: l, reason: collision with root package name */
    private v6.p f28549l;

    /* renamed from: m, reason: collision with root package name */
    private v6.p f28550m;

    /* renamed from: n, reason: collision with root package name */
    private v6.p f28551n;

    /* renamed from: o, reason: collision with root package name */
    private v6.p f28552o;

    /* renamed from: p, reason: collision with root package name */
    private v6.p f28553p;

    /* renamed from: q, reason: collision with root package name */
    private TimeZone f28554q;

    /* renamed from: r, reason: collision with root package name */
    private Locale f28555r;

    /* renamed from: s, reason: collision with root package name */
    private GregorianCalendar f28556s;

    /* renamed from: t, reason: collision with root package name */
    private DecimalFormat f28557t;

    /* renamed from: u, reason: collision with root package name */
    private Calendar f28558u;

    /* renamed from: v, reason: collision with root package name */
    private Calendar f28559v;

    /* renamed from: w, reason: collision with root package name */
    private Locale f28560w;

    /* renamed from: x, reason: collision with root package name */
    private GregorianCalendar f28561x;

    /* renamed from: y, reason: collision with root package name */
    public char f28562y;

    /* renamed from: z, reason: collision with root package name */
    private String f28563z;

    static final class a {

        /* renamed from: a, reason: collision with root package name */
        private static final byte[] f28564a;

        static {
            byte[] bArr = new byte[128];
            Arrays.fill(bArr, (byte) -1);
            for (int i10 = 0; i10 <= 9; i10++) {
                bArr[i10 + 48] = (byte) i10;
            }
            for (int i11 = 0; i11 <= 26; i11++) {
                byte b10 = (byte) (i11 + 10);
                bArr[i11 + 65] = b10;
                bArr[i11 + 97] = b10;
            }
            f28564a = bArr;
        }

        static int a(char c10) {
            if (c10 < 128) {
                return f28564a[c10];
            }
            return -1;
        }
    }

    public s0(char c10, String str, String str2, int i10, String str3) {
        this.G = false;
        this.f28562y = c10;
        this.J = str3;
        this.C = q(str3.toLowerCase());
        this.H = str;
        String G = G(mapDateFormat(str), o2.f23978c, false);
        this.f28563z = G;
        if (G.substring(0, 2).equalsIgnoreCase("YY")) {
            this.G = true;
        }
        this.I = str2;
        this.A = u(str2);
        this.B = i10;
        x();
    }

    private static boolean C(String str, int i10, int i11) {
        String r10 = r(str, i10);
        if (!str.startsWith(r10) || str.length() <= r10.length()) {
            return false;
        }
        return D(str.substring(r10.length() - 1).trim(), i11 > 0);
    }

    private static boolean D(String str, boolean z10) {
        return z10 ? str.equals("12 ") || str.equals("12:00 ") || str.equals("12:00:00 ") || str.equals("12 AM") || str.equals("12:00 AM") || str.equals("12:00:00 AM") || str.equals("12:00:00.000 AM") : str.equals("00 ") || str.equals("00:00 ") || str.equals("00:00:00 ") || str.equals("00:00:00.000 ");
    }

    private String E(String str) {
        int length = str.length();
        StringBuffer stringBuffer = new StringBuffer(length);
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = str.charAt(i10);
            if (n() || (charAt != '-' && charAt != '/' && charAt != ':')) {
                charAt = PolyshapeWriter.KEY_SEPERATOR;
            }
            stringBuffer.append(charAt);
        }
        return stringBuffer.toString();
    }

    private static String F(int i10) {
        switch (i10) {
            case 0:
                return "yyyy-MM-dd";
            case 1:
                return "yy/MM/dd";
            case 2:
                return "MM/dd/yy";
            case 3:
                return "dd/MM/yy";
            case 4:
                return "MM/dd/yyyy";
            case 5:
                return "dd/MM/yyyy";
            case 6:
                return "yyyy/MM/dd";
            default:
                throw new InternalError("Bad Format for DTOC " + i10);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0075, code lost:
    
        if (r7 != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0077, code lost:
    
        r1 = "yy";
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0078, code lost:
    
        r5.append(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0090, code lost:
    
        if (r7 != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x009b, code lost:
    
        if (r7 != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x009d, code lost:
    
        r1 = "yy";
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x009e, code lost:
    
        r5.append(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00aa, code lost:
    
        if (r7 != false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String G(int i10, String str, boolean z10) {
        StringBuilder sb2;
        String str2 = "";
        switch (i10) {
            case 0:
                sb2 = new StringBuilder();
                sb2.append("yy");
                break;
            case 1:
                sb2 = new StringBuilder();
                sb2.append("yy");
                break;
            case 2:
                sb2 = new StringBuilder();
                sb2.append("MM");
                sb2.append(str);
                sb2.append("dd");
                sb2.append(str);
                sb2.append("yy");
                break;
            case 3:
                sb2 = new StringBuilder();
                sb2.append("dd");
                sb2.append(str);
                sb2.append("MM");
                sb2.append(str);
                sb2.append("yy");
                break;
            case 4:
                sb2 = new StringBuilder();
                sb2.append("MM");
                sb2.append(str);
                sb2.append("dd");
                sb2.append(str);
                sb2.append("yyyy");
                return sb2.toString();
            case 5:
                sb2 = new StringBuilder();
                sb2.append("dd");
                sb2.append(str);
                sb2.append("MM");
                sb2.append(str);
                sb2.append("yyyy");
                return sb2.toString();
            case 6:
                sb2 = new StringBuilder();
                sb2.append("yyyy");
                sb2.append(str);
                sb2.append("MM");
                sb2.append(str);
                sb2.append("dd");
                return sb2.toString();
            default:
                throw new InternalError("Bad Format for DTOC " + i10);
        }
    }

    private static String H(String str, char c10, char c11) {
        StringBuffer stringBuffer = new StringBuffer();
        boolean z10 = true;
        boolean z11 = c10 == '.' && str.lastIndexOf(46) != str.indexOf(46);
        for (int i10 = 0; i10 < str.length(); i10++) {
            if (str.charAt(i10) != c10) {
                if ((str.charAt(i10) == '-' && z10) || (str.charAt(i10) >= '0' && str.charAt(i10) <= '9')) {
                    stringBuffer.append(str.charAt(i10));
                    z10 = false;
                }
            } else if (!z11) {
                stringBuffer.append('.');
                z10 = false;
            }
        }
        return stringBuffer.toString();
    }

    private String I(String str) {
        int length = str.length();
        String str2 = "";
        for (int i10 = 0; i10 < length && x.a(str.charAt(i10)) && str.charAt(i10) != ' '; i10++) {
            str2 = str2 + str.charAt(i10);
        }
        return str2;
    }

    private String J(String str, String str2) {
        return str2.startsWith(str) ? str2.substring(str.length(), str2.length()) : str2;
    }

    private String K(String str, String str2) {
        return str2.endsWith(str) ? str2.substring(0, str2.length() - str.length()) : str2;
    }

    private String L(String str, String str2, String str3) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < str.length(); i10++) {
            char charAt = str.charAt(i10);
            if (charAt == '.') {
                stringBuffer.append(str2);
            } else if (charAt == ',') {
                stringBuffer.append(str3);
            } else {
                stringBuffer.append(charAt);
            }
        }
        return stringBuffer.toString();
    }

    private String M(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        boolean g10 = g(str);
        for (int i10 = 0; i10 < str.length(); i10++) {
            char charAt = str.charAt(i10);
            if (charAt == 'Z' || charAt == '9' || charAt == ',' || charAt == '%' || charAt == ')' || charAt == '(' || charAt == ' ' || (charAt == '.' && !g10)) {
                stringBuffer.append(charAt);
            }
        }
        return stringBuffer.toString();
    }

    private String a(String str, String str2, String str3) {
        if (!str2.startsWith(str)) {
            return str3;
        }
        return str + str3;
    }

    private String b(String str, String str2, String str3) {
        if (!str2.endsWith(str)) {
            return str3;
        }
        return str3 + str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0062, code lost:
    
        r4 = r1 - 1;
        r1 = r13.charAt(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0068, code lost:
    
        if (r1 != '-') goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006a, code lost:
    
        if (r15 == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006c, code lost:
    
        if (r4 >= 0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006f, code lost:
    
        r0.append(org.locationtech.spatial4j.io.PolyshapeWriter.KEY_SEPERATOR);
        r1 = r4;
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0075, code lost:
    
        r0.append(r1);
        r1 = r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String c(String str, String str2, boolean z10) {
        int i10;
        StringBuffer stringBuffer = new StringBuffer();
        int length = str.length() - 1;
        boolean g10 = g(str2);
        boolean z11 = false;
        for (int length2 = str2.length() - 1; length2 >= 0; length2 = i10) {
            i10 = length2 - 1;
            char charAt = str2.charAt(length2);
            while (charAt != 'Z' && charAt != '9' && charAt != ',' && ((charAt != '.' || (charAt == '.' && g10)) && charAt != '%' && charAt != ')' && charAt != '(')) {
                if (charAt != '+' || !str.startsWith("-")) {
                    stringBuffer.append(charAt);
                }
                if (charAt == ' ') {
                    length--;
                }
                if (i10 < 0) {
                    break;
                }
                int i11 = i10 - 1;
                char charAt2 = str2.charAt(i10);
                i10 = i11;
                charAt = charAt2;
            }
        }
        while (length >= 0) {
            stringBuffer.append(str.charAt(length));
            length--;
        }
        if (z11) {
            stringBuffer.append(Soundex.SILENT_MARKER);
        }
        String stringBuffer2 = stringBuffer.reverse().toString();
        return stringBuffer2.endsWith("DB") ? stringBuffer2.startsWith("-") ? stringBuffer2.substring(1) : stringBuffer2.replaceAll("DB", "CR") : stringBuffer2;
    }

    private static String d(String str) {
        int indexOf = str.indexOf(121);
        if (indexOf == -1) {
            return str + "yy";
        }
        return str.substring(0, indexOf) + "yy" + str.substring(indexOf);
    }

    public static void endLocalUtil() {
        K = null;
    }

    static String f(String str, int i10) {
        return g.E1(str, i10, " ");
    }

    private boolean g(String str) {
        return (str.indexOf(45) == -1 && str.indexOf(47) == -1 && str.lastIndexOf(46) == str.indexOf(46)) ? false : true;
    }

    public static String getKey(char c10, String str, String str2, int i10, String str3) {
        return str + str2 + str3 + c10 + i10;
    }

    public static s0 getLocalUtil(char c10, String str, String str2, int i10, String str3) {
        String key = getKey(c10, str, str2, i10, str3);
        s0 s0Var = (s0) K.get(key);
        if (s0Var != null) {
            return s0Var;
        }
        s0 s0Var2 = new s0(c10, str, str2, i10, str3);
        K.put(key, s0Var2);
        return s0Var2;
    }

    private static String h(String str) {
        String str2;
        StringBuilder sb2;
        int indexOf = str.indexOf(32);
        if (indexOf > 0) {
            int i10 = indexOf + 1;
            str2 = str.substring(0, i10);
            str = str.substring(i10);
        } else {
            str2 = "";
        }
        int indexOf2 = str.indexOf(":");
        int lastIndexOf = str.lastIndexOf(":");
        if (indexOf2 != -1) {
            if (indexOf2 < 2) {
                str2 = str2 + 0;
            }
            StringBuilder sb3 = new StringBuilder();
            sb3.append(str2);
            int i11 = indexOf2 + 1;
            sb3.append(str.substring(0, i11));
            String sb4 = sb3.toString();
            if (lastIndexOf == -1 || lastIndexOf == indexOf2) {
                if (str.length() - indexOf2 <= 2) {
                    sb4 = sb4 + 0;
                }
                sb2 = new StringBuilder();
                sb2.append(sb4);
                str = str.substring(i11);
            } else {
                if (lastIndexOf - indexOf2 <= 2) {
                    sb4 = sb4 + 0;
                }
                StringBuilder sb5 = new StringBuilder();
                sb5.append(sb4);
                int i12 = lastIndexOf + 1;
                sb5.append(str.substring(i11, i12));
                String sb6 = sb5.toString();
                if (str.length() - lastIndexOf <= 2) {
                    sb6 = sb6 + 0;
                }
                sb2 = new StringBuilder();
                sb2.append(sb6);
                str = str.substring(i12);
            }
        } else {
            if (str.length() < 2) {
                str2 = str2 + 0;
            }
            sb2 = new StringBuilder();
            sb2.append(str2);
        }
        sb2.append(str);
        return sb2.toString();
    }

    private static String i(String str) {
        String lowerCase = str.toLowerCase();
        return (lowerCase.endsWith(" 00 am") || lowerCase.endsWith(" 00:00 am") || lowerCase.endsWith(" 00:00 pm") || lowerCase.endsWith(" 00 pm") || lowerCase.endsWith("00:00:00 am") || lowerCase.endsWith("00:00:00 pm") || lowerCase.endsWith("00:00:00.000 am") || lowerCase.endsWith("00:00:00.000 pm")) ? lowerCase.substring(0, lowerCase.length() - 3) : lowerCase;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String j(double d10, String str, NumberFormat numberFormat) {
        String str2;
        String str3;
        boolean z10;
        String K2;
        double d11 = d10;
        String I = I(str);
        int i10 = 0;
        String str4 = "";
        if (I.startsWith("(")) {
            if (d11 >= 0.0d) {
                str3 = str.replace(PolyshapeWriter.KEY_ARG_START, 'Z').substring(0, str.length() - 1);
                str2 = "";
                z10 = str2.trim().length() <= 1 && str2.replace(str2.charAt(0), new String(" ").charAt(0)).trim().equals("");
                K2 = K("%", J(str2, str3));
                if (!str2.startsWith("(")) {
                    i10 = -1;
                } else if (d11 < 0.0d) {
                    i10 = 1;
                }
                if (y(str3) || d11 != 0.0d) {
                    DecimalFormat decimalFormat = (DecimalFormat) numberFormat;
                    decimalFormat.applyPattern(v0.g(K2.replace('9', PolyshapeWriter.KEY_POINT).replace('Z', '#')));
                    if (!g.Z0(str3, '.') || g.Z0(str3, ',')) {
                        if (z10) {
                            return b("%", str3, a(str2, str3, e(decimalFormat.format(d11), PolyshapeWriter.KEY_POINT, K2, z10, numberFormat, str)));
                        }
                        return f(str2.substring(str2.length() - 1) + b("%", str3, a(str2, str3, e(decimalFormat.format(d11), PolyshapeWriter.KEY_POINT, K2, z10, numberFormat, str))), str3.length() + i10);
                    }
                    str4 = decimalFormat.format(d11);
                }
                if (!z10) {
                    return b("%", str3, a(str2, str3, f(str4, str3.length() + i10)));
                }
                return f(str2.substring(str2.length() - 1) + b("%", str3, a(str2, str3, str4)), str3.length() + i10);
            }
            d11 = -d11;
        }
        str2 = I;
        str3 = str;
        if (str2.trim().length() <= 1) {
        }
        K2 = K("%", J(str2, str3));
        if (!str2.startsWith("(")) {
        }
        if (y(str3)) {
        }
        DecimalFormat decimalFormat2 = (DecimalFormat) numberFormat;
        decimalFormat2.applyPattern(v0.g(K2.replace('9', PolyshapeWriter.KEY_POINT).replace('Z', '#')));
        if (g.Z0(str3, '.')) {
        }
        if (z10) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String l(BigDecimal bigDecimal, String str, NumberFormat numberFormat) {
        String str2;
        boolean z10;
        int i10;
        int i11;
        BigDecimal bigDecimal2;
        String str3;
        BigDecimal bigDecimal3;
        String str4;
        int length = str.length();
        String M = M(str);
        int length2 = M.length();
        boolean z11 = length > length2;
        String valueOf = String.valueOf(bigDecimal);
        int length3 = valueOf.length();
        if (M.indexOf(46) == -1 && M.indexOf(44) == -1 && M.indexOf(90) == -1 && M.indexOf(40) == -1) {
            str2 = "";
            z10 = true;
            int i12 = 0;
            for (int i13 = 0; i13 < M.length(); i13++) {
                char charAt = M.charAt(i13);
                boolean z12 = z10;
                if (charAt != '9') {
                    str2 = str2 + charAt;
                    z10 = false;
                } else {
                    if (bigDecimal.compareTo(BigDecimal.ZERO) == 0) {
                        str2 = str2 + " ";
                    } else {
                        if (i12 < length3) {
                            str2 = str2 + valueOf.charAt(i12);
                        }
                        i12++;
                    }
                    z10 = z12;
                }
            }
        } else {
            str2 = "";
            z10 = true;
        }
        String I = I(M);
        if (!I.startsWith("(")) {
            i10 = 1;
            i11 = 0;
            bigDecimal2 = bigDecimal;
        } else if (bigDecimal.compareTo(BigDecimal.ZERO) == -1) {
            bigDecimal2 = bigDecimal.negate();
            i10 = 1;
            i11 = 0;
        } else {
            i10 = 1;
            i11 = 0;
            M = M.replace(PolyshapeWriter.KEY_ARG_START, 'Z').substring(0, M.length() - 1);
            bigDecimal2 = bigDecimal;
            I = "";
        }
        boolean z13 = I.trim().length() > i10 && I.replace(I.charAt(i11), new String(" ").charAt(i11)).trim().equals("");
        String K2 = K("%", J(I, M));
        if ((!y(M) || bigDecimal2.compareTo(BigDecimal.ZERO) != 0) && z10) {
            DecimalFormat decimalFormat = (DecimalFormat) numberFormat;
            decimalFormat.applyPattern(v0.g(K2.replace('9', PolyshapeWriter.KEY_POINT).replace('Z', '#')));
            if (g.Z0(M, '.') || g.Z0(M, ',')) {
                str3 = I;
                bigDecimal3 = bigDecimal2;
                str2 = e(decimalFormat.format(bigDecimal2), PolyshapeWriter.KEY_POINT, K2, z13, numberFormat, str);
                str4 = "%";
                if (length > length2 && !z13) {
                    str2 = c(str2, str, z11);
                }
                int i14 = !str3.startsWith("(") ? -1 : (bigDecimal3.signum() != -1 || str.startsWith("+")) ? 0 : 1;
                if (z13) {
                    return b(str4, str, a(str3, str, f(str2, length + i14)));
                }
                return f(str3.substring(str3.length() - 1) + b(str4, str, a(str3, str, str2)), length + i14);
            }
            str2 = decimalFormat.format(bigDecimal2);
        }
        str3 = I;
        bigDecimal3 = bigDecimal2;
        str4 = "%";
        if (length > length2) {
            str2 = c(str2, str, z11);
        }
        if (!str3.startsWith("(")) {
        }
        if (z13) {
        }
    }

    static String m(String str) {
        String replaceAll;
        String str2;
        String str3;
        String str4 = " ";
        String replaceAll2 = str.replaceAll("d|M|y", " ");
        if (n()) {
            replaceAll = replaceAll2.replaceAll("/|:|m|s|S|\\.", " ");
            if (replaceAll.indexOf(97) != -1) {
                str2 = "hh|HH|a";
                str3 = "  ";
                return replaceAll.replaceAll(str2, str3);
            }
            return replaceAll.replaceAll("h|H", str4);
        }
        str4 = WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED;
        replaceAll = replaceAll2.replaceAll("m|s|S", WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED);
        if (replaceAll.indexOf(97) != -1) {
            replaceAll = replaceAll.replaceAll("hh|HH", "12");
            str2 = "a";
            str3 = "AM";
            return replaceAll.replaceAll(str2, str3);
        }
        return replaceAll.replaceAll("h|H", str4);
    }

    public static void main(String[] strArr) {
        PrintStream printStream = System.out;
        printStream.println(C("  /  /   12 AM", 2, 1));
        printStream.println(C("  /  /   12:00 AM", 2, 1));
        printStream.println(C("  /  /   12:00:00 AM", 2, 1));
        printStream.println("->");
        printStream.println(C("  /  /   12:00:00 AM", 2, 0));
        printStream.println(C("  /  /   00", 2, 0));
        printStream.println(C("  /  /   00:00", 2, 0));
        printStream.println(C("  /  /   00:00:00", 2, 0));
    }

    static boolean n() {
        return l6.v.f30565m.b();
    }

    private String o() {
        return this.f28562y == '.' ? "US" : "ES";
    }

    static Date p(String str) {
        if (str.length() <= 10) {
            return g.Q2(Integer.parseInt(str.substring(0, 4)), Integer.parseInt(str.substring(5, 7)), Integer.parseInt(str.substring(8, 10)), 0, 0, 0);
        }
        int parseInt = Integer.parseInt(str.substring(0, 4));
        int parseInt2 = Integer.parseInt(str.substring(5, 7));
        int parseInt3 = Integer.parseInt(str.substring(8, 10));
        int parseInt4 = Integer.parseInt(str.substring(11, 13));
        int parseInt5 = Integer.parseInt(str.substring(14, 16));
        int parseInt6 = Integer.parseInt(str.substring(17, 19));
        return str.length() > 20 ? g.R2(parseInt, parseInt2, parseInt3, parseInt4, parseInt5, parseInt6, Integer.parseInt(str.substring(20, 23))) : g.Q2(parseInt, parseInt2, parseInt3, parseInt4, parseInt5, parseInt6);
    }

    private String q(String str) {
        if (str.equalsIgnoreCase("spa")) {
            return "es";
        }
        if (str.equalsIgnoreCase("ita")) {
            return "it";
        }
        if (str.equalsIgnoreCase("por")) {
            return "pt";
        }
        if (str.equalsIgnoreCase("chs")) {
            return "cn";
        }
        if (str.equalsIgnoreCase("tw")) {
            return "tw";
        }
        if (str.equalsIgnoreCase("cht")) {
            return "ct";
        }
        if (str.equalsIgnoreCase("jap")) {
            return "ja";
        }
        if (str.equalsIgnoreCase("eng")) {
            return "en";
        }
        String a10 = l6.v.f30565m.a(str);
        return (a10 == null || a10.length() < 2) ? str : a10.toLowerCase().substring(0, 2);
    }

    private static String r(String str, int i10) {
        String t10 = t(str);
        String G = !t10.isEmpty() ? G(i10, t10, w(str)) : F(i10);
        StringBuffer stringBuffer = new StringBuffer();
        int length = G.length();
        for (int i11 = 0; i11 < length; i11++) {
            char c10 = '/';
            if (G.charAt(i11) != '/') {
                c10 = PolyshapeWriter.KEY_SEPERATOR;
            }
            stringBuffer.append(c10);
        }
        return stringBuffer.toString();
    }

    private String s(int i10, int i11, String str) {
        String stringBuffer;
        if (str.equals("")) {
            stringBuffer = g.R1("Z", i10 - 1) + "9";
        } else {
            StringBuffer stringBuffer2 = new StringBuffer();
            int i12 = 0;
            while (i12 < i10) {
                stringBuffer2.append("Z");
                i12++;
                if (i12 % 3 == 0) {
                    stringBuffer2.append(",");
                }
            }
            int indexOf = stringBuffer2.toString().indexOf(90);
            if (indexOf != -1) {
                stringBuffer2.setCharAt(indexOf, '9');
            }
            stringBuffer = stringBuffer2.reverse().toString();
        }
        if (i11 <= 0) {
            return stringBuffer;
        }
        return stringBuffer + "." + g.R1("9", i11);
    }

    private static String t(String str) {
        return str.indexOf(45) >= 0 ? "-" : str.indexOf(47) >= 0 ? o2.f23978c : "";
    }

    private String u(String str) {
        return !str.equals("12") ? (str.equals("") && this.C.equals("en")) ? "hh:mm:ss a" : "HH:mm:ss" : "hh:mm:ss a";
    }

    private String v(int i10, int i11, int i12, String str) {
        String str2 = i11 == 0 ? "HH" : "hh";
        String str3 = i11 == 0 ? "" : " a";
        if (i10 > 2) {
            str2 = str2 + str + "mm";
        }
        if (i10 > 5) {
            str2 = str2 + str + "ss";
        }
        if (i10 > 8) {
            str2 = str2 + ".SSS";
        }
        return str2 + str3;
    }

    private static boolean w(String str) {
        int indexOf = str.indexOf(32);
        return indexOf > 0 ? indexOf == 10 : !(n() || str.indexOf("    ") == -1) || str.length() == 10 || str.length() == 19 || str.length() == 23;
    }

    private void x() {
        String str;
        String str2 = this.f28562y == '.' ? "US" : "ES";
        this.f28554q = TimeZone.getDefault();
        v6.p pVar = new v6.p(this.f28563z.substring(0, 8) + "yy");
        this.f28538a = pVar;
        pVar.setTimeZone(this.f28554q);
        v6.p pVar2 = new v6.p(this.f28563z.substring(0, 8));
        this.f28539b = pVar2;
        pVar2.setTimeZone(this.f28554q);
        v6.p pVar3 = new v6.p(this.f28563z + PolyshapeWriter.KEY_SEPERATOR + this.A);
        this.f28540c = pVar3;
        pVar3.setTimeZone(this.f28554q);
        v6.p pVar4 = new v6.p("HH:mm");
        this.f28541d = pVar4;
        pVar4.setTimeZone(this.f28554q);
        v6.p pVar5 = new v6.p("HH");
        this.f28542e = pVar5;
        pVar5.setTimeZone(this.f28554q);
        v6.p pVar6 = new v6.p("HH:mm:ss");
        this.f28543f = pVar6;
        pVar6.setTimeZone(this.f28554q);
        v6.p pVar7 = new v6.p("HH:mm:ss.SSS");
        this.f28544g = pVar7;
        pVar7.setTimeZone(this.f28554q);
        this.f28555r = Locale.getDefault();
        GregorianCalendar gregorianCalendar = new GregorianCalendar(this.f28555r);
        this.f28556s = gregorianCalendar;
        gregorianCalendar.setTimeZone(TimeZone.getDefault());
        this.f28560w = new Locale(this.C, str2);
        GregorianCalendar gregorianCalendar2 = new GregorianCalendar(this.f28560w);
        this.f28561x = gregorianCalendar2;
        gregorianCalendar2.setTimeZone(this.f28554q);
        this.f28557t = (DecimalFormat) NumberFormat.getInstance(Locale.US);
        v6.p pVar8 = new v6.p(this.f28563z);
        this.f28545h = pVar8;
        pVar8.setTimeZone(this.f28554q);
        Calendar calendar = Calendar.getInstance(this.f28555r);
        this.f28558u = calendar;
        calendar.setTimeZone(this.f28554q);
        Calendar calendar2 = Calendar.getInstance(this.f28555r);
        this.f28559v = calendar2;
        calendar2.setTimeZone(this.f28554q);
        v6.p pVar9 = new v6.p("d");
        this.f28550m = pVar9;
        pVar9.setTimeZone(this.f28554q);
        v6.p pVar10 = new v6.p("yyyyy");
        this.f28552o = pVar10;
        pVar10.setTimeZone(this.f28554q);
        v6.p pVar11 = new v6.p("M");
        this.f28551n = pVar11;
        pVar11.setTimeZone(this.f28554q);
        v6.p pVar12 = new v6.p("k");
        this.f28549l = pVar12;
        pVar12.setTimeZone(this.f28554q);
        v6.p pVar13 = new v6.p("m");
        this.f28548k = pVar13;
        pVar13.setTimeZone(this.f28554q);
        v6.p pVar14 = new v6.p("s");
        this.f28547j = pVar14;
        pVar14.setTimeZone(this.f28554q);
        v6.p pVar15 = new v6.p("S");
        this.f28546i = pVar15;
        pVar15.setTimeZone(this.f28554q);
        if (this.f28563z.length() < 10) {
            str = this.f28563z + "yy";
        } else {
            str = this.f28563z;
        }
        v6.p pVar16 = new v6.p(str);
        this.f28553p = pVar16;
        pVar16.setTimeZone(this.f28554q);
        String str3 = "messages." + this.J.toLowerCase() + ".txt";
        if (l6.v.f30554b.j() != null) {
            this.E = t0.d(str3, getLocale());
        }
        this.F = this.f28563z.charAt(2);
    }

    private boolean y(String str) {
        if (str.trim().equals("@Z")) {
            return true;
        }
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (str.charAt(i10) == '9') {
                return false;
            }
        }
        return true;
    }

    private boolean z(String str) {
        return str.indexOf(58) > 0 || str.toUpperCase().endsWith("M") || str.length() == 2;
    }

    boolean A(String str) {
        return str.length() == 19 && str.charAt(4) == '/' && str.charAt(7) == '/' && str.charAt(13) == ':' && str.charAt(16) == ':';
    }

    boolean B(String str) {
        if (str.indexOf("T") != -1) {
            return true;
        }
        return str.length() == 10 && str.charAt(4) == '-' && str.charAt(7) == '-' && str.length() == 10;
    }

    protected String N(Date date, int i10) {
        return i10 != 0 ? i10 != 8 ? date.equals(g.D1()) ? E(this.f28538a.toPattern()) : this.f28538a.a(date) : date.equals(g.D1()) ? E(this.f28539b.toPattern()) : this.f28539b.a(date) : "";
    }

    public Date applyYearLimit(Date date, String str) {
        int i10;
        if (str.indexOf("yyyy") >= 0 || str.indexOf("yy") < 0) {
            return date;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(date);
        if (calendar2.get(1) % 100 < this.B) {
            if (calendar2.get(1) - 100 < 1900) {
                i10 = calendar2.get(1) + 100;
                calendar2.set(1, i10);
            }
            return calendar2.getTime();
        }
        if (calendar2.get(1) > calendar.get(1)) {
            i10 = calendar2.get(1) - 100;
            calendar2.set(1, i10);
        }
        return calendar2.getTime();
    }

    public String cdow(Date date) {
        v6.p pVar = new v6.p(l6.v.f30574v, new Locale(this.C, o()));
        pVar.setTimeZone(TimeZone.getDefault());
        return pVar.a(date);
    }

    public String cmonth(Date date) {
        return cmonth(date, this.C);
    }

    public Date ctod(String str) {
        return ctot(str);
    }

    public long ctol(String str) {
        if (str == null) {
            return 0L;
        }
        return tryParseLong(str.trim());
    }

    public double cton(String str, String str2, String str3) {
        return g.J2(H(str, str2.charAt(0), str3.charAt(0)));
    }

    public BigDecimal ctond(String str) {
        DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getInstance(getLocale());
        return k.f(H(str, decimalFormat.getDecimalFormatSymbols().getDecimalSeparator(), decimalFormat.getDecimalFormatSymbols().getGroupingSeparator()));
    }

    public Date ctot(String str) {
        if (v0.d(str)) {
            return g.D1();
        }
        try {
            if (!B(str) && !A(str)) {
                String dateTimePicture = getDateTimePicture(str);
                v6.p pVar = new v6.p(dateTimePicture);
                pVar.setTimeZone(this.f28554q);
                pVar.setLenient(false);
                return applyYearLimit(pVar.parse(str), dateTimePicture);
            }
            return p(str);
        } catch (ParseException unused) {
            return g.D1();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0074, code lost:
    
        if (r1.indexOf(47) < 0) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a8 A[Catch: ParseException -> 0x00b7, TryCatch #1 {ParseException -> 0x00b7, blocks: (B:22:0x009e, B:24:0x00a8, B:25:0x00b9), top: B:21:0x009e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Date ctotex(String str, int i10) {
        String G;
        String str2;
        v6.p pVar;
        if (v0.d(str)) {
            return g.D1();
        }
        String str3 = "";
        if (str.indexOf(45) >= 0 || str.indexOf(47) >= 0) {
            String t10 = t(str);
            G = t10.isEmpty() ? "" : G(i10, t10, w(str));
            return null;
        }
        try {
            if (str.length() > G.length()) {
                if (G.length() > 0) {
                    str = str.replace('T', PolyshapeWriter.KEY_SEPERATOR);
                    str2 = " " + getDateTimePicture(str.substring(str.indexOf(32) + 1));
                    if (str2.indexOf(45) < 0) {
                    }
                    pVar = new v6.p(str3 + str2);
                    pVar.setTimeZone(TimeZone.getDefault());
                    pVar.setLenient(false);
                    Date parse = pVar.parse(str);
                    if (str3.isEmpty()) {
                        Calendar calendar = Calendar.getInstance();
                        calendar.setTime(parse);
                        calendar.set(1, 1);
                        parse = calendar.getTime();
                    }
                    return applyYearLimit(parse, str3 + str2);
                }
                str3 = getDateTimePicture(str);
            }
            Date parse2 = pVar.parse(str);
            if (str3.isEmpty()) {
            }
            return applyYearLimit(parse2, str3 + str2);
        } catch (ParseException unused) {
            if (!D(str.substring(str.indexOf(32) + 1), false)) {
                return null;
            }
            pVar.setLenient(true);
            try {
                return applyYearLimit(pVar.parse(str), str3 + str2);
            } catch (ParseException unused2) {
            }
        }
        str2 = str3;
        str3 = G;
        pVar = new v6.p(str3 + str2);
        pVar.setTimeZone(TimeZone.getDefault());
        pVar.setLenient(false);
    }

    public boolean dateOk(String str) {
        String F2 = g.F2(str);
        if (str.length() > 8 && str.charAt(8) == ' ' && !g.b1(str.substring(9))) {
            return false;
        }
        if (F2.equals("--") || F2.equals("//")) {
            return true;
        }
        int length = str.length();
        if (length != 10 && length != 8) {
            if (F2.length() < 10 && F2.length() != 8) {
                return false;
            }
            str = g.F2(g.e1(F2, 10 < F2.length() ? 10 : F2.length()));
            int length2 = str.length();
            if (length2 != 10 && length2 != 8) {
                return false;
            }
        }
        try {
            String date = getDate(str);
            return this.f28553p.a(this.f28553p.parse(date)).equals(date);
        } catch (ParseException unused) {
            return false;
        }
    }

    public Date dateOk1(String str, String str2) {
        if (v0.f(str2) && str2.substring(str2.length() - 2, str2.length()).equals("AM") && ((!str.substring(str.length() - 2, str.length()).equals("AM")) && (!str.substring(str.length() - 2, str.length()).equals("PM")))) {
            return null;
        }
        String pictureToDateFormat = pictureToDateFormat(str2);
        v6.p pVar = new v6.p(pictureToDateFormat);
        pVar.setTimeZone(this.f28554q);
        pVar.setLenient(false);
        try {
            if (pictureToDateFormat.indexOf("yyyy") >= 0) {
                str = getDate(str);
            }
            return pVar.parse(str);
        } catch (IllegalArgumentException | ParseException unused) {
            return null;
        }
    }

    public String dtoc(Date date) {
        return date.equals(g.D1()) ? E(this.f28545h.toPattern()) : this.f28545h.a(date);
    }

    String e(String str, char c10, String str2, boolean z10, NumberFormat numberFormat, String str3) {
        char decimalSeparator = ((DecimalFormat) numberFormat).getDecimalFormatSymbols().getDecimalSeparator();
        String trim = str.trim();
        if (trim.equals("")) {
            trim = WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED;
        }
        int indexOf = str2.indexOf(46);
        if (indexOf == -1) {
            return (!z10 && trim.length() < str2.length()) ? f(trim, str2.length()) : trim;
        }
        int indexOf2 = trim.indexOf(decimalSeparator);
        StringBuffer stringBuffer = new StringBuffer(trim);
        if (!g.Z0(trim, decimalSeparator)) {
            stringBuffer.append(decimalSeparator);
            indexOf2 = stringBuffer.length() - 1;
        }
        while (true) {
            int i10 = indexOf2 + 1;
            if (indexOf2 >= indexOf) {
                break;
            }
            stringBuffer.insert(0, PolyshapeWriter.KEY_SEPERATOR);
            indexOf2 = i10;
        }
        while (stringBuffer.length() < str2.length()) {
            stringBuffer.append(c10);
        }
        return (z10 || str3.startsWith("$")) ? g.k1(stringBuffer.toString()) : stringBuffer.toString();
    }

    public String format(double d10, String str) {
        return j(d10, str, NumberFormat.getInstance(getLocale()));
    }

    public String formatBigDecimal(BigDecimal bigDecimal, String str) {
        return l(bigDecimal, str, NumberFormat.getInstance(getLocale()));
    }

    public String getDate(String str) {
        String str2;
        StringBuilder sb2;
        String str3;
        if (this.f28563z.length() < 10) {
            str2 = this.f28563z + "yy";
        } else {
            str2 = this.f28563z;
        }
        int length = str.length();
        String F2 = g.F2(str);
        if (length == 10 && F2.length() == 8) {
            str = F2;
            length = 8;
        }
        if (F2.equals("--") || F2.equals("//")) {
            char charAt = F2.charAt(0);
            str = "01" + charAt + "01" + charAt + "90";
        }
        if (length != 8) {
            if (length != 10 || str2.length() != 8) {
                return str;
            }
            return g.e1(str, 6) + g.W1(str, 2);
        }
        String W1 = g.W1(str, 2);
        if (g.J2(W1) < this.B) {
            sb2 = new StringBuilder();
            str3 = "20";
        } else {
            sb2 = new StringBuilder();
            str3 = "19";
        }
        sb2.append(str3);
        sb2.append(W1);
        return g.e1(str, 6) + sb2.toString();
    }

    public String getDateFormat() {
        return this.f28563z;
    }

    public String getDateFormatPattern(int i10, int i11, int i12, int i13, String str, String str2, String str3) {
        String G = G(i13, str, i10 > 8);
        String v10 = v(i11, i12, i13, str2);
        StringBuilder sb2 = new StringBuilder();
        if (i10 <= 0) {
            G = "";
        }
        sb2.append(G);
        if (i10 <= 0 || i11 <= 0) {
            str3 = "";
        }
        sb2.append(str3);
        if (i11 <= 0) {
            v10 = "";
        }
        sb2.append(v10);
        return sb2.toString();
    }

    public String getDateTimePicture(String str) {
        String str2;
        StringBuilder sb2;
        String str3;
        String str4;
        String str5;
        String str6;
        String i10 = i(g.d2(str));
        if (!i10.endsWith("M") && !i10.endsWith("m")) {
            str2 = "";
        } else if (i10.charAt(i10.length() - 3) == ' ') {
            i10 = i10.substring(0, i10.length() - 3);
            str2 = " a";
        } else {
            i10 = i10.substring(0, i10.length() - 2);
            str2 = "a";
        }
        String str7 = str2.equals("") ? "HH" : "hh";
        String h10 = h(i10);
        if (h10.indexOf(32) < 0) {
            int length = h10.length();
            if (length != 2) {
                if (length == 5) {
                    sb2 = new StringBuilder();
                    sb2.append(str7);
                    sb2.append(":mm");
                } else if (length != 8) {
                    if (length != 12) {
                        str7 = d(this.f28563z);
                    } else {
                        sb2 = new StringBuilder();
                        sb2.append(str7);
                        sb2.append(":mm:ss.SSS");
                    }
                } else if (h10.indexOf(58) < 0) {
                    str7 = this.f28563z;
                } else {
                    sb2 = new StringBuilder();
                    sb2.append(str7);
                    sb2.append(":mm:ss");
                }
            }
            return str7 + str2;
        }
        int length2 = h10.length();
        if (length2 != 11) {
            if (length2 == 21) {
                sb2 = new StringBuilder();
                str4 = this.f28563z;
            } else if (length2 == 23) {
                sb2 = new StringBuilder();
                str4 = d(this.f28563z);
            } else if (length2 != 13) {
                if (length2 == 14) {
                    sb2 = new StringBuilder();
                    str5 = this.f28563z;
                } else if (length2 != 16) {
                    if (length2 != 17) {
                        sb2 = new StringBuilder();
                        str6 = d(this.f28563z);
                    } else {
                        sb2 = new StringBuilder();
                        str6 = this.f28563z;
                    }
                    sb2.append(str6);
                    sb2.append(" ");
                    sb2.append(str7);
                    sb2.append(":mm:ss");
                } else {
                    sb2 = new StringBuilder();
                    str5 = d(this.f28563z);
                }
                sb2.append(str5);
                sb2.append(" ");
                sb2.append(str7);
                sb2.append(":mm");
            } else {
                sb2 = new StringBuilder();
                str3 = d(this.f28563z);
            }
            sb2.append(str4);
            sb2.append(" ");
            sb2.append(str7);
            sb2.append(":mm:ss.SSS");
        } else {
            sb2 = new StringBuilder();
            str3 = this.f28563z;
        }
        sb2.append(str3);
        sb2.append(" ");
        sb2.append(str7);
        str7 = sb2.toString();
        return str7 + str2;
    }

    public String getLanguageID(String str) {
        if (g.d2(str).equals("")) {
            str = this.C;
        }
        return q(str);
    }

    public Locale getLocale() {
        if (this.D == null) {
            this.D = this.f28562y == ',' ? new Locale("es", o()) : new Locale("en", o());
        }
        return this.D;
    }

    public t0 getMessages() {
        return this.E;
    }

    public String getTimeFormat() {
        return this.A;
    }

    public String getYear(String str) {
        StringBuilder sb2;
        String str2;
        if (str.length() == 3 || str.length() == 1) {
            str = str + PolyshapeWriter.KEY_POINT;
        } else if (str.length() == 0) {
            str = "90";
        }
        if (g.J2(str) < this.B) {
            sb2 = new StringBuilder();
            str2 = "20";
        } else {
            sb2 = new StringBuilder();
            str2 = "19";
        }
        sb2.append(str2);
        sb2.append(str);
        return sb2.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0166  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    String k(long j10, String str, NumberFormat numberFormat) {
        String str2;
        boolean z10;
        int i10;
        int i11;
        String str3;
        long j11;
        String str4;
        long j12 = j10;
        int length = str.length();
        String M = M(str);
        int length2 = M.length();
        boolean z11 = length > length2;
        String valueOf = String.valueOf(j10);
        int length3 = valueOf.length();
        if (M.indexOf(46) == -1 && M.indexOf(44) == -1 && M.indexOf(90) == -1) {
            str2 = "";
            int i12 = 0;
            boolean z12 = true;
            for (int i13 = 0; i13 < M.length(); i13++) {
                char charAt = M.charAt(i13);
                if (charAt != '9') {
                    str2 = str2 + charAt;
                    z12 = false;
                } else if (j12 == 0) {
                    str2 = str2 + " ";
                } else {
                    if (i12 < length3) {
                        str2 = str2 + valueOf.charAt(i12);
                    }
                    i12++;
                }
            }
            z10 = z12;
        } else {
            str2 = "";
            z10 = true;
        }
        String I = I(M);
        if (!I.startsWith("(")) {
            i10 = 1;
            i11 = 0;
            str3 = I;
        } else if (j12 < 0) {
            j12 = -j12;
            str3 = I;
            i10 = 1;
            i11 = 0;
        } else {
            i10 = 1;
            i11 = 0;
            M = M.replace(PolyshapeWriter.KEY_ARG_START, 'Z').substring(0, M.length() - 1);
            str3 = "";
        }
        long j13 = j12;
        String str5 = M;
        boolean z13 = str3.trim().length() > i10 && str3.replace(str3.charAt(i11), new String(" ").charAt(i11)).trim().equals("");
        String K2 = K("%", J(str3, str5));
        if ((!y(str5) || j13 != 0) && z10) {
            DecimalFormat decimalFormat = (DecimalFormat) numberFormat;
            decimalFormat.applyPattern(v0.g(K2.replace('9', PolyshapeWriter.KEY_POINT).replace('Z', '#')));
            if (g.Z0(str5, '.') || g.Z0(str5, ',')) {
                j11 = j13;
                str2 = e(decimalFormat.format(j13), PolyshapeWriter.KEY_POINT, K2, z13, numberFormat, str);
                if (length > length2 || z13) {
                    str4 = str;
                } else {
                    str4 = str;
                    str2 = c(str2, str4, z11);
                }
                int i14 = !str3.startsWith("(") ? -1 : j11 < 0 ? 1 : 0;
                if (z13) {
                    return b("%", str4, a(str3, str4, f(str2, length + i14)));
                }
                return f(str3.substring(str3.length() - 1) + b("%", str4, a(str3, str4, str2)), length + i14);
            }
            str2 = decimalFormat.format(j13);
        }
        j11 = j13;
        if (length > length2) {
        }
        str4 = str;
        if (!str3.startsWith("(")) {
        }
        if (z13) {
        }
    }

    public int mapDateFormat(String str) {
        if (str.equalsIgnoreCase("ANSI")) {
            return 0;
        }
        if (str.equalsIgnoreCase("MDY")) {
            return 2;
        }
        if (str.equalsIgnoreCase("DMY")) {
            return 3;
        }
        if (str.equalsIgnoreCase("MDY4")) {
            return 4;
        }
        if (str.equalsIgnoreCase("DMY4")) {
            return 5;
        }
        if (str.equalsIgnoreCase("YMD")) {
            return 1;
        }
        return str.equalsIgnoreCase("Y4MD") ? 6 : 5;
    }

    public int mapDateTimeFormat(String str) {
        if (str.equalsIgnoreCase("ANSI")) {
            return 0;
        }
        if (str.equalsIgnoreCase("MDY") || str.equalsIgnoreCase("MDY4")) {
            return 2;
        }
        if (str.equalsIgnoreCase("DMY") || str.equalsIgnoreCase("DMY4")) {
            return 3;
        }
        return (str.equalsIgnoreCase("YMD") || str.equalsIgnoreCase("Y4MD")) ? 1 : 2;
    }

    public int mapTimeFormat(String str) {
        return str.equals("12") ? 1 : 0;
    }

    public String ntoc(double d10, int i10, int i11, String str, String str2) {
        String j10 = j(d10, s(i10, i11, str2), NumberFormat.getInstance(Locale.ENGLISH));
        return (i11 == 0 && str2.length() == 0) ? j10 : L(j10, str, str2);
    }

    public Date parseDTimeParm(String str) {
        if (str.trim().length() == 0) {
            return g.D1();
        }
        if (str.indexOf(47) != -1) {
            return ctod(str);
        }
        return g.R2((int) g.J2(str.substring(0, 4)), (int) g.J2(str.substring(4, 6)), (int) g.J2(str.substring(6, 8)), (int) g.J2(str.substring(8, 10)), (int) g.J2(str.substring(10, 12)), (int) g.J2(str.substring(12, 14)), str.trim().length() > 14 ? (int) g.J2(str.substring(14, 17)) : 0);
    }

    public Date parseDateParm(String str) {
        return (str.trim().length() == 0 || !Character.isDigit(str.trim().charAt(0))) ? g.D1() : str.indexOf(47) != -1 ? ctod(str) : g.Q2((int) g.J2(str.substring(0, 4)), (int) g.J2(str.substring(4, 6)), (int) g.J2(str.substring(6, 8)), 0, 0, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b3, code lost:
    
        if (r9.substring(r9.length() - 1).equals("a") != false) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String pictureToDateFormat(String str) {
        boolean z10;
        if (str.length() <= 1 || !str.substring(str.length() - 2).equals("AM")) {
            z10 = false;
        } else {
            str = str.substring(0, str.length() - 3);
            z10 = true;
        }
        StringBuffer stringBuffer = new StringBuffer(str.length());
        if (v0.e(str)) {
            if (str.indexOf("9999") >= 0) {
                if (this.G) {
                    stringBuffer.append("yy");
                } else {
                    stringBuffer.append(this.f28563z);
                    stringBuffer.append("yy");
                }
            }
            stringBuffer.append(this.f28563z);
        }
        if (v0.f(str)) {
            if (stringBuffer.length() > 0) {
                stringBuffer.append(" ");
            }
            stringBuffer.append(this.A.substring(0, 2));
            int indexOf = str.indexOf(32);
            int i10 = indexOf >= 0 ? indexOf : 0;
            if (str.length() - i10 > 3) {
                stringBuffer.append(":mm");
            }
            if (str.length() - i10 > 6) {
                stringBuffer.append(":ss");
            }
            if (str.length() - i10 > 9) {
                stringBuffer.append(".SSS");
            }
            if (!z10) {
                String str2 = this.A;
            }
            stringBuffer.append(" a");
        }
        return stringBuffer.toString();
    }

    public long tryParseLong(String str) {
        long j10 = 0;
        if (str.isEmpty()) {
            return 0L;
        }
        int i10 = str.charAt(0) == '-' ? 1 : 0;
        if (i10 == str.length()) {
            return 0L;
        }
        int i11 = i10 + 1;
        int a10 = a.a(str.charAt(i10));
        if (a10 < 0 || a10 >= 10) {
            return 0L;
        }
        long j11 = -a10;
        long j12 = 10;
        long j13 = Long.MIN_VALUE / j12;
        while (i11 < str.length()) {
            int i12 = i11 + 1;
            int a11 = a.a(str.charAt(i11));
            if (a11 < 0 || a11 >= 10 || j11 < j13) {
                return j10;
            }
            long j14 = j11 * j12;
            long j15 = a11;
            if (j14 < j15 - Long.MIN_VALUE) {
                return 0L;
            }
            j11 = j14 - j15;
            i11 = i12;
            j10 = 0;
        }
        return i10 != 0 ? j11 : j11 == Long.MIN_VALUE ? j10 : -j11;
    }

    public final String ttoc(Date date) {
        Date Q2 = g.Q2(2001, 1, 1, 0, 30, 0);
        return Q2.equals(g.D1()) ? E(this.f28540c.toPattern()) : this.f28540c.a(Q2).trim();
    }

    public int vcdate(String str, int i10) {
        if (z(str)) {
            return vcdate_time(str, i10);
        }
        try {
            String F2 = g.F2(str);
            if (!F2.equals("--") && !F2.equals("//") && !F2.equals("") && !F2.equals("00")) {
                v6.p pVar = new v6.p(this.f28563z);
                pVar.setTimeZone(TimeZone.getDefault());
                pVar.setLenient(false);
                pVar.parse(str);
            }
            return 1;
        } catch (Exception | InternalError unused) {
            return 0;
        }
    }

    public int vcdate_time(String str, int i10) {
        return vcdtime(str, 0, i10);
    }

    public int vcdtime(String str, int i10, int i11) {
        return (!C(str, i10, i11) && ctotex(str, i10) == null) ? 0 : 1;
    }

    public String yearTo4Digits(String str, String[] strArr, Date date, int i10) {
        String substring;
        if (i10 == c0.f28454a) {
            if (!v0.e(strArr[0])) {
                return str;
            }
            if (strArr[0].length() > 8 && strArr[0].charAt(8) == '9') {
                return str;
            }
        } else if (strArr[0].length() > 8) {
            return str;
        }
        if (this.G) {
            if (str.length() >= 2) {
                substring = str.substring(0, 2);
            }
            substring = "00";
        } else {
            if (str.length() >= 8) {
                substring = str.substring(6, 8);
            }
            substring = "00";
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        String k22 = calendar.get(1) % 100 == ((int) g.J2(substring)) ? g.k2(calendar.get(1) + 1900, 4, 0) : getYear(substring);
        if (this.G) {
            String str2 = k22 + str.substring(2);
            strArr[0] = "99" + strArr[0];
            return str2;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str.length() > 6 ? str.substring(0, 6) : "");
        sb2.append(k22);
        sb2.append(str.length() > 8 ? str.substring(8) : "");
        String sb3 = sb2.toString();
        StringBuilder sb4 = new StringBuilder();
        sb4.append(strArr[0].length() > 8 ? strArr[0].substring(0, 8) : strArr[0]);
        sb4.append("99");
        sb4.append(strArr[0].length() > 8 ? strArr[0].substring(8) : "");
        strArr[0] = sb4.toString();
        return sb3;
    }

    public Date ymdhmsToT(int i10, int i11, int i12) {
        return ymdhmsToT(i10, i11, i12, 0, 0, 0);
    }

    public Date ymdtod(int i10, int i11, int i12) {
        return ymdhmsToT(i10, i11, i12, 0, 0, 0);
    }

    public String cdow(Date date, String str) {
        v6.p pVar = new v6.p(l6.v.f30574v, new Locale(getLanguageID(str), o()));
        pVar.setTimeZone(TimeZone.getDefault());
        StringBuffer stringBuffer = new StringBuffer(pVar.a(date));
        stringBuffer.setCharAt(0, Character.toUpperCase(stringBuffer.charAt(0)));
        return stringBuffer.toString();
    }

    public String cmonth(Date date, String str) {
        v6.p pVar = new v6.p(l6.v.f30574v.replace("E", "M"), new Locale(getLanguageID(str), o()));
        pVar.setTimeZone(TimeZone.getDefault());
        StringBuffer stringBuffer = new StringBuffer(pVar.a(date));
        stringBuffer.setCharAt(0, Character.toUpperCase(stringBuffer.charAt(0)));
        return stringBuffer.toString();
    }

    public Date ctod(String str, int i10) {
        if (v0.d(str)) {
            return g.D1();
        }
        String t10 = t(str);
        if (t10.isEmpty()) {
            return g.D1();
        }
        String G = G(i10, t10, w(str));
        v6.p pVar = new v6.p(G);
        pVar.setTimeZone(TimeZone.getDefault());
        try {
            return applyYearLimit(pVar.parse(str), G);
        } catch (ParseException unused) {
            return g.D1();
        }
    }

    public long ctol(String str, String str2, String str3) {
        return ctol(H(str, str2.charAt(0), str3.charAt(0)));
    }

    public Date ctot(String str, int i10) {
        Date ctotex = ctotex(str, i10);
        return ctotex != null ? ctotex : g.D1();
    }

    public String dtoc(Date date, int i10, String str) {
        String F = F(i10);
        String replace = str.equals("-") ? F.replace('/', Soundex.SILENT_MARKER) : F.replace(Soundex.SILENT_MARKER, '/');
        if (str.equals("") && i10 == 0) {
            replace = "yyyyMMdd";
        }
        v6.p pVar = new v6.p(replace);
        pVar.setTimeZone(this.f28554q);
        return date.equals(g.D1()) ? E(pVar.toPattern()) : pVar.a(date);
    }

    public String format(long j10, String str) {
        return k(j10, str, NumberFormat.getInstance(getLocale()));
    }

    public String ntoc(long j10, int i10, int i11, String str, String str2) {
        String k10 = k(j10, s(i10, i11, str2), NumberFormat.getInstance(Locale.ENGLISH));
        return (i11 == 0 && str2.length() == 0) ? k10 : L(k10, str, str2);
    }

    public String ttoc(Date date, int i10, int i11) {
        StringBuilder sb2;
        v6.p pVar;
        StringBuilder sb3;
        v6.p pVar2;
        String sb4;
        if (i10 == 0 && i11 == 0) {
            i10 = 10;
            i11 = 8;
        }
        String N = N(date, i10);
        if (i11 == 0) {
            return g.k1(N);
        }
        if (i11 != 2) {
            if (i11 != 5) {
                if (i11 != 12) {
                    if (date.equals(g.D1())) {
                        sb3 = new StringBuilder();
                        sb3.append(N);
                        sb3.append(PolyshapeWriter.KEY_SEPERATOR);
                        pVar2 = this.f28543f;
                        sb3.append(E(pVar2.toPattern()));
                        sb4 = sb3.toString();
                    } else {
                        sb2 = new StringBuilder();
                        sb2.append(N);
                        sb2.append(PolyshapeWriter.KEY_SEPERATOR);
                        pVar = this.f28543f;
                        sb2.append(pVar.a(date));
                        sb4 = sb2.toString();
                    }
                } else if (date.equals(g.D1())) {
                    sb3 = new StringBuilder();
                    sb3.append(N);
                    sb3.append(PolyshapeWriter.KEY_SEPERATOR);
                    pVar2 = this.f28544g;
                    sb3.append(E(pVar2.toPattern()));
                    sb4 = sb3.toString();
                } else {
                    sb2 = new StringBuilder();
                    sb2.append(N);
                    sb2.append(PolyshapeWriter.KEY_SEPERATOR);
                    pVar = this.f28544g;
                    sb2.append(pVar.a(date));
                    sb4 = sb2.toString();
                }
            } else if (date.equals(g.D1())) {
                sb3 = new StringBuilder();
                sb3.append(N);
                sb3.append(PolyshapeWriter.KEY_SEPERATOR);
                pVar2 = this.f28541d;
                sb3.append(E(pVar2.toPattern()));
                sb4 = sb3.toString();
            } else {
                sb2 = new StringBuilder();
                sb2.append(N);
                sb2.append(PolyshapeWriter.KEY_SEPERATOR);
                pVar = this.f28541d;
                sb2.append(pVar.a(date));
                sb4 = sb2.toString();
            }
        } else if (date.equals(g.D1())) {
            sb3 = new StringBuilder();
            sb3.append(N);
            sb3.append(PolyshapeWriter.KEY_SEPERATOR);
            pVar2 = this.f28542e;
            sb3.append(E(pVar2.toPattern()));
            sb4 = sb3.toString();
        } else {
            sb2 = new StringBuilder();
            sb2.append(N);
            sb2.append(PolyshapeWriter.KEY_SEPERATOR);
            pVar = this.f28542e;
            sb2.append(pVar.a(date));
            sb4 = sb2.toString();
        }
        return g.k1(sb4);
    }

    public Date ymdhmsToT(int i10, int i11, int i12, int i13) {
        return ymdhmsToT(i10, i11, i12, i13, 0, 0);
    }

    public String format(String str, String str2) {
        return v0.a(str, str2);
    }

    public String ntoc(BigDecimal bigDecimal, int i10, int i11, String str, String str2) {
        String l10 = l(bigDecimal, s(i10, i11, str2), NumberFormat.getInstance(Locale.ENGLISH));
        return (i11 == 0 && str2.length() == 0) ? l10 : L(l10, str, str2);
    }

    public String ttoc(Date date, int i10, int i11, int i12, int i13, String str, String str2, String str3) {
        String G = G(i13, str, i10 > 8);
        String v10 = v(i11, i12, i13, str2);
        v6.p pVar = new v6.p(G);
        v6.p pVar2 = new v6.p(v10);
        String str4 = (i10 <= 0 || i11 <= 0) ? "" : str3;
        if (date.equals(g.D1())) {
            if (i10 == 0) {
                G = "";
            }
            return m(G + str4 + v10);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i10 > 0 ? pVar.a(date) : "");
        if (i10 <= 0 || i11 <= 0) {
            str3 = "";
        }
        sb2.append(str3);
        sb2.append(i11 > 0 ? pVar2.a(date) : "");
        return sb2.toString();
    }

    public Date ymdhmsToT(int i10, int i11, int i12, int i13, int i14) {
        return ymdhmsToT(i10, i11, i12, i13, i14, 0);
    }

    public String format(BigDecimal bigDecimal, String str) {
        if (!g.Z0(str, '.') && !g.Z0(str, ',')) {
            return formatBigDecimal(bigDecimal, str);
        }
        int indexOf = str.indexOf(46);
        if (indexOf == -1) {
            indexOf = str.indexOf(44);
        }
        return formatBigDecimal(g.Y1(bigDecimal, str.substring(indexOf).length() - 1), str);
    }

    public Date ymdhmsToT(int i10, int i11, int i12, int i13, int i14, int i15) {
        return ymdhmsToT(i10, i11, i12, i13, i14, i15, 0);
    }

    public String format(Date date, String str) {
        if (!g.D1().equals(date)) {
            v6.p pVar = new v6.p(pictureToDateFormat(str));
            pVar.setTimeZone(g.f28488a);
            pVar.setLenient(false);
            return pVar.a(date);
        }
        if (!v0.f(str)) {
            return v0.b(str);
        }
        String c10 = v0.c(str);
        String substring = str.substring(0, str.length() - c10.length());
        if (this.A.endsWith("a")) {
            c10 = c10 + " AM";
        }
        if (g.D1().equals(date) && n()) {
            return "        ";
        }
        v6.p pVar2 = new v6.p(pictureToDateFormat(c10));
        pVar2.setTimeZone(g.f28488a);
        pVar2.setLenient(false);
        return v0.b(substring) + pVar2.a(date);
    }

    public Date ymdhmsToT(int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        if (i10 < 100 && ((i10 != 0 || i11 != 0 || i12 != 0) && (i10 != 1 || i11 != 1 || i12 != 1))) {
            i10 += i10 > this.B ? 1900 : CredentialsApi.CREDENTIAL_PICKER_REQUEST_CODE;
        }
        return g.R2(i10, i11, i12, i13, i14, i15, i16);
    }
}
