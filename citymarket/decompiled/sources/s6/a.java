package s6;

import HTTPClient.i0;
import HTTPClient.z0;
import com.fasterxml.jackson.core.JsonFactory;
import com.google.common.net.HttpHeaders;
import com.medallia.digital.mobilesdk.o2;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.util.Hashtable;
import java.util.Vector;
import l6.v;
import org.apache.commons.io.IOUtils;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes.dex */
public abstract class a implements j {
    public static boolean L = false;

    /* renamed from: e, reason: collision with root package name */
    private String f33880e;

    /* renamed from: l, reason: collision with root package name */
    private int f33887l;

    /* renamed from: w, reason: collision with root package name */
    private String f33898w;

    /* renamed from: x, reason: collision with root package name */
    private String f33899x;

    /* renamed from: y, reason: collision with root package name */
    private int f33900y;

    /* renamed from: z, reason: collision with root package name */
    private int f33901z;

    /* renamed from: a, reason: collision with root package name */
    protected final int f33876a = 0;

    /* renamed from: b, reason: collision with root package name */
    protected final int f33877b = 1;

    /* renamed from: c, reason: collision with root package name */
    protected final int f33878c = 2;

    /* renamed from: d, reason: collision with root package name */
    public final int f33879d = 1;

    /* renamed from: f, reason: collision with root package name */
    private String f33881f = o2.f23978c;

    /* renamed from: g, reason: collision with root package name */
    private int f33882g = 0;

    /* renamed from: h, reason: collision with root package name */
    private int f33883h = 30;

    /* renamed from: i, reason: collision with root package name */
    private int f33884i = 80;

    /* renamed from: j, reason: collision with root package name */
    private boolean f33885j = true;

    /* renamed from: k, reason: collision with root package name */
    private Hashtable f33886k = new Hashtable();

    /* renamed from: m, reason: collision with root package name */
    private String f33888m = "";

    /* renamed from: n, reason: collision with root package name */
    private String f33889n = "";

    /* renamed from: o, reason: collision with root package name */
    private int f33890o = 80;

    /* renamed from: p, reason: collision with root package name */
    private boolean f33891p = false;

    /* renamed from: q, reason: collision with root package name */
    private boolean f33892q = true;

    /* renamed from: r, reason: collision with root package name */
    private boolean f33893r = false;

    /* renamed from: s, reason: collision with root package name */
    private Hashtable f33894s = new Hashtable();

    /* renamed from: t, reason: collision with root package name */
    private Vector f33895t = new Vector();

    /* renamed from: u, reason: collision with root package name */
    private boolean f33896u = false;

    /* renamed from: v, reason: collision with root package name */
    private b f33897v = new b();
    private boolean A = false;
    private boolean B = false;
    private boolean C = false;
    private Vector D = new Vector();
    private Vector E = new Vector();
    private Vector F = new Vector();
    private Vector G = new Vector();
    private Vector H = new Vector();
    private Vector I = new Vector();
    public boolean J = false;
    protected String K = null;

    /* renamed from: s6.a$a, reason: collision with other inner class name */
    class C0287a {

        /* renamed from: a, reason: collision with root package name */
        String f33902a;

        /* renamed from: b, reason: collision with root package name */
        String f33903b;

        /* renamed from: c, reason: collision with root package name */
        String f33904c;

        C0287a(String str, String str2, String str3) {
            this.f33902a = str;
            this.f33903b = str2;
            this.f33904c = str3;
        }
    }

    class b {

        /* renamed from: b, reason: collision with root package name */
        public byte[] f33907b;

        /* renamed from: c, reason: collision with root package name */
        public byte[] f33908c;

        /* renamed from: a, reason: collision with root package name */
        public String f33906a = "----------------------------" + h2.g.C1(false, false).getTime();

        /* renamed from: d, reason: collision with root package name */
        public String f33909d = "multipart/form-data; boundary=" + this.f33906a;

        public b() {
            String str = "\r\n--" + this.f33906a + IOUtils.LINE_SEPARATOR_WINDOWS;
            String str2 = "\r\n--" + this.f33906a + "--";
            try {
                this.f33907b = str.getBytes("ASCII");
                this.f33908c = str2.getBytes("ASCII");
            } catch (UnsupportedEncodingException unused) {
                this.f33907b = str.getBytes();
                this.f33908c = str2.getBytes();
            }
        }

        private String a(String str) {
            if (c(str)) {
                return "application/json";
            }
            if (d(str)) {
                return "text/xml";
            }
            return null;
        }

        private boolean c(String str) {
            try {
                new m9.e(str);
                return true;
            } catch (m9.d unused) {
                return false;
            }
        }

        private boolean d(String str) {
            try {
                j9.a g10 = j9.b.h().g();
                je.h hVar = new je.h(new StringReader(str));
                g10.b(new le.a());
                g10.a(hVar);
                return true;
            } catch (j9.e | IOException | je.j unused) {
                return false;
            }
        }

        String b(String str, String str2) {
            String str3;
            String a10 = a(str2);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("\r\n--");
            sb2.append(this.f33906a);
            sb2.append("\r\nContent-Disposition: form-data; name=\"");
            sb2.append(str);
            sb2.append("\"\r\n");
            if (a10 != null) {
                str3 = "Content-Type: " + a10 + IOUtils.LINE_SEPARATOR_WINDOWS;
            } else {
                str3 = "";
            }
            sb2.append(str3);
            sb2.append(IOUtils.LINE_SEPARATOR_WINDOWS);
            sb2.append(str2);
            return sb2.toString();
        }
    }

    private byte[] v(byte[] bArr, String str) {
        System.arraycopy(bArr, 0, new byte[bArr.length + str.length()], 0, bArr.length);
        return str.getBytes();
    }

    private byte[] w(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    private byte[] x(byte[] bArr) {
        return J() ? w(bArr, L().f33908c) : bArr;
    }

    public Vector A() {
        return this.D;
    }

    public Vector B() {
        return this.G;
    }

    public Vector C() {
        return this.f33895t;
    }

    protected byte[] D() {
        String str;
        byte[] bArr = new byte[0];
        for (Object obj : Y().keySet()) {
            C().add(0, L().b((String) obj, (String) Y().get(obj)));
        }
        for (int i10 = 0; i10 < C().size(); i10++) {
            Object elementAt = C().elementAt(i10);
            if (elementAt instanceof String) {
                try {
                    String str2 = this.K;
                    bArr = str2 != null ? w(bArr, ((String) elementAt).getBytes(str2)) : v(bArr, (String) elementAt);
                } catch (UnsupportedEncodingException e10) {
                    System.err.println(e10.toString());
                    str = (String) elementAt;
                    bArr = v(bArr, str);
                }
            } else {
                if (elementAt instanceof Object[]) {
                    Object[] objArr = (Object[]) elementAt;
                    StringWriter stringWriter = (StringWriter) objArr[0];
                    StringBuffer stringBuffer = (StringBuffer) objArr[1];
                    if (stringBuffer == null || stringBuffer.length() == 0) {
                        stringBuffer = new StringBuffer("UTF-8");
                    }
                    try {
                        bArr = w(bArr, stringWriter.toString().getBytes(stringBuffer.toString()));
                    } catch (UnsupportedEncodingException unused) {
                        str = stringWriter.toString();
                        bArr = v(bArr, str);
                    }
                } else if (elementAt instanceof byte[]) {
                    bArr = w(bArr, (byte[]) elementAt);
                } else {
                    try {
                        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream((File) elementAt));
                        try {
                            bArr = w(bArr, h2.g.M1(bufferedInputStream));
                            bufferedInputStream.close();
                        } catch (Throwable th) {
                            try {
                                bufferedInputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (FileNotFoundException | IOException e11) {
                        d0(1);
                        e0(e11.getMessage());
                    }
                }
            }
        }
        return x(bArr);
    }

    public Vector E() {
        return this.E;
    }

    public Vector F() {
        return this.H;
    }

    public String G() {
        return this.f33880e;
    }

    public boolean H() {
        return this.f33885j;
    }

    public boolean I() {
        return this.f33892q;
    }

    public boolean J() {
        return this.f33896u;
    }

    public boolean K() {
        return this.A;
    }

    public b L() {
        return this.f33897v;
    }

    public Vector M() {
        return this.F;
    }

    public Vector N() {
        return this.I;
    }

    public String O() {
        return this.f33899x;
    }

    public String P() {
        return this.f33898w;
    }

    public int Q() {
        return this.f33900y;
    }

    public int R() {
        return this.f33901z;
    }

    public boolean S() {
        return this.f33891p;
    }

    public String T() {
        return this.f33889n;
    }

    public short U() {
        try {
            return (short) this.f33890o;
        } catch (NullPointerException unused) {
            this.f33890o = 80;
            return (short) 80;
        }
    }

    public byte V() {
        return (byte) this.f33882g;
    }

    public boolean W() {
        return this.f33893r;
    }

    public int X() {
        try {
            return this.f33883h;
        } catch (NullPointerException unused) {
            this.f33883h = 30;
            return 30;
        }
    }

    public Hashtable Y() {
        return this.f33894s;
    }

    public Hashtable Z() {
        return this.f33886k;
    }

    protected void a0() {
        this.f33895t.clear();
        this.f33894s.clear();
        this.f33895t.removeAllElements();
        j0(new b());
        h0(false);
    }

    @Override // s6.j
    public void addHeader(String str, String str2) {
        if (str.equalsIgnoreCase(HttpHeaders.CONTENT_TYPE)) {
            try {
                String trim = str2.substring(str2.indexOf(61, str2.toLowerCase().lastIndexOf("charset")) + 1).trim();
                int indexOf = trim.indexOf(32);
                if (indexOf != -1) {
                    trim = trim.substring(0, indexOf);
                }
                this.K = v.f30557e.d(trim.replace(JsonFactory.DEFAULT_QUOTE_CHAR, PolyshapeWriter.KEY_SEPERATOR).replace('\'', PolyshapeWriter.KEY_SEPERATOR).trim(), "UTF-8");
            } catch (Exception unused) {
            }
            if (str2.toLowerCase().startsWith("multipart/form-data")) {
                this.f33896u = true;
                str2 = this.f33897v.f33909d;
            }
        }
        if (this.f33886k == null) {
            this.f33886k = new Hashtable();
        }
        for (String str3 : this.f33886k.keySet()) {
            if (str3.equalsIgnoreCase(str)) {
                this.f33886k.put(str3, str2);
                return;
            }
        }
        this.f33886k.put(str, str2);
    }

    @Override // s6.j
    public String b() {
        return this.f33881f;
    }

    public void b0(boolean z10) {
        this.B = z10;
    }

    public void c0(boolean z10) {
        this.C = z10;
    }

    public void d0(int i10) {
        this.f33887l = i10;
    }

    @Override // s6.j
    public void e(int i10) {
        if (this.f33884i != i10) {
            this.f33884i = i10;
            this.f33885j = true;
        }
    }

    public void e0(String str) {
        this.f33888m = str;
    }

    @Override // s6.j
    public void f(int i10) {
        if (this.f33882g != i10) {
            this.f33882g = i10;
            this.f33885j = true;
        }
    }

    protected void f0(Exception exc) {
        d0(1);
        e0(exc.getMessage());
    }

    @Override // s6.j
    public void g(String str) {
        String str2 = this.f33880e;
        if (str2 == null || !str2.equalsIgnoreCase(str)) {
            if (str != null) {
                str = str.trim();
            }
            this.f33880e = str;
            this.f33885j = true;
            l6.j jVar = v.f30557e;
            if (jVar != null) {
                jVar.e(str, this.f33881f, this.f33886k);
            }
        }
    }

    public void g0(boolean z10) {
        this.f33885j = z10;
    }

    @Override // s6.j
    public void h(String str) {
        if (str != null) {
            str = str.trim();
        }
        this.f33889n = str;
        this.f33891p = true;
    }

    public void h0(boolean z10) {
        this.f33896u = z10;
    }

    @Override // s6.j
    public int i() {
        return this.f33884i;
    }

    public void i0(boolean z10) {
        this.A = z10;
    }

    @Override // s6.j
    public void j(long j10) {
        this.f33890o = (int) j10;
        this.f33891p = true;
    }

    public void j0(b bVar) {
        this.f33897v = bVar;
    }

    @Override // s6.j
    public void k(String str) {
        if (str != null) {
            str = str.trim();
        }
        this.f33881f = str;
        l6.j jVar = v.f30557e;
        if (jVar != null) {
            jVar.e(this.f33880e, str, this.f33886k);
        }
    }

    protected String k0(String str) {
        StringBuilder sb2;
        String trim;
        if (K()) {
            return str;
        }
        if (!b().isEmpty()) {
            if (!b().startsWith(o2.f23978c) && !b().startsWith("http")) {
                k(o2.f23978c + b());
            }
            if (str.isEmpty()) {
                return b();
            }
            if (str.startsWith(o2.f23978c)) {
                sb2 = new StringBuilder();
                sb2.append(b());
                if (b().endsWith(o2.f23978c)) {
                    str = str.substring(1);
                }
            } else {
                sb2 = new StringBuilder();
                sb2.append(b());
                if (!b().endsWith(o2.f23978c)) {
                    trim = o2.f23978c + str.trim();
                    sb2.append(trim);
                    return sb2.toString();
                }
            }
        } else {
            if (str.startsWith(o2.f23978c)) {
                return str;
            }
            sb2 = new StringBuilder();
            sb2.append(o2.f23978c);
        }
        trim = str.trim();
        sb2.append(trim);
        return sb2.toString();
    }

    @Override // s6.j
    public short l() {
        try {
            return (short) this.f33887l;
        } catch (NullPointerException unused) {
            this.f33887l = 0;
            return (short) 0;
        }
    }

    public void l0(String str) {
        this.f33899x = str;
    }

    @Override // s6.j
    public void m(int i10) {
        this.f33883h = i10;
    }

    public void m0(String str) {
        this.f33898w = str;
    }

    @Override // s6.j
    public String n() {
        return this.f33888m;
    }

    public void n0(int i10) {
        this.f33900y = i10;
    }

    @Override // s6.j
    public void o(String str) {
        if (this.f33895t == null) {
            this.f33895t = new Vector();
        }
        this.f33895t.addElement(str);
    }

    public void o0(int i10) {
        this.f33901z = i10;
    }

    public void p0(boolean z10) {
        this.f33891p = z10;
    }

    @Override // s6.j
    public void q(boolean z10) {
        this.f33892q = z10;
        this.f33885j = true;
    }

    public void q0(String str) {
        try {
            z0 z0Var = new z0(str);
            g(z0Var.k());
            e(z0Var.n());
            k(z0Var.l());
            f(z0Var.p().equalsIgnoreCase("https") ? 1 : 0);
        } catch (i0 e10) {
            System.err.println("E " + e10 + " " + str);
            e10.printStackTrace();
        }
    }

    @Override // s6.j
    public void r(int i10, String str, String str2, String str3) {
        Vector vector;
        C0287a c0287a;
        c0(true);
        if (i10 == 0) {
            if (this.G == null) {
                this.G = new Vector();
            }
            vector = this.G;
            c0287a = new C0287a(str, str2, str3);
        } else if (i10 == 1) {
            if (this.H == null) {
                this.H = new Vector();
            }
            vector = this.H;
            c0287a = new C0287a(str, str2, str3);
        } else {
            if (i10 != 2) {
                return;
            }
            if (this.I == null) {
                this.I = new Vector();
            }
            vector = this.I;
            c0287a = new C0287a(str, str2, str3);
        }
        vector.addElement(c0287a);
    }

    @Override // s6.j
    public void s(String str, String str2) {
        if (this.f33894s == null) {
            this.f33894s = new Hashtable();
        }
        this.f33894s.put(str, str2);
    }

    @Override // s6.j
    public void u(int i10, String str, String str2, String str3) {
        Vector vector;
        C0287a c0287a;
        b0(true);
        if (i10 == 0) {
            if (this.D == null) {
                this.D = new Vector();
            }
            vector = this.D;
            c0287a = new C0287a(str, str2, str3);
        } else if (i10 == 1) {
            if (this.E == null) {
                this.E = new Vector();
            }
            vector = this.E;
            c0287a = new C0287a(str, str2, str3);
        } else {
            if (i10 != 2) {
                return;
            }
            if (this.F == null) {
                this.F = new Vector();
            }
            vector = this.F;
            c0287a = new C0287a(str, str2, str3);
        }
        vector.addElement(c0287a);
    }

    public boolean y() {
        return this.B;
    }

    public boolean z() {
        return this.C;
    }
}
