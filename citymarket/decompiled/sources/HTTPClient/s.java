package HTTPClient;

import com.google.common.net.HttpHeaders;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.util.Enumeration;
import org.apache.commons.io.IOUtils;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes.dex */
public class s {

    /* renamed from: a, reason: collision with root package name */
    private HTTPClientModule[] f246a;

    /* renamed from: b, reason: collision with root package name */
    private int f247b;

    /* renamed from: e, reason: collision with root package name */
    private InputStream f250e;

    /* renamed from: f, reason: collision with root package name */
    private int f251f;

    /* renamed from: g, reason: collision with root package name */
    private String f252g;

    /* renamed from: h, reason: collision with root package name */
    private String f253h;

    /* renamed from: i, reason: collision with root package name */
    private z0 f254i;

    /* renamed from: s, reason: collision with root package name */
    private String f264s;

    /* renamed from: c, reason: collision with root package name */
    private k0 f248c = null;

    /* renamed from: d, reason: collision with root package name */
    m0 f249d = null;

    /* renamed from: j, reason: collision with root package name */
    private z0 f255j = null;

    /* renamed from: k, reason: collision with root package name */
    private f f256k = null;

    /* renamed from: l, reason: collision with root package name */
    private f f257l = null;

    /* renamed from: m, reason: collision with root package name */
    private int f258m = -1;

    /* renamed from: n, reason: collision with root package name */
    private byte[] f259n = null;

    /* renamed from: o, reason: collision with root package name */
    private boolean f260o = false;

    /* renamed from: p, reason: collision with root package name */
    private boolean f261p = false;

    /* renamed from: q, reason: collision with root package name */
    private boolean f262q = false;

    /* renamed from: r, reason: collision with root package name */
    private boolean f263r = false;

    /* renamed from: t, reason: collision with root package name */
    private boolean f265t = false;

    /* renamed from: u, reason: collision with root package name */
    private boolean f266u = false;

    s(HTTPClientModule[] hTTPClientModuleArr, int i10, k0 k0Var) {
        this.f254i = null;
        this.f264s = null;
        this.f246a = hTTPClientModuleArr;
        this.f247b = i10;
        try {
            int indexOf = k0Var.c().indexOf(63);
            this.f254i = new z0(k0Var.getConnection().J(), null, k0Var.getConnection().G(), k0Var.getConnection().I(), indexOf < 0 ? k0Var.c() : k0Var.c().substring(0, indexOf), indexOf >= 0 ? k0Var.c().substring(indexOf + 1) : null, null);
        } catch (i0 unused) {
        }
        this.f264s = k0Var.getMethod();
    }

    private void m(InputStream inputStream) {
        if (this.f258m == 0) {
            return;
        }
        int i10 = 0;
        if (this.f259n == null) {
            this.f259n = new byte[0];
        }
        int length = this.f259n.length;
        try {
            if (b(HttpHeaders.CONTENT_LENGTH) != null) {
                this.f259n = new byte[this.f258m];
                do {
                    length += i10;
                    i10 = inputStream.read(this.f259n, length, this.f258m - length);
                    if (i10 != -1) {
                    }
                } while (length + i10 < this.f258m);
            } else {
                do {
                    length += i10;
                    byte[] p10 = b1.p(this.f259n, length + 1000);
                    this.f259n = p10;
                    i10 = inputStream.read(p10, length, 1000);
                } while (i10 != -1);
                this.f259n = b1.p(this.f259n, length);
            }
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        } catch (IOException e10) {
            this.f259n = b1.p(this.f259n, length);
            throw e10;
        } finally {
            try {
                inputStream.close();
            } catch (IOException unused2) {
            }
        }
    }

    public synchronized byte[] a() {
        try {
            if (!this.f260o) {
                i();
            }
            if (this.f259n == null) {
                try {
                    m(this.f250e);
                    this.f250e.close();
                } catch (InterruptedIOException e10) {
                    throw e10;
                } catch (IOException e11) {
                    b0.c(2, "HResp: (\"" + this.f264s + " " + this.f254i.m() + "\")");
                    b0.e(2, "       ", e11);
                    try {
                        this.f250e.close();
                    } catch (Exception unused) {
                    }
                    throw e11;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f259n;
    }

    public String b(String str) {
        if (!this.f260o) {
            i();
        }
        return (String) this.f256k.a(str.trim());
    }

    public synchronized InputStream c() {
        try {
            if (!this.f260o) {
                i();
            }
            if (this.f259n == null) {
                return this.f250e;
            }
            a();
            return new ByteArrayInputStream(this.f259n);
        } catch (Throwable th) {
            throw th;
        }
    }

    HTTPClientModule[] d() {
        return this.f246a;
    }

    public final String e() {
        if (!this.f260o) {
            i();
        }
        return this.f252g;
    }

    public final int f() {
        if (!this.f260o) {
            i();
        }
        return this.f251f;
    }

    public synchronized String g() {
        String h10;
        try {
            String b10 = b(HttpHeaders.CONTENT_TYPE);
            if (b10 == null) {
                b10 = "application/octet-stream";
            }
            h10 = b1.h("charset", b10);
            if (h10 == null) {
                h10 = "UTF-8";
            }
        } catch (Throwable th) {
            throw th;
        }
        return new String(a(), h10);
    }

    int h() {
        return this.f247b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00d2, code lost:
    
        r5.f249d.getStatusCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00db, code lost:
    
        if (r5.f248c.f135k != false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00dd, code lost:
    
        j(r5.f249d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00e4, code lost:
    
        if (r5.f265t == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00e6, code lost:
    
        k(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00ea, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00bc, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00bd, code lost:
    
        r2 = r5.f246a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00c0, code lost:
    
        if (r0 >= r2.length) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00c4, code lost:
    
        if (r5.f262q != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x00c6, code lost:
    
        r2[r0].a(r5.f249d, r5.f248c);
        r0 = r0 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    synchronized boolean i() {
        if (this.f260o) {
            return false;
        }
        while (true) {
            int i10 = 0;
            while (true) {
                HTTPClientModule[] hTTPClientModuleArr = this.f246a;
                if (i10 < hTTPClientModuleArr.length && !this.f262q) {
                    try {
                        hTTPClientModuleArr[i10].e(this.f249d, this.f248c);
                        i10++;
                    } catch (o0 e10) {
                        if (!e10.f206g) {
                            throw e10;
                        }
                    }
                }
            }
            int i11 = 0;
            while (true) {
                HTTPClientModule[] hTTPClientModuleArr2 = this.f246a;
                if (i11 < hTTPClientModuleArr2.length && !this.f262q) {
                    int c10 = hTTPClientModuleArr2[i11].c(this.f249d, this.f248c);
                    switch (c10) {
                        case 10:
                            i11++;
                        case 11:
                            break;
                        case 12:
                            break;
                        case 13:
                        case 15:
                            this.f249d.h().close();
                            if (this.f265t) {
                                k(true);
                            }
                            k0 k0Var = this.f248c;
                            if (!k0Var.f135k) {
                                k0Var.getConnection().O(this.f248c, this, this.f249d, true);
                                if (!this.f260o) {
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                return true;
                            }
                        case 14:
                        case 16:
                            this.f249d.h().close();
                            if (this.f265t) {
                                k(true);
                            }
                            k0 k0Var2 = this.f248c;
                            if (k0Var2.f135k) {
                                return true;
                            }
                            k0Var2.getConnection().O(this.f248c, this, this.f249d, false);
                            continue;
                        default:
                            throw new Error("HTTPClient Internal Error: invalid status " + c10 + " returned by module " + this.f246a[i11].getClass().getName());
                    }
                }
            }
        }
    }

    void j(m0 m0Var) {
        if (this.f260o) {
            return;
        }
        this.f251f = m0Var.f163k;
        this.f252g = m0Var.f164l;
        this.f253h = m0Var.f165m;
        this.f255j = m0Var.f166n;
        this.f258m = m0Var.f169q;
        this.f256k = m0Var.f167o;
        this.f250e = m0Var.f157e;
        this.f259n = m0Var.f171s;
        this.f263r = m0Var.f177y;
        this.f260o = true;
    }

    void k(boolean z10) {
        if (this.f266u) {
            return;
        }
        if (!z10 && !this.f260o) {
            this.f265t = true;
            return;
        }
        int i10 = 0;
        while (true) {
            HTTPClientModule[] hTTPClientModuleArr = this.f246a;
            if (i10 >= hTTPClientModuleArr.length || this.f262q) {
                break;
            }
            hTTPClientModuleArr[i10].b(this.f249d, this.f248c);
            i10++;
        }
        this.f266u = true;
    }

    void l() {
        this.f262q = true;
    }

    void n(k0 k0Var, m0 m0Var) {
        this.f248c = k0Var;
        this.f249d = m0Var;
        m0Var.f155c = this;
        m0Var.f156d = this.f247b;
        this.f262q = m0Var.f176x;
    }

    public String toString() {
        if (!this.f260o) {
            try {
                i();
            } catch (Exception e10) {
                if (!(e10 instanceof InterruptedIOException)) {
                    b0.c(2, "HResp: (\"" + this.f264s + " " + this.f254i.m() + "\")");
                    b0.e(2, "       ", e10);
                }
                return "Failed to read headers: " + e10;
            }
        }
        String property = System.getProperty("line.separator", IOUtils.LINE_SEPARATOR_UNIX);
        StringBuffer stringBuffer = new StringBuffer(this.f253h);
        stringBuffer.append(PolyshapeWriter.KEY_SEPERATOR);
        stringBuffer.append(this.f251f);
        stringBuffer.append(PolyshapeWriter.KEY_SEPERATOR);
        stringBuffer.append(this.f252g);
        stringBuffer.append(property);
        if (this.f255j != null) {
            stringBuffer.append("Effective-URI: ");
            stringBuffer.append(this.f255j);
            stringBuffer.append(property);
        }
        Enumeration keys = this.f256k.keys();
        while (keys.hasMoreElements()) {
            String str = (String) keys.nextElement();
            stringBuffer.append(str);
            stringBuffer.append(": ");
            stringBuffer.append(this.f256k.a(str));
            stringBuffer.append(property);
        }
        return stringBuffer.toString();
    }
}
