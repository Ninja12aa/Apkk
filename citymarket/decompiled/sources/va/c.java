package va;

import com.fasterxml.jackson.core.JsonFactory;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.api.client.http.HttpMethods;
import com.google.common.net.HttpHeaders;
import fb.m;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import kb.i;
import o9.k0;
import va.b0;
import va.d0;
import va.u;
import ya.d;

/* loaded from: classes3.dex */
public final class c implements Closeable, Flushable {

    /* renamed from: g, reason: collision with root package name */
    public static final b f34863g = new b(null);

    /* renamed from: a, reason: collision with root package name */
    private final ya.d f34864a;

    /* renamed from: b, reason: collision with root package name */
    private int f34865b;

    /* renamed from: c, reason: collision with root package name */
    private int f34866c;

    /* renamed from: d, reason: collision with root package name */
    private int f34867d;

    /* renamed from: e, reason: collision with root package name */
    private int f34868e;

    /* renamed from: f, reason: collision with root package name */
    private int f34869f;

    private static final class a extends e0 {

        /* renamed from: b, reason: collision with root package name */
        private final kb.h f34870b;

        /* renamed from: c, reason: collision with root package name */
        private final d.C0328d f34871c;

        /* renamed from: d, reason: collision with root package name */
        private final String f34872d;

        /* renamed from: e, reason: collision with root package name */
        private final String f34873e;

        /* renamed from: va.c$a$a, reason: collision with other inner class name */
        public static final class C0301a extends kb.l {

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ kb.d0 f34875c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0301a(kb.d0 d0Var, kb.d0 d0Var2) {
                super(d0Var2);
                this.f34875c = d0Var;
            }

            @Override // kb.l, kb.d0, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                a.this.g().close();
                super.close();
            }
        }

        public a(d.C0328d c0328d, String str, String str2) {
            aa.k.f(c0328d, "snapshot");
            this.f34871c = c0328d;
            this.f34872d = str;
            this.f34873e = str2;
            kb.d0 b10 = c0328d.b(1);
            this.f34870b = kb.q.d(new C0301a(b10, b10));
        }

        @Override // va.e0
        public long c() {
            String str = this.f34873e;
            if (str != null) {
                return wa.c.S(str, -1L);
            }
            return -1L;
        }

        @Override // va.e0
        public y d() {
            String str = this.f34872d;
            if (str != null) {
                return y.f35145g.b(str);
            }
            return null;
        }

        @Override // va.e0
        public kb.h e() {
            return this.f34870b;
        }

        public final d.C0328d g() {
            return this.f34871c;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(aa.g gVar) {
            this();
        }

        private final Set d(u uVar) {
            Set b10;
            List<String> p02;
            CharSequence G0;
            Comparator p10;
            int size = uVar.size();
            TreeSet treeSet = null;
            for (int i10 = 0; i10 < size; i10++) {
                if (ha.q.n(HttpHeaders.VARY, uVar.m(i10), true)) {
                    String q10 = uVar.q(i10);
                    if (treeSet == null) {
                        p10 = ha.q.p(aa.x.f550a);
                        treeSet = new TreeSet(p10);
                    }
                    p02 = ha.r.p0(q10, new char[]{','}, false, 0, 6, null);
                    for (String str : p02) {
                        if (str == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                        }
                        G0 = ha.r.G0(str);
                        treeSet.add(G0.toString());
                    }
                }
            }
            if (treeSet != null) {
                return treeSet;
            }
            b10 = k0.b();
            return b10;
        }

        private final u e(u uVar, u uVar2) {
            Set d10 = d(uVar2);
            if (d10.isEmpty()) {
                return wa.c.f35461b;
            }
            u.a aVar = new u.a();
            int size = uVar.size();
            for (int i10 = 0; i10 < size; i10++) {
                String m10 = uVar.m(i10);
                if (d10.contains(m10)) {
                    aVar.a(m10, uVar.q(i10));
                }
            }
            return aVar.d();
        }

        public final boolean a(d0 d0Var) {
            aa.k.f(d0Var, "$this$hasVaryAll");
            return d(d0Var.k()).contains("*");
        }

        public final String b(v vVar) {
            aa.k.f(vVar, ImagesContract.URL);
            return kb.i.f30244e.d(vVar.toString()).m().j();
        }

        public final int c(kb.h hVar) {
            aa.k.f(hVar, "source");
            try {
                long R = hVar.R();
                String x02 = hVar.x0();
                if (R >= 0 && R <= Api.BaseClientBuilder.API_PRIORITY_OTHER && x02.length() <= 0) {
                    return (int) R;
                }
                throw new IOException("expected an int but was \"" + R + x02 + JsonFactory.DEFAULT_QUOTE_CHAR);
            } catch (NumberFormatException e10) {
                throw new IOException(e10.getMessage());
            }
        }

        public final u f(d0 d0Var) {
            aa.k.f(d0Var, "$this$varyHeaders");
            d0 p10 = d0Var.p();
            aa.k.c(p10);
            return e(p10.C().f(), d0Var.k());
        }

        public final boolean g(d0 d0Var, u uVar, b0 b0Var) {
            aa.k.f(d0Var, "cachedResponse");
            aa.k.f(uVar, "cachedRequest");
            aa.k.f(b0Var, "newRequest");
            Set<String> d10 = d(d0Var.k());
            if ((d10 instanceof Collection) && d10.isEmpty()) {
                return true;
            }
            for (String str : d10) {
                if (!aa.k.a(uVar.s(str), b0Var.e(str))) {
                    return false;
                }
            }
            return true;
        }
    }

    /* renamed from: va.c$c, reason: collision with other inner class name */
    private static final class C0302c {

        /* renamed from: k, reason: collision with root package name */
        private static final String f34876k;

        /* renamed from: l, reason: collision with root package name */
        private static final String f34877l;

        /* renamed from: m, reason: collision with root package name */
        public static final a f34878m = new a(null);

        /* renamed from: a, reason: collision with root package name */
        private final String f34879a;

        /* renamed from: b, reason: collision with root package name */
        private final u f34880b;

        /* renamed from: c, reason: collision with root package name */
        private final String f34881c;

        /* renamed from: d, reason: collision with root package name */
        private final a0 f34882d;

        /* renamed from: e, reason: collision with root package name */
        private final int f34883e;

        /* renamed from: f, reason: collision with root package name */
        private final String f34884f;

        /* renamed from: g, reason: collision with root package name */
        private final u f34885g;

        /* renamed from: h, reason: collision with root package name */
        private final t f34886h;

        /* renamed from: i, reason: collision with root package name */
        private final long f34887i;

        /* renamed from: j, reason: collision with root package name */
        private final long f34888j;

        /* renamed from: va.c$c$a */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(aa.g gVar) {
                this();
            }
        }

        static {
            StringBuilder sb2 = new StringBuilder();
            m.a aVar = fb.m.f27882c;
            sb2.append(aVar.g().g());
            sb2.append("-Sent-Millis");
            f34876k = sb2.toString();
            f34877l = aVar.g().g() + "-Received-Millis";
        }

        public C0302c(kb.d0 d0Var) {
            aa.k.f(d0Var, "rawSource");
            try {
                kb.h d10 = kb.q.d(d0Var);
                this.f34879a = d10.x0();
                this.f34881c = d10.x0();
                u.a aVar = new u.a();
                int c10 = c.f34863g.c(d10);
                for (int i10 = 0; i10 < c10; i10++) {
                    aVar.b(d10.x0());
                }
                this.f34880b = aVar.d();
                bb.k a10 = bb.k.f5296d.a(d10.x0());
                this.f34882d = a10.f5297a;
                this.f34883e = a10.f5298b;
                this.f34884f = a10.f5299c;
                u.a aVar2 = new u.a();
                int c11 = c.f34863g.c(d10);
                for (int i11 = 0; i11 < c11; i11++) {
                    aVar2.b(d10.x0());
                }
                String str = f34876k;
                String e10 = aVar2.e(str);
                String str2 = f34877l;
                String e11 = aVar2.e(str2);
                aVar2.g(str);
                aVar2.g(str2);
                this.f34887i = e10 != null ? Long.parseLong(e10) : 0L;
                this.f34888j = e11 != null ? Long.parseLong(e11) : 0L;
                this.f34885g = aVar2.d();
                if (a()) {
                    String x02 = d10.x0();
                    if (x02.length() > 0) {
                        throw new IOException("expected \"\" but was \"" + x02 + JsonFactory.DEFAULT_QUOTE_CHAR);
                    }
                    this.f34886h = t.f35110e.b(!d10.K() ? g0.f34975h.a(d10.x0()) : g0.SSL_3_0, i.f35034s1.b(d10.x0()), c(d10), c(d10));
                } else {
                    this.f34886h = null;
                }
                d0Var.close();
            } catch (Throwable th) {
                d0Var.close();
                throw th;
            }
        }

        private final boolean a() {
            return ha.q.B(this.f34879a, "https://", false, 2, null);
        }

        private final List c(kb.h hVar) {
            int c10 = c.f34863g.c(hVar);
            if (c10 == -1) {
                return o9.o.h();
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(c10);
                for (int i10 = 0; i10 < c10; i10++) {
                    String x02 = hVar.x0();
                    kb.f fVar = new kb.f();
                    kb.i a10 = kb.i.f30244e.a(x02);
                    aa.k.c(a10);
                    fVar.q0(a10);
                    arrayList.add(certificateFactory.generateCertificate(fVar.V0()));
                }
                return arrayList;
            } catch (CertificateException e10) {
                throw new IOException(e10.getMessage());
            }
        }

        private final void e(kb.g gVar, List list) {
            try {
                gVar.N0(list.size()).writeByte(10);
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    byte[] encoded = ((Certificate) list.get(i10)).getEncoded();
                    i.a aVar = kb.i.f30244e;
                    aa.k.e(encoded, "bytes");
                    gVar.g0(i.a.f(aVar, encoded, 0, 0, 3, null).a()).writeByte(10);
                }
            } catch (CertificateEncodingException e10) {
                throw new IOException(e10.getMessage());
            }
        }

        public final boolean b(b0 b0Var, d0 d0Var) {
            aa.k.f(b0Var, "request");
            aa.k.f(d0Var, "response");
            return aa.k.a(this.f34879a, b0Var.j().toString()) && aa.k.a(this.f34881c, b0Var.h()) && c.f34863g.g(d0Var, this.f34880b, b0Var);
        }

        public final d0 d(d.C0328d c0328d) {
            aa.k.f(c0328d, "snapshot");
            String l10 = this.f34885g.l(HttpHeaders.CONTENT_TYPE);
            String l11 = this.f34885g.l(HttpHeaders.CONTENT_LENGTH);
            return new d0.a().r(new b0.a().m(this.f34879a).i(this.f34881c, null).h(this.f34880b).b()).p(this.f34882d).g(this.f34883e).m(this.f34884f).k(this.f34885g).b(new a(c0328d, l10, l11)).i(this.f34886h).s(this.f34887i).q(this.f34888j).c();
        }

        public final void f(d.b bVar) {
            aa.k.f(bVar, "editor");
            kb.g c10 = kb.q.c(bVar.f(0));
            try {
                c10.g0(this.f34879a).writeByte(10);
                c10.g0(this.f34881c).writeByte(10);
                c10.N0(this.f34880b.size()).writeByte(10);
                int size = this.f34880b.size();
                for (int i10 = 0; i10 < size; i10++) {
                    c10.g0(this.f34880b.m(i10)).g0(": ").g0(this.f34880b.q(i10)).writeByte(10);
                }
                c10.g0(new bb.k(this.f34882d, this.f34883e, this.f34884f).toString()).writeByte(10);
                c10.N0(this.f34885g.size() + 2).writeByte(10);
                int size2 = this.f34885g.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    c10.g0(this.f34885g.m(i11)).g0(": ").g0(this.f34885g.q(i11)).writeByte(10);
                }
                c10.g0(f34876k).g0(": ").N0(this.f34887i).writeByte(10);
                c10.g0(f34877l).g0(": ").N0(this.f34888j).writeByte(10);
                if (a()) {
                    c10.writeByte(10);
                    t tVar = this.f34886h;
                    aa.k.c(tVar);
                    c10.g0(tVar.a().c()).writeByte(10);
                    e(c10, this.f34886h.d());
                    e(c10, this.f34886h.c());
                    c10.g0(this.f34886h.e().a()).writeByte(10);
                }
                n9.u uVar = n9.u.f31761a;
                x9.c.a(c10, null);
            } finally {
            }
        }

        public C0302c(d0 d0Var) {
            aa.k.f(d0Var, "response");
            this.f34879a = d0Var.C().j().toString();
            this.f34880b = c.f34863g.f(d0Var);
            this.f34881c = d0Var.C().h();
            this.f34882d = d0Var.v();
            this.f34883e = d0Var.e();
            this.f34884f = d0Var.n();
            this.f34885g = d0Var.k();
            this.f34886h = d0Var.g();
            this.f34887i = d0Var.F();
            this.f34888j = d0Var.w();
        }
    }

    private final class d implements ya.b {

        /* renamed from: a, reason: collision with root package name */
        private final kb.b0 f34889a;

        /* renamed from: b, reason: collision with root package name */
        private final kb.b0 f34890b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f34891c;

        /* renamed from: d, reason: collision with root package name */
        private final d.b f34892d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ c f34893e;

        public static final class a extends kb.k {
            a(kb.b0 b0Var) {
                super(b0Var);
            }

            @Override // kb.k, kb.b0, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                synchronized (d.this.f34893e) {
                    if (d.this.c()) {
                        return;
                    }
                    d.this.d(true);
                    c cVar = d.this.f34893e;
                    cVar.h(cVar.d() + 1);
                    super.close();
                    d.this.f34892d.b();
                }
            }
        }

        public d(c cVar, d.b bVar) {
            aa.k.f(bVar, "editor");
            this.f34893e = cVar;
            this.f34892d = bVar;
            kb.b0 f10 = bVar.f(1);
            this.f34889a = f10;
            this.f34890b = new a(f10);
        }

        @Override // ya.b
        public kb.b0 a() {
            return this.f34890b;
        }

        @Override // ya.b
        public void abort() {
            synchronized (this.f34893e) {
                if (this.f34891c) {
                    return;
                }
                this.f34891c = true;
                c cVar = this.f34893e;
                cVar.g(cVar.c() + 1);
                wa.c.j(this.f34889a);
                try {
                    this.f34892d.a();
                } catch (IOException unused) {
                }
            }
        }

        public final boolean c() {
            return this.f34891c;
        }

        public final void d(boolean z10) {
            this.f34891c = z10;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(File file, long j10) {
        this(file, j10, eb.a.f27375a);
        aa.k.f(file, "directory");
    }

    private final void a(d.b bVar) {
        if (bVar != null) {
            try {
                bVar.a();
            } catch (IOException unused) {
            }
        }
    }

    public final d0 b(b0 b0Var) {
        aa.k.f(b0Var, "request");
        try {
            d.C0328d r10 = this.f34864a.r(f34863g.b(b0Var.j()));
            if (r10 != null) {
                try {
                    C0302c c0302c = new C0302c(r10.b(0));
                    d0 d10 = c0302c.d(r10);
                    if (c0302c.b(b0Var, d10)) {
                        return d10;
                    }
                    e0 a10 = d10.a();
                    if (a10 != null) {
                        wa.c.j(a10);
                    }
                    return null;
                } catch (IOException unused) {
                    wa.c.j(r10);
                }
            }
        } catch (IOException unused2) {
        }
        return null;
    }

    public final int c() {
        return this.f34866c;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f34864a.close();
    }

    public final int d() {
        return this.f34865b;
    }

    public final ya.b e(d0 d0Var) {
        d.b bVar;
        aa.k.f(d0Var, "response");
        String h10 = d0Var.C().h();
        if (bb.f.f5280a.a(d0Var.C().h())) {
            try {
                f(d0Var.C());
            } catch (IOException unused) {
            }
            return null;
        }
        if (!aa.k.a(h10, HttpMethods.GET)) {
            return null;
        }
        b bVar2 = f34863g;
        if (bVar2.a(d0Var)) {
            return null;
        }
        C0302c c0302c = new C0302c(d0Var);
        try {
            bVar = ya.d.p(this.f34864a, bVar2.b(d0Var.C().j()), 0L, 2, null);
            if (bVar == null) {
                return null;
            }
            try {
                c0302c.f(bVar);
                return new d(this, bVar);
            } catch (IOException unused2) {
                a(bVar);
                return null;
            }
        } catch (IOException unused3) {
            bVar = null;
        }
    }

    public final void f(b0 b0Var) {
        aa.k.f(b0Var, "request");
        this.f34864a.V(f34863g.b(b0Var.j()));
    }

    @Override // java.io.Flushable
    public void flush() {
        this.f34864a.flush();
    }

    public final void g(int i10) {
        this.f34866c = i10;
    }

    public final void h(int i10) {
        this.f34865b = i10;
    }

    public final synchronized void i() {
        this.f34868e++;
    }

    public final synchronized void j(ya.c cVar) {
        try {
            aa.k.f(cVar, "cacheStrategy");
            this.f34869f++;
            if (cVar.b() != null) {
                this.f34867d++;
            } else if (cVar.a() != null) {
                this.f34868e++;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void k(d0 d0Var, d0 d0Var2) {
        d.b bVar;
        aa.k.f(d0Var, "cached");
        aa.k.f(d0Var2, "network");
        C0302c c0302c = new C0302c(d0Var2);
        e0 a10 = d0Var.a();
        if (a10 == null) {
            throw new NullPointerException("null cannot be cast to non-null type okhttp3.Cache.CacheResponseBody");
        }
        try {
            bVar = ((a) a10).g().a();
            if (bVar != null) {
                try {
                    c0302c.f(bVar);
                    bVar.b();
                } catch (IOException unused) {
                    a(bVar);
                }
            }
        } catch (IOException unused2) {
            bVar = null;
        }
    }

    public c(File file, long j10, eb.a aVar) {
        aa.k.f(file, "directory");
        aa.k.f(aVar, "fileSystem");
        this.f34864a = new ya.d(aVar, file, 201105, 2, j10, za.e.f36980h);
    }
}
