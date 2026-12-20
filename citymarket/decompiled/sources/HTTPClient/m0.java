package HTTPClient;

import com.genexus.android.core.externalobjects.FileAPI;
import com.google.api.client.http.HttpMethods;
import com.google.api.client.http.HttpStatusCodes;
import com.google.common.net.HttpHeaders;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.medallia.digital.mobilesdk.j3;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.SequenceInputStream;
import java.io.UnsupportedEncodingException;
import java.net.ProtocolException;
import java.util.Hashtable;
import java.util.NoSuchElementException;
import java.util.StringTokenizer;
import java.util.Vector;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang.CharUtils;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes.dex */
public final class m0 implements q0, Cloneable {
    private static final Hashtable I;
    private int A;
    private StringBuffer B;
    private boolean C;
    private boolean D;
    private boolean E;
    boolean F;
    k0 G;
    boolean H;

    /* renamed from: a, reason: collision with root package name */
    private r f153a;

    /* renamed from: b, reason: collision with root package name */
    private x0 f154b;

    /* renamed from: c, reason: collision with root package name */
    s f155c;

    /* renamed from: d, reason: collision with root package name */
    int f156d;

    /* renamed from: e, reason: collision with root package name */
    public InputStream f157e;

    /* renamed from: f, reason: collision with root package name */
    private l0 f158f;

    /* renamed from: g, reason: collision with root package name */
    private String f159g;

    /* renamed from: h, reason: collision with root package name */
    String f160h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f161i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f162j;

    /* renamed from: k, reason: collision with root package name */
    int f163k;

    /* renamed from: l, reason: collision with root package name */
    String f164l;

    /* renamed from: m, reason: collision with root package name */
    String f165m;

    /* renamed from: n, reason: collision with root package name */
    z0 f166n;

    /* renamed from: o, reason: collision with root package name */
    f f167o;

    /* renamed from: p, reason: collision with root package name */
    f f168p;

    /* renamed from: q, reason: collision with root package name */
    int f169q;

    /* renamed from: r, reason: collision with root package name */
    int f170r;

    /* renamed from: s, reason: collision with root package name */
    byte[] f171s;

    /* renamed from: t, reason: collision with root package name */
    boolean f172t;

    /* renamed from: u, reason: collision with root package name */
    boolean f173u;

    /* renamed from: v, reason: collision with root package name */
    boolean f174v;

    /* renamed from: w, reason: collision with root package name */
    private IOException f175w;

    /* renamed from: x, reason: collision with root package name */
    boolean f176x;

    /* renamed from: y, reason: collision with root package name */
    boolean f177y;

    /* renamed from: z, reason: collision with root package name */
    private byte[] f178z;

    static {
        String[] strArr = {"age", FirebaseAnalytics.Param.LOCATION, "content-base", "content-length", "content-location", "content-md5", "content-range", "content-type", "date", "etag", "expires", "retry-after"};
        I = new Hashtable(12);
        for (int i10 = 0; i10 < 12; i10++) {
            Hashtable hashtable = I;
            String str = strArr[i10];
            hashtable.put(str, str);
        }
    }

    m0(k0 k0Var, InputStream inputStream) {
        this.f156d = 0;
        this.f158f = null;
        this.f163k = 0;
        this.f166n = null;
        this.f167o = new f();
        this.f168p = new f();
        this.f169q = -1;
        this.f170r = 1;
        this.f171s = null;
        this.f172t = false;
        this.f173u = false;
        this.f174v = false;
        this.f175w = null;
        this.f176x = false;
        this.f177y = false;
        this.f178z = new byte[7];
        this.A = 0;
        this.B = new StringBuffer(HttpStatusCodes.STATUS_CODE_BAD_REQUEST);
        this.C = false;
        this.D = true;
        this.E = false;
        this.F = false;
        this.G = null;
        this.H = false;
        this.f153a = k0Var.getConnection();
        this.f159g = k0Var.getMethod();
        this.f160h = k0Var.c();
        this.f161i = false;
        this.f154b = null;
        this.f162j = k0Var.getData() != null;
        this.f157e = inputStream;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00dd, code lost:
    
        if (r10.contains(new HTTPClient.u("multipart/x-byteranges")) != false) goto L57;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0160 A[Catch: all -> 0x0050, TryCatch #2 {, blocks: (B:4:0x0003, B:9:0x0009, B:11:0x000d, B:23:0x0030, B:27:0x0036, B:172:0x0043, B:33:0x006c, B:35:0x007f, B:36:0x0091, B:38:0x0097, B:40:0x00a9, B:47:0x00b5, B:49:0x00c1, B:51:0x00d2, B:55:0x00e2, B:65:0x00f9, B:67:0x0109, B:68:0x0159, B:70:0x015d, B:71:0x0165, B:73:0x016f, B:74:0x0171, B:76:0x0175, B:77:0x0181, B:80:0x01a8, B:83:0x01d0, B:84:0x0279, B:86:0x027f, B:89:0x0289, B:90:0x0293, B:93:0x02ba, B:94:0x02c3, B:97:0x01d5, B:100:0x01dd, B:102:0x01e4, B:105:0x01f8, B:107:0x01fe, B:109:0x0210, B:111:0x0218, B:114:0x021a, B:116:0x0220, B:117:0x022a, B:119:0x022f, B:122:0x0243, B:124:0x0249, B:126:0x025b, B:128:0x0263, B:131:0x0265, B:133:0x026b, B:149:0x0160, B:150:0x0113, B:153:0x011d, B:156:0x0124, B:157:0x0127, B:159:0x0131, B:161:0x0137, B:162:0x013a, B:164:0x0144, B:165:0x0157, B:175:0x004a, B:176:0x004f, B:178:0x0053, B:179:0x0069, B:199:0x02de, B:200:0x02e0, B:201:0x02e1, B:202:0x02e6, B:14:0x0012, B:187:0x02ca, B:189:0x02ce, B:190:0x02d0, B:192:0x02d4, B:194:0x02da, B:195:0x02dd), top: B:3:0x0003, inners: #0, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f9 A[Catch: all -> 0x0050, TryCatch #2 {, blocks: (B:4:0x0003, B:9:0x0009, B:11:0x000d, B:23:0x0030, B:27:0x0036, B:172:0x0043, B:33:0x006c, B:35:0x007f, B:36:0x0091, B:38:0x0097, B:40:0x00a9, B:47:0x00b5, B:49:0x00c1, B:51:0x00d2, B:55:0x00e2, B:65:0x00f9, B:67:0x0109, B:68:0x0159, B:70:0x015d, B:71:0x0165, B:73:0x016f, B:74:0x0171, B:76:0x0175, B:77:0x0181, B:80:0x01a8, B:83:0x01d0, B:84:0x0279, B:86:0x027f, B:89:0x0289, B:90:0x0293, B:93:0x02ba, B:94:0x02c3, B:97:0x01d5, B:100:0x01dd, B:102:0x01e4, B:105:0x01f8, B:107:0x01fe, B:109:0x0210, B:111:0x0218, B:114:0x021a, B:116:0x0220, B:117:0x022a, B:119:0x022f, B:122:0x0243, B:124:0x0249, B:126:0x025b, B:128:0x0263, B:131:0x0265, B:133:0x026b, B:149:0x0160, B:150:0x0113, B:153:0x011d, B:156:0x0124, B:157:0x0127, B:159:0x0131, B:161:0x0137, B:162:0x013a, B:164:0x0144, B:165:0x0157, B:175:0x004a, B:176:0x004f, B:178:0x0053, B:179:0x0069, B:199:0x02de, B:200:0x02e0, B:201:0x02e1, B:202:0x02e6, B:14:0x0012, B:187:0x02ca, B:189:0x02ce, B:190:0x02d0, B:192:0x02d4, B:194:0x02da, B:195:0x02dd), top: B:3:0x0003, inners: #0, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x015d A[Catch: all -> 0x0050, TryCatch #2 {, blocks: (B:4:0x0003, B:9:0x0009, B:11:0x000d, B:23:0x0030, B:27:0x0036, B:172:0x0043, B:33:0x006c, B:35:0x007f, B:36:0x0091, B:38:0x0097, B:40:0x00a9, B:47:0x00b5, B:49:0x00c1, B:51:0x00d2, B:55:0x00e2, B:65:0x00f9, B:67:0x0109, B:68:0x0159, B:70:0x015d, B:71:0x0165, B:73:0x016f, B:74:0x0171, B:76:0x0175, B:77:0x0181, B:80:0x01a8, B:83:0x01d0, B:84:0x0279, B:86:0x027f, B:89:0x0289, B:90:0x0293, B:93:0x02ba, B:94:0x02c3, B:97:0x01d5, B:100:0x01dd, B:102:0x01e4, B:105:0x01f8, B:107:0x01fe, B:109:0x0210, B:111:0x0218, B:114:0x021a, B:116:0x0220, B:117:0x022a, B:119:0x022f, B:122:0x0243, B:124:0x0249, B:126:0x025b, B:128:0x0263, B:131:0x0265, B:133:0x026b, B:149:0x0160, B:150:0x0113, B:153:0x011d, B:156:0x0124, B:157:0x0127, B:159:0x0131, B:161:0x0137, B:162:0x013a, B:164:0x0144, B:165:0x0157, B:175:0x004a, B:176:0x004f, B:178:0x0053, B:179:0x0069, B:199:0x02de, B:200:0x02e0, B:201:0x02e1, B:202:0x02e6, B:14:0x0012, B:187:0x02ca, B:189:0x02ce, B:190:0x02d0, B:192:0x02d4, B:194:0x02da, B:195:0x02dd), top: B:3:0x0003, inners: #0, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x016f A[Catch: all -> 0x0050, TryCatch #2 {, blocks: (B:4:0x0003, B:9:0x0009, B:11:0x000d, B:23:0x0030, B:27:0x0036, B:172:0x0043, B:33:0x006c, B:35:0x007f, B:36:0x0091, B:38:0x0097, B:40:0x00a9, B:47:0x00b5, B:49:0x00c1, B:51:0x00d2, B:55:0x00e2, B:65:0x00f9, B:67:0x0109, B:68:0x0159, B:70:0x015d, B:71:0x0165, B:73:0x016f, B:74:0x0171, B:76:0x0175, B:77:0x0181, B:80:0x01a8, B:83:0x01d0, B:84:0x0279, B:86:0x027f, B:89:0x0289, B:90:0x0293, B:93:0x02ba, B:94:0x02c3, B:97:0x01d5, B:100:0x01dd, B:102:0x01e4, B:105:0x01f8, B:107:0x01fe, B:109:0x0210, B:111:0x0218, B:114:0x021a, B:116:0x0220, B:117:0x022a, B:119:0x022f, B:122:0x0243, B:124:0x0249, B:126:0x025b, B:128:0x0263, B:131:0x0265, B:133:0x026b, B:149:0x0160, B:150:0x0113, B:153:0x011d, B:156:0x0124, B:157:0x0127, B:159:0x0131, B:161:0x0137, B:162:0x013a, B:164:0x0144, B:165:0x0157, B:175:0x004a, B:176:0x004f, B:178:0x0053, B:179:0x0069, B:199:0x02de, B:200:0x02e0, B:201:0x02e1, B:202:0x02e6, B:14:0x0012, B:187:0x02ca, B:189:0x02ce, B:190:0x02d0, B:192:0x02d4, B:194:0x02da, B:195:0x02dd), top: B:3:0x0003, inners: #0, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0175 A[Catch: all -> 0x0050, TryCatch #2 {, blocks: (B:4:0x0003, B:9:0x0009, B:11:0x000d, B:23:0x0030, B:27:0x0036, B:172:0x0043, B:33:0x006c, B:35:0x007f, B:36:0x0091, B:38:0x0097, B:40:0x00a9, B:47:0x00b5, B:49:0x00c1, B:51:0x00d2, B:55:0x00e2, B:65:0x00f9, B:67:0x0109, B:68:0x0159, B:70:0x015d, B:71:0x0165, B:73:0x016f, B:74:0x0171, B:76:0x0175, B:77:0x0181, B:80:0x01a8, B:83:0x01d0, B:84:0x0279, B:86:0x027f, B:89:0x0289, B:90:0x0293, B:93:0x02ba, B:94:0x02c3, B:97:0x01d5, B:100:0x01dd, B:102:0x01e4, B:105:0x01f8, B:107:0x01fe, B:109:0x0210, B:111:0x0218, B:114:0x021a, B:116:0x0220, B:117:0x022a, B:119:0x022f, B:122:0x0243, B:124:0x0249, B:126:0x025b, B:128:0x0263, B:131:0x0265, B:133:0x026b, B:149:0x0160, B:150:0x0113, B:153:0x011d, B:156:0x0124, B:157:0x0127, B:159:0x0131, B:161:0x0137, B:162:0x013a, B:164:0x0144, B:165:0x0157, B:175:0x004a, B:176:0x004f, B:178:0x0053, B:179:0x0069, B:199:0x02de, B:200:0x02e0, B:201:0x02e1, B:202:0x02e6, B:14:0x0012, B:187:0x02ca, B:189:0x02ce, B:190:0x02d0, B:192:0x02d4, B:194:0x02da, B:195:0x02dd), top: B:3:0x0003, inners: #0, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x027f A[Catch: all -> 0x0050, TRY_LEAVE, TryCatch #2 {, blocks: (B:4:0x0003, B:9:0x0009, B:11:0x000d, B:23:0x0030, B:27:0x0036, B:172:0x0043, B:33:0x006c, B:35:0x007f, B:36:0x0091, B:38:0x0097, B:40:0x00a9, B:47:0x00b5, B:49:0x00c1, B:51:0x00d2, B:55:0x00e2, B:65:0x00f9, B:67:0x0109, B:68:0x0159, B:70:0x015d, B:71:0x0165, B:73:0x016f, B:74:0x0171, B:76:0x0175, B:77:0x0181, B:80:0x01a8, B:83:0x01d0, B:84:0x0279, B:86:0x027f, B:89:0x0289, B:90:0x0293, B:93:0x02ba, B:94:0x02c3, B:97:0x01d5, B:100:0x01dd, B:102:0x01e4, B:105:0x01f8, B:107:0x01fe, B:109:0x0210, B:111:0x0218, B:114:0x021a, B:116:0x0220, B:117:0x022a, B:119:0x022f, B:122:0x0243, B:124:0x0249, B:126:0x025b, B:128:0x0263, B:131:0x0265, B:133:0x026b, B:149:0x0160, B:150:0x0113, B:153:0x011d, B:156:0x0124, B:157:0x0127, B:159:0x0131, B:161:0x0137, B:162:0x013a, B:164:0x0144, B:165:0x0157, B:175:0x004a, B:176:0x004f, B:178:0x0053, B:179:0x0069, B:199:0x02de, B:200:0x02e0, B:201:0x02e1, B:202:0x02e6, B:14:0x0012, B:187:0x02ca, B:189:0x02ce, B:190:0x02d0, B:192:0x02d4, B:194:0x02da, B:195:0x02dd), top: B:3:0x0003, inners: #0, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01d5 A[Catch: all -> 0x0050, TryCatch #2 {, blocks: (B:4:0x0003, B:9:0x0009, B:11:0x000d, B:23:0x0030, B:27:0x0036, B:172:0x0043, B:33:0x006c, B:35:0x007f, B:36:0x0091, B:38:0x0097, B:40:0x00a9, B:47:0x00b5, B:49:0x00c1, B:51:0x00d2, B:55:0x00e2, B:65:0x00f9, B:67:0x0109, B:68:0x0159, B:70:0x015d, B:71:0x0165, B:73:0x016f, B:74:0x0171, B:76:0x0175, B:77:0x0181, B:80:0x01a8, B:83:0x01d0, B:84:0x0279, B:86:0x027f, B:89:0x0289, B:90:0x0293, B:93:0x02ba, B:94:0x02c3, B:97:0x01d5, B:100:0x01dd, B:102:0x01e4, B:105:0x01f8, B:107:0x01fe, B:109:0x0210, B:111:0x0218, B:114:0x021a, B:116:0x0220, B:117:0x022a, B:119:0x022f, B:122:0x0243, B:124:0x0249, B:126:0x025b, B:128:0x0263, B:131:0x0265, B:133:0x026b, B:149:0x0160, B:150:0x0113, B:153:0x011d, B:156:0x0124, B:157:0x0127, B:159:0x0131, B:161:0x0137, B:162:0x013a, B:164:0x0144, B:165:0x0157, B:175:0x004a, B:176:0x004f, B:178:0x0053, B:179:0x0069, B:199:0x02de, B:200:0x02e0, B:201:0x02e1, B:202:0x02e6, B:14:0x0012, B:187:0x02ca, B:189:0x02ce, B:190:0x02d0, B:192:0x02d4, B:194:0x02da, B:195:0x02dd), top: B:3:0x0003, inners: #0, #5, #6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private synchronized void g(boolean z10) {
        int i10;
        int parseInt;
        Vector vector;
        boolean z11;
        boolean z12;
        boolean z13;
        int i11;
        r rVar;
        Vector vector2;
        Vector vector3;
        String str;
        String str2;
        if (this.f173u) {
            return;
        }
        IOException iOException = this.f175w;
        if (iOException != null) {
            iOException.fillInStackTrace();
            throw this.f175w;
        }
        this.f172t = true;
        while (true) {
            try {
                try {
                    this.f167o.clear();
                    o(r(this.f157e));
                    i10 = this.f163k;
                    if (i10 != 100 || !z10) {
                        if (i10 <= 101 || i10 >= 200) {
                            break;
                        }
                    }
                } catch (IOException e10) {
                    if (!(e10 instanceof InterruptedIOException)) {
                        this.f175w = e10;
                    }
                    if (e10 instanceof ProtocolException) {
                        this.f170r = 3;
                        x0 x0Var = this.f154b;
                        if (x0Var != null) {
                            x0Var.j(this);
                        }
                    }
                    throw e10;
                }
            } catch (Throwable th) {
                this.f172t = false;
                throw th;
            }
        }
        this.f172t = false;
        if (i10 == 100) {
            return;
        }
        String str3 = (String) this.f167o.a(HttpHeaders.CONTENT_LENGTH);
        if (str3 != null) {
            try {
                parseInt = Integer.parseInt(str3);
                if (parseInt < 0) {
                    throw new NumberFormatException();
                }
            } catch (NumberFormatException unused) {
                throw new ProtocolException("Invalid Content-length header received: " + str3);
            }
        } else {
            parseInt = -1;
        }
        try {
            vector = b1.l((String) this.f167o.a(HttpHeaders.TRANSFER_ENCODING));
        } catch (i0 unused2) {
            vector = null;
        }
        if (vector != null) {
            z11 = ((u) vector.lastElement()).b().equalsIgnoreCase("chunked");
            int i12 = 0;
            z12 = true;
            while (i12 < vector.size()) {
                if (((u) vector.elementAt(i12)).b().equalsIgnoreCase("identity")) {
                    int i13 = i12 - 1;
                    vector.removeElementAt(i12);
                    i12 = i13;
                } else {
                    z12 = false;
                }
                i12++;
            }
        } else {
            z11 = false;
            z12 = true;
        }
        try {
            str2 = (String) this.f167o.a(HttpHeaders.CONTENT_TYPE);
        } catch (i0 unused3) {
        }
        if (str2 != null) {
            Vector l10 = b1.l(str2);
            if (!l10.contains(new u("multipart/byteranges"))) {
            }
            z13 = true;
            i11 = this.f163k;
            if (i11 >= 200 && i11 != 204 && i11 != 205 && i11 != 304) {
                if (!z11) {
                    this.f170r = 5;
                    vector.removeElementAt(vector.size() - 1);
                    if (vector.size() > 0) {
                        u(HttpHeaders.TRANSFER_ENCODING, b1.a(vector));
                    } else {
                        c(HttpHeaders.TRANSFER_ENCODING);
                    }
                } else if (parseInt != -1 && z12) {
                    this.f170r = 4;
                } else if (z13 && z12) {
                    this.f170r = 6;
                } else if (!this.f159g.equals(HttpMethods.HEAD)) {
                    this.f170r = 3;
                    x0 x0Var2 = this.f154b;
                    if (x0Var2 != null) {
                        x0Var2.j(this);
                    }
                    if (this.f165m.equals("HTTP/0.9")) {
                        this.f157e = new SequenceInputStream(new ByteArrayInputStream(this.f171s), this.f157e);
                        this.f171s = null;
                    }
                }
                if (this.f170r != 4) {
                    this.f169q = parseInt;
                } else {
                    c(HttpHeaders.CONTENT_LENGTH);
                }
                if (this.f159g.equals(HttpMethods.HEAD)) {
                    this.f170r = 2;
                }
                if (this.f170r == 2) {
                    this.f169q = 0;
                    this.f171s = new byte[0];
                    this.f157e.close();
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Resp:  Response entity delimiter: ");
                int i14 = this.f170r;
                sb2.append(i14 != 2 ? "No Entity" : i14 == 3 ? FileAPI.METHOD_CLOSE : i14 == 4 ? HttpHeaders.CONTENT_LENGTH : i14 == 5 ? "Chunked" : i14 == 6 ? "Multipart" : "???");
                sb2.append(" (");
                sb2.append(this.f157e.hashCode());
                sb2.append(")");
                b0.c(2, sb2.toString());
                rVar = this.f153a;
                if (rVar.f211c >= 65537) {
                    c(rVar.K() != null ? HttpHeaders.CONNECTION : "Proxy-Connection");
                    try {
                        vector2 = b1.l((String) this.f167o.a(HttpHeaders.CONNECTION));
                    } catch (i0 unused4) {
                        vector2 = null;
                    }
                    if (vector2 != null) {
                        int i15 = 0;
                        while (i15 < vector2.size()) {
                            String b10 = ((u) vector2.elementAt(i15)).b();
                            if (!b10.equalsIgnoreCase("keep-alive")) {
                                vector2.removeElementAt(i15);
                                c(b10);
                                i15--;
                            }
                            i15++;
                        }
                        if (vector2.size() > 0) {
                            u(HttpHeaders.CONNECTION, b1.a(vector2));
                        } else {
                            c(HttpHeaders.CONNECTION);
                        }
                    }
                    try {
                        vector3 = b1.l((String) this.f167o.a("Proxy-Connection"));
                    } catch (i0 unused5) {
                        vector3 = null;
                    }
                    if (vector3 != null) {
                        int i16 = 0;
                        while (i16 < vector3.size()) {
                            String b11 = ((u) vector3.elementAt(i16)).b();
                            if (!b11.equalsIgnoreCase("keep-alive")) {
                                vector3.removeElementAt(i16);
                                c(b11);
                                i16--;
                            }
                            i16++;
                        }
                        if (vector3.size() > 0) {
                            u("Proxy-Connection", b1.a(vector3));
                        } else {
                            str = "Proxy-Connection";
                        }
                    }
                    this.f173u = true;
                    if (this.H && !this.f153a.N(this.G, this)) {
                        try {
                            m0 S = this.f153a.S(this.G, this.f156d);
                            S.k();
                            this.f163k = S.f163k;
                            this.f164l = S.f164l;
                            this.f165m = S.f165m;
                            this.f166n = S.f166n;
                            this.f169q = S.f169q;
                            this.f167o = S.f167o;
                            this.f157e = S.f157e;
                            this.f171s = S.f171s;
                            this.G = null;
                        } catch (g0 e11) {
                            throw new IOException(e11.toString());
                        }
                    }
                }
                str = "Proxy-Connection";
                c(str);
                this.f173u = true;
                if (this.H) {
                    m0 S2 = this.f153a.S(this.G, this.f156d);
                    S2.k();
                    this.f163k = S2.f163k;
                    this.f164l = S2.f164l;
                    this.f165m = S2.f165m;
                    this.f166n = S2.f166n;
                    this.f169q = S2.f169q;
                    this.f167o = S2.f167o;
                    this.f157e = S2.f157e;
                    this.f171s = S2.f171s;
                    this.G = null;
                }
            }
            this.f170r = 2;
            if (this.f170r != 4) {
            }
            if (this.f159g.equals(HttpMethods.HEAD)) {
            }
            if (this.f170r == 2) {
            }
            StringBuilder sb22 = new StringBuilder();
            sb22.append("Resp:  Response entity delimiter: ");
            int i142 = this.f170r;
            sb22.append(i142 != 2 ? "No Entity" : i142 == 3 ? FileAPI.METHOD_CLOSE : i142 == 4 ? HttpHeaders.CONTENT_LENGTH : i142 == 5 ? "Chunked" : i142 == 6 ? "Multipart" : "???");
            sb22.append(" (");
            sb22.append(this.f157e.hashCode());
            sb22.append(")");
            b0.c(2, sb22.toString());
            rVar = this.f153a;
            if (rVar.f211c >= 65537) {
            }
            c(str);
            this.f173u = true;
            if (this.H) {
            }
        }
        z13 = false;
        i11 = this.f163k;
        if (i11 >= 200) {
            if (!z11) {
            }
            if (this.f170r != 4) {
            }
            if (this.f159g.equals(HttpMethods.HEAD)) {
            }
            if (this.f170r == 2) {
            }
            StringBuilder sb222 = new StringBuilder();
            sb222.append("Resp:  Response entity delimiter: ");
            int i1422 = this.f170r;
            sb222.append(i1422 != 2 ? "No Entity" : i1422 == 3 ? FileAPI.METHOD_CLOSE : i1422 == 4 ? HttpHeaders.CONTENT_LENGTH : i1422 == 5 ? "Chunked" : i1422 == 6 ? "Multipart" : "???");
            sb222.append(" (");
            sb222.append(this.f157e.hashCode());
            sb222.append(")");
            b0.c(2, sb222.toString());
            rVar = this.f153a;
            if (rVar.f211c >= 65537) {
            }
            c(str);
            this.f173u = true;
            if (this.H) {
            }
        }
        this.f170r = 2;
        if (this.f170r != 4) {
        }
        if (this.f159g.equals(HttpMethods.HEAD)) {
        }
        if (this.f170r == 2) {
        }
        StringBuilder sb2222 = new StringBuilder();
        sb2222.append("Resp:  Response entity delimiter: ");
        int i14222 = this.f170r;
        sb2222.append(i14222 != 2 ? "No Entity" : i14222 == 3 ? FileAPI.METHOD_CLOSE : i14222 == 4 ? HttpHeaders.CONTENT_LENGTH : i14222 == 5 ? "Chunked" : i14222 == 6 ? "Multipart" : "???");
        sb2222.append(" (");
        sb2222.append(this.f157e.hashCode());
        sb2222.append(")");
        b0.c(2, sb2222.toString());
        rVar = this.f153a;
        if (rVar.f211c >= 65537) {
        }
        c(str);
        this.f173u = true;
        if (this.H) {
        }
    }

    private synchronized void j() {
        l0 l0Var;
        if (this.f174v) {
            return;
        }
        IOException iOException = this.f175w;
        if (iOException != null) {
            iOException.fillInStackTrace();
            throw this.f175w;
        }
        b0.c(2, "Resp:  Reading Response trailers " + this.f157e.hashCode());
        try {
            if (!this.F && (l0Var = this.f158f) != null) {
                l0Var.b(this.f156d);
            }
            if (this.F) {
                b0.c(2, "Resp:  Parsing Response trailers from Request \"" + this.f159g + " " + this.f160h + "\":  (" + this.f157e.hashCode() + ")\n\n" + ((Object) this.B));
                n(new StringTokenizer(this.B.toString(), IOUtils.LINE_SEPARATOR_WINDOWS), this.f168p);
            }
            this.f174v = true;
        } catch (Throwable th) {
            this.f174v = true;
            throw th;
        }
    }

    private void n(StringTokenizer stringTokenizer, f fVar) {
        String str;
        while (stringTokenizer.hasMoreTokens()) {
            String nextToken = stringTokenizer.nextToken();
            int indexOf = nextToken.indexOf(58);
            if (indexOf == -1) {
                indexOf = nextToken.indexOf(32);
            }
            if (indexOf == -1) {
                throw new ProtocolException("Invalid HTTP header received: " + nextToken);
            }
            String trim = nextToken.substring(0, indexOf).trim();
            String trim2 = nextToken.substring(indexOf + 1).trim();
            if (!I.containsKey(trim.toLowerCase()) && (str = (String) fVar.a(trim)) != null) {
                trim2 = str + ", " + trim2;
            }
            fVar.b(trim, trim2);
        }
    }

    private void o(String str) {
        String str2;
        l0 l0Var;
        int i10;
        int i11;
        String str3;
        x0 x0Var;
        String str4 = "";
        StringTokenizer stringTokenizer = new StringTokenizer(str, IOUtils.LINE_SEPARATOR_WINDOWS);
        if (b0.a(2)) {
            b0.c(2, "Resp:  Parsing Response headers from Request \"" + this.f159g + " " + this.f160h + "\":  (" + this.f157e.hashCode() + ")\n\n" + str);
        }
        if (!str.regionMatches(true, 0, "HTTP/", 0, 5) && !str.regionMatches(true, 0, "HTTP ", 0, 5)) {
            this.f165m = "HTTP/0.9";
            this.f163k = HttpStatusCodes.STATUS_CODE_OK;
            this.f164l = "OK";
            try {
                this.f171s = str.getBytes("8859_1");
                return;
            } catch (UnsupportedEncodingException e10) {
                throw new Error(e10.toString());
            }
        }
        try {
            str2 = stringTokenizer.nextToken();
        } catch (NoSuchElementException unused) {
            str2 = null;
        }
        try {
            StringTokenizer stringTokenizer2 = new StringTokenizer(str2, " \t");
            this.f165m = stringTokenizer2.nextToken();
            this.f163k = Integer.valueOf(stringTokenizer2.nextToken()).intValue();
            if (this.f165m.equalsIgnoreCase("HTTP")) {
                this.f165m = "HTTP/1.0";
            }
            try {
                this.f164l = stringTokenizer2.nextToken("").trim();
            } catch (NoSuchElementException unused2) {
                this.f164l = "";
            }
            int i12 = this.f163k;
            if (i12 >= 300 && this.f162j && (((i12 != 407 && i12 != 401) || (((str3 = (String) this.f167o.a(HttpHeaders.WWW_AUTHENTICATE)) == null && (str3 = (String) this.f167o.a(HttpHeaders.PROXY_AUTHENTICATE)) == null) || !str3.startsWith("NTLM"))) && (x0Var = this.f154b) != null)) {
                x0Var.j(this);
            }
            n(stringTokenizer, this.f167o);
            boolean z10 = false;
            try {
                if (System.getProperty("HTTPClient.useBasicFirst", "false").equalsIgnoreCase("true")) {
                    String str5 = (String) this.f167o.a(HttpHeaders.PROXY_AUTHENTICATE);
                    if (str5 != null) {
                        StringTokenizer stringTokenizer3 = new StringTokenizer(str5, ",");
                        int countTokens = stringTokenizer3.countTokens();
                        String[] strArr = new String[countTokens];
                        for (int i13 = 0; i13 < countTokens; i13++) {
                            String trim = stringTokenizer3.nextToken().trim();
                            if (trim.toLowerCase().startsWith("basic")) {
                                strArr[i13] = strArr[0];
                                strArr[0] = trim;
                            } else {
                                strArr[i13] = trim;
                            }
                        }
                        String str6 = "";
                        int i14 = 0;
                        while (true) {
                            i11 = countTokens - 1;
                            if (i14 >= i11) {
                                break;
                            }
                            str6 = str6 + strArr[i14] + ", ";
                            i14++;
                        }
                        this.f167o.b(HttpHeaders.PROXY_AUTHENTICATE, str6 + strArr[i11]);
                    }
                    String str7 = (String) this.f167o.a(HttpHeaders.WWW_AUTHENTICATE);
                    if (str7 != null) {
                        StringTokenizer stringTokenizer4 = new StringTokenizer(str7, ", ");
                        int countTokens2 = stringTokenizer4.countTokens();
                        String[] strArr2 = new String[countTokens2];
                        for (int i15 = 0; i15 < countTokens2; i15++) {
                            String trim2 = stringTokenizer4.nextToken().trim();
                            if (trim2.toLowerCase().startsWith("basic")) {
                                strArr2[i15] = strArr2[0];
                                strArr2[0] = trim2;
                            } else {
                                strArr2[i15] = trim2;
                            }
                        }
                        int i16 = 0;
                        while (true) {
                            i10 = countTokens2 - 1;
                            if (i16 >= i10) {
                                break;
                            }
                            str4 = str4 + strArr2[i16] + ", ";
                            i16++;
                        }
                        this.f167o.b(HttpHeaders.WWW_AUTHENTICATE, str4 + strArr2[i10]);
                    }
                }
            } catch (Exception unused3) {
            }
            if (this.f167o.a(HttpHeaders.TRAILER) != null && (l0Var = this.f158f) != null) {
                l0Var.a();
            }
            if (!this.f165m.equalsIgnoreCase("HTTP/0.9") && !this.f165m.equalsIgnoreCase("HTTP/1.0")) {
                z10 = true;
            }
            try {
                String str8 = (String) this.f167o.a(HttpHeaders.CONNECTION);
                String str9 = (String) this.f167o.a("Proxy-Connection");
                if (!z10 || str8 == null || !b1.j(str8, "close")) {
                    if (z10) {
                        return;
                    }
                    if (!this.f161i && str8 != null && b1.j(str8, "keep-alive")) {
                        return;
                    }
                    if (this.f161i && str9 != null && b1.j(str9, "keep-alive")) {
                        return;
                    }
                }
                x0 x0Var2 = this.f154b;
                if (x0Var2 != null) {
                    x0Var2.j(this);
                }
            } catch (i0 unused4) {
            }
        } catch (NoSuchElementException unused5) {
            throw new ProtocolException("Invalid HTTP status line received: " + str2);
        }
    }

    private void p(InputStream inputStream) {
        while (true) {
            int read = inputStream.read();
            if (read == -1) {
                throw new EOFException("Encountered premature EOF while reading headers:\n" + ((Object) this.B));
            }
            if (read != 13) {
                if (read == 32 || read == 9) {
                    if (this.D) {
                        StringBuffer stringBuffer = this.B;
                        stringBuffer.setCharAt(stringBuffer.length() - 1, PolyshapeWriter.KEY_SEPERATOR);
                        this.D = false;
                    }
                } else if (read == 10) {
                    if (this.D) {
                        return;
                    }
                    this.B.append('\n');
                    this.D = true;
                    this.E = false;
                }
                if (this.E) {
                    this.B.append(CharUtils.CR);
                    this.E = false;
                }
                this.B.append((char) (read & j3.f23711c));
                this.D = false;
            } else {
                this.E = true;
            }
        }
    }

    private void q(InputStream inputStream) {
        if (this.f169q == 0) {
            return;
        }
        int i10 = 0;
        if (this.f171s == null) {
            this.f171s = new byte[0];
        }
        int length = this.f171s.length;
        try {
            if (a(HttpHeaders.CONTENT_LENGTH) != null) {
                this.f171s = new byte[this.f169q];
                do {
                    length += i10;
                    i10 = inputStream.read(this.f171s, length, this.f169q - length);
                    if (i10 != -1) {
                    }
                } while (length + i10 < this.f169q);
            } else {
                do {
                    length += i10;
                    byte[] p10 = b1.p(this.f171s, length + 1000);
                    this.f171s = p10;
                    i10 = inputStream.read(p10, length, 1000);
                } while (i10 != -1);
                this.f171s = b1.p(this.f171s, length);
            }
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        } catch (IOException e10) {
            this.f171s = b1.p(this.f171s, length);
            throw e10;
        } finally {
            try {
                inputStream.close();
            } catch (IOException unused2) {
            }
        }
    }

    private String r(InputStream inputStream) {
        StringBuilder sb2;
        String str;
        int read;
        if (this.A == 0) {
            sb2 = new StringBuilder();
            str = "Resp:  Reading Response headers ";
        } else {
            sb2 = new StringBuilder();
            str = "Resp:  Resuming reading Response headers ";
        }
        sb2.append(str);
        sb2.append(this.f157e.hashCode());
        b0.c(2, sb2.toString());
        if (!this.C) {
            try {
                if (this.A == 0) {
                    do {
                        read = inputStream.read();
                        if (read == -1) {
                            throw new EOFException("Encountered premature EOF while reading Version");
                        }
                    } while (Character.isWhitespace((char) read));
                    this.f178z[0] = (byte) read;
                    this.A = 1;
                }
                while (true) {
                    int i10 = this.A;
                    byte[] bArr = this.f178z;
                    if (i10 < bArr.length) {
                        int read2 = inputStream.read(bArr, i10, bArr.length - i10);
                        if (read2 == -1) {
                            throw new EOFException("Encountered premature EOF while reading Version");
                        }
                        this.A += read2;
                    } else {
                        int i11 = 0;
                        while (true) {
                            byte[] bArr2 = this.f178z;
                            if (i11 >= bArr2.length) {
                                break;
                            }
                            this.B.append((char) bArr2[i11]);
                            i11++;
                        }
                        this.C = true;
                    }
                }
            } catch (EOFException e10) {
                b0.e(2, "Resp:  (" + this.f157e.hashCode() + ")", e10);
                throw e10;
            }
        }
        if (this.B.toString().startsWith("HTTP/") || this.B.toString().startsWith("HTTP ")) {
            p(inputStream);
        }
        this.A = 0;
        this.C = false;
        this.D = true;
        this.E = false;
        String stringBuffer = this.B.toString();
        this.B.setLength(0);
        return stringBuffer;
    }

    @Override // HTTPClient.q0
    public String a(String str) {
        if (!this.f173u) {
            g(true);
        }
        return (String) this.f167o.a(str.trim());
    }

    @Override // HTTPClient.q0
    public String b(String str) {
        if (!this.f174v) {
            j();
        }
        return (String) this.f168p.a(str.trim());
    }

    public void c(String str) {
        this.f167o.c(str.trim());
    }

    public Object clone() {
        try {
            m0 m0Var = (m0) super.clone();
            m0Var.f167o = (f) this.f167o.clone();
            m0Var.f168p = (f) this.f168p.clone();
            return m0Var;
        } catch (CloneNotSupportedException e10) {
            throw new InternalError(e10.toString());
        }
    }

    public void d(String str) {
        this.f168p.c(str.trim());
    }

    int e() {
        g(false);
        return this.f163k;
    }

    public synchronized byte[] f() {
        try {
            if (!this.f173u) {
                g(true);
            }
            if (this.f171s == null) {
                try {
                    q(this.f157e);
                    this.f157e.close();
                } catch (InterruptedIOException e10) {
                    throw e10;
                } catch (IOException e11) {
                    b0.e(2, "Resp:  (" + this.f157e.hashCode() + ")", e11);
                    try {
                        this.f157e.close();
                    } catch (Exception unused) {
                    }
                    throw e11;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f171s;
    }

    @Override // HTTPClient.q0
    public final int getStatusCode() {
        if (!this.f173u) {
            g(true);
        }
        return this.f163k;
    }

    public synchronized InputStream h() {
        try {
            if (!this.f173u) {
                g(true);
            }
            if (this.f171s == null) {
                return this.f157e;
            }
            return new ByteArrayInputStream(this.f171s);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final String i() {
        if (!this.f173u) {
            g(true);
        }
        return this.f164l;
    }

    public final String k() {
        if (!this.f173u) {
            g(true);
        }
        return this.f165m;
    }

    public synchronized boolean l() {
        try {
            if (!this.f173u) {
                g(true);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f170r != 2;
    }

    void m(k0 k0Var) {
        this.G = k0Var;
        this.H = true;
    }

    void s(InputStream inputStream) {
        try {
            p(inputStream);
            this.F = true;
        } catch (IOException e10) {
            if (!(e10 instanceof InterruptedIOException)) {
                this.f175w = e10;
            }
            throw e10;
        }
    }

    public void t(z0 z0Var) {
        this.f166n = z0Var;
    }

    public void u(String str, String str2) {
        this.f167o.b(str.trim(), str2.trim());
    }

    m0(k0 k0Var, boolean z10, x0 x0Var) {
        this.f156d = 0;
        this.f158f = null;
        this.f163k = 0;
        this.f166n = null;
        this.f167o = new f();
        this.f168p = new f();
        this.f169q = -1;
        this.f170r = 1;
        this.f171s = null;
        this.f172t = false;
        this.f173u = false;
        this.f174v = false;
        this.f175w = null;
        this.f176x = false;
        this.f177y = false;
        this.f178z = new byte[7];
        this.A = 0;
        this.B = new StringBuffer(HttpStatusCodes.STATUS_CODE_BAD_REQUEST);
        this.C = false;
        this.D = true;
        this.E = false;
        this.F = false;
        this.G = null;
        this.H = false;
        this.f153a = k0Var.getConnection();
        this.f159g = k0Var.getMethod();
        this.f160h = k0Var.c();
        this.f161i = z10;
        this.f154b = x0Var;
        this.f162j = k0Var.getData() != null;
        x0Var.l(this, k0Var);
        l0 h10 = x0Var.h(this);
        this.f158f = h10;
        this.f157e = h10;
    }
}
