package HTTPClient;

import com.fasterxml.jackson.core.JsonFactory;
import com.google.android.gms.common.api.Api;
import java.io.IOException;
import java.net.InetAddress;
import java.net.ProtocolException;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

/* loaded from: classes.dex */
public class c implements Cloneable {

    /* renamed from: i, reason: collision with root package name */
    private static Hashtable f58i = new Hashtable();

    /* renamed from: j, reason: collision with root package name */
    private static b f59j = new o();

    /* renamed from: a, reason: collision with root package name */
    private String f60a;

    /* renamed from: b, reason: collision with root package name */
    private int f61b;

    /* renamed from: c, reason: collision with root package name */
    private String f62c;

    /* renamed from: d, reason: collision with root package name */
    private String f63d;

    /* renamed from: e, reason: collision with root package name */
    private String f64e;

    /* renamed from: f, reason: collision with root package name */
    private h0[] f65f;

    /* renamed from: g, reason: collision with root package name */
    private Object f66g;

    /* renamed from: h, reason: collision with root package name */
    private String[] f67h;

    static {
        f58i.put(r.D(), new Hashtable());
    }

    c(String str, int i10) {
        this.f65f = new h0[0];
        this.f66g = null;
        this.f67h = new String[0];
        this.f60a = str.trim().toLowerCase();
        this.f61b = i10;
    }

    public static void A(c cVar, Object obj) {
        b1.g(f58i, obj).remove(cVar);
    }

    public static void a(c cVar) {
        b(cVar, r.D());
    }

    public static void b(c cVar, Object obj) {
        Hashtable g10 = b1.g(f58i, obj);
        c cVar2 = (c) g10.get(cVar);
        if (cVar2 != null) {
            String[] strArr = cVar2.f67h;
            int length = strArr.length;
            String[] strArr2 = cVar.f67h;
            int length2 = strArr2.length;
            if (length2 == 0) {
                cVar.f67h = strArr;
            } else {
                String[] v10 = b1.v(strArr2, length2 + length);
                cVar.f67h = v10;
                System.arraycopy(cVar2.f67h, 0, v10, length2, length);
            }
        }
        g10.put(cVar, cVar);
    }

    public static void c(String str, int i10, String str2, String str3, String str4, h0[] h0VarArr, Object obj) {
        d(str, i10, str2, str3, str4, h0VarArr, obj, r.D());
    }

    public static void d(String str, int i10, String str2, String str3, String str4, h0[] h0VarArr, Object obj, Object obj2) {
        c cVar = new c(str, i10, str2, str3, str4);
        if (h0VarArr != null && h0VarArr.length > 0) {
            cVar.f65f = b1.u(h0VarArr, h0VarArr.length);
        }
        cVar.f66g = obj;
        b(cVar, obj2);
    }

    public static void e(String str, int i10, String str2, String str3, String str4) {
        c(str, i10, "Basic", str2, j.c(str3 + ":" + str4), null, null);
    }

    public static void f(String str, int i10, String str2, String str3, String str4, Object obj) {
        d(str, i10, "Basic", str2, j.c(str3 + ":" + str4), null, null, obj);
    }

    public static void g(String str, int i10, String str2, String str3, String str4) {
        h(str, i10, str2, str3, str4, r.D());
    }

    public static void h(String str, int i10, String str2, String str3, String str4, Object obj) {
        h0[] t10;
        c p10 = p(str, i10, "Digest", str2, obj);
        int i11 = 0;
        if (p10 == null) {
            t10 = new h0[]{new h0("username", str3), new h0("uri", ""), new h0("nonce", ""), new h0("response", "")};
        } else {
            t10 = p10.t();
            while (true) {
                if (i11 >= t10.length) {
                    break;
                }
                if (t10[i11].a().equalsIgnoreCase("username")) {
                    t10[i11] = new h0("username", str3);
                    break;
                }
                i11++;
            }
        }
        d(str, i10, "Digest", str2, null, t10, new String[]{e0.d(str3 + ":" + str2 + ":" + str4), null, null}, obj);
    }

    public static void i(String str, int i10, String str2, String str3, String str4) {
        j(str, i10, str2, str3, str4, r.D());
    }

    public static void j(String str, int i10, String str2, String str3, String str4, Object obj) {
        String str5;
        byte[] g10 = o.g(str4);
        byte[] h10 = o.h(str4);
        String str6 = null;
        try {
            str5 = System.getProperty("HTTPClient.defAuthHandler.NTLM.host");
        } catch (SecurityException unused) {
            str5 = null;
        }
        if (str5 == null) {
            try {
                str5 = InetAddress.getLocalHost().getHostName();
            } catch (Exception unused2) {
            }
        }
        if (str5 == null) {
            str5 = "localhost";
        }
        int indexOf = str5.indexOf(46);
        if (indexOf != -1) {
            str5 = str5.substring(0, indexOf);
        }
        int indexOf2 = str3.indexOf(92);
        if (indexOf2 != -1) {
            str6 = str3.substring(0, indexOf2);
        } else {
            try {
                str6 = System.getProperty("HTTPClient.defAuthHandler.NTLM.domain");
            } catch (SecurityException unused3) {
            }
            if (str6 == null) {
                str6 = str5;
            }
        }
        d(str, i10, "NTLM", str2, null, null, new Object[]{str3.substring(indexOf2 + 1), str5.toUpperCase().trim(), str6.toUpperCase().trim(), g10, h10}, obj);
    }

    static c l(p0 p0Var) {
        String i10 = b1.i(p0Var.c());
        String G = p0Var.getConnection().G();
        int I = p0Var.getConnection().I();
        Hashtable g10 = b1.g(f58i, p0Var.getConnection().C());
        Enumeration elements = g10.elements();
        while (elements.hasMoreElements()) {
            c cVar = (c) elements.nextElement();
            if (cVar.f60a.equals(G) && cVar.f61b == I) {
                return cVar;
            }
        }
        String substring = i10.substring(0, i10.lastIndexOf(47) + 1);
        Enumeration elements2 = g10.elements();
        c cVar2 = null;
        int i11 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        while (elements2.hasMoreElements()) {
            c cVar3 = (c) elements2.nextElement();
            if (cVar3.f60a.equals(G) && cVar3.f61b == I) {
                for (String str : cVar3.f67h) {
                    String substring2 = str.substring(0, str.lastIndexOf(47) + 1);
                    if (substring.equals(substring2)) {
                        return cVar3;
                    }
                    if (substring.startsWith(substring2)) {
                        int length = substring2.length() - 1;
                        int i12 = 0;
                        while (true) {
                            length = substring.indexOf(47, length + 1);
                            if (length == -1) {
                                break;
                            }
                            i12++;
                        }
                        if (i12 < i11) {
                            cVar2 = cVar3;
                            i11 = i12;
                        }
                    } else if (substring2.startsWith(substring)) {
                        int length2 = substring.length();
                        int i13 = 0;
                        while (true) {
                            length2 = substring2.indexOf(47, length2 + 1);
                            if (length2 == -1) {
                                break;
                            }
                            i13++;
                        }
                        if (i13 < i11) {
                            cVar2 = cVar3;
                            i11 = i13;
                        }
                    }
                }
            }
        }
        return cVar2;
    }

    public static b m() {
        return f59j;
    }

    static synchronized c n(c cVar, p0 p0Var, q0 q0Var, boolean z10, boolean z11) {
        Hashtable hashtable;
        Object D;
        c cVar2;
        synchronized (c.class) {
            try {
                if (p0Var != null) {
                    hashtable = f58i;
                    D = p0Var.getConnection().C();
                } else {
                    hashtable = f58i;
                    D = r.D();
                }
                cVar2 = (c) b1.g(hashtable, D).get(cVar);
                if (cVar2 == null && z10) {
                    cVar2 = z(cVar, p0Var, q0Var, z11);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar2;
    }

    static c o(String str, int i10, String str2, String str3, p0 p0Var, q0 q0Var, boolean z10, boolean z11) {
        return n(new c(str, i10, str2, str3, null, null), p0Var, q0Var, z10, z11);
    }

    public static synchronized c p(String str, int i10, String str2, String str3, Object obj) {
        c cVar;
        synchronized (c.class) {
            cVar = (c) b1.g(f58i, obj).get(new c(str, i10, str2, str3, null, null));
        }
        return cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0189 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x001e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0163  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static c[] x(String str, p0 p0Var, q0 q0Var) {
        Vector y10;
        int d10;
        char[] charArray = str.toCharArray();
        int[] iArr = new int[2];
        c[] cVarArr = new c[0];
        int length = charArray.length;
        while (Character.isWhitespace(charArray[length - 1])) {
            length--;
        }
        int i10 = 0;
        while (true) {
            int w10 = b1.w(charArray, i10);
            if (w10 == length) {
                return cVarArr;
            }
            int d11 = b1.d(charArray, w10 + 1);
            try {
                c cVar = q0Var.getStatusCode() == 401 ? new c(p0Var.getConnection().G(), p0Var.getConnection().I()) : new c(p0Var.getConnection().K(), p0Var.getConnection().L());
                if (b0.a(256)) {
                    b0.c(256, "ExtInfo: [Beg=" + w10 + ", End=" + d11 + ", BufEnd=" + charArray[d11 - 1] + "]");
                }
                int i11 = d11 - 1;
                if (charArray[i11] == ',') {
                    if (d11 > w10) {
                        cVar.f62c = str.substring(w10, i11);
                    } else {
                        cVar.f62c = str;
                    }
                    try {
                    } catch (Exception e10) {
                        e = e10;
                    }
                    if (cVar.f62c.equalsIgnoreCase("Negotiate")) {
                        try {
                            w10 = b1.d(charArray, d11 + 1);
                        } catch (Exception e11) {
                            e = e11;
                            w10 = d11;
                        }
                        try {
                            String trim = str.substring(d11, w10).trim();
                            cVar.f62c = trim;
                            if (charArray[w10 - 1] == ',') {
                                cVar.f62c = trim.substring(0, trim.length() - 1);
                            }
                        } catch (Exception e12) {
                            e = e12;
                            d11 = w10;
                            w10 = d11;
                            if (b0.a(256)) {
                                b0.e(256, "ExtInfo: Exception ignored[1]: ", e);
                                d11 = w10;
                            }
                            i10 = d11;
                            if (cVar.f63d == null) {
                            }
                            cVarArr = b1.s(cVarArr, cVarArr.length + 1);
                            cVarArr[cVarArr.length - 1] = cVar;
                            if (b0.a(256)) {
                            }
                        }
                        d11 = w10;
                    }
                    i10 = d11;
                } else {
                    if (d11 >= w10) {
                        cVar.f62c = str.substring(w10, d11);
                    } else {
                        cVar.f62c = str;
                    }
                    try {
                        if (cVar.f62c.equalsIgnoreCase("Negotiate")) {
                            try {
                                d10 = b1.d(charArray, d11 + 1);
                            } catch (Exception e13) {
                                e = e13;
                                w10 = d11;
                            }
                            try {
                                if (d10 > str.length()) {
                                    b0.c(256, "ExtInfo: No further challenge information. Assuming NTLM authentication");
                                    cVar.f62c = "NTLM";
                                    w10 = d11;
                                } else {
                                    String trim2 = str.substring(d11, d10).trim();
                                    cVar.f62c = trim2;
                                    int i12 = d10 - 1;
                                    if (charArray[i12] == ',') {
                                        cVar.f62c = trim2.substring(0, i12);
                                    }
                                    d11 = d10;
                                    w10 = d11;
                                }
                            } catch (Exception e14) {
                                e = e14;
                                d11 = d10;
                                w10 = d11;
                                if (b0.a(256)) {
                                    b0.e(256, "ExtInfo: Exception ignored[2]: ", e);
                                    b0.c(256, "ExtInfo: Assuming NTLM authentication ");
                                    cVar.f62c = "NTLM";
                                    d11 = w10;
                                }
                                iArr[0] = w10;
                                iArr[1] = d11;
                                y10 = y(str, charArray, iArr, length, cVar);
                                int i13 = iArr[0];
                                if (!y10.isEmpty()) {
                                }
                                i10 = i13;
                                if (cVar.f63d == null) {
                                }
                                cVarArr = b1.s(cVarArr, cVarArr.length + 1);
                                cVarArr[cVarArr.length - 1] = cVar;
                                if (b0.a(256)) {
                                }
                            }
                        }
                    } catch (Exception e15) {
                        e = e15;
                    }
                    iArr[0] = w10;
                    iArr[1] = d11;
                    y10 = y(str, charArray, iArr, length, cVar);
                    int i132 = iArr[0];
                    if (!y10.isEmpty()) {
                        h0[] h0VarArr = new h0[y10.size()];
                        cVar.f65f = h0VarArr;
                        y10.copyInto(h0VarArr);
                    }
                    i10 = i132;
                }
                if (cVar.f63d == null) {
                    cVar.f63d = "";
                }
                cVarArr = b1.s(cVarArr, cVarArr.length + 1);
                cVarArr[cVarArr.length - 1] = cVar;
                if (b0.a(256)) {
                    b0.c(256, "ExtInfo: Scheme Processed: " + cVar.f62c + " [Realm:" + cVar.f63d + "]");
                }
            } catch (IOException e16) {
                throw new ProtocolException(e16.toString());
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006c, code lost:
    
        if (r6 == r19) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0070, code lost:
    
        if (r17[r6] != '=') goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0072, code lost:
    
        r12 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0074, code lost:
    
        if (r12 == r19) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0078, code lost:
    
        if (r17[r12] != '=') goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if ((r6 + 2) != r19) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final Vector y(String str, char[] cArr, int[] iArr, int i10, c cVar) {
        int w10;
        String str2;
        char c10;
        char c11;
        int i11 = iArr[0];
        int i12 = iArr[1];
        Vector vector = new Vector();
        boolean z10 = true;
        while (true) {
            w10 = b1.w(cArr, i12);
            if (w10 == i10) {
                break;
            }
            if (!z10) {
                if (cArr[w10] != ',') {
                    throw new ProtocolException("Bad Authentication header format: '" + str + "'\nExpected \",\" at position " + w10);
                }
                w10 = b1.w(cArr, w10 + 1);
                if (w10 == i10) {
                    break;
                }
                if (cArr[w10] == ',') {
                    i12 = w10;
                }
            }
            i12 = w10 + 1;
            while (i12 < i10 && !Character.isWhitespace(cArr[i12]) && (c11 = cArr[i12]) != '=' && c11 != ',') {
                i12++;
            }
            String substring = str.substring(w10, i12);
            int w11 = b1.w(cArr, i12);
            if ((w11 < i10 && (c10 = cArr[w11]) != '=' && c10 != ',') || (!z10 && (w11 == i10 || cArr[w11] == ','))) {
                break;
            }
            if (w11 >= i10 || cArr[w11] != '=') {
                str2 = null;
            } else {
                int w12 = b1.w(cArr, w11 + 1);
                if (w12 == i10) {
                    throw new ProtocolException("Bad Authentication header format: " + str + "\nUnexpected EOL after token at position " + (i12 - 1));
                }
                if (cArr[w12] != '\"') {
                    i12 = b1.x(cArr, w12);
                    if (i12 == w12) {
                        throw new ProtocolException("Bad Authentication header format: " + str + "\nToken expected at position " + w12);
                    }
                    str2 = str.substring(w12, i12);
                } else {
                    int i13 = w12 + 1;
                    do {
                        w12 = str.indexOf(34, w12 + 1);
                        if (w12 == -1) {
                            break;
                        }
                    } while (str.charAt(w12 - 1) == '\\');
                    if (w12 == -1) {
                        throw new ProtocolException("Bad Authentication header format: " + str + "\nClosing <\"> for quoted-string starting at position " + i13 + " not found");
                    }
                    String c12 = b1.c(str.substring(i13, w12));
                    int i14 = w12 + 1;
                    str2 = c12;
                    i12 = i14;
                }
            }
            if (substring.equalsIgnoreCase("realm")) {
                cVar.f63d = str2;
            } else {
                vector.addElement(new h0(substring, str2));
            }
            z10 = false;
        }
        cVar.f64e = str.substring(w10, i10);
        w10 = i10;
        iArr[0] = w10;
        iArr[1] = i12;
        return vector;
    }

    static c z(c cVar, p0 p0Var, q0 q0Var, boolean z10) {
        b bVar = f59j;
        if (bVar == null) {
            return null;
        }
        c a10 = bVar.a(cVar, p0Var, q0Var, z10);
        if (a10 != null) {
            if (p0Var != null) {
                b((c) a10.clone(), p0Var.getConnection().C());
            } else {
                b((c) a10.clone(), r.D());
            }
        }
        return a10;
    }

    public final void B(String str) {
        this.f64e = str;
    }

    public final void C(Object obj) {
        this.f66g = obj;
    }

    public final void D(h0[] h0VarArr) {
        if (h0VarArr != null) {
            this.f65f = b1.u(h0VarArr, h0VarArr.length);
        } else {
            this.f65f = new h0[0];
        }
    }

    public Object clone() {
        try {
            c cVar = (c) super.clone();
            h0[] h0VarArr = this.f65f;
            cVar.f65f = b1.u(h0VarArr, h0VarArr.length);
            try {
                cVar.f66g = this.f66g.getClass().getMethod("clone", new Class[0]).invoke(this.f66g, new Object[0]);
            } catch (Throwable unused) {
            }
            String[] strArr = new String[this.f67h.length];
            cVar.f67h = strArr;
            String[] strArr2 = this.f67h;
            System.arraycopy(strArr2, 0, strArr, 0, strArr2.length);
            return cVar;
        } catch (CloneNotSupportedException e10) {
            throw new InternalError(e10.toString());
        }
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f60a.equals(cVar.f60a) && this.f61b == cVar.f61b && this.f62c.equalsIgnoreCase(cVar.f62c) && this.f63d.equals(cVar.f63d);
    }

    public int hashCode() {
        return (this.f60a + this.f62c.toLowerCase() + this.f63d).hashCode();
    }

    public synchronized void k(String str) {
        String i10 = b1.i(str);
        int i11 = 0;
        while (true) {
            String[] strArr = this.f67h;
            if (i11 >= strArr.length) {
                String[] v10 = b1.v(strArr, strArr.length + 1);
                this.f67h = v10;
                v10[v10.length - 1] = i10;
                return;
            } else if (strArr[i11].equals(i10)) {
                return;
            } else {
                i11++;
            }
        }
    }

    public final String q() {
        return this.f64e;
    }

    public final Object r() {
        return this.f66g;
    }

    public final String s() {
        return this.f60a;
    }

    public final h0[] t() {
        h0[] h0VarArr = this.f65f;
        return b1.u(h0VarArr, h0VarArr.length);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(100);
        stringBuffer.append(this.f62c);
        stringBuffer.append(" ");
        String str = this.f64e;
        if (str != null) {
            stringBuffer.append(str);
        } else {
            if (this.f63d.length() > 0) {
                stringBuffer.append("realm=\"");
                stringBuffer.append(b1.o(this.f63d, "\\\""));
                stringBuffer.append(JsonFactory.DEFAULT_QUOTE_CHAR);
            }
            for (int i10 = 0; i10 < this.f65f.length; i10++) {
                if (i10 > 0 || this.f63d.length() > 0) {
                    stringBuffer.append(',');
                }
                stringBuffer.append(this.f65f[i10].a());
                if (this.f65f[i10].b() != null) {
                    stringBuffer.append("=\"");
                    stringBuffer.append(b1.o(this.f65f[i10].b(), "\\\""));
                    stringBuffer.append(JsonFactory.DEFAULT_QUOTE_CHAR);
                }
            }
        }
        return stringBuffer.toString();
    }

    public final int u() {
        return this.f61b;
    }

    public final String v() {
        return this.f63d;
    }

    public final String w() {
        return this.f62c;
    }

    public c(String str, int i10, String str2, String str3, String str4) {
        this.f65f = new h0[0];
        this.f66g = null;
        this.f67h = new String[0];
        this.f62c = str2.trim();
        this.f60a = str.trim().toLowerCase();
        this.f61b = i10;
        this.f63d = str3;
        if (str4 != null) {
            this.f64e = str4.trim();
        } else {
            this.f64e = null;
        }
    }

    public c(String str, int i10, String str2, String str3, h0[] h0VarArr, Object obj) {
        this.f65f = new h0[0];
        this.f66g = null;
        this.f67h = new String[0];
        this.f62c = str2.trim();
        this.f60a = str.trim().toLowerCase();
        this.f61b = i10;
        this.f63d = str3;
        this.f64e = null;
        if (h0VarArr != null) {
            this.f65f = b1.u(h0VarArr, h0VarArr.length);
        }
        this.f66g = obj;
    }
}
