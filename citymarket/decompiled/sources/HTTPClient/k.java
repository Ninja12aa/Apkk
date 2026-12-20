package HTTPClient;

import com.fasterxml.jackson.core.JsonFactory;
import java.io.UnsupportedEncodingException;
import java.net.ProtocolException;
import java.util.Date;
import java.util.StringTokenizer;
import java.util.Vector;

/* loaded from: classes.dex */
public class k extends l {

    /* renamed from: g, reason: collision with root package name */
    protected int f115g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f116h;

    /* renamed from: i, reason: collision with root package name */
    protected String f117i;

    /* renamed from: j, reason: collision with root package name */
    protected z0 f118j;

    /* renamed from: k, reason: collision with root package name */
    protected int[] f119k;

    /* renamed from: l, reason: collision with root package name */
    protected String f120l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f121m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f122n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f123o;

    protected k(p0 p0Var) {
        super(p0Var);
        String i10 = b1.i(p0Var.c());
        this.f140e = i10;
        int lastIndexOf = i10.lastIndexOf(47);
        if (lastIndexOf != -1) {
            this.f140e = this.f140e.substring(0, lastIndexOf + 1);
        }
        if (this.f139d.indexOf(46) == -1) {
            this.f139d += ".local";
        }
        this.f115g = -1;
        this.f116h = false;
        this.f117i = null;
        this.f118j = null;
        this.f119k = null;
        this.f120l = null;
        this.f121m = false;
        this.f122n = false;
        this.f123o = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x02ce, code lost:
    
        r20 = r2;
        r22 = r3;
        r21 = r5;
        r23 = r6;
        r3 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x02da, code lost:
    
        if (r8.f115g != (-1)) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0420, code lost:
    
        r6 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0427, code lost:
    
        r5 = r21 + 1;
        r1 = r16;
        r2 = r20;
        r3 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x02e1, code lost:
    
        if (r8.f138c != null) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x02e3, code lost:
    
        r8.f116h = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x02f8, code lost:
    
        if (HTTPClient.b1.i(r25.c()).startsWith(r8.f140e) != false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x02fa, code lost:
    
        r1 = new java.lang.StringBuilder();
        r1.append("Cook2: Bad Set-Cookie2 header: ");
        r1.append(r24);
        r1.append("\n       path `");
        r1.append(r8.f140e);
        r1.append("' is not a prefix of the request uri `");
        r1.append(r25.c());
        r1.append(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x031e, code lost:
    
        r1 = r1.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0322, code lost:
    
        HTTPClient.b0.c(16, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0326, code lost:
    
        r1 = r25.getConnection().G();
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0337, code lost:
    
        if (r1.indexOf(46) != (-1)) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0339, code lost:
    
        r1 = r1 + ".local";
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0350, code lost:
    
        if (r8.f139d.equals(".local") != false) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x035c, code lost:
    
        if (r8.f139d.indexOf(46, 1) != (-1)) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x035e, code lost:
    
        r1 = new java.lang.StringBuilder();
        r1.append("Cook2: Bad Set-Cookie2 header: ");
        r1.append(r24);
        r1.append("\n       domain `");
        r1.append(r8.f139d);
        r1.append("' is not `.local' and doesn't contain two `.'s");
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x037d, code lost:
    
        if (r1.endsWith(r8.f139d) != false) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x037f, code lost:
    
        r1 = "Cook2: Bad Set-Cookie2 header: " + r24 + "\n       domain `" + r8.f139d + "' does not match currenthost `" + r1 + r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x03b9, code lost:
    
        if (r1.substring(0, r1.length() - r8.f139d.length()).indexOf(46) == (-1)) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x03bb, code lost:
    
        r1 = "Cook2: Bad Set-Cookie2 header: " + r24 + "\n       domain `" + r8.f139d + "' is more than one `.'away from host `" + r1 + r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x03dd, code lost:
    
        HTTPClient.b0.c(16, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x03e3, code lost:
    
        if (r8.f122n == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x03e5, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x03e6, code lost:
    
        r3 = r8.f119k;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x03e9, code lost:
    
        if (r1 >= r3.length) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x03f5, code lost:
    
        if (r3[r1] != r25.getConnection().I()) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x03f8, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x03fe, code lost:
    
        if (r1 != r8.f119k.length) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0400, code lost:
    
        r1 = "Cook2: Bad Set-Cookie2 header: " + r24 + "\n       port list does include current port " + r25.getConnection().I();
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0423, code lost:
    
        r6 = r23 + 1;
        r22[r23] = r8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r22v1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected static l[] d(String str, p0 p0Var) {
        boolean z10;
        try {
            Vector l10 = b1.l(str);
            int size = l10.size();
            l[] lVarArr = new l[size];
            int i10 = 0;
            int i11 = 0;
            while (i10 < size) {
                u uVar = (u) l10.elementAt(i10);
                String str2 = "'";
                if (uVar.d() == null) {
                    throw new ProtocolException("Bad Set-Cookie2 header: " + str + "\nMissing value for cookie '" + uVar.b() + "'");
                }
                k kVar = new k(p0Var);
                kVar.f136a = uVar.b();
                kVar.f137b = uVar.d();
                h0[] c10 = uVar.c();
                int i12 = 0;
                boolean z11 = false;
                boolean z12 = false;
                while (true) {
                    Vector vector = l10;
                    if (i12 >= c10.length) {
                        break;
                    }
                    String lowerCase = c10[i12].a().toLowerCase();
                    int i13 = size;
                    int i14 = i10;
                    l[] lVarArr2 = lVarArr;
                    int i15 = i11;
                    if ((lowerCase.equals("version") || lowerCase.equals("max-age") || lowerCase.equals("domain") || lowerCase.equals("path") || lowerCase.equals("comment") || lowerCase.equals("commenturl")) && c10[i12].b() == null) {
                        throw new ProtocolException("Bad Set-Cookie2 header: " + str + "\nMissing value for " + c10[i12].a() + " attribute in cookie '" + uVar.b() + str2);
                    }
                    String str3 = str2;
                    if (lowerCase.equals("version")) {
                        if (kVar.f115g != -1) {
                            continue;
                        } else {
                            try {
                                kVar.f115g = Integer.parseInt(c10[i12].b());
                            } catch (NumberFormatException unused) {
                                throw new ProtocolException("Bad Set-Cookie2 header: " + str + "\nVersion '" + c10[i12].b() + "' not a number");
                            }
                        }
                    } else if (lowerCase.equals("path")) {
                        if (!kVar.f121m) {
                            kVar.f140e = c10[i12].b();
                            kVar.f121m = true;
                        }
                    } else if (lowerCase.equals("domain")) {
                        if (!kVar.f123o) {
                            String lowerCase2 = c10[i12].b().toLowerCase();
                            if (lowerCase2.charAt(0) != '.' && !lowerCase2.equals(kVar.f139d)) {
                                lowerCase2 = "." + lowerCase2;
                            }
                            kVar.f139d = lowerCase2;
                            kVar.f123o = true;
                        }
                    } else if (lowerCase.equals("max-age")) {
                        if (kVar.f138c != null) {
                            continue;
                        } else {
                            try {
                                kVar.f138c = new Date(System.currentTimeMillis() + (Integer.parseInt(c10[i12].b()) * 1000));
                            } catch (NumberFormatException unused2) {
                                throw new ProtocolException("Bad Set-Cookie2 header: " + str + "\nMax-Age '" + c10[i12].b() + "' not a number");
                            }
                        }
                    } else if (lowerCase.equals("port")) {
                        if (kVar.f122n) {
                            continue;
                        } else {
                            if (c10[i12].b() == null) {
                                z10 = true;
                                kVar.f119k = new int[]{p0Var.getConnection().I()};
                            } else {
                                kVar.f120l = c10[i12].b();
                                StringTokenizer stringTokenizer = new StringTokenizer(c10[i12].b(), ",");
                                kVar.f119k = new int[stringTokenizer.countTokens()];
                                for (int i16 = 0; i16 < kVar.f119k.length; i16++) {
                                    String trim = stringTokenizer.nextToken().trim();
                                    try {
                                        kVar.f119k[i16] = Integer.parseInt(trim);
                                    } catch (NumberFormatException unused3) {
                                        throw new ProtocolException("Bad Set-Cookie2 header: " + str + "\nPort '" + trim + "' not a number");
                                    }
                                }
                                z10 = true;
                            }
                            kVar.f122n = z10;
                        }
                    } else if (lowerCase.equals("discard")) {
                        if (!z11) {
                            kVar.f116h = true;
                            z11 = true;
                        }
                    } else if (lowerCase.equals("secure")) {
                        if (!z12) {
                            kVar.f141f = true;
                            z12 = true;
                        }
                    } else if (lowerCase.equals("comment")) {
                        if (kVar.f117i != null) {
                            continue;
                        } else {
                            try {
                                kVar.f117i = new String(c10[i12].b().getBytes("8859_1"), "UTF8");
                            } catch (UnsupportedEncodingException e10) {
                                throw new Error(e10.toString());
                            }
                        }
                    } else if (lowerCase.equals("commenturl") && kVar.f118j == null) {
                        try {
                            kVar.f118j = new z0(c10[i12].b());
                        } catch (i0 unused4) {
                            throw new ProtocolException("Bad Set-Cookie2 header: " + str + "\nCommentURL '" + c10[i12].b() + "' not a valid URL");
                        }
                    }
                    i12++;
                    l10 = vector;
                    str2 = str3;
                    size = i13;
                    i10 = i14;
                    lVarArr = lVarArr2;
                    i11 = i15;
                }
            }
            l[] lVarArr3 = lVarArr;
            int i17 = i11;
            return i17 < size ? b1.t(lVarArr3, i17) : lVarArr3;
        } catch (i0 e11) {
            throw new ProtocolException(e11.getMessage());
        }
    }

    @Override // HTTPClient.l
    public boolean a() {
        return this.f116h;
    }

    @Override // HTTPClient.l
    protected boolean e(p0 p0Var) {
        r connection = p0Var.getConnection();
        boolean z10 = this.f122n;
        boolean z11 = !z10;
        if (z10) {
            int i10 = 0;
            while (true) {
                int[] iArr = this.f119k;
                if (i10 >= iArr.length) {
                    break;
                }
                if (iArr[i10] == connection.I()) {
                    z11 = true;
                    break;
                }
                i10++;
            }
        }
        String G = connection.G();
        if (G.indexOf(46) == -1) {
            G = G + ".local";
        }
        if (((this.f139d.charAt(0) == '.' && G.endsWith(this.f139d)) || (this.f139d.charAt(0) != '.' && G.equals(this.f139d))) && z11 && b1.i(p0Var.c()).startsWith(this.f140e)) {
            return !this.f141f || connection.J().equals("https") || connection.J().equals("shttp");
        }
        return false;
    }

    @Override // HTTPClient.l
    protected String g() {
        StringBuffer stringBuffer = new StringBuffer();
        if (this.f115g != 1) {
            throw new Error("Internal Error: unknown version " + this.f115g);
        }
        stringBuffer.append(this.f136a);
        stringBuffer.append("=");
        stringBuffer.append(this.f137b);
        if (this.f121m) {
            stringBuffer.append("; ");
            stringBuffer.append("$Path=");
            stringBuffer.append(this.f140e);
        }
        if (this.f123o) {
            stringBuffer.append("; ");
            stringBuffer.append("$Domain=");
            stringBuffer.append(this.f139d);
        }
        if (this.f122n) {
            stringBuffer.append("; ");
            stringBuffer.append("$Port");
            if (this.f120l != null) {
                stringBuffer.append("=\"");
                stringBuffer.append(this.f120l);
                stringBuffer.append(JsonFactory.DEFAULT_QUOTE_CHAR);
            }
        }
        return stringBuffer.toString();
    }

    public int h() {
        return this.f115g;
    }

    @Override // HTTPClient.l
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(this.f136a.length() + this.f137b.length() + 50);
        stringBuffer.append(this.f136a);
        stringBuffer.append('=');
        stringBuffer.append(this.f137b);
        if (this.f115g != 1) {
            throw new Error("Internal Error: unknown version " + this.f115g);
        }
        stringBuffer.append("; Version=");
        stringBuffer.append(this.f115g);
        stringBuffer.append("; Path=");
        stringBuffer.append(this.f140e);
        stringBuffer.append("; Domain=");
        stringBuffer.append(this.f139d);
        if (this.f122n) {
            stringBuffer.append("; Port=\"");
            stringBuffer.append(this.f119k[0]);
            for (int i10 = 1; i10 < this.f119k.length; i10++) {
                stringBuffer.append(',');
                stringBuffer.append(this.f119k[i10]);
            }
            stringBuffer.append(JsonFactory.DEFAULT_QUOTE_CHAR);
        }
        if (this.f138c != null) {
            stringBuffer.append("; Max-Age=");
            stringBuffer.append((this.f138c.getTime() - System.currentTimeMillis()) / 1000);
        }
        if (this.f116h) {
            stringBuffer.append("; Discard");
        }
        if (this.f141f) {
            stringBuffer.append("; Secure");
        }
        if (this.f117i != null) {
            stringBuffer.append("; Comment=\"");
            stringBuffer.append(this.f117i);
            stringBuffer.append(JsonFactory.DEFAULT_QUOTE_CHAR);
        }
        if (this.f118j != null) {
            stringBuffer.append("; CommentURL=\"");
            stringBuffer.append(this.f118j);
            stringBuffer.append(JsonFactory.DEFAULT_QUOTE_CHAR);
        }
        return stringBuffer.toString();
    }
}
