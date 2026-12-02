package a6;

import a6.a0;
import a6.t;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import kotlin.collections.i0;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal.cache.CacheRequest;
import okhttp3.internal.cache.CacheStrategy;
import okhttp3.internal.cache.DiskLruCache;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http.HttpMethod;
import okhttp3.internal.http.StatusLine;
import okhttp3.internal.platform.Platform;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Sink;
import okio.Source;
import okio.f;
import okio.j0;
import okio.o0;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class b implements Closeable, Flushable {

    /* renamed from: j, reason: collision with root package name */
    public static final C0002b f125j = new C0002b(null);

    /* renamed from: b, reason: collision with root package name */
    private final DiskLruCache f126b;

    /* renamed from: e, reason: collision with root package name */
    private int f127e;

    /* renamed from: f, reason: collision with root package name */
    private int f128f;

    /* renamed from: g, reason: collision with root package name */
    private int f129g;

    /* renamed from: h, reason: collision with root package name */
    private int f130h;

    /* renamed from: i, reason: collision with root package name */
    private int f131i;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a extends b0 {

        /* renamed from: b, reason: collision with root package name */
        private final DiskLruCache.Snapshot f132b;

        /* renamed from: e, reason: collision with root package name */
        private final String f133e;

        /* renamed from: f, reason: collision with root package name */
        private final String f134f;

        /* renamed from: g, reason: collision with root package name */
        private final BufferedSource f135g;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* renamed from: a6.b$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0001a extends okio.n {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ a f136b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0001a(Source source, a aVar) {
                super(source);
                this.f136b = aVar;
            }

            @Override // okio.n, okio.Source, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                this.f136b.c().close();
                super.close();
            }
        }

        public a(DiskLruCache.Snapshot snapshot, String str, String str2) {
            s5.h.f(snapshot, "snapshot");
            this.f132b = snapshot;
            this.f133e = str;
            this.f134f = str2;
            this.f135g = j0.c(new C0001a(snapshot.getSource(1), this));
        }

        public final DiskLruCache.Snapshot c() {
            return this.f132b;
        }

        @Override // a6.b0
        public long contentLength() {
            String str = this.f134f;
            if (str == null) {
                return -1L;
            }
            return _UtilCommonKt.toLongOrDefault(str, -1L);
        }

        @Override // a6.b0
        public v contentType() {
            String str = this.f133e;
            if (str != null) {
                return v.f359e.b(str);
            }
            return null;
        }

        @Override // a6.b0
        public BufferedSource source() {
            return this.f135g;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: a6.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0002b {
        public /* synthetic */ C0002b(s5.f fVar) {
            this();
        }

        private final Set d(t tVar) {
            int size = tVar.size();
            TreeSet treeSet = null;
            for (int i6 = 0; i6 < size; i6++) {
                if (kotlin.text.l.r("Vary", tVar.c(i6), true)) {
                    String f6 = tVar.f(i6);
                    if (treeSet == null) {
                        treeSet = new TreeSet(kotlin.text.l.s(s5.s.f14613a));
                    }
                    Iterator it = kotlin.text.l.p0(f6, new char[]{','}, false, 0, 6, null).iterator();
                    while (it.hasNext()) {
                        treeSet.add(kotlin.text.l.z0((String) it.next()).toString());
                    }
                }
            }
            if (treeSet == null) {
                return i0.b();
            }
            return treeSet;
        }

        private final t e(t tVar, t tVar2) {
            Set d6 = d(tVar2);
            if (d6.isEmpty()) {
                return t.f338f;
            }
            t.a aVar = new t.a();
            int size = tVar.size();
            for (int i6 = 0; i6 < size; i6++) {
                String c7 = tVar.c(i6);
                if (d6.contains(c7)) {
                    aVar.a(c7, tVar.f(i6));
                }
            }
            return aVar.e();
        }

        public final boolean a(a0 a0Var) {
            s5.h.f(a0Var, "<this>");
            return d(a0Var.b0()).contains("*");
        }

        public final String b(u uVar) {
            s5.h.f(uVar, "url");
            return okio.f.f14177g.d(uVar.toString()).s().j();
        }

        public final int c(BufferedSource bufferedSource) {
            s5.h.f(bufferedSource, "source");
            try {
                long A = bufferedSource.A();
                String X = bufferedSource.X();
                if (A >= 0 && A <= 2147483647L && X.length() <= 0) {
                    return (int) A;
                }
                throw new IOException("expected an int but was \"" + A + X + '\"');
            } catch (NumberFormatException e6) {
                throw new IOException(e6.getMessage());
            }
        }

        public final t f(a0 a0Var) {
            s5.h.f(a0Var, "<this>");
            a0 m02 = a0Var.m0();
            s5.h.c(m02);
            return e(m02.x0().f(), a0Var.b0());
        }

        public final boolean g(a0 a0Var, t tVar, y yVar) {
            s5.h.f(a0Var, "cachedResponse");
            s5.h.f(tVar, "cachedRequest");
            s5.h.f(yVar, "newRequest");
            Set<String> d6 = d(a0Var.b0());
            if (androidx.activity.k.a(d6) && d6.isEmpty()) {
                return true;
            }
            for (String str : d6) {
                if (!s5.h.a(tVar.g(str), yVar.g(str))) {
                    return false;
                }
            }
            return true;
        }

        private C0002b() {
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private final class d implements CacheRequest {

        /* renamed from: a, reason: collision with root package name */
        private final DiskLruCache.Editor f150a;

        /* renamed from: b, reason: collision with root package name */
        private final Sink f151b;

        /* renamed from: c, reason: collision with root package name */
        private final Sink f152c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f153d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ b f154e;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public static final class a extends okio.m {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ b f155b;

            /* renamed from: e, reason: collision with root package name */
            final /* synthetic */ d f156e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(b bVar, d dVar, Sink sink) {
                super(sink);
                this.f155b = bVar;
                this.f156e = dVar;
            }

            @Override // okio.m, okio.Sink, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                b bVar = this.f155b;
                d dVar = this.f156e;
                synchronized (bVar) {
                    if (dVar.b()) {
                        return;
                    }
                    dVar.c(true);
                    bVar.S(bVar.m() + 1);
                    super.close();
                    this.f156e.f150a.commit();
                }
            }
        }

        public d(b bVar, DiskLruCache.Editor editor) {
            s5.h.f(editor, "editor");
            this.f154e = bVar;
            this.f150a = editor;
            Sink newSink = editor.newSink(1);
            this.f151b = newSink;
            this.f152c = new a(bVar, this, newSink);
        }

        @Override // okhttp3.internal.cache.CacheRequest
        public void abort() {
            b bVar = this.f154e;
            synchronized (bVar) {
                if (this.f153d) {
                    return;
                }
                this.f153d = true;
                bVar.R(bVar.j() + 1);
                _UtilCommonKt.closeQuietly(this.f151b);
                try {
                    this.f150a.abort();
                } catch (IOException unused) {
                }
            }
        }

        public final boolean b() {
            return this.f153d;
        }

        @Override // okhttp3.internal.cache.CacheRequest
        public Sink body() {
            return this.f152c;
        }

        public final void c(boolean z6) {
            this.f153d = z6;
        }
    }

    public b(o0 o0Var, long j6, okio.j jVar, TaskRunner taskRunner) {
        s5.h.f(o0Var, "directory");
        s5.h.f(jVar, "fileSystem");
        s5.h.f(taskRunner, "taskRunner");
        this.f126b = new DiskLruCache(jVar, o0Var, 201105, 2, j6, taskRunner);
    }

    private final void b(DiskLruCache.Editor editor) {
        if (editor != null) {
            try {
                editor.abort();
            } catch (IOException unused) {
            }
        }
    }

    public final void B(y yVar) {
        s5.h.f(yVar, "request");
        this.f126b.remove(f125j.b(yVar.m()));
    }

    public final void R(int i6) {
        this.f128f = i6;
    }

    public final void S(int i6) {
        this.f127e = i6;
    }

    public final synchronized void T() {
        this.f130h++;
    }

    public final synchronized void W(CacheStrategy cacheStrategy) {
        try {
            s5.h.f(cacheStrategy, "cacheStrategy");
            this.f131i++;
            if (cacheStrategy.getNetworkRequest() != null) {
                this.f129g++;
            } else if (cacheStrategy.getCacheResponse() != null) {
                this.f130h++;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void b0(a0 a0Var, a0 a0Var2) {
        DiskLruCache.Editor editor;
        s5.h.f(a0Var, "cached");
        s5.h.f(a0Var2, "network");
        c cVar = new c(a0Var2);
        b0 c7 = a0Var.c();
        s5.h.d(c7, "null cannot be cast to non-null type okhttp3.Cache.CacheResponseBody");
        try {
            editor = ((a) c7).c().edit();
            if (editor == null) {
                return;
            }
            try {
                cVar.e(editor);
                editor.commit();
            } catch (IOException unused) {
                b(editor);
            }
        } catch (IOException unused2) {
            editor = null;
        }
    }

    public final a0 c(y yVar) {
        s5.h.f(yVar, "request");
        try {
            DiskLruCache.Snapshot snapshot = this.f126b.get(f125j.b(yVar.m()));
            if (snapshot == null) {
                return null;
            }
            try {
                c cVar = new c(snapshot.getSource(0));
                a0 c7 = cVar.c(snapshot);
                if (!cVar.a(yVar, c7)) {
                    _UtilCommonKt.closeQuietly(c7.c());
                    return null;
                }
                return c7;
            } catch (IOException unused) {
                _UtilCommonKt.closeQuietly(snapshot);
                return null;
            }
        } catch (IOException unused2) {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f126b.close();
    }

    @Override // java.io.Flushable
    public void flush() {
        this.f126b.flush();
    }

    public final int j() {
        return this.f128f;
    }

    public final int m() {
        return this.f127e;
    }

    public final CacheRequest y(a0 a0Var) {
        DiskLruCache.Editor editor;
        s5.h.f(a0Var, "response");
        String i6 = a0Var.x0().i();
        if (HttpMethod.invalidatesCache(a0Var.x0().i())) {
            try {
                B(a0Var.x0());
            } catch (IOException unused) {
            }
            return null;
        }
        if (!s5.h.a(i6, "GET")) {
            return null;
        }
        C0002b c0002b = f125j;
        if (c0002b.a(a0Var)) {
            return null;
        }
        c cVar = new c(a0Var);
        try {
            editor = DiskLruCache.edit$default(this.f126b, c0002b.b(a0Var.x0().m()), 0L, 2, null);
            if (editor == null) {
                return null;
            }
            try {
                cVar.e(editor);
                return new d(this, editor);
            } catch (IOException unused2) {
                b(editor);
                return null;
            }
        } catch (IOException unused3) {
            editor = null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(okio.j jVar, o0 o0Var, long j6) {
        this(o0Var, j6, jVar, TaskRunner.INSTANCE);
        s5.h.f(jVar, "fileSystem");
        s5.h.f(o0Var, "directory");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(File file, long j6) {
        this(okio.j.SYSTEM, o0.a.d(o0.f14208e, file, false, 1, null), j6);
        s5.h.f(file, "directory");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: k, reason: collision with root package name */
        public static final a f137k = new a(null);

        /* renamed from: l, reason: collision with root package name */
        private static final String f138l;

        /* renamed from: m, reason: collision with root package name */
        private static final String f139m;

        /* renamed from: a, reason: collision with root package name */
        private final u f140a;

        /* renamed from: b, reason: collision with root package name */
        private final t f141b;

        /* renamed from: c, reason: collision with root package name */
        private final String f142c;

        /* renamed from: d, reason: collision with root package name */
        private final x f143d;

        /* renamed from: e, reason: collision with root package name */
        private final int f144e;

        /* renamed from: f, reason: collision with root package name */
        private final String f145f;

        /* renamed from: g, reason: collision with root package name */
        private final t f146g;

        /* renamed from: h, reason: collision with root package name */
        private final s f147h;

        /* renamed from: i, reason: collision with root package name */
        private final long f148i;

        /* renamed from: j, reason: collision with root package name */
        private final long f149j;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public static final class a {
            public /* synthetic */ a(s5.f fVar) {
                this();
            }

            private a() {
            }
        }

        static {
            StringBuilder sb = new StringBuilder();
            Platform.Companion companion = Platform.Companion;
            sb.append(companion.get().getPrefix());
            sb.append("-Sent-Millis");
            f138l = sb.toString();
            f139m = companion.get().getPrefix() + "-Received-Millis";
        }

        public c(Source source) {
            d0 d0Var;
            s5.h.f(source, "rawSource");
            try {
                BufferedSource c7 = j0.c(source);
                String X = c7.X();
                u d6 = u.f341j.d(X);
                if (d6 != null) {
                    this.f140a = d6;
                    this.f142c = c7.X();
                    t.a aVar = new t.a();
                    int c8 = b.f125j.c(c7);
                    for (int i6 = 0; i6 < c8; i6++) {
                        aVar.c(c7.X());
                    }
                    this.f141b = aVar.e();
                    StatusLine parse = StatusLine.Companion.parse(c7.X());
                    this.f143d = parse.protocol;
                    this.f144e = parse.code;
                    this.f145f = parse.message;
                    t.a aVar2 = new t.a();
                    int c9 = b.f125j.c(c7);
                    for (int i7 = 0; i7 < c9; i7++) {
                        aVar2.c(c7.X());
                    }
                    String str = f138l;
                    String f6 = aVar2.f(str);
                    String str2 = f139m;
                    String f7 = aVar2.f(str2);
                    aVar2.h(str);
                    aVar2.h(str2);
                    this.f148i = f6 != null ? Long.parseLong(f6) : 0L;
                    this.f149j = f7 != null ? Long.parseLong(f7) : 0L;
                    this.f146g = aVar2.e();
                    if (this.f140a.i()) {
                        String X2 = c7.X();
                        if (X2.length() <= 0) {
                            g b7 = g.f212b.b(c7.X());
                            List b8 = b(c7);
                            List b9 = b(c7);
                            if (!c7.u()) {
                                d0Var = d0.f194e.a(c7.X());
                            } else {
                                d0Var = d0.f199j;
                            }
                            this.f147h = s.f332e.c(d0Var, b7, b8, b9);
                        } else {
                            throw new IOException("expected \"\" but was \"" + X2 + '\"');
                        }
                    } else {
                        this.f147h = null;
                    }
                    g5.r rVar = g5.r.f11914a;
                    p5.a.a(source, null);
                    return;
                }
                IOException iOException = new IOException("Cache corruption for " + X);
                Platform.Companion.get().log("cache corruption", 5, iOException);
                throw iOException;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    p5.a.a(source, th);
                    throw th2;
                }
            }
        }

        private final List b(BufferedSource bufferedSource) {
            int c7 = b.f125j.c(bufferedSource);
            if (c7 == -1) {
                return kotlin.collections.m.j();
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(c7);
                for (int i6 = 0; i6 < c7; i6++) {
                    String X = bufferedSource.X();
                    okio.e eVar = new okio.e();
                    okio.f a7 = okio.f.f14177g.a(X);
                    if (a7 != null) {
                        eVar.e0(a7);
                        arrayList.add(certificateFactory.generateCertificate(eVar.r0()));
                    } else {
                        throw new IOException("Corrupt certificate in cache entry");
                    }
                }
                return arrayList;
            } catch (CertificateException e6) {
                throw new IOException(e6.getMessage());
            }
        }

        private final void d(BufferedSink bufferedSink, List list) {
            try {
                bufferedSink.o0(list.size()).writeByte(10);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    byte[] encoded = ((Certificate) it.next()).getEncoded();
                    f.a aVar = okio.f.f14177g;
                    s5.h.c(encoded);
                    bufferedSink.H(f.a.g(aVar, encoded, 0, 0, 3, null).a()).writeByte(10);
                }
            } catch (CertificateEncodingException e6) {
                throw new IOException(e6.getMessage());
            }
        }

        public final boolean a(y yVar, a0 a0Var) {
            s5.h.f(yVar, "request");
            s5.h.f(a0Var, "response");
            if (s5.h.a(this.f140a, yVar.m()) && s5.h.a(this.f142c, yVar.i()) && b.f125j.g(a0Var, this.f141b, yVar)) {
                return true;
            }
            return false;
        }

        public final a0 c(DiskLruCache.Snapshot snapshot) {
            s5.h.f(snapshot, "snapshot");
            String a7 = this.f146g.a("Content-Type");
            String a8 = this.f146g.a("Content-Length");
            return new a0.a().q(new y(this.f140a, this.f141b, this.f142c, null, 8, null)).o(this.f143d).f(this.f144e).l(this.f145f).j(this.f146g).b(new a(snapshot, a7, a8)).h(this.f147h).r(this.f148i).p(this.f149j).c();
        }

        public final void e(DiskLruCache.Editor editor) {
            s5.h.f(editor, "editor");
            BufferedSink b7 = j0.b(editor.newSink(0));
            try {
                b7.H(this.f140a.toString()).writeByte(10);
                b7.H(this.f142c).writeByte(10);
                b7.o0(this.f141b.size()).writeByte(10);
                int size = this.f141b.size();
                for (int i6 = 0; i6 < size; i6++) {
                    b7.H(this.f141b.c(i6)).H(": ").H(this.f141b.f(i6)).writeByte(10);
                }
                b7.H(new StatusLine(this.f143d, this.f144e, this.f145f).toString()).writeByte(10);
                b7.o0(this.f146g.size() + 2).writeByte(10);
                int size2 = this.f146g.size();
                for (int i7 = 0; i7 < size2; i7++) {
                    b7.H(this.f146g.c(i7)).H(": ").H(this.f146g.f(i7)).writeByte(10);
                }
                b7.H(f138l).H(": ").o0(this.f148i).writeByte(10);
                b7.H(f139m).H(": ").o0(this.f149j).writeByte(10);
                if (this.f140a.i()) {
                    b7.writeByte(10);
                    s sVar = this.f147h;
                    s5.h.c(sVar);
                    b7.H(sVar.b().c()).writeByte(10);
                    d(b7, this.f147h.e());
                    d(b7, this.f147h.d());
                    b7.H(this.f147h.g().b()).writeByte(10);
                }
                g5.r rVar = g5.r.f11914a;
                p5.a.a(b7, null);
            } finally {
            }
        }

        public c(a0 a0Var) {
            s5.h.f(a0Var, "response");
            this.f140a = a0Var.x0().m();
            this.f141b = b.f125j.f(a0Var);
            this.f142c = a0Var.x0().i();
            this.f143d = a0Var.v0();
            this.f144e = a0Var.B();
            this.f145f = a0Var.f0();
            this.f146g = a0Var.b0();
            this.f147h = a0Var.S();
            this.f148i = a0Var.y0();
            this.f149j = a0Var.w0();
        }
    }
}
