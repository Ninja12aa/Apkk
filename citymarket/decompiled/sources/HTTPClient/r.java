package HTTPClient;

import com.google.api.client.http.HttpMethods;
import com.google.api.client.http.UrlEncodedParser;
import com.google.common.net.HttpHeaders;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.net.SocketException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.StringTokenizer;
import java.util.Vector;
import org.apache.commons.io.IOUtils;

/* loaded from: classes.dex */
public class r {
    private static String F;
    private static int G;
    private static v0 L;
    private static boolean M;
    private static boolean N;
    private static boolean O;
    private static boolean P;
    private static boolean Q;
    static boolean R;
    private static Vector T;
    private volatile m0 A;
    private volatile m0 B;
    private volatile m0 C;
    private boolean D;

    /* renamed from: a, reason: collision with root package name */
    private Object f209a;

    /* renamed from: b, reason: collision with root package name */
    private int f210b;

    /* renamed from: c, reason: collision with root package name */
    int f211c;

    /* renamed from: d, reason: collision with root package name */
    boolean f212d;

    /* renamed from: e, reason: collision with root package name */
    private String f213e;

    /* renamed from: f, reason: collision with root package name */
    private String f214f;

    /* renamed from: g, reason: collision with root package name */
    private int f215g;

    /* renamed from: h, reason: collision with root package name */
    private InetAddress f216h;

    /* renamed from: i, reason: collision with root package name */
    private int f217i;

    /* renamed from: j, reason: collision with root package name */
    private String f218j;

    /* renamed from: k, reason: collision with root package name */
    private int f219k;

    /* renamed from: l, reason: collision with root package name */
    private v0 f220l;

    /* renamed from: m, reason: collision with root package name */
    private x0 f221m;

    /* renamed from: n, reason: collision with root package name */
    a0 f222n;

    /* renamed from: o, reason: collision with root package name */
    private a0 f223o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f224p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f225q;

    /* renamed from: r, reason: collision with root package name */
    private int f226r;

    /* renamed from: s, reason: collision with root package name */
    private int f227s;

    /* renamed from: t, reason: collision with root package name */
    private int f228t;

    /* renamed from: u, reason: collision with root package name */
    private h0[] f229u;

    /* renamed from: v, reason: collision with root package name */
    private Vector f230v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f231w;

    /* renamed from: x, reason: collision with root package name */
    private w f232x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f233y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f234z;
    private static final Object E = new Object();
    private static f H = new f();
    private static Vector I = new Vector();
    private static Vector J = new Vector();
    private static Vector K = new Vector();
    private static int S = 0;
    private static boolean U = true;

    private class a extends Thread {

        /* renamed from: a, reason: collision with root package name */
        String f235a;

        /* renamed from: b, reason: collision with root package name */
        int f236b;

        /* renamed from: c, reason: collision with root package name */
        IOException f237c;

        /* renamed from: d, reason: collision with root package name */
        Socket f238d;

        /* renamed from: e, reason: collision with root package name */
        v0 f239e;

        /* renamed from: f, reason: collision with root package name */
        boolean f240f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f241g;

        a(String str, int i10, v0 v0Var) {
            super("EstablishConnection (" + str + ":" + i10 + ")");
            this.f241g = false;
            try {
                setDaemon(true);
            } catch (SecurityException unused) {
            }
            this.f235a = str;
            this.f236b = i10;
            this.f239e = v0Var;
            this.f237c = null;
            this.f238d = null;
            this.f240f = false;
        }

        void a() {
            this.f240f = true;
        }

        IOException b() {
            return this.f237c;
        }

        Socket c() {
            return this.f238d;
        }

        public void d(boolean z10) {
            this.f241g = z10;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Socket socket;
            try {
                v0 v0Var = this.f239e;
                if (v0Var == null) {
                    InetAddress[] allByName = InetAddress.getAllByName(this.f235a);
                    for (int i10 = 0; i10 < allByName.length; i10++) {
                        try {
                        } catch (SocketException e10) {
                            if (i10 == allByName.length - 1 || this.f240f) {
                                throw e10;
                            }
                        }
                        if (r.this.f210b != 1) {
                            this.f238d = r.this.f216h == null ? new Socket(allByName[i10], this.f236b) : new Socket(allByName[i10], this.f236b, r.this.f216h, r.this.f217i);
                            this.f238d.setTcpNoDelay(this.f241g);
                            break;
                        } else {
                            this.f238d = r.this.f216h == null ? r.this.f232x.b(allByName[i10], this.f236b) : r.this.f232x.c(allByName[i10], this.f236b, r.this.f216h, r.this.f217i);
                            this.f238d.setTcpNoDelay(this.f241g);
                        }
                    }
                } else {
                    this.f238d = v0Var.b(this.f235a, this.f236b);
                }
            } catch (IOException e11) {
                this.f237c = e11;
            }
            if (!this.f240f || (socket = this.f238d) == null) {
                return;
            }
            try {
                socket.close();
            } catch (IOException unused) {
            }
            this.f238d = null;
        }
    }

    private class b extends FilterOutputStream {

        /* renamed from: a, reason: collision with root package name */
        private final int f243a;

        b(OutputStream outputStream) {
            super(outputStream);
            this.f243a = 20000;
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i10, int i11) {
            while (i11 > 20000) {
                ((FilterOutputStream) this).out.write(bArr, i10, 20000);
                i10 += 20000;
                i11 -= 20000;
            }
            ((FilterOutputStream) this).out.write(bArr, i10, i11);
        }
    }

    static {
        boolean z10;
        String property;
        L = null;
        M = false;
        N = false;
        O = false;
        P = false;
        Q = false;
        R = false;
        try {
            try {
                property = System.getProperty("http.proxyHost");
            } catch (Exception unused) {
                if (Boolean.getBoolean("proxySet")) {
                    String property2 = System.getProperty("proxyHost");
                    int intValue = Integer.getInteger("proxyPort", -1).intValue();
                    b0.c(1, "Conn:  using proxy " + property2 + ":" + intValue);
                    a0(property2, intValue);
                }
            }
        } catch (Exception unused2) {
            F = null;
        }
        if (property == null) {
            throw new Exception();
        }
        int intValue2 = Integer.getInteger("http.proxyPort", -1).intValue();
        b0.c(1, "Conn:  using proxy " + property + ":" + intValue2);
        a0(property, intValue2);
        try {
            String property3 = System.getProperty("HTTPClient.nonProxyHosts");
            if (property3 == null) {
                property3 = System.getProperty("http.nonProxyHosts");
            }
            z(b1.y(property3));
        } catch (Exception unused3) {
        }
        try {
            String property4 = System.getProperty("HTTPClient.socksHost");
            if (property4 != null && property4.length() > 0) {
                int intValue3 = Integer.getInteger("HTTPClient.socksPort", -1).intValue();
                int intValue4 = Integer.getInteger("HTTPClient.socksVersion", -1).intValue();
                b0.c(1, "Conn:  using SOCKS " + property4 + ":" + intValue3);
                if (intValue4 == -1) {
                    c0(property4, intValue3);
                } else {
                    d0(property4, intValue3, intValue4);
                }
            }
        } catch (Exception unused4) {
            L = null;
        }
        String str = "HTTPClient.RetryModule|HTTPClient.CookieModule|HTTPClient.RedirectionModule|HTTPClient.AuthorizationModule|HTTPClient.DefaultModule|HTTPClient.TransferEncodingModule|HTTPClient.ContentMD5Module|HTTPClient.ContentEncodingModule";
        try {
            str = System.getProperty("HTTPClient.Modules", "HTTPClient.RetryModule|HTTPClient.CookieModule|HTTPClient.RedirectionModule|HTTPClient.AuthorizationModule|HTTPClient.DefaultModule|HTTPClient.TransferEncodingModule|HTTPClient.ContentMD5Module|HTTPClient.ContentEncodingModule");
            z10 = false;
        } catch (SecurityException unused5) {
            z10 = true;
        }
        T = new Vector();
        String[] y10 = b1.y(str);
        for (int i10 = 0; i10 < y10.length; i10++) {
            try {
                T.addElement(Class.forName(y10[i10]));
                b0.c(1, "Conn:  added module " + y10[i10]);
            } catch (ClassNotFoundException e10) {
                if (!z10) {
                    throw new NoClassDefFoundError(e10.getMessage());
                }
            }
        }
        try {
            boolean z11 = Boolean.getBoolean("HTTPClient.disable_pipelining");
            O = z11;
            if (z11) {
                b0.c(1, "Conn:  disabling pipelining");
            }
            O = true;
        } catch (Exception unused6) {
        }
        try {
            boolean z12 = Boolean.getBoolean("HTTPClient.disableKeepAlives");
            P = z12;
            if (z12) {
                b0.c(1, "Conn:  disabling keep-alives");
            }
        } catch (Exception unused7) {
        }
        try {
            boolean z13 = Boolean.getBoolean("HTTPClient.forceHTTP_1.0");
            N = z13;
            if (z13) {
                b0.c(1, "Conn:  forcing HTTP/1.0 requests");
            }
        } catch (Exception unused8) {
        }
        try {
            boolean z14 = Boolean.getBoolean("HTTPClient.dontChunkRequests");
            M = z14;
            if (z14) {
                b0.c(1, "Conn:  never chunking requests");
            }
        } catch (Exception unused9) {
        }
        try {
            if (System.getProperty("os.name").indexOf("Windows") >= 0 && System.getProperty("java.version").startsWith("1.1")) {
                Q = true;
            }
            if (Q) {
                b0.c(1, "Conn:  splitting large writes into 20K chunks (M$ bug)");
            }
        } catch (Exception unused10) {
        }
        try {
            boolean z15 = Boolean.getBoolean("HTTPClient.deferStreamed");
            R = z15;
            if (z15) {
                b0.c(1, "Conn:  enabling defered handling of responses to streamed requests");
            }
        } catch (Exception unused11) {
        }
        try {
            String property5 = System.getProperty("HTTPClient.authenticationList", null);
            if (property5 != null) {
                if (property5.startsWith("@")) {
                    property5 = w(property5.substring(1));
                }
                StringTokenizer stringTokenizer = new StringTokenizer(property5, ";");
                while (stringTokenizer.hasMoreTokens()) {
                    String trim = stringTokenizer.nextToken().trim();
                    while (trim.indexOf(",,") != -1) {
                        trim = trim.substring(0, trim.indexOf(",,")) + ",''" + trim.substring(trim.indexOf(",,") + 1);
                    }
                    StringTokenizer stringTokenizer2 = new StringTokenizer(trim, ",");
                    if (stringTokenizer2.countTokens() >= 6) {
                        String nextToken = stringTokenizer2.nextToken();
                        String nextToken2 = stringTokenizer2.nextToken();
                        if (nextToken2.indexOf("://") == -1) {
                            nextToken2 = "http://" + nextToken2;
                        }
                        String host = new URL(nextToken2).getHost();
                        int intValue5 = new Integer(stringTokenizer2.nextToken()).intValue();
                        String nextToken3 = stringTokenizer2.nextToken();
                        if (nextToken3.equals("''")) {
                            nextToken3 = "";
                        }
                        String nextToken4 = stringTokenizer2.nextToken();
                        String nextToken5 = stringTokenizer2.nextToken();
                        if (nextToken.equalsIgnoreCase("NTLM")) {
                            c.i(host, intValue5, nextToken3, nextToken4, nextToken5);
                        } else if (nextToken.equalsIgnoreCase("Digest")) {
                            c.g(host, intValue5, nextToken3, nextToken4, nextToken5);
                        } else {
                            c.e(host, intValue5, nextToken3, nextToken4, nextToken5);
                        }
                    }
                }
            }
        } catch (Exception unused12) {
        }
    }

    public r(z0 z0Var) {
        this(z0Var.p(), z0Var.k(), z0Var.n());
    }

    private m0 A(Socket[] socketArr, k0 k0Var, int i10) {
        Vector vector = new Vector();
        for (int i11 = 0; i11 < k0Var.a().length; i11++) {
            String a10 = k0Var.a()[i11].a();
            if (a10.equalsIgnoreCase(HttpHeaders.USER_AGENT) || a10.equalsIgnoreCase(HttpHeaders.PROXY_AUTHORIZATION)) {
                vector.addElement(k0Var.a()[i11]);
            }
        }
        h0[] h0VarArr = new h0[vector.size()];
        vector.copyInto(h0VarArr);
        k0 k0Var2 = new k0(this, HttpMethods.CONNECT, this.f214f + ":" + this.f215g, h0VarArr, null, null, k0Var.b());
        k0Var2.f135k = true;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(600);
        s sVar = new s(B(), i10, k0Var2);
        m0 m0Var = null;
        while (true) {
            O(k0Var2, sVar, m0Var, true);
            byteArrayOutputStream.reset();
            u(k0Var2, byteArrayOutputStream);
            b0.d(1, "Conn:  Sending SSL-Tunneling Subrequest: ", byteArrayOutputStream);
            byteArrayOutputStream.writeTo(socketArr[0].getOutputStream());
            m0Var = new m0(k0Var2, socketArr[0].getInputStream());
            if (m0Var.getStatusCode() == 200) {
                return null;
            }
            try {
                m0Var.f();
            } catch (IOException unused) {
            }
            try {
                socketArr[0].close();
            } catch (IOException unused2) {
            }
            sVar.n(k0Var2, m0Var);
            if (!sVar.i()) {
                return m0Var;
            }
            socketArr[0] = M(i10);
        }
    }

    private HTTPClientModule[] B() {
        HTTPClientModule[] hTTPClientModuleArr;
        synchronized (this.f230v) {
            hTTPClientModuleArr = new HTTPClientModule[this.f230v.size()];
            for (int i10 = 0; i10 < this.f230v.size(); i10++) {
                Class cls = (Class) this.f230v.elementAt(i10);
                try {
                    hTTPClientModuleArr[i10] = (HTTPClientModule) cls.newInstance();
                } catch (Exception e10) {
                    throw new Error("HTTPClient Internal Error: could not create instance of " + cls.getName() + " -\n" + e10);
                }
            }
        }
        return hTTPClientModuleArr;
    }

    public static Object D() {
        return E;
    }

    public static String E() {
        return F;
    }

    public static int F() {
        return G;
    }

    private Socket M(int i10) {
        int i11;
        boolean z10;
        String str = this.f218j;
        if (str != null) {
            i11 = this.f219k;
        } else {
            str = this.f214f;
            i11 = this.f215g;
        }
        b0.c(1, "Conn:  Creating Socket: " + str + ":" + i11);
        if (i10 != 0) {
            a aVar = new a(str, i11, this.f220l);
            aVar.d(this.f233y);
            aVar.start();
            try {
                aVar.join(i10);
            } catch (InterruptedException unused) {
            }
            if (aVar.b() != null) {
                throw aVar.b();
            }
            Socket c10 = aVar.c();
            if (c10 != null) {
                return c10;
            }
            aVar.a();
            Socket c11 = aVar.c();
            if (c11 != null) {
                return c11;
            }
            throw new InterruptedIOException("Connection establishment timed out");
        }
        v0 v0Var = this.f220l;
        if (v0Var != null) {
            return v0Var.b(str, i11);
        }
        InetAddress[] allByName = InetAddress.getAllByName(str);
        Socket socket = null;
        for (int i12 = 0; i12 < allByName.length; i12++) {
            try {
                if (this.f210b == 1) {
                    InetAddress inetAddress = this.f216h;
                    socket = inetAddress == null ? this.f232x.b(allByName[i12], i11) : this.f232x.c(allByName[i12], i11, inetAddress, this.f217i);
                    z10 = this.f233y;
                } else {
                    socket = this.f216h == null ? new Socket(allByName[i12], i11) : new Socket(allByName[i12], i11, this.f216h, this.f217i);
                    z10 = this.f233y;
                }
                socket.setTcpNoDelay(z10);
                break;
            } catch (SocketException e10) {
                if (i12 == allByName.length - 1) {
                    throw e10;
                }
            }
        }
        return socket;
    }

    private boolean Q(String str) {
        if (H.a(str) != null) {
            return true;
        }
        for (int i10 = 0; i10 < I.size(); i10++) {
            if (str.endsWith((String) I.elementAt(i10))) {
                return true;
            }
        }
        if (J.size() == 0) {
            return false;
        }
        try {
            InetAddress[] allByName = InetAddress.getAllByName(str);
            for (int i11 = 0; i11 < J.size(); i11++) {
                byte[] bArr = (byte[]) J.elementAt(i11);
                byte[] bArr2 = (byte[]) K.elementAt(i11);
                for (InetAddress inetAddress : allByName) {
                    byte[] address = inetAddress.getAddress();
                    if (address.length == bArr.length) {
                        for (int i12 = 0; i12 < address.length; i12++) {
                            byte b10 = address[i12];
                            byte b11 = bArr2[i12];
                            if ((b10 & b11) != (b11 & bArr[i12])) {
                                break;
                            }
                        }
                        return true;
                    }
                }
            }
        } catch (UnknownHostException unused) {
        }
        return false;
    }

    private h0[] R(h0[] h0VarArr) {
        int length;
        int i10;
        h0[] h0VarArr2;
        int length2 = h0VarArr != null ? h0VarArr.length : 0;
        synchronized (this.f229u) {
            try {
                h0[] h0VarArr3 = this.f229u;
                length = h0VarArr3 != null ? h0VarArr3.length : 0;
                i10 = length2 + length;
                h0VarArr2 = new h0[i10];
                System.arraycopy(h0VarArr3, 0, h0VarArr2, 0, length);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (int i11 = 0; i11 < length2; i11++) {
            h0 h0Var = h0VarArr[i11];
            if (h0Var != null) {
                String trim = h0Var.a().trim();
                if (!trim.equalsIgnoreCase("Content-length")) {
                    int i12 = 0;
                    while (i12 < length && !h0VarArr2[i12].a().trim().equalsIgnoreCase(trim)) {
                        i12++;
                    }
                    h0VarArr2[i12] = h0VarArr[i11];
                    if (i12 == length) {
                        length++;
                    }
                }
            }
        }
        return length < i10 ? b1.u(h0VarArr2, length) : h0VarArr2;
    }

    public static void V(boolean z10) {
        U = z10;
    }

    public static void Z(boolean z10) {
        if (z10 == O) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Conn:  ");
            sb2.append(z10 ? "enabling" : "disabling");
            sb2.append("  pipelining");
            b0.c(1, sb2.toString());
        }
        O = !z10;
    }

    public static void a0(String str, int i10) {
        if (str == null || str.trim().length() == 0) {
            F = null;
            G = 80;
        } else {
            F = str.trim().toLowerCase();
            G = i10;
        }
    }

    public static void c0(String str, int i10) {
        if (i10 <= 0) {
            i10 = 1080;
        }
        if (str == null || str.length() == 0) {
            L = null;
        } else {
            L = new v0(str, i10);
        }
    }

    public static void d0(String str, int i10, int i11) {
        if (i10 <= 0) {
            i10 = 1080;
        }
        if (str == null || str.length() == 0) {
            L = null;
        } else {
            L = new v0(str, i10, i11);
        }
    }

    static final String i(int i10) {
        return "HTTP/" + (i10 >>> 16) + "." + (i10 & 65535);
    }

    private static byte[] i0(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        str.getChars(0, length, cArr, 0);
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            if (cArr[i11] == '.') {
                i10++;
            }
        }
        byte[] bArr = new byte[i10 + 1];
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < length; i14++) {
            if (cArr[i14] == '.') {
                bArr[i12] = (byte) Integer.parseInt(str.substring(i13, i14));
                i12++;
                i13 = i14 + 1;
            }
        }
        bArr[i12] = (byte) Integer.parseInt(str.substring(i13));
        return bArr;
    }

    private final String j0(String str) {
        if (str == null) {
            return "";
        }
        int indexOf = str.indexOf(35);
        if (indexOf != -1) {
            str = str.substring(0, indexOf);
        }
        return str.trim();
    }

    private void k(int i10, String str, int i11, InetAddress inetAddress, int i12) {
        this.f210b = i10;
        this.f214f = str.trim().toLowerCase();
        this.f215g = i11;
        this.f216h = inetAddress;
        this.f217i = i12;
        if (i11 == -1) {
            this.f215g = z0.f(J());
        }
        if (F == null || Q(this.f214f)) {
            U(null, 0);
        } else {
            U(F, G);
        }
        this.f220l = L;
        this.f228t = S;
        this.f230v = (Vector) T.clone();
        this.f231w = U;
        if (P) {
            W(new h0[]{new h0(HttpHeaders.CONNECTION, "close")});
        }
    }

    static final int l(String str) {
        String substring = str.substring(5);
        int indexOf = substring.indexOf(46);
        return Integer.parseInt(substring.substring(indexOf + 1)) | (Integer.parseInt(substring.substring(0, indexOf)) << 16);
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01d1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0179 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x029d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String[] u(k0 k0Var, ByteArrayOutputStream byteArrayOutputStream) {
        int i10;
        StringBuilder sb2;
        StringBuilder sb3;
        int i11;
        char c10;
        String trim;
        String str;
        String str2;
        int i12;
        int i13;
        StringBuilder sb4;
        String str3;
        int i14;
        int i15;
        int i16;
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        String[] strArr = {"", ""};
        h0[] a10 = k0Var.a();
        int i17 = -1;
        int i18 = -1;
        int i19 = -1;
        int i20 = -1;
        int i21 = -1;
        int i22 = -1;
        int i23 = -1;
        int i24 = -1;
        int i25 = -1;
        for (int i26 = 0; i26 < a10.length; i26++) {
            String lowerCase = a10[i26].a().trim().toLowerCase();
            int i27 = i24;
            if (lowerCase.equals("host")) {
                i17 = i26;
            } else if (lowerCase.equals("content-type")) {
                i22 = i26;
            } else if (lowerCase.equals("user-agent")) {
                i23 = i26;
            } else if (lowerCase.equals("connection")) {
                i18 = i26;
            } else if (lowerCase.equals("proxy-connection")) {
                i25 = i26;
            } else if (lowerCase.equals("keep-alive")) {
                i19 = i26;
            } else if (lowerCase.equals("expect")) {
                i24 = i26;
            } else if (lowerCase.equals("te")) {
                i20 = i26;
            } else if (!lowerCase.equals("transfer-encoding") && lowerCase.equals("upgrade")) {
                i21 = i26;
            }
            i24 = i27;
        }
        int i28 = i24;
        String o02 = h2.g.o0(k0Var.c());
        int i29 = i25;
        int i30 = i22;
        if (this.f218j != null) {
            i10 = i23;
            if (this.f210b != 1 && !o02.equals("*")) {
                sb2 = new StringBuilder();
                sb2.append(k0Var.getMethod());
                sb2.append(" http://");
                sb2.append(this.f214f);
                sb2.append(":");
                sb2.append(this.f215g);
                sb2.append(o02);
                sb2.append(" ");
                sb2.append(this.f213e);
                sb2.append(IOUtils.LINE_SEPARATOR_WINDOWS);
                dataOutputStream.writeBytes(sb2.toString());
                String trim2 = i17 < 0 ? a10[i17].b().trim() : this.f214f;
                int i31 = i17;
                if (this.f215g == z0.f(J())) {
                    sb3 = new StringBuilder();
                    sb3.append("Host: ");
                    sb3.append(trim2);
                    sb3.append(":");
                    sb3.append(this.f215g);
                } else {
                    sb3 = new StringBuilder();
                    sb3.append("Host: ");
                    sb3.append(trim2);
                }
                sb3.append(IOUtils.LINE_SEPARATOR_WINDOWS);
                dataOutputStream.writeBytes(sb3.toString());
                if (this.f212d || this.f211c < 65537) {
                    i11 = -1;
                } else {
                    i11 = -1;
                    if (i18 == -1) {
                        trim = null;
                        if (this.f218j != null && this.f210b != 1 && ((!this.f212d || this.f211c < 65537) && trim != null)) {
                            dataOutputStream.writeBytes("Proxy-Connection: ");
                            dataOutputStream.writeBytes(trim);
                            dataOutputStream.writeBytes(IOUtils.LINE_SEPARATOR_WINDOWS);
                            trim = null;
                        }
                        str = HttpHeaders.TE;
                        if (trim != null) {
                            try {
                                if (!b1.j(trim, HttpHeaders.TE)) {
                                    trim = trim + ", TE";
                                }
                                str = trim;
                            } catch (i0 e10) {
                                throw new IOException(e10.toString());
                            }
                        }
                        if (i21 != -1) {
                            str = str + ", Upgrade";
                        }
                        if (str != null) {
                            dataOutputStream.writeBytes("Connection: ");
                            dataOutputStream.writeBytes(str);
                            dataOutputStream.writeBytes(IOUtils.LINE_SEPARATOR_WINDOWS);
                        }
                        if (i20 != -1) {
                            dataOutputStream.writeBytes("TE: ");
                            try {
                                if (!b1.l(a10[i20].b()).contains(new u("trailers"))) {
                                    dataOutputStream.writeBytes("trailers, ");
                                }
                                str2 = a10[i20].b().trim() + IOUtils.LINE_SEPARATOR_WINDOWS;
                            } catch (i0 e11) {
                                throw new IOException(e11.toString());
                            }
                        } else {
                            str2 = "TE: trailers\r\n";
                        }
                        dataOutputStream.writeBytes(str2);
                        int i32 = i10;
                        dataOutputStream.writeBytes(i32 != -1 ? "User-Agent: " + a10[i32].b().trim() + " RPT-HTTPClient/0.3-3I" + IOUtils.LINE_SEPARATOR_WINDOWS : "User-Agent: RPT-HTTPClient/0.3-3I\r\n");
                        i12 = 0;
                        while (i12 < a10.length) {
                            int i33 = i30;
                            if (i12 == i33 || i12 == i32 || i12 == i18) {
                                i14 = i28;
                                i15 = i29;
                            } else {
                                i15 = i29;
                                if (i12 == i15 || i12 == i19) {
                                    i14 = i28;
                                } else {
                                    i14 = i28;
                                    if (i12 != i14 && i12 != i20) {
                                        i16 = i31;
                                        if (i12 != i16) {
                                            dataOutputStream.writeBytes(a10[i12].a().trim() + ": " + a10[i12].b().trim() + IOUtils.LINE_SEPARATOR_WINDOWS);
                                        }
                                        i12++;
                                        i30 = i33;
                                        i31 = i16;
                                        i28 = i14;
                                        i29 = i15;
                                    }
                                }
                            }
                            i16 = i31;
                            i12++;
                            i30 = i33;
                            i31 = i16;
                            i28 = i14;
                            i29 = i15;
                        }
                        int i34 = i28;
                        i13 = i30;
                        if (i13 != -1) {
                            dataOutputStream.writeBytes("Content-type: ");
                            dataOutputStream.writeBytes(a10[i13].b().trim());
                            dataOutputStream.writeBytes(IOUtils.LINE_SEPARATOR_WINDOWS);
                        }
                        if (k0Var.getData() == null) {
                            k0Var.getStream();
                            if (i34 != -1) {
                                try {
                                    Vector l10 = b1.l(a10[i34].b());
                                    while (l10.removeElement(new u("100-continue"))) {
                                    }
                                    if (!l10.isEmpty()) {
                                        strArr[1] = b1.a(l10);
                                        sb4 = new StringBuilder();
                                        sb4.append("Expect: ");
                                        str3 = strArr[1];
                                        sb4.append(str3);
                                        sb4.append(IOUtils.LINE_SEPARATOR_WINDOWS);
                                        dataOutputStream.writeBytes(sb4.toString());
                                    }
                                } catch (i0 e12) {
                                    throw new IOException(e12.toString());
                                }
                            }
                        } else {
                            if (k0Var.getData() == null) {
                                k0Var.getStream();
                                throw null;
                            }
                            dataOutputStream.writeBytes("Content-length: " + k0Var.getData().length + IOUtils.LINE_SEPARATOR_WINDOWS);
                            if (i34 != -1) {
                                strArr[1] = a10[i34].b().trim();
                                sb4 = new StringBuilder();
                                sb4.append("Expect: ");
                                str3 = strArr[1];
                                sb4.append(str3);
                                sb4.append(IOUtils.LINE_SEPARATOR_WINDOWS);
                                dataOutputStream.writeBytes(sb4.toString());
                            }
                        }
                        dataOutputStream.writeBytes(IOUtils.LINE_SEPARATOR_WINDOWS);
                        return strArr;
                    }
                }
                if (i18 != i11) {
                    trim = "Keep-Alive";
                    c10 = 0;
                    strArr[0] = "Keep-Alive";
                } else {
                    c10 = 0;
                    trim = a10[i18].b().trim();
                    strArr[0] = trim;
                }
                if (i19 != i11) {
                    try {
                        if (b1.j(strArr[c10], "keep-alive")) {
                            dataOutputStream.writeBytes("Keep-Alive: " + a10[i19].b().trim() + IOUtils.LINE_SEPARATOR_WINDOWS);
                        }
                    } catch (i0 e13) {
                        throw new IOException(e13.toString());
                    }
                }
                if (this.f218j != null) {
                    dataOutputStream.writeBytes("Proxy-Connection: ");
                    dataOutputStream.writeBytes(trim);
                    dataOutputStream.writeBytes(IOUtils.LINE_SEPARATOR_WINDOWS);
                    trim = null;
                }
                str = HttpHeaders.TE;
                if (trim != null) {
                }
                if (i21 != -1) {
                }
                if (str != null) {
                }
                if (i20 != -1) {
                }
                dataOutputStream.writeBytes(str2);
                int i322 = i10;
                if (i322 != -1) {
                }
                dataOutputStream.writeBytes(i322 != -1 ? "User-Agent: " + a10[i322].b().trim() + " RPT-HTTPClient/0.3-3I" + IOUtils.LINE_SEPARATOR_WINDOWS : "User-Agent: RPT-HTTPClient/0.3-3I\r\n");
                i12 = 0;
                while (i12 < a10.length) {
                }
                int i342 = i28;
                i13 = i30;
                if (i13 != -1) {
                }
                if (k0Var.getData() == null) {
                }
                dataOutputStream.writeBytes(IOUtils.LINE_SEPARATOR_WINDOWS);
                return strArr;
            }
        } else {
            i10 = i23;
        }
        sb2 = new StringBuilder();
        sb2.append(k0Var.getMethod());
        sb2.append(" ");
        sb2.append(o02);
        sb2.append(" ");
        sb2.append(this.f213e);
        sb2.append(IOUtils.LINE_SEPARATOR_WINDOWS);
        dataOutputStream.writeBytes(sb2.toString());
        if (i17 < 0) {
        }
        int i312 = i17;
        if (this.f215g == z0.f(J())) {
        }
        sb3.append(IOUtils.LINE_SEPARATOR_WINDOWS);
        dataOutputStream.writeBytes(sb3.toString());
        if (this.f212d) {
        }
        i11 = -1;
        if (i18 != i11) {
        }
        if (i19 != i11) {
        }
        if (this.f218j != null) {
        }
        str = HttpHeaders.TE;
        if (trim != null) {
        }
        if (i21 != -1) {
        }
        if (str != null) {
        }
        if (i20 != -1) {
        }
        dataOutputStream.writeBytes(str2);
        int i3222 = i10;
        if (i3222 != -1) {
        }
        dataOutputStream.writeBytes(i3222 != -1 ? "User-Agent: " + a10[i3222].b().trim() + " RPT-HTTPClient/0.3-3I" + IOUtils.LINE_SEPARATOR_WINDOWS : "User-Agent: RPT-HTTPClient/0.3-3I\r\n");
        i12 = 0;
        while (i12 < a10.length) {
        }
        int i3422 = i28;
        i13 = i30;
        if (i13 != -1) {
        }
        if (k0Var.getData() == null) {
        }
        dataOutputStream.writeBytes(IOUtils.LINE_SEPARATOR_WINDOWS);
        return strArr;
    }

    public static String w(String str) {
        if (str == null) {
            return null;
        }
        byte[] bytes = "HTTPClient-tneilCPTTH".getBytes();
        String str2 = "";
        try {
            int length = str.length();
            char[] charArray = str.toCharArray();
            int i10 = 0;
            for (char c10 : charArray) {
                if (c10 == '$') {
                    length--;
                }
            }
            int length2 = bytes.length;
            while (i10 < charArray.length) {
                char c11 = charArray[i10];
                if (c11 == '$') {
                    i10++;
                    c11 = (char) (charArray[i10] - '%');
                }
                int i11 = length + 1;
                str2 = str2 + ((char) (bytes[length % length2] ^ c11));
                i10++;
                length = i11;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return str2;
    }

    private void x(m0 m0Var) {
        String a10;
        u f10;
        String a11;
        try {
            if (this.f211c < 65537 && ((((this.f218j != null && this.f210b != 1) || (a11 = m0Var.a(HttpHeaders.CONNECTION)) == null) && (this.f218j == null || this.f210b == 1 || (a11 = m0Var.a("Proxy-Connection")) == null)) || !b1.j(a11, "keep-alive"))) {
                if (m0Var.getStatusCode() < 400) {
                    this.f225q = false;
                }
                if (this.f224p || this.f211c != 65536 || (a10 = m0Var.a("Keep-Alive")) == null || (f10 = b1.f(b1.l(a10), "max")) == null || f10.d() == null) {
                    return;
                }
                int parseInt = Integer.parseInt(f10.d());
                this.f226r = parseInt;
                this.f227s = parseInt;
                b0.c(1, "Conn:  Max Keep-Alive requests: " + this.f226r);
                return;
            }
            this.f224p = true;
            this.f225q = false;
            b0.c(1, "Conn:  Keep-Alive enabled");
            if (this.f224p) {
            }
        } catch (i0 | ClassCastException | NumberFormatException unused) {
        }
    }

    public static void y(String str) {
        byte[] bArr;
        byte[] bArr2;
        int i10;
        String lowerCase = str.trim().toLowerCase();
        if (lowerCase.charAt(0) == '.') {
            if (I.contains(lowerCase)) {
                return;
            }
            I.addElement(lowerCase);
            return;
        }
        for (int i11 = 0; i11 < lowerCase.length(); i11++) {
            if (!Character.isDigit(lowerCase.charAt(i11)) && lowerCase.charAt(i11) != '.' && lowerCase.charAt(i11) != '/') {
                H.b(lowerCase, "");
                return;
            }
        }
        int indexOf = lowerCase.indexOf(47);
        if (indexOf != -1) {
            bArr = i0(lowerCase.substring(0, indexOf));
            bArr2 = i0(lowerCase.substring(indexOf + 1));
            if (bArr.length != bArr2.length) {
                throw new i0("length of IP-address (" + bArr.length + ") != length of netmask (" + bArr2.length + ")");
            }
        } else {
            byte[] i02 = i0(lowerCase);
            int length = i02.length;
            byte[] bArr3 = new byte[length];
            for (int i12 = 0; i12 < length; i12++) {
                bArr3[i12] = -1;
            }
            bArr = i02;
            bArr2 = bArr3;
        }
        for (int i13 = 0; i13 < J.size(); i13++) {
            byte[] bArr4 = (byte[]) J.elementAt(i13);
            byte[] bArr5 = (byte[]) K.elementAt(i13);
            if (bArr4.length == bArr.length) {
                while (i10 < bArr4.length) {
                    byte b10 = bArr[i10];
                    byte b11 = bArr5[i10];
                    i10 = ((b10 & b11) == (bArr4[i10] & b11) && b11 == bArr2[i10]) ? i10 + 1 : 0;
                }
                return;
            }
        }
        J.addElement(bArr);
        K.addElement(bArr2);
    }

    public static void z(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return;
        }
        for (String str : strArr) {
            try {
                if (str != null) {
                    y(str);
                }
            } catch (i0 unused) {
            }
        }
    }

    public Object C() {
        Object obj = this.f209a;
        return obj != null ? obj : E;
    }

    public String G() {
        return this.f214f;
    }

    public boolean H() {
        return this.f234z;
    }

    public int I() {
        return this.f215g;
    }

    public String J() {
        int i10 = this.f210b;
        if (i10 == 0) {
            return "http";
        }
        if (i10 == 1) {
            return "https";
        }
        if (i10 == 2) {
            return "shttp";
        }
        if (i10 == 3) {
            return "http-ng";
        }
        throw new Error("HTTPClient Internal Error: invalid protocol " + this.f210b);
    }

    public String K() {
        return this.f218j;
    }

    public int L() {
        return this.f219k;
    }

    boolean N(k0 k0Var, m0 m0Var) {
        this.f211c = l(m0Var.k());
        this.f212d = true;
        int statusCode = m0Var.getStatusCode();
        if (this.f218j != null && this.f210b != 1 && m0Var.a(HttpHeaders.VIA) == null && statusCode != 407 && statusCode != 502 && statusCode != 504) {
            this.f211c = 65536;
        }
        b0.c(1, "Conn:  Protocol Version established: " + i(this.f211c));
        if (this.f211c != 65536) {
            return true;
        }
        if (m0Var.getStatusCode() != 400 && m0Var.getStatusCode() != 500) {
            return true;
        }
        x0 x0Var = this.f221m;
        if (x0Var != null) {
            x0Var.j(m0Var);
        }
        this.f221m = null;
        this.f213e = "HTTP/1.0";
        return false;
    }

    void O(k0 k0Var, s sVar, m0 m0Var, boolean z10) {
        m0[] m0VarArr = {m0Var};
        HTTPClientModule[] d10 = sVar.d();
        if (z10) {
            int i10 = 0;
            while (i10 < d10.length) {
                int d11 = d10[i10].d(k0Var, m0VarArr);
                switch (d11) {
                    case 0:
                        i10++;
                    case 1:
                        i10 = -1;
                        continue;
                        i10++;
                    case 2:
                        break;
                    case 3:
                    case 4:
                        m0 m0Var2 = m0VarArr[0];
                        if (m0Var2 == null) {
                            throw new Error("HTTPClient Internal Error: no response returned by module " + d10[i10].getClass().getName());
                        }
                        sVar.n(k0Var, m0Var2);
                        k0Var.getStream();
                        if (k0Var.f135k) {
                            return;
                        }
                        if (d11 == 3) {
                            sVar.i();
                            return;
                        } else {
                            sVar.j(m0VarArr[0]);
                            return;
                        }
                    case 5:
                        if (k0Var.f135k) {
                            return;
                        }
                        k0Var.getConnection().O(k0Var, sVar, m0VarArr[0], true);
                        return;
                    case 6:
                        if (k0Var.f135k) {
                            return;
                        }
                        k0Var.getConnection().O(k0Var, sVar, m0VarArr[0], false);
                        return;
                    default:
                        throw new Error("HTTPClient Internal Error: invalid status " + d11 + " returned by module " + d10[i10].getClass().getName());
                }
            }
        }
        if (k0Var.f135k) {
            return;
        }
        k0Var.getStream();
        sVar.n(k0Var, S(k0Var, sVar.h()));
        if (k0Var.f134j) {
            throw new IOException("Request aborted by user");
        }
    }

    public boolean P(z0 z0Var) {
        if (!z0Var.p().equals(J()) || !z0Var.k().equalsIgnoreCase(this.f214f)) {
            return false;
        }
        int n10 = z0Var.n();
        if (n10 == -1) {
            n10 = z0.f(z0Var.p());
        }
        return n10 == this.f215g;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:15|(3:17|(1:19)|20)|21|22|23|(1:25)|20) */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x02f0, code lost:
    
        if (r20.f225q != false) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x02fa, code lost:
    
        if (HTTPClient.x.g(r21.getMethod()) == false) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x02fe, code lost:
    
        if (r21.f133i != false) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0302, code lost:
    
        if (HTTPClient.r.O == false) goto L222;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0306, code lost:
    
        r21.getStream();
        r20.D = true;
        notify();
        HTTPClient.b0.c(1, "Conn:  Request sent");
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0314, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0304, code lost:
    
        r20.B = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x02af, code lost:
    
        if (r10 == false) goto L206;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x02b3, code lost:
    
        if (r20.f226r == (-1)) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x02b5, code lost:
    
        r0 = r20.f227s;
        r20.f227s = r0 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x02bb, code lost:
    
        if (r0 != 0) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x02be, code lost:
    
        r20.f221m.m();
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x01da, code lost:
    
        if (r11 == null) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x01e1, code lost:
    
        if (r21.getData() == null) goto L273;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x01e8, code lost:
    
        if (r21.getData().length <= 0) goto L275;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x01ea, code lost:
    
        r13 = r21.f131g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x01f0, code lost:
    
        if (r13 <= 0) goto L276;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x01f2, code lost:
    
        r15 = r13 / 100;
        r13 = r13 / r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x01f7, code lost:
    
        r18 = r10;
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x01fd, code lost:
    
        if (r8 >= r15) goto L280;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0205, code lost:
    
        if (r20.f221m.c(null) == 0) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0208, code lost:
    
        java.lang.Thread.sleep(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x021a, code lost:
    
        if (r20.f221m.c(null) != 0) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x021c, code lost:
    
        r0.write(r21.getData());
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0237, code lost:
    
        r10 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0239, code lost:
    
        r21.getStream();
        r0.flush();
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x023f, code lost:
    
        if (r11 != null) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0245, code lost:
    
        if (r20.f218j == null) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0249, code lost:
    
        if (r20.f210b == 1) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x024b, code lost:
    
        r8 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0253, code lost:
    
        r11 = new HTTPClient.m0(r21, r8, r20.f221m);
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x024d, code lost:
    
        r8 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0224, code lost:
    
        r10 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x022b, code lost:
    
        r18 = r10;
        r0.write(r21.getData());
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x020c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x020d, code lost:
    
        r10 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x0235, code lost:
    
        r18 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x01d7, code lost:
    
        r11.f156d = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x01d5, code lost:
    
        if (r11 != null) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x0123, code lost:
    
        if (r0 == null) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x0070, code lost:
    
        if (HTTPClient.b1.j(r7[0], "keep-alive") != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x02a4, code lost:
    
        r20.C = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x02a9, code lost:
    
        if (r20.f225q != false) goto L199;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x02ad, code lost:
    
        if (r20.f224p == false) goto L206;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x02c4, code lost:
    
        r20.f221m.j(r11);
        r20.f221m = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x02cd, code lost:
    
        if (r20.f226r == (-1)) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x02cf, code lost:
    
        HTTPClient.b0.c(1, "Conn:  Number of requests left: " + r20.f227s);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x02e7, code lost:
    
        if (r20.f212d != false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x02e9, code lost:
    
        r20.A = r11;
        r11.m(r21);
     */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0281 A[Catch: all -> 0x0083, TryCatch #3 {all -> 0x0083, blocks: (B:13:0x0076, B:15:0x007a, B:17:0x007e, B:20:0x00b8, B:21:0x0086, B:23:0x00aa, B:25:0x00b3, B:28:0x00ba, B:30:0x00c6, B:32:0x00fb, B:228:0x00ff, B:34:0x010f, B:40:0x011b, B:218:0x011f, B:56:0x0165, B:59:0x0169, B:61:0x0176, B:63:0x017c, B:84:0x01bb, B:88:0x02a4, B:90:0x02ab, B:92:0x02c4, B:93:0x02cb, B:95:0x02cf, B:96:0x02e5, B:98:0x02e9, B:99:0x02ee, B:101:0x02f2, B:103:0x02fc, B:105:0x0300, B:107:0x0306, B:108:0x0313, B:110:0x0304, B:112:0x02b1, B:114:0x02b5, B:117:0x02be, B:121:0x0277, B:123:0x0281, B:125:0x0285, B:127:0x0289, B:129:0x028d, B:131:0x0291, B:133:0x0295, B:135:0x02a1, B:151:0x0263, B:152:0x026b, B:156:0x01dd, B:158:0x01e3, B:160:0x01ea, B:163:0x01f2, B:169:0x01ff, B:172:0x0208, B:178:0x0214, B:180:0x021c, B:182:0x0239, B:184:0x0241, B:186:0x0247, B:189:0x024e, B:195:0x022b, B:201:0x01d7, B:213:0x026c, B:214:0x0276, B:42:0x012a, B:44:0x0132, B:46:0x0136, B:50:0x0140, B:51:0x0142, B:48:0x0144, B:54:0x0146, B:55:0x0153, B:225:0x0315, B:226:0x031c, B:232:0x0105, B:233:0x010e, B:234:0x00ca, B:236:0x00ce, B:238:0x00d2, B:240:0x00f6), top: B:12:0x0076, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0076 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02a1 A[ADDED_TO_REGION, EDGE_INSN: B:140:0x02a1->B:135:0x02a1 BREAK  A[LOOP:0: B:37:0x0117->B:133:0x0295], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x026a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    m0 S(k0 k0Var, int i10) {
        boolean z10;
        boolean z11;
        Socket g10;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(600);
        if (this.A != null) {
            try {
                b0.c(1, "Conn:  Early-stalling Request: " + k0Var.getMethod() + " " + k0Var.c());
                synchronized (this.A) {
                    try {
                        this.A.k();
                    } catch (IOException unused) {
                    }
                    this.A = null;
                }
            } catch (NullPointerException unused2) {
            }
        }
        String[] u10 = u(k0Var, byteArrayOutputStream);
        try {
            int i11 = 65537;
            int i12 = 0;
            if (this.f211c >= 65537) {
                if (b1.j(u10[0], "close")) {
                }
                z10 = true;
                synchronized (this) {
                    try {
                        if (this.B != null) {
                            if (this.f221m == null) {
                                if (this.f225q) {
                                }
                                this.B = null;
                            }
                            b0.c(1, "Conn:  Stalling Request: " + k0Var.getMethod() + " " + k0Var.c());
                            this.B.k();
                            if (this.f225q) {
                                x(this.B);
                            }
                            this.B = null;
                        }
                        if ((k0Var.getMethod().equals(HttpMethods.POST) || k0Var.f133i) && this.C != null && this.f221m != null) {
                            b0.c(1, "Conn:  Stalling Request: " + k0Var.getMethod() + " " + k0Var.c());
                            try {
                                this.C.k();
                            } catch (IOException unused3) {
                            }
                        }
                        if (!this.D) {
                            try {
                                wait();
                            } catch (InterruptedException e10) {
                                throw new IOException(e10.toString());
                            }
                        }
                        if (k0Var.f134j) {
                            throw new IOException("Request aborted by user");
                        }
                        boolean z12 = z10;
                        m0 m0Var = null;
                        int i13 = 3;
                        while (true) {
                            int i14 = i13 - 1;
                            if (i13 <= 0) {
                                break;
                            }
                            try {
                                x0 x0Var = this.f221m;
                                if (x0Var != null) {
                                    try {
                                        g10 = x0Var.g();
                                    } catch (IOException e11) {
                                        e = e11;
                                        b0.e(1, "Conn:  ", e);
                                        v(e, true);
                                        if (i14 == 0) {
                                        }
                                        throw e;
                                    }
                                }
                                g10 = M(i10);
                                if (this.f210b == 1) {
                                    if (this.f218j != null) {
                                        Socket[] socketArr = new Socket[1];
                                        socketArr[i12] = g10;
                                        m0Var = A(socketArr, k0Var, i10);
                                        if (m0Var != null) {
                                            m0Var.f176x = true;
                                            return m0Var;
                                        }
                                        g10 = socketArr[i12];
                                    }
                                    g10.setSoTimeout(i10);
                                    g10 = this.f232x.a(g10, this.f214f, this.f215g);
                                }
                                x0 x0Var2 = new x0(this.f210b, g10, this);
                                this.f221m = x0Var2;
                                this.f222n.a(x0Var2);
                                this.f227s = this.f226r;
                                try {
                                    if (k0Var.f134j) {
                                        throw new IOException("Request aborted by user");
                                    }
                                    b0.d(1, "Conn:  Sending Request: ", byteArrayOutputStream);
                                    OutputStream outputStream = g10.getOutputStream();
                                    if (Q) {
                                        outputStream = new b(outputStream);
                                    }
                                    byteArrayOutputStream.writeTo(outputStream);
                                    try {
                                        if (this.f212d && this.f211c >= i11 && b1.j(u10[1], "100-continue")) {
                                            m0 m0Var2 = new m0(k0Var, (this.f218j == null || this.f210b == 1) ? false : true, this.f221m);
                                            try {
                                                m0Var2.f156d = 60;
                                                if (m0Var2.e() != 100) {
                                                    try {
                                                        m0Var2.f156d = i12;
                                                        m0Var = m0Var2;
                                                        break;
                                                    } catch (IOException e12) {
                                                        e = e12;
                                                        m0Var = m0Var2;
                                                        b0.e(1, "Conn:  ", e);
                                                        v(e, true);
                                                        if (i14 == 0) {
                                                        }
                                                        throw e;
                                                    }
                                                }
                                                m0Var = m0Var2;
                                            } catch (i0 e13) {
                                                e = e13;
                                                m0Var = m0Var2;
                                                try {
                                                    throw new IOException(e.toString());
                                                } catch (Throwable th) {
                                                    th = th;
                                                    if (m0Var == null) {
                                                        m0Var.f156d = 0;
                                                    }
                                                    throw th;
                                                }
                                            } catch (InterruptedIOException unused4) {
                                                m0Var = m0Var2;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                m0Var = m0Var2;
                                                if (m0Var == null) {
                                                }
                                                throw th;
                                            }
                                        }
                                    } catch (i0 e14) {
                                        e = e14;
                                    } catch (InterruptedIOException unused5) {
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                } catch (IOException e15) {
                                    e = e15;
                                    z12 = z11;
                                    b0.e(1, "Conn:  ", e);
                                    v(e, true);
                                    if (i14 == 0) {
                                        break;
                                    }
                                    break;
                                    throw e;
                                }
                            } catch (IOException e16) {
                                e = e16;
                                z11 = z12;
                            }
                            b0.c(1, "Conn:  Retrying request");
                            i13 = i14;
                            i11 = 65537;
                            i12 = 0;
                        }
                        throw e;
                    } finally {
                    }
                }
            }
            if (this.f211c == 65536) {
            }
            z10 = false;
            synchronized (this) {
            }
            int i15 = i15 + 1;
        } catch (i0 e17) {
            throw new IOException(e17.toString());
        }
    }

    public void T(Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException("Context must be non-null");
        }
        if (this.f209a != null) {
            throw new IllegalStateException("Context already set");
        }
        this.f209a = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0063 A[Catch: all -> 0x0020, TryCatch #0 {all -> 0x0020, blocks: (B:26:0x0004, B:29:0x000f, B:31:0x001b, B:5:0x0027, B:12:0x0036, B:13:0x003c, B:14:0x0076, B:18:0x003f, B:19:0x0057, B:20:0x0058, B:21:0x005f, B:23:0x0063, B:24:0x006c, B:32:0x0022, B:4:0x0025), top: B:25:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006c A[Catch: all -> 0x0020, TryCatch #0 {all -> 0x0020, blocks: (B:26:0x0004, B:29:0x000f, B:31:0x001b, B:5:0x0027, B:12:0x0036, B:13:0x003c, B:14:0x0076, B:18:0x003f, B:19:0x0057, B:20:0x0058, B:21:0x005f, B:23:0x0063, B:24:0x006c, B:32:0x0022, B:4:0x0025), top: B:25:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void U(String str, int i10) {
        int i11;
        String str2;
        if (str != null) {
            try {
                if (str.trim().length() != 0) {
                    this.f218j = str.trim().toLowerCase();
                    if (i10 <= 0) {
                        this.f219k = 80;
                    } else {
                        this.f219k = i10;
                    }
                    i11 = this.f210b;
                    if (i11 != 0 || i11 == 1) {
                        if (N) {
                            this.f211c = 65537;
                            this.f212d = false;
                            str2 = "HTTP/1.1";
                        } else {
                            this.f211c = 65536;
                            this.f212d = true;
                            str2 = "HTTP/1.0";
                        }
                    } else if (i11 == 2) {
                        this.f211c = -1;
                        this.f212d = false;
                        str2 = "Secure-HTTP/1.3";
                    } else {
                        if (i11 != 3) {
                            throw new Error("HTTPClient Internal Error: invalid protocol " + this.f210b);
                        }
                        this.f211c = -1;
                        this.f212d = false;
                        str2 = "";
                    }
                    this.f213e = str2;
                    this.f225q = true;
                    this.f224p = false;
                    this.f221m = null;
                    this.A = null;
                    this.B = null;
                    this.C = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f218j = null;
        i11 = this.f210b;
        if (i11 != 0) {
        }
        if (N) {
        }
        this.f213e = str2;
        this.f225q = true;
        this.f224p = false;
        this.f221m = null;
        this.A = null;
        this.B = null;
        this.C = null;
    }

    public void W(h0[] h0VarArr) {
        int length = h0VarArr == null ? 0 : h0VarArr.length;
        h0[] h0VarArr2 = new h0[length];
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            h0 h0Var = h0VarArr[i11];
            if (h0Var != null && !h0Var.a().trim().equalsIgnoreCase("Content-length")) {
                h0VarArr2[i10] = h0VarArr[i11];
                i10++;
            }
        }
        if (i10 < length) {
            h0VarArr2 = b1.u(h0VarArr2, i10);
        }
        synchronized (this.f229u) {
            this.f229u = h0VarArr2;
        }
    }

    public void X(boolean z10) {
        this.f234z = z10;
    }

    public void Y(String str, String str2, int i10, InetAddress inetAddress, int i11) {
        int i12;
        String lowerCase = str.trim().toLowerCase();
        if (!lowerCase.equals("http") && !lowerCase.equals("https")) {
            throw new j0("Unsupported protocol '" + lowerCase + "'");
        }
        if (lowerCase.equals("http")) {
            k(0, str2, i10, inetAddress, i11);
            return;
        }
        if (lowerCase.equals("https")) {
            i12 = 1;
        } else {
            if (!lowerCase.equals("shttp")) {
                if (lowerCase.equals("http-ng")) {
                    k(3, str2, i10, inetAddress, i11);
                    return;
                }
                return;
            }
            i12 = 2;
        }
        k(i12, str2, i10, inetAddress, i11);
    }

    public s a(String str, byte[] bArr, h0[] h0VarArr) {
        return g0(HttpMethods.DELETE, j0(str), h0VarArr, bArr, null);
    }

    public s b(String str, h0[] h0VarArr) {
        return g0(HttpMethods.DELETE, j0(str), h0VarArr, null, null);
    }

    public void b0(w wVar) {
        this.f232x = wVar;
    }

    public s c(String str, String str2, byte[] bArr, h0[] h0VarArr) {
        return g0(str.trim(), j0(str2), h0VarArr, bArr, null);
    }

    public s d(String str, String str2, h0[] h0VarArr) {
        return e(str, str2, h0VarArr, null);
    }

    public s e(String str, String str2, h0[] h0VarArr, byte[] bArr) {
        String j02 = j0(str);
        if (str2 != null && str2.length() > 0) {
            j02 = j02 + "?" + j.a(str2);
        }
        return g0(HttpMethods.GET, j02, h0VarArr, bArr, null);
    }

    public void e0(boolean z10) {
        this.f233y = z10;
    }

    public s f(String str, String str2, h0[] h0VarArr) {
        return g(str, (str2 == null || str2.length() <= 0) ? null : str2.getBytes(), h0VarArr);
    }

    public void f0(int i10) {
        this.f228t = i10;
    }

    public s g(String str, byte[] bArr, h0[] h0VarArr) {
        if (bArr == null) {
            bArr = new byte[0];
        }
        return g0(HttpMethods.POST, j0(str), h0VarArr, bArr, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x01b8 A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #4 {all -> 0x0039, blocks: (B:3:0x0023, B:5:0x0029, B:6:0x0034, B:12:0x003e, B:14:0x0049, B:17:0x0055, B:18:0x005c, B:21:0x005e, B:24:0x00a5, B:38:0x0151, B:41:0x01b8, B:52:0x017d, B:53:0x0180, B:47:0x0177, B:54:0x0181, B:26:0x00ef, B:32:0x00f5, B:34:0x010f, B:35:0x0123, B:37:0x0139, B:43:0x013d, B:28:0x0155, B:29:0x015c, B:46:0x015d), top: B:2:0x0023, inners: #6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final s g0(String str, String str2, h0[] h0VarArr, byte[] bArr, v vVar) {
        s sVar;
        s sVar2;
        k0 k0Var = new k0(this, str, str2, R(h0VarArr), bArr, vVar, this.f231w);
        this.f223o.a(k0Var);
        try {
            if (this.f218j != null) {
                try {
                    sVar = new s(B(), this.f228t, k0Var);
                    try {
                        O(k0Var, sVar, null, true);
                    } catch (Exception unused) {
                        String trim = System.getProperties().getProperty("http.nonProxyHosts", "").trim();
                        String G2 = G();
                        if (("|" + trim + "|").toUpperCase().indexOf("|" + G2.toUpperCase() + "|") == -1) {
                            b0.c(1, "Conn: Attempting to bypass proxy server [" + this.f218j + ":" + this.f219k + "]. Target host:" + G() + ":" + I());
                            String str3 = this.f218j;
                            int i10 = this.f219k;
                            U(null, 0);
                            s sVar3 = new s(B(), this.f228t, k0Var);
                            O(k0Var, sVar3, null, true);
                            try {
                                if (sVar3.f() >= 500) {
                                    throw new Exception("Condorito");
                                }
                                try {
                                    b0.c(1, "Conn: Automatically adding server to ProxyBypassList: " + G2);
                                    if (!trim.endsWith("|")) {
                                        trim = trim + "|";
                                    }
                                    System.getProperties().put("http.nonProxyHosts", trim + G2);
                                    try {
                                        y(G2);
                                    } catch (Exception unused2) {
                                        b0.c(1, "Conn: Could't add dontProxyFor " + G2);
                                    }
                                    U(str3, i10);
                                } catch (Exception unused3) {
                                    sVar = sVar3;
                                    b0.c(1, "Conn: Rolling back proxy bypassing. Proxy: " + str3 + ":" + i10);
                                    U(str3, i10);
                                    sVar3 = sVar;
                                    sVar2 = sVar3;
                                    if (sVar2 == null) {
                                    }
                                    return sVar2;
                                }
                                sVar2 = sVar3;
                            } catch (Throwable th) {
                                U(str3, i10);
                                throw th;
                            }
                        } else {
                            b0.c(1, "Conn: Already attempted to bypass proxy server [" + this.f218j + ":" + this.f219k + ". Target host:" + G() + ":" + I());
                            sVar2 = sVar;
                        }
                        if (sVar2 == null) {
                            b0.c(1, "Conn: Retrying setupRequest");
                            sVar2 = new s(B(), this.f228t, k0Var);
                            O(k0Var, sVar2, null, true);
                        }
                        return sVar2;
                    }
                } catch (Exception unused4) {
                    sVar = null;
                }
                if (sVar.f() >= 500) {
                    throw new Exception("SanGuchito");
                }
                sVar2 = sVar;
                return sVar2;
            }
            sVar2 = new s(B(), this.f228t, k0Var);
            O(k0Var, sVar2, null, true);
            return sVar2;
        } finally {
            this.f223o.e(k0Var);
        }
    }

    public s h(String str, h0[] h0VarArr, h0[] h0VarArr2) {
        int i10 = 0;
        while (i10 < h0VarArr2.length && !h0VarArr2[i10].a().equalsIgnoreCase("Content-type")) {
            i10++;
        }
        if (i10 == h0VarArr2.length) {
            h0VarArr2 = b1.u(h0VarArr2, i10 + 1);
            h0VarArr2[i10] = new h0("Content-type", UrlEncodedParser.CONTENT_TYPE);
        }
        return f(str, j.f(h0VarArr), h0VarArr2);
    }

    public void h0() {
        Object b10 = this.f223o.b();
        while (true) {
            k0 k0Var = (k0) b10;
            if (k0Var == null) {
                break;
            }
            k0Var.f134j = true;
            b10 = this.f223o.d();
        }
        Object b11 = this.f222n.b();
        while (true) {
            x0 x0Var = (x0) b11;
            if (x0Var == null) {
                return;
            }
            x0Var.a();
            b11 = this.f222n.d();
        }
    }

    public s j(String str, byte[] bArr, h0[] h0VarArr) {
        if (bArr == null) {
            bArr = new byte[0];
        }
        return g0(HttpMethods.PUT, j0(str), h0VarArr, bArr, null);
    }

    public void q(String str, String str2, String str3) {
        c.f(this.f214f, this.f215g, str, str2, str3, C());
    }

    public void r(String str, String str2, String str3) {
        String str4 = this.f218j;
        if (str4 == null) {
            str4 = F;
        }
        String str5 = str4;
        int i10 = this.f219k;
        if (i10 == 0) {
            i10 = G;
        }
        c.f(str5, i10, str, str2, str3, C());
    }

    public void s(String str, String str2, String str3) {
        c.h(this.f214f, this.f215g, str, str2, str3, C());
    }

    public void t(String str, String str2, String str3) {
        String str4 = this.f218j;
        if (str4 == null) {
            str4 = F;
        }
        String str5 = str4;
        int i10 = this.f219k;
        if (i10 == 0) {
            i10 = G;
        }
        c.h(str5, i10, str, str2, str3, C());
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(J());
        sb2.append("://");
        sb2.append(G());
        if (I() != z0.f(J())) {
            str = ":" + I();
        } else {
            str = "";
        }
        sb2.append(str);
        return sb2.toString();
    }

    synchronized void v(IOException iOException, boolean z10) {
        try {
            x0 x0Var = this.f221m;
            if (x0Var != null) {
                x0Var.e(iOException, z10);
            }
            this.A = null;
            this.B = null;
            this.C = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public r(String str, String str2, int i10) {
        this(str, str2, i10, null, -1);
    }

    public r(String str, String str2, int i10, InetAddress inetAddress, int i11) {
        this.f209a = null;
        this.f218j = null;
        this.f220l = null;
        this.f221m = null;
        this.f222n = new a0();
        this.f223o = new a0();
        this.f224p = false;
        this.f225q = true;
        this.f226r = -1;
        this.f229u = new h0[0];
        this.f232x = new q();
        this.f233y = false;
        this.f234z = true;
        this.A = null;
        this.B = null;
        this.C = null;
        this.D = true;
        Y(str, str2, i10, inetAddress, i11);
    }
}
