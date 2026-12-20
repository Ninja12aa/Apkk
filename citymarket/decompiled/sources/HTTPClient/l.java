package HTTPClient;

import java.io.Serializable;
import java.net.ProtocolException;
import java.util.Date;

/* loaded from: classes.dex */
public class l implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    protected String f136a = null;

    /* renamed from: b, reason: collision with root package name */
    protected String f137b = null;

    /* renamed from: c, reason: collision with root package name */
    protected Date f138c = null;

    /* renamed from: d, reason: collision with root package name */
    protected String f139d;

    /* renamed from: e, reason: collision with root package name */
    protected String f140e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f141f;

    protected l(p0 p0Var) {
        String G = p0Var.getConnection().G();
        this.f139d = G;
        if (G.indexOf(46) == -1) {
            this.f139d += ".local";
        }
        String i10 = b1.i(p0Var.c());
        this.f140e = i10;
        int lastIndexOf = i10.lastIndexOf(47);
        if (lastIndexOf >= 0) {
            this.f140e = this.f140e.substring(0, lastIndexOf);
        }
        this.f141f = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0194  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected static l[] d(String str, p0 p0Var) {
        int indexOf;
        String str2;
        char c10;
        int i10;
        int i11;
        int indexOf2;
        int i12 = -1;
        String replaceAll = str.toLowerCase().indexOf("httponly") != -1 ? str.replaceAll(";(?i)\\s*HttpOnly,", ";,").replaceAll(";(?i)\\s*HttpOnly$", ";").replaceAll(";(?i)\\s*HttpOnly; (?i)\\s*secure$", ";").replaceAll(";(?i)\\s*HttpOnly;", ";") : str;
        char[] charArray = replaceAll.toCharArray();
        int length = charArray.length;
        int i13 = 0;
        l[] lVarArr = new l[0];
        while (true) {
            int w10 = b1.w(charArray, i13);
            if (w10 >= length) {
                return lVarArr;
            }
            char c11 = ',';
            if (charArray[w10] == ',') {
                i13 = w10 + 1;
            } else {
                l lVar = new l(p0Var);
                int indexOf3 = replaceAll.indexOf(61, w10);
                String str3 = "Bad Set-Cookie header: ";
                if (indexOf3 == i12) {
                    throw new ProtocolException("Bad Set-Cookie header: " + replaceAll + "\nNo '=' found for token starting at position " + w10);
                }
                lVar.f136a = replaceAll.substring(w10, indexOf3).trim();
                int w11 = b1.w(charArray, indexOf3 + 1);
                int indexOf4 = replaceAll.indexOf(44, w11);
                char c12 = ';';
                int indexOf5 = replaceAll.indexOf(59, w11);
                if (indexOf4 == i12 && indexOf5 == i12) {
                    indexOf4 = length;
                } else {
                    if (indexOf4 != i12) {
                        if (indexOf5 != i12) {
                            if (indexOf4 <= indexOf5 && (indexOf = replaceAll.indexOf(61, indexOf4)) > 0 && indexOf < indexOf5) {
                                indexOf4 = replaceAll.lastIndexOf(44, indexOf);
                            }
                        }
                    }
                    indexOf4 = indexOf5;
                }
                lVar.f137b = replaceAll.substring(w11, indexOf4).trim();
                int i14 = indexOf4;
                boolean z10 = true;
                while (i14 < length) {
                    char c13 = charArray[i14];
                    if (c13 == c11) {
                        break;
                    }
                    if (c13 == c12) {
                        i14 = b1.w(charArray, i14 + 1);
                    } else {
                        int i15 = i14 + 6;
                        if (i15 <= length) {
                            int i16 = i14;
                            c10 = ';';
                            String str4 = str3;
                            if (replaceAll.regionMatches(true, i14, "secure", 0, 6)) {
                                lVar.f141f = true;
                                i14 = b1.w(charArray, i15);
                                if (i14 < length && charArray[i14] == ';') {
                                    i14 = b1.w(charArray, i14 + 1);
                                    str3 = str4;
                                } else {
                                    if (i14 < length && charArray[i14] != ',') {
                                        throw new ProtocolException(str4 + replaceAll + "\nExpected ';' or ',' at position " + i14);
                                    }
                                    str3 = str4;
                                }
                                i12 = -1;
                                c12 = ';';
                                c11 = ',';
                            } else {
                                str2 = str4;
                                i10 = 61;
                                i14 = i16;
                            }
                        } else {
                            str2 = str3;
                            c10 = ';';
                            i10 = 61;
                        }
                        int indexOf6 = replaceAll.indexOf(i10, i14);
                        if (indexOf6 == -1) {
                            throw new ProtocolException(str2 + replaceAll + "\nNo '=' found for token starting at position " + i14);
                        }
                        String trim = replaceAll.substring(i14, indexOf6).trim();
                        int w12 = b1.w(charArray, indexOf6 + 1);
                        if (trim.equalsIgnoreCase("expires")) {
                            if (replaceAll.charAt(w12) == '\"') {
                                w12 = b1.w(charArray, w12 + 1);
                            }
                            int i17 = w12;
                            while (i17 < length) {
                                char c14 = charArray[i17];
                                if ((c14 < 'a' || c14 > 'z') && (c14 < 'A' || c14 > 'Z')) {
                                    break;
                                }
                                i17++;
                            }
                            int w13 = b1.w(charArray, i17);
                            if (w13 < length) {
                                i11 = 44;
                                if (charArray[w13] == ',' && w13 > w12) {
                                    w12 = w13 + 1;
                                }
                                indexOf2 = replaceAll.indexOf(i11, w12);
                                int indexOf7 = replaceAll.indexOf(c10, w12);
                                i12 = -1;
                                if (indexOf2 != -1 && indexOf7 == -1) {
                                    indexOf2 = length;
                                } else if (indexOf2 != -1) {
                                    indexOf2 = indexOf7;
                                } else if (indexOf7 != -1) {
                                    indexOf2 = Math.min(indexOf2, indexOf7);
                                }
                                z10 &= f(lVar, trim, replaceAll.substring(w12, indexOf2).trim(), replaceAll);
                                i14 = (indexOf2 < length || charArray[indexOf2] != c10) ? indexOf2 : b1.w(charArray, indexOf2 + 1);
                                str3 = str2;
                                c12 = ';';
                                c11 = ',';
                            }
                        }
                        i11 = 44;
                        indexOf2 = replaceAll.indexOf(i11, w12);
                        int indexOf72 = replaceAll.indexOf(c10, w12);
                        i12 = -1;
                        if (indexOf2 != -1) {
                        }
                        if (indexOf2 != -1) {
                        }
                        z10 &= f(lVar, trim, replaceAll.substring(w12, indexOf2).trim(), replaceAll);
                        if (indexOf2 < length) {
                        }
                        str3 = str2;
                        c12 = ';';
                        c11 = ',';
                    }
                }
                if (z10) {
                    l[] t10 = b1.t(lVarArr, lVarArr.length + 1);
                    t10[t10.length - 1] = lVar;
                    lVarArr = t10;
                } else {
                    b0.c(16, "Cooki: Ignoring cookie: " + lVar);
                }
                i13 = i14;
            }
        }
    }

    private static boolean f(l lVar, String str, String str2, String str3) {
        int length;
        int length2;
        StringBuilder sb2;
        String str4;
        if (str.equalsIgnoreCase("expires")) {
            if (str2.charAt(str2.length() - 1) == '\"') {
                str2 = str2.substring(0, str2.length() - 1).trim();
            }
            try {
                lVar.f138c = new Date(str2);
            } catch (IllegalArgumentException unused) {
                b0.c(16, "Cooki: Bad Set-Cookie header: " + str3 + "\n       Invalid date `" + str2 + "'");
            }
        } else if (str.equals("max-age")) {
            if (lVar.f138c != null) {
                return true;
            }
            if (str2.charAt(0) == '\"' && str2.charAt(str2.length() - 1) == '\"') {
                str2 = str2.substring(1, str2.length() - 1).trim();
            }
            try {
                lVar.f138c = new Date(System.currentTimeMillis() + (Integer.parseInt(str2) * 1000));
            } catch (NumberFormatException unused2) {
                throw new ProtocolException("Bad Set-Cookie header: " + str3 + "\nMax-Age '" + str2 + "' not a number");
            }
        } else {
            if (str.equalsIgnoreCase("domain")) {
                if (str2.length() == 0) {
                    b0.c(16, "Cooki: Bad Set-Cookie header: " + str3 + "\n       domain is empty - ignoring domain");
                    return true;
                }
                String lowerCase = str2.toLowerCase();
                if (lowerCase.length() != 0 && lowerCase.charAt(0) != '.' && !lowerCase.equals(lVar.f139d)) {
                    lowerCase = '.' + lowerCase;
                }
                if (!lVar.f139d.endsWith(lowerCase)) {
                    sb2 = new StringBuilder();
                    sb2.append("Cooki: Bad Set-Cookie header: ");
                    sb2.append(str3);
                    sb2.append("\n       Current domain ");
                    sb2.append(lVar.f139d);
                    sb2.append(" does not match given parsed ");
                    sb2.append(lowerCase);
                } else {
                    if (!lowerCase.equals(".local") && lowerCase.indexOf(46, 1) == -1) {
                        str4 = "Cooki: Bad Set-Cookie header: " + str3 + "\n       Domain attribute " + lowerCase + "isn't .local and doesn't have at least 2 dots";
                        b0.c(16, str4);
                        return false;
                    }
                    String substring = lowerCase.length() > 3 ? lowerCase.substring(lowerCase.length() - 4) : null;
                    if ((substring == null || !(substring.equalsIgnoreCase(".com") || substring.equalsIgnoreCase(".edu") || substring.equalsIgnoreCase(".net") || substring.equalsIgnoreCase(".org") || substring.equalsIgnoreCase(".gov") || substring.equalsIgnoreCase(".mil") || substring.equalsIgnoreCase(".int"))) && (length = lVar.f139d.length()) > (length2 = lowerCase.length()) && lVar.f139d.substring(0, length - length2).indexOf(46) != -1) {
                        sb2 = new StringBuilder();
                        sb2.append("Cooki: Bad Set-Cookie header: ");
                        sb2.append(str3);
                        sb2.append("\n       Domain attribute ");
                        sb2.append(lowerCase);
                        sb2.append("is more than one level below current domain ");
                        sb2.append(lVar.f139d);
                    } else {
                        lVar.f139d = lowerCase;
                    }
                }
                str4 = sb2.toString();
                b0.c(16, str4);
                return false;
            }
            if (str.equalsIgnoreCase("path")) {
                lVar.f140e = str2;
            }
        }
        return true;
    }

    public boolean a() {
        return this.f138c == null;
    }

    public String b() {
        return this.f140e;
    }

    public boolean c() {
        Date date = this.f138c;
        return date != null && date.getTime() <= System.currentTimeMillis();
    }

    protected boolean e(p0 p0Var) {
        r connection = p0Var.getConnection();
        String G = connection.G();
        if (G.indexOf(46) == -1) {
            G = G + ".local";
        }
        if ((!(this.f139d.charAt(0) == '.' && G.endsWith(this.f139d)) && (this.f139d.charAt(0) == '.' || !G.equals(this.f139d))) || !b1.i(p0Var.c()).startsWith(this.f140e)) {
            return false;
        }
        return (!this.f141f || connection.J().equals("https") || connection.J().equals("shttp")) && connection.H();
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f136a.equals(lVar.f136a) && this.f140e.equals(lVar.f140e) && this.f139d.equals(lVar.f139d);
    }

    protected String g() {
        return this.f136a + "=" + this.f137b;
    }

    public int hashCode() {
        return this.f136a.hashCode() + this.f140e.hashCode() + this.f139d.hashCode();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(this.f136a.length() + this.f137b.length() + 30);
        stringBuffer.append(this.f136a);
        stringBuffer.append('=');
        stringBuffer.append(this.f137b);
        if (this.f138c != null) {
            stringBuffer.append("; expires=");
            stringBuffer.append(this.f138c);
        }
        if (this.f140e != null) {
            stringBuffer.append("; path=");
            stringBuffer.append(this.f140e);
        }
        if (this.f139d != null) {
            stringBuffer.append("; domain=");
            stringBuffer.append(this.f139d);
        }
        if (this.f141f) {
            stringBuffer.append("; secure");
        }
        return stringBuffer.toString();
    }
}
