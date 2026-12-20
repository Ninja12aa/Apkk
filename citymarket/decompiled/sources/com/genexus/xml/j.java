package com.genexus.xml;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.Hashtable;
import kc.l;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang.CharUtils;

/* loaded from: classes.dex */
public class j implements ic.g, kc.j, ic.f {
    private boolean B;
    private kc.f N;

    /* renamed from: k, reason: collision with root package name */
    e f7852k;

    /* renamed from: l, reason: collision with root package name */
    protected fc.j f7853l;

    /* renamed from: x, reason: collision with root package name */
    private int f7865x;

    /* renamed from: a, reason: collision with root package name */
    private final int f7842a = 1;

    /* renamed from: b, reason: collision with root package name */
    private final int f7843b = 2;

    /* renamed from: c, reason: collision with root package name */
    private final int f7844c = 3;

    /* renamed from: d, reason: collision with root package name */
    private final int f7845d = 4;

    /* renamed from: e, reason: collision with root package name */
    private final int f7846e = 5;

    /* renamed from: f, reason: collision with root package name */
    public final int f7847f = 0;

    /* renamed from: g, reason: collision with root package name */
    public final int f7848g = 1;

    /* renamed from: h, reason: collision with root package name */
    public final int f7849h = 2;

    /* renamed from: i, reason: collision with root package name */
    public final int f7850i = 3;

    /* renamed from: j, reason: collision with root package name */
    public final int f7851j = 4;

    /* renamed from: o, reason: collision with root package name */
    private h f7856o = new h();

    /* renamed from: p, reason: collision with root package name */
    private h f7857p = new h();

    /* renamed from: q, reason: collision with root package name */
    private h f7858q = new h();

    /* renamed from: r, reason: collision with root package name */
    private h f7859r = new h();

    /* renamed from: s, reason: collision with root package name */
    Hashtable f7860s = new Hashtable();

    /* renamed from: t, reason: collision with root package name */
    private StringBuffer f7861t = new StringBuffer();

    /* renamed from: u, reason: collision with root package name */
    private StringBuffer f7862u = new StringBuffer(1024);

    /* renamed from: v, reason: collision with root package name */
    private boolean f7863v = false;

    /* renamed from: w, reason: collision with root package name */
    private boolean f7864w = false;

    /* renamed from: y, reason: collision with root package name */
    private String f7866y = "";

    /* renamed from: z, reason: collision with root package name */
    private int f7867z = 0;
    private int A = 0;
    private int C = 1;
    private int D = 1;
    private boolean E = false;
    private int F = 1;
    private int G = 1;
    private int H = 1;
    private String I = "";
    private int J = 0;
    private int K = 1;
    private boolean L = false;

    /* renamed from: m, reason: collision with root package name */
    private f f7854m = new f();

    /* renamed from: n, reason: collision with root package name */
    private kc.k f7855n = null;
    private InputStream M = null;

    public j() {
        fc.j jVar = new fc.j();
        this.f7853l = jVar;
        jVar.i(this);
        this.f7853l.p(this);
        this.f7853l.c(this);
        y0(0);
        x0();
    }

    private String C0(String str) {
        if (str == null) {
            return str;
        }
        int length = str.length();
        char[] cArr = new char[length * 3];
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            char charAt = str.charAt(i11);
            if (charAt <= 127) {
                cArr[i10] = charAt;
                i10++;
            } else if (charAt <= 2047) {
                int i12 = i10 + 1;
                cArr[i10] = (char) ((charAt >> 6) | 192);
                i10 += 2;
                cArr[i12] = (char) ((charAt & '?') | 128);
            } else {
                cArr[i10] = (char) ((charAt >> '\f') | 224);
                int i13 = i10 + 2;
                cArr[i10 + 1] = (char) (((charAt >> 6) & 63) | 128);
                i10 += 3;
                cArr[i13] = (char) ((charAt & '?') | 128);
            }
        }
        return String.copyValueOf(cArr, 0, i10);
    }

    private void K() {
        int i10;
        do {
            try {
                if (this.f7865x != 0 || j0() != 0) {
                    break;
                }
            } catch (ic.k e10) {
                e = e10;
                if (this.f7865x == 0) {
                    i10 = 5;
                    this.f7865x = i10;
                    this.f7866y = e.getMessage();
                    return;
                }
                return;
            } catch (IOException e11) {
                e = e11;
                i10 = 3;
                this.f7865x = i10;
                this.f7866y = e.getMessage();
                return;
            }
        } while (this.f7853l.D(false));
        this.B = j0() == 0;
    }

    private void M() {
        if (this.f7863v) {
            String stringBuffer = this.f7862u.toString();
            int i10 = this.f7864w ? 32 : p0(stringBuffer) ? 16 : 4;
            i iVar = (i) this.f7858q.c();
            if (iVar != null) {
                iVar.j(stringBuffer);
                iVar.k(i10);
            } else {
                iVar = new i(i10, stringBuffer);
            }
            this.f7854m.a(iVar);
            this.f7862u.setLength(0);
            this.f7863v = false;
        }
    }

    private String i(boolean z10) {
        StringWriter stringWriter;
        k kVar;
        byte b10;
        if (k0() != 1) {
            return "";
        }
        if (z10) {
            stringWriter = new StringWriter();
            kVar = new k();
            kVar.o(new PrintWriter(stringWriter));
            b10 = l0();
            z0(0);
        } else {
            stringWriter = null;
            kVar = null;
            b10 = 0;
        }
        int i10 = 0;
        do {
            short k02 = k0();
            if (k02 == 1) {
                short g02 = g0();
                if (z10) {
                    if (g02 > 0) {
                        kVar.s(i0(), m0());
                    } else {
                        i10++;
                        kVar.y(i0());
                    }
                    int i11 = 1;
                    while (kVar.h() == 0) {
                        String d02 = d0(i11);
                        if (d02.length() <= 0) {
                            break;
                        }
                        kVar.p(d02, N(i11));
                        i11++;
                    }
                } else if (g02 <= 0) {
                    i10++;
                }
            } else if (k02 == 2) {
                if (z10) {
                    kVar.t();
                }
                i10--;
            } else if (k02 != 4) {
                if (k02 != 8) {
                    if (k02 != 32) {
                        if (k02 == 64 && z10) {
                            kVar.u(i0(), m0());
                        }
                    } else if (z10) {
                        kVar.q(m0());
                    }
                } else if (z10) {
                    kVar.r(m0());
                }
            } else if (z10) {
                String m02 = m0();
                if (m02.startsWith(IOUtils.LINE_SEPARATOR_WINDOWS)) {
                    m02 = m02.substring(2);
                } else if (m02.startsWith(IOUtils.LINE_SEPARATOR_UNIX)) {
                    m02 = m02.substring(1);
                }
                int length = m02.length() - 1;
                while (length >= 0 && (m02.charAt(length) == ' ' || m02.charAt(length) == '\t')) {
                    length--;
                }
                if (length < m02.length() - 1) {
                    m02 = m02.substring(0, length);
                }
                kVar.z(m02);
            }
            if (t0() <= 0) {
                break;
            }
        } while (i10 > 0);
        if (!z10) {
            return null;
        }
        kVar.f();
        String stringWriter2 = e0() == 0 ? stringWriter.toString() : "";
        try {
            stringWriter.close();
        } catch (Throwable unused) {
        }
        String str = stringWriter2 != null ? stringWriter2 : "";
        z0(b10);
        return str;
    }

    private int j0() {
        int e10 = this.f7854m.e();
        if (e10 == 0) {
            return 0;
        }
        if (this.C == 0 || this.f7854m.d(0).h() != 1) {
            return 1;
        }
        if (1 >= e10) {
            return 0;
        }
        e d10 = this.f7854m.d(1);
        if (d10.h() == 2) {
            return 2;
        }
        if (d10.h() != 4 && d10.h() != 16) {
            return 1;
        }
        if (2 >= e10) {
            return 0;
        }
        return this.f7854m.d(2).h() == 2 ? 3 : 1;
    }

    private boolean o0(char c10) {
        return c10 == ' ' || c10 == '\n' || c10 == '\t' || c10 == '\r';
    }

    private boolean p0(String str) {
        for (int i10 = 0; i10 < str.length(); i10++) {
            if (!o0(str.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    private String q0(String str) {
        int i10 = 0;
        this.f7861t.setLength(0);
        this.f7861t.append(str);
        int indexOf = str.indexOf(10, 0);
        while (indexOf >= 0) {
            this.f7861t.insert(i10 + indexOf, CharUtils.CR);
            indexOf = str.indexOf(10, indexOf + 1);
            i10++;
        }
        return this.f7861t.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0026, code lost:
    
        if (r1 != 128) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void s() {
        h hVar;
        e d10 = this.f7854m.d(0);
        int h10 = d10.h();
        if (h10 == 1) {
            hVar = this.f7856o;
        } else if (h10 != 2) {
            if (h10 != 4 && h10 != 8 && h10 != 16 && h10 != 32) {
                if (h10 == 64) {
                    hVar = this.f7859r;
                }
            }
            hVar = this.f7858q;
        } else {
            hVar = this.f7857p;
        }
        hVar.b(d10);
        this.f7854m.c();
    }

    private short u0() {
        if (this.f7865x > 0) {
            return (short) 0;
        }
        int j02 = j0();
        for (int i10 = 0; i10 < j02; i10++) {
            s();
        }
        this.C = this.D;
        K();
        int j03 = j0();
        if (j03 > 0) {
            e d10 = this.f7854m.d(0);
            this.f7852k = d10;
            if (j03 > 2) {
                d10.j(this.f7854m.d(1).i());
            }
        }
        return j03 > 0 ? (short) 1 : (short) 0;
    }

    private String w0(String str) {
        int i10 = 0;
        if (!o0(str.charAt(0)) && !o0(str.charAt(str.length() - 1))) {
            return str;
        }
        int length = str.length() - 1;
        int i11 = 0;
        while (true) {
            if (i11 >= str.length()) {
                break;
            }
            if (!o0(str.charAt(i11))) {
                i10 = i11;
                break;
            }
            i11++;
        }
        int i12 = length;
        while (true) {
            if (i12 < i10) {
                break;
            }
            if (!o0(str.charAt(i12))) {
                length = i12;
                break;
            }
            i12--;
        }
        return str.substring(i10, length + 1);
    }

    private void x0() {
        if (this.f7855n != null) {
            n();
        }
        this.B = false;
        this.f7864w = false;
        this.f7863v = false;
        this.f7862u.setLength(0);
        this.f7865x = 0;
        this.f7866y = "";
        this.f7867z = 0;
        this.A = 0;
        this.f7854m.b();
        this.L = false;
        this.f7852k = null;
    }

    @Override // ic.g
    public void A(String str, ic.i iVar, String str2, ic.a aVar) {
    }

    public void A0() {
        M();
        this.f7863v = true;
        this.f7864w = true;
    }

    @Override // ic.g
    public void B(kc.h hVar) {
    }

    public void B0(ic.c cVar, ic.d dVar) {
        this.L = true;
        M();
        a aVar = (a) this.f7856o.c();
        if (aVar == null) {
            aVar = new a(cVar.f29470c, cVar.f29468a, cVar.f29469b, cVar.f29471d, dVar, true);
            this.f7856o.a(aVar);
        } else {
            aVar.l(cVar.f29470c);
            aVar.n(cVar.f29468a);
            aVar.k(cVar.f29469b);
            aVar.m(cVar.f29471d);
            aVar.o(dVar);
            aVar.j("");
        }
        this.f7854m.a(aVar);
    }

    @Override // ic.f
    public void C(ic.a aVar) {
    }

    @Override // ic.g
    public void D(String str, String str2, String str3, ic.a aVar) {
        t(str, str2, str3);
    }

    public void E() {
        M();
        this.f7864w = false;
    }

    public void F(ic.c cVar) {
        M();
        b bVar = (b) this.f7857p.c();
        if (bVar == null) {
            bVar = new b(cVar.f29470c, cVar.f29468a, cVar.f29469b, cVar.f29471d);
        } else {
            bVar.l(cVar.f29470c);
            bVar.n(cVar.f29468a);
            bVar.k(cVar.f29469b);
            bVar.m(cVar.f29471d);
        }
        this.f7854m.a(bVar);
    }

    @Override // ic.f
    public void G(String str, ic.i iVar, ic.a aVar) {
    }

    @Override // ic.f
    public void H(String str, String str2, String str3, String[] strArr, String str4, ic.j jVar, ic.j jVar2, ic.a aVar) {
    }

    @Override // ic.g
    public void I(ic.c cVar, ic.d dVar, ic.a aVar) {
        B0(cVar, dVar);
    }

    public short J(String str) {
        e eVar = this.f7852k;
        if (eVar == null) {
            return (short) 0;
        }
        return (short) eVar.a(str);
    }

    @Override // ic.f
    public void L(ic.a aVar) {
    }

    public String N(int i10) {
        e eVar = this.f7852k;
        if (eVar == null) {
            return "";
        }
        boolean z10 = this.E;
        String b10 = eVar.b(i10 - 1);
        return z10 ? C0(b10) : b10;
    }

    @Override // ic.g
    public void O(String str, String str2, String str3, ic.a aVar) {
    }

    @Override // ic.g
    public void Q(ic.j jVar, ic.a aVar) {
        k(jVar);
    }

    public int R() {
        e eVar = this.f7852k;
        if (eVar == null) {
            return 0;
        }
        return eVar.c();
    }

    @Override // ic.f
    public void S(String str, ic.j jVar, ic.j jVar2, ic.a aVar) {
    }

    @Override // ic.f
    public void T(String str, ic.a aVar) {
    }

    public String U(int i10) {
        e eVar = this.f7852k;
        if (eVar == null) {
            return "";
        }
        boolean z10 = this.E;
        String d10 = eVar.d(i10 - 1);
        if (z10) {
            d10 = C0(d10);
        }
        return d10 == null ? "" : d10;
    }

    @Override // ic.f
    public void V(short s10, ic.a aVar) {
    }

    @Override // ic.g
    public void W(ic.h hVar, String str, ic.b bVar, ic.a aVar) {
    }

    @Override // ic.f
    public void X(ic.j jVar, ic.a aVar) {
    }

    @Override // ic.g
    public void Y(ic.c cVar, ic.d dVar, ic.a aVar) {
        x(cVar, dVar);
    }

    @Override // ic.f
    public void Z(ic.a aVar) {
    }

    @Override // ic.g, ic.f
    public void a(String str, ic.j jVar, ic.a aVar) {
        s0(str, jVar);
    }

    @Override // ic.g
    public void a0(ic.a aVar) {
    }

    @Override // kc.j
    public void b(String str, String str2, l lVar) {
        this.f7865x = 5;
        this.f7866y = lVar.getMessage();
        this.f7867z = lVar.d();
        this.A = lVar.b();
        throw new ic.k(lVar);
    }

    @Override // ic.f
    public void b0(String str, ic.i iVar, String str2, ic.a aVar) {
        System.err.println("XMLReader.unparsedEntityDecl");
    }

    @Override // ic.g
    public void c(ic.a aVar) {
        E();
    }

    @Override // ic.f
    public void c0(String str, ic.a aVar) {
    }

    @Override // ic.g
    public void d(ic.a aVar) {
        A0();
    }

    public String d0(int i10) {
        e eVar = this.f7852k;
        if (eVar == null) {
            return "";
        }
        boolean z10 = this.E;
        String e10 = eVar.e(i10 - 1);
        if (z10) {
            e10 = C0(e10);
        }
        return e10 == null ? "" : e10;
    }

    @Override // ic.g, ic.f
    public void e(String str, String str2, ic.a aVar) {
    }

    public short e0() {
        return (short) this.f7865x;
    }

    @Override // kc.j
    public void f(String str, String str2, l lVar) {
        this.f7865x = 5;
        this.f7866y = lVar.getMessage();
        this.f7867z = lVar.d();
        this.A = lVar.b();
        throw new ic.k(lVar);
    }

    public String f0() {
        return this.f7866y;
    }

    protected void finalize() {
        n();
    }

    @Override // ic.g, ic.f
    public void g(ic.j jVar, ic.a aVar) {
        r(jVar);
    }

    public short g0() {
        return j0() > 1 ? (short) 1 : (short) 0;
    }

    @Override // kc.j
    public void h(String str, String str2, l lVar) {
        this.f7865x = 5;
        this.f7866y = lVar.getMessage();
        this.f7867z = lVar.d();
        this.A = lVar.b();
        throw new ic.k(lVar);
    }

    public String h0() {
        e eVar = this.f7852k;
        if (eVar == null) {
            return "";
        }
        boolean z10 = this.E;
        String f10 = eVar.f();
        return z10 ? C0(f10) : f10;
    }

    public String i0() {
        e eVar = this.f7852k;
        if (eVar == null) {
            return "";
        }
        boolean z10 = this.E;
        String g10 = eVar.g();
        return z10 ? C0(g10) : g10;
    }

    public void k(ic.j jVar) {
        if (this.L) {
            this.f7863v = true;
            this.f7862u.append(jVar.toString());
        }
    }

    public short k0() {
        e eVar = this.f7852k;
        if (eVar != null) {
            return (short) eVar.h();
        }
        return (short) 0;
    }

    @Override // ic.g
    public void l(ic.j jVar, ic.a aVar) {
        n0(jVar);
    }

    public byte l0() {
        return (byte) this.G;
    }

    @Override // ic.f
    public void m(ic.i iVar, ic.a aVar) {
    }

    public String m0() {
        if (this.f7852k == null) {
            return "";
        }
        String i10 = (this.G <= 0 || k0() != 4) ? this.f7852k.i() : w0(this.f7852k.i());
        if (this.H == 2) {
            i10 = q0(i10);
        }
        return this.E ? C0(i10) : i10;
    }

    public void n() {
        try {
            InputStream inputStream = this.M;
            if (inputStream != null) {
                inputStream.close();
            }
            kc.k kVar = this.f7855n;
            if (kVar != null) {
                Reader c10 = kVar.c();
                if (c10 != null) {
                    c10.close();
                } else {
                    InputStream b10 = this.f7855n.b();
                    if (b10 != null) {
                        b10.close();
                    }
                }
            }
            fc.j jVar = this.f7853l;
            if (jVar != null) {
                jVar.r();
            }
        } catch (IOException e10) {
            this.f7865x = 3;
            this.f7866y = e10.getMessage();
        }
        this.f7855n = null;
    }

    public void n0(ic.j jVar) {
        k(jVar);
    }

    @Override // ic.f
    public void o(kc.f fVar) {
        this.N = fVar;
    }

    @Override // ic.g
    public void p(String str, ic.a aVar) {
    }

    @Override // ic.f
    public void q(String str, String str2, ic.a aVar) {
    }

    public void r(ic.j jVar) {
        M();
        i iVar = (i) this.f7858q.c();
        if (iVar != null) {
            iVar.j(jVar.toString());
            iVar.k(8);
        } else {
            iVar = new i(8, jVar.toString());
        }
        this.f7854m.a(iVar);
    }

    public void r0(String str) {
        x0();
        try {
            if (this.I.length() > 0) {
                this.f7855n = new kc.k((String) null, (String) null, (String) null, new StringReader(str), this.I);
            } else {
                this.f7855n = new kc.k((String) null, (String) null, (String) null, new StringReader(str), (String) null);
            }
            this.f7853l.E(this.f7855n);
        } catch (IOException e10) {
            this.f7865x = 3;
            this.f7866y = e10.getMessage();
        }
    }

    public void s0(String str, ic.j jVar) {
        M();
        g gVar = (g) this.f7859r.c();
        if (gVar == null) {
            gVar = new g(str, jVar.toString());
        } else {
            gVar.k(str);
            gVar.j(jVar.toString());
        }
        this.f7854m.a(gVar);
    }

    public void t(String str, String str2, String str3) {
        M();
        i iVar = (i) this.f7858q.c();
        if (iVar != null) {
            iVar.j(str);
            iVar.k(128);
        } else {
            iVar = new i(128, str);
        }
        this.f7854m.a(iVar);
    }

    public short t0() {
        short u02;
        do {
            u02 = u0();
            if (u02 <= 0 || this.F == 0) {
                break;
            }
        } while (k0() == 16);
        return u02;
    }

    @Override // ic.f
    public void u(String str, ic.i iVar, ic.a aVar) {
    }

    @Override // ic.f
    public void v(ic.h hVar, ic.a aVar) {
    }

    public String v0() {
        return i(true);
    }

    @Override // ic.f
    public void w(String str, ic.i iVar, String str2, ic.a aVar) {
    }

    public void x(ic.c cVar, ic.d dVar) {
        B0(cVar, dVar);
        F(cVar);
    }

    @Override // ic.g
    public void y(ic.c cVar, ic.a aVar) {
        F(cVar);
    }

    public void y0(int i10) {
        this.K = i10;
        this.f7853l.f("http://xml.org/sax/features/external-general-entities", i10 != 0);
        this.f7853l.f("http://xml.org/sax/features/external-parameter-entities", i10 != 0);
        try {
            this.f7853l.f("http://apache.org/xml/features/disallow-doctype-decl", i10 == 0);
        } catch (kc.c unused) {
        }
        this.f7853l.f("http://apache.org/xml/features/nonvalidating/load-external-dtd", i10 != 0);
    }

    @Override // ic.f
    public void z(ic.a aVar) {
    }

    public void z0(int i10) {
        this.G = i10;
    }
}
