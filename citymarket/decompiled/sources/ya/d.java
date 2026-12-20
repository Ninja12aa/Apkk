package ya;

import aa.k;
import aa.l;
import com.fasterxml.jackson.core.JsonFactory;
import com.genexus.android.websockets.WebSocketClient;
import fb.m;
import ha.r;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kb.b0;
import kb.d0;
import kb.g;
import kb.h;
import kb.q;
import n9.u;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public final class d implements Closeable, Flushable {

    /* renamed from: a, reason: collision with root package name */
    private long f36590a;

    /* renamed from: b, reason: collision with root package name */
    private final File f36591b;

    /* renamed from: c, reason: collision with root package name */
    private final File f36592c;

    /* renamed from: d, reason: collision with root package name */
    private final File f36593d;

    /* renamed from: e, reason: collision with root package name */
    private long f36594e;

    /* renamed from: f, reason: collision with root package name */
    private g f36595f;

    /* renamed from: g, reason: collision with root package name */
    private final LinkedHashMap f36596g;

    /* renamed from: h, reason: collision with root package name */
    private int f36597h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f36598i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f36599j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f36600k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f36601l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f36602m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f36603n;

    /* renamed from: o, reason: collision with root package name */
    private long f36604o;

    /* renamed from: p, reason: collision with root package name */
    private final za.d f36605p;

    /* renamed from: q, reason: collision with root package name */
    private final e f36606q;

    /* renamed from: r, reason: collision with root package name */
    private final eb.a f36607r;

    /* renamed from: s, reason: collision with root package name */
    private final File f36608s;

    /* renamed from: t, reason: collision with root package name */
    private final int f36609t;

    /* renamed from: u, reason: collision with root package name */
    private final int f36610u;
    public static final a G = new a(null);

    /* renamed from: v, reason: collision with root package name */
    public static final String f36585v = "journal";

    /* renamed from: w, reason: collision with root package name */
    public static final String f36586w = "journal.tmp";

    /* renamed from: x, reason: collision with root package name */
    public static final String f36587x = "journal.bkp";

    /* renamed from: y, reason: collision with root package name */
    public static final String f36588y = "libcore.io.DiskLruCache";

    /* renamed from: z, reason: collision with root package name */
    public static final String f36589z = WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED;
    public static final long A = -1;
    public static final ha.f B = new ha.f("[a-z0-9_-]{1,120}");
    public static final String C = "CLEAN";
    public static final String D = "DIRTY";
    public static final String E = "REMOVE";
    public static final String F = "READ";

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    public final class b {

        /* renamed from: a, reason: collision with root package name */
        private final boolean[] f36611a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f36612b;

        /* renamed from: c, reason: collision with root package name */
        private final c f36613c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ d f36614d;

        static final class a extends l implements z9.l {

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f36616c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(int i10) {
                super(1);
                this.f36616c = i10;
            }

            public final void a(IOException iOException) {
                k.f(iOException, "it");
                synchronized (b.this.f36614d) {
                    b.this.c();
                    u uVar = u.f31761a;
                }
            }

            @Override // z9.l
            public /* bridge */ /* synthetic */ Object j(Object obj) {
                a((IOException) obj);
                return u.f31761a;
            }
        }

        public b(d dVar, c cVar) {
            k.f(cVar, "entry");
            this.f36614d = dVar;
            this.f36613c = cVar;
            this.f36611a = cVar.g() ? null : new boolean[dVar.C()];
        }

        public final void a() {
            synchronized (this.f36614d) {
                try {
                    if (!(!this.f36612b)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    if (k.a(this.f36613c.b(), this)) {
                        this.f36614d.j(this, false);
                    }
                    this.f36612b = true;
                    u uVar = u.f31761a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void b() {
            synchronized (this.f36614d) {
                try {
                    if (!(!this.f36612b)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    if (k.a(this.f36613c.b(), this)) {
                        this.f36614d.j(this, true);
                    }
                    this.f36612b = true;
                    u uVar = u.f31761a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void c() {
            if (k.a(this.f36613c.b(), this)) {
                if (this.f36614d.f36599j) {
                    this.f36614d.j(this, false);
                } else {
                    this.f36613c.q(true);
                }
            }
        }

        public final c d() {
            return this.f36613c;
        }

        public final boolean[] e() {
            return this.f36611a;
        }

        public final b0 f(int i10) {
            synchronized (this.f36614d) {
                if (!(!this.f36612b)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                if (!k.a(this.f36613c.b(), this)) {
                    return q.b();
                }
                if (!this.f36613c.g()) {
                    boolean[] zArr = this.f36611a;
                    k.c(zArr);
                    zArr[i10] = true;
                }
                try {
                    return new ya.e(this.f36614d.w().b((File) this.f36613c.c().get(i10)), new a(i10));
                } catch (FileNotFoundException unused) {
                    return q.b();
                }
            }
        }
    }

    public final class c {

        /* renamed from: a, reason: collision with root package name */
        private final long[] f36617a;

        /* renamed from: b, reason: collision with root package name */
        private final List f36618b;

        /* renamed from: c, reason: collision with root package name */
        private final List f36619c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f36620d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f36621e;

        /* renamed from: f, reason: collision with root package name */
        private b f36622f;

        /* renamed from: g, reason: collision with root package name */
        private int f36623g;

        /* renamed from: h, reason: collision with root package name */
        private long f36624h;

        /* renamed from: i, reason: collision with root package name */
        private final String f36625i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ d f36626j;

        public static final class a extends kb.l {

            /* renamed from: b, reason: collision with root package name */
            private boolean f36627b;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ d0 f36629d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d0 d0Var, d0 d0Var2) {
                super(d0Var2);
                this.f36629d = d0Var;
            }

            @Override // kb.l, kb.d0, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                super.close();
                if (this.f36627b) {
                    return;
                }
                this.f36627b = true;
                synchronized (c.this.f36626j) {
                    try {
                        c.this.n(r1.f() - 1);
                        if (c.this.f() == 0 && c.this.i()) {
                            c cVar = c.this;
                            cVar.f36626j.X(cVar);
                        }
                        u uVar = u.f31761a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public c(d dVar, String str) {
            k.f(str, "key");
            this.f36626j = dVar;
            this.f36625i = str;
            this.f36617a = new long[dVar.C()];
            this.f36618b = new ArrayList();
            this.f36619c = new ArrayList();
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append('.');
            int length = sb2.length();
            int C = dVar.C();
            for (int i10 = 0; i10 < C; i10++) {
                sb2.append(i10);
                this.f36618b.add(new File(dVar.v(), sb2.toString()));
                sb2.append(".tmp");
                this.f36619c.add(new File(dVar.v(), sb2.toString()));
                sb2.setLength(length);
            }
        }

        private final Void j(List list) {
            throw new IOException("unexpected journal line: " + list);
        }

        private final d0 k(int i10) {
            d0 a10 = this.f36626j.w().a((File) this.f36618b.get(i10));
            if (this.f36626j.f36599j) {
                return a10;
            }
            this.f36623g++;
            return new a(a10, a10);
        }

        public final List a() {
            return this.f36618b;
        }

        public final b b() {
            return this.f36622f;
        }

        public final List c() {
            return this.f36619c;
        }

        public final String d() {
            return this.f36625i;
        }

        public final long[] e() {
            return this.f36617a;
        }

        public final int f() {
            return this.f36623g;
        }

        public final boolean g() {
            return this.f36620d;
        }

        public final long h() {
            return this.f36624h;
        }

        public final boolean i() {
            return this.f36621e;
        }

        public final void l(b bVar) {
            this.f36622f = bVar;
        }

        public final void m(List list) {
            k.f(list, "strings");
            if (list.size() != this.f36626j.C()) {
                j(list);
                throw new n9.d();
            }
            try {
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    this.f36617a[i10] = Long.parseLong((String) list.get(i10));
                }
            } catch (NumberFormatException unused) {
                j(list);
                throw new n9.d();
            }
        }

        public final void n(int i10) {
            this.f36623g = i10;
        }

        public final void o(boolean z10) {
            this.f36620d = z10;
        }

        public final void p(long j10) {
            this.f36624h = j10;
        }

        public final void q(boolean z10) {
            this.f36621e = z10;
        }

        public final C0328d r() {
            d dVar = this.f36626j;
            if (wa.c.f35467h && !Thread.holdsLock(dVar)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Thread ");
                Thread currentThread = Thread.currentThread();
                k.e(currentThread, "Thread.currentThread()");
                sb2.append(currentThread.getName());
                sb2.append(" MUST hold lock on ");
                sb2.append(dVar);
                throw new AssertionError(sb2.toString());
            }
            if (!this.f36620d) {
                return null;
            }
            if (!this.f36626j.f36599j && (this.f36622f != null || this.f36621e)) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            long[] jArr = (long[]) this.f36617a.clone();
            try {
                int C = this.f36626j.C();
                for (int i10 = 0; i10 < C; i10++) {
                    arrayList.add(k(i10));
                }
                return new C0328d(this.f36626j, this.f36625i, this.f36624h, arrayList, jArr);
            } catch (FileNotFoundException unused) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    wa.c.j((d0) it.next());
                }
                try {
                    this.f36626j.X(this);
                } catch (IOException unused2) {
                }
                return null;
            }
        }

        public final void s(g gVar) {
            k.f(gVar, "writer");
            for (long j10 : this.f36617a) {
                gVar.writeByte(32).N0(j10);
            }
        }
    }

    /* renamed from: ya.d$d, reason: collision with other inner class name */
    public final class C0328d implements Closeable {

        /* renamed from: a, reason: collision with root package name */
        private final String f36630a;

        /* renamed from: b, reason: collision with root package name */
        private final long f36631b;

        /* renamed from: c, reason: collision with root package name */
        private final List f36632c;

        /* renamed from: d, reason: collision with root package name */
        private final long[] f36633d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ d f36634e;

        public C0328d(d dVar, String str, long j10, List list, long[] jArr) {
            k.f(str, "key");
            k.f(list, "sources");
            k.f(jArr, "lengths");
            this.f36634e = dVar;
            this.f36630a = str;
            this.f36631b = j10;
            this.f36632c = list;
            this.f36633d = jArr;
        }

        public final b a() {
            return this.f36634e.n(this.f36630a, this.f36631b);
        }

        public final d0 b(int i10) {
            return (d0) this.f36632c.get(i10);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            Iterator it = this.f36632c.iterator();
            while (it.hasNext()) {
                wa.c.j((d0) it.next());
            }
        }
    }

    public static final class e extends za.a {
        e(String str) {
            super(str, false, 2, null);
        }

        @Override // za.a
        public long f() {
            synchronized (d.this) {
                if (!d.this.f36600k || d.this.u()) {
                    return -1L;
                }
                try {
                    d.this.a0();
                } catch (IOException unused) {
                    d.this.f36602m = true;
                }
                try {
                    if (d.this.G()) {
                        d.this.P();
                        d.this.f36597h = 0;
                    }
                } catch (IOException unused2) {
                    d.this.f36603n = true;
                    d.this.f36595f = q.c(q.b());
                }
                return -1L;
            }
        }
    }

    static final class f extends l implements z9.l {
        f() {
            super(1);
        }

        public final void a(IOException iOException) {
            k.f(iOException, "it");
            d dVar = d.this;
            if (!wa.c.f35467h || Thread.holdsLock(dVar)) {
                d.this.f36598i = true;
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Thread ");
            Thread currentThread = Thread.currentThread();
            k.e(currentThread, "Thread.currentThread()");
            sb2.append(currentThread.getName());
            sb2.append(" MUST hold lock on ");
            sb2.append(dVar);
            throw new AssertionError(sb2.toString());
        }

        @Override // z9.l
        public /* bridge */ /* synthetic */ Object j(Object obj) {
            a((IOException) obj);
            return u.f31761a;
        }
    }

    public d(eb.a aVar, File file, int i10, int i11, long j10, za.e eVar) {
        k.f(aVar, "fileSystem");
        k.f(file, "directory");
        k.f(eVar, "taskRunner");
        this.f36607r = aVar;
        this.f36608s = file;
        this.f36609t = i10;
        this.f36610u = i11;
        this.f36590a = j10;
        this.f36596g = new LinkedHashMap(0, 0.75f, true);
        this.f36605p = eVar.i();
        this.f36606q = new e(wa.c.f35468i + " Cache");
        if (!(j10 > 0)) {
            throw new IllegalArgumentException("maxSize <= 0".toString());
        }
        if (!(i11 > 0)) {
            throw new IllegalArgumentException("valueCount <= 0".toString());
        }
        this.f36591b = new File(file, f36585v);
        this.f36592c = new File(file, f36586w);
        this.f36593d = new File(file, f36587x);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean G() {
        int i10 = this.f36597h;
        return i10 >= 2000 && i10 >= this.f36596g.size();
    }

    private final g J() {
        return q.c(new ya.e(this.f36607r.g(this.f36591b), new f()));
    }

    private final void M() {
        this.f36607r.f(this.f36592c);
        Iterator it = this.f36596g.values().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            k.e(next, "i.next()");
            c cVar = (c) next;
            int i10 = 0;
            if (cVar.b() == null) {
                int i11 = this.f36610u;
                while (i10 < i11) {
                    this.f36594e += cVar.e()[i10];
                    i10++;
                }
            } else {
                cVar.l(null);
                int i12 = this.f36610u;
                while (i10 < i12) {
                    this.f36607r.f((File) cVar.a().get(i10));
                    this.f36607r.f((File) cVar.c().get(i10));
                    i10++;
                }
                it.remove();
            }
        }
    }

    private final void N() {
        h d10 = q.d(this.f36607r.a(this.f36591b));
        try {
            String x02 = d10.x0();
            String x03 = d10.x0();
            String x04 = d10.x0();
            String x05 = d10.x0();
            String x06 = d10.x0();
            if ((!k.a(f36588y, x02)) || (!k.a(f36589z, x03)) || (!k.a(String.valueOf(this.f36609t), x04)) || (!k.a(String.valueOf(this.f36610u), x05)) || x06.length() > 0) {
                throw new IOException("unexpected journal header: [" + x02 + ", " + x03 + ", " + x05 + ", " + x06 + ']');
            }
            int i10 = 0;
            while (true) {
                try {
                    O(d10.x0());
                    i10++;
                } catch (EOFException unused) {
                    this.f36597h = i10 - this.f36596g.size();
                    if (d10.K()) {
                        this.f36595f = J();
                    } else {
                        P();
                    }
                    u uVar = u.f31761a;
                    x9.c.a(d10, null);
                    return;
                }
            }
        } finally {
        }
    }

    private final void O(String str) {
        String substring;
        List p02;
        int Q = r.Q(str, PolyshapeWriter.KEY_SEPERATOR, 0, false, 6, null);
        if (Q == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i10 = Q + 1;
        int Q2 = r.Q(str, PolyshapeWriter.KEY_SEPERATOR, i10, false, 4, null);
        if (Q2 == -1) {
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            substring = str.substring(i10);
            k.e(substring, "(this as java.lang.String).substring(startIndex)");
            String str2 = E;
            if (Q == str2.length() && ha.q.B(str, str2, false, 2, null)) {
                this.f36596g.remove(substring);
                return;
            }
        } else {
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            substring = str.substring(i10, Q2);
            k.e(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        }
        c cVar = (c) this.f36596g.get(substring);
        if (cVar == null) {
            cVar = new c(this, substring);
            this.f36596g.put(substring, cVar);
        }
        if (Q2 != -1) {
            String str3 = C;
            if (Q == str3.length() && ha.q.B(str, str3, false, 2, null)) {
                int i11 = Q2 + 1;
                if (str == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                String substring2 = str.substring(i11);
                k.e(substring2, "(this as java.lang.String).substring(startIndex)");
                p02 = r.p0(substring2, new char[]{PolyshapeWriter.KEY_SEPERATOR}, false, 0, 6, null);
                cVar.o(true);
                cVar.l(null);
                cVar.m(p02);
                return;
            }
        }
        if (Q2 == -1) {
            String str4 = D;
            if (Q == str4.length() && ha.q.B(str, str4, false, 2, null)) {
                cVar.l(new b(this, cVar));
                return;
            }
        }
        if (Q2 == -1) {
            String str5 = F;
            if (Q == str5.length() && ha.q.B(str, str5, false, 2, null)) {
                return;
            }
        }
        throw new IOException("unexpected journal line: " + str);
    }

    private final boolean Y() {
        for (c cVar : this.f36596g.values()) {
            if (!cVar.i()) {
                k.e(cVar, "toEvict");
                X(cVar);
                return true;
            }
        }
        return false;
    }

    private final void b0(String str) {
        if (B.a(str)) {
            return;
        }
        throw new IllegalArgumentException(("keys must match regex [a-z0-9_-]{1,120}: \"" + str + JsonFactory.DEFAULT_QUOTE_CHAR).toString());
    }

    private final synchronized void i() {
        if (!(!this.f36601l)) {
            throw new IllegalStateException("cache is closed".toString());
        }
    }

    public static /* synthetic */ b p(d dVar, String str, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = A;
        }
        return dVar.n(str, j10);
    }

    public final int C() {
        return this.f36610u;
    }

    public final synchronized void F() {
        try {
            if (wa.c.f35467h && !Thread.holdsLock(this)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Thread ");
                Thread currentThread = Thread.currentThread();
                k.e(currentThread, "Thread.currentThread()");
                sb2.append(currentThread.getName());
                sb2.append(" MUST hold lock on ");
                sb2.append(this);
                throw new AssertionError(sb2.toString());
            }
            if (this.f36600k) {
                return;
            }
            if (this.f36607r.d(this.f36593d)) {
                if (this.f36607r.d(this.f36591b)) {
                    this.f36607r.f(this.f36593d);
                } else {
                    this.f36607r.e(this.f36593d, this.f36591b);
                }
            }
            this.f36599j = wa.c.C(this.f36607r, this.f36593d);
            if (this.f36607r.d(this.f36591b)) {
                try {
                    N();
                    M();
                    this.f36600k = true;
                    return;
                } catch (IOException e10) {
                    m.f27882c.g().k("DiskLruCache " + this.f36608s + " is corrupt: " + e10.getMessage() + ", removing", 5, e10);
                    try {
                        k();
                        this.f36601l = false;
                    } catch (Throwable th) {
                        this.f36601l = false;
                        throw th;
                    }
                }
            }
            P();
            this.f36600k = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void P() {
        try {
            g gVar = this.f36595f;
            if (gVar != null) {
                gVar.close();
            }
            g c10 = q.c(this.f36607r.b(this.f36592c));
            try {
                c10.g0(f36588y).writeByte(10);
                c10.g0(f36589z).writeByte(10);
                c10.N0(this.f36609t).writeByte(10);
                c10.N0(this.f36610u).writeByte(10);
                c10.writeByte(10);
                for (c cVar : this.f36596g.values()) {
                    if (cVar.b() != null) {
                        c10.g0(D).writeByte(32);
                        c10.g0(cVar.d());
                    } else {
                        c10.g0(C).writeByte(32);
                        c10.g0(cVar.d());
                        cVar.s(c10);
                    }
                    c10.writeByte(10);
                }
                u uVar = u.f31761a;
                x9.c.a(c10, null);
                if (this.f36607r.d(this.f36591b)) {
                    this.f36607r.e(this.f36591b, this.f36593d);
                }
                this.f36607r.e(this.f36592c, this.f36591b);
                this.f36607r.f(this.f36593d);
                this.f36595f = J();
                this.f36598i = false;
                this.f36603n = false;
            } finally {
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean V(String str) {
        k.f(str, "key");
        F();
        i();
        b0(str);
        c cVar = (c) this.f36596g.get(str);
        if (cVar == null) {
            return false;
        }
        k.e(cVar, "lruEntries[key] ?: return false");
        boolean X = X(cVar);
        if (X && this.f36594e <= this.f36590a) {
            this.f36602m = false;
        }
        return X;
    }

    public final boolean X(c cVar) {
        g gVar;
        k.f(cVar, "entry");
        if (!this.f36599j) {
            if (cVar.f() > 0 && (gVar = this.f36595f) != null) {
                gVar.g0(D);
                gVar.writeByte(32);
                gVar.g0(cVar.d());
                gVar.writeByte(10);
                gVar.flush();
            }
            if (cVar.f() > 0 || cVar.b() != null) {
                cVar.q(true);
                return true;
            }
        }
        b b10 = cVar.b();
        if (b10 != null) {
            b10.c();
        }
        int i10 = this.f36610u;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f36607r.f((File) cVar.a().get(i11));
            this.f36594e -= cVar.e()[i11];
            cVar.e()[i11] = 0;
        }
        this.f36597h++;
        g gVar2 = this.f36595f;
        if (gVar2 != null) {
            gVar2.g0(E);
            gVar2.writeByte(32);
            gVar2.g0(cVar.d());
            gVar2.writeByte(10);
        }
        this.f36596g.remove(cVar.d());
        if (G()) {
            za.d.j(this.f36605p, this.f36606q, 0L, 2, null);
        }
        return true;
    }

    public final void a0() {
        while (this.f36594e > this.f36590a) {
            if (!Y()) {
                return;
            }
        }
        this.f36602m = false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        b b10;
        try {
            if (this.f36600k && !this.f36601l) {
                Collection values = this.f36596g.values();
                k.e(values, "lruEntries.values");
                Object[] array = values.toArray(new c[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                for (c cVar : (c[]) array) {
                    if (cVar.b() != null && (b10 = cVar.b()) != null) {
                        b10.c();
                    }
                }
                a0();
                g gVar = this.f36595f;
                k.c(gVar);
                gVar.close();
                this.f36595f = null;
                this.f36601l = true;
                return;
            }
            this.f36601l = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Flushable
    public synchronized void flush() {
        if (this.f36600k) {
            i();
            a0();
            g gVar = this.f36595f;
            k.c(gVar);
            gVar.flush();
        }
    }

    public final synchronized void j(b bVar, boolean z10) {
        k.f(bVar, "editor");
        c d10 = bVar.d();
        if (!k.a(d10.b(), bVar)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (z10 && !d10.g()) {
            int i10 = this.f36610u;
            for (int i11 = 0; i11 < i10; i11++) {
                boolean[] e10 = bVar.e();
                k.c(e10);
                if (!e10[i11]) {
                    bVar.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i11);
                }
                if (!this.f36607r.d((File) d10.c().get(i11))) {
                    bVar.a();
                    return;
                }
            }
        }
        int i12 = this.f36610u;
        for (int i13 = 0; i13 < i12; i13++) {
            File file = (File) d10.c().get(i13);
            if (!z10 || d10.i()) {
                this.f36607r.f(file);
            } else if (this.f36607r.d(file)) {
                File file2 = (File) d10.a().get(i13);
                this.f36607r.e(file, file2);
                long j10 = d10.e()[i13];
                long h10 = this.f36607r.h(file2);
                d10.e()[i13] = h10;
                this.f36594e = (this.f36594e - j10) + h10;
            }
        }
        d10.l(null);
        if (d10.i()) {
            X(d10);
            return;
        }
        this.f36597h++;
        g gVar = this.f36595f;
        k.c(gVar);
        if (!d10.g() && !z10) {
            this.f36596g.remove(d10.d());
            gVar.g0(E).writeByte(32);
            gVar.g0(d10.d());
            gVar.writeByte(10);
            gVar.flush();
            if (this.f36594e <= this.f36590a || G()) {
                za.d.j(this.f36605p, this.f36606q, 0L, 2, null);
            }
        }
        d10.o(true);
        gVar.g0(C).writeByte(32);
        gVar.g0(d10.d());
        d10.s(gVar);
        gVar.writeByte(10);
        if (z10) {
            long j11 = this.f36604o;
            this.f36604o = 1 + j11;
            d10.p(j11);
        }
        gVar.flush();
        if (this.f36594e <= this.f36590a) {
        }
        za.d.j(this.f36605p, this.f36606q, 0L, 2, null);
    }

    public final void k() {
        close();
        this.f36607r.c(this.f36608s);
    }

    public final synchronized b n(String str, long j10) {
        k.f(str, "key");
        F();
        i();
        b0(str);
        c cVar = (c) this.f36596g.get(str);
        if (j10 != A && (cVar == null || cVar.h() != j10)) {
            return null;
        }
        if ((cVar != null ? cVar.b() : null) != null) {
            return null;
        }
        if (cVar != null && cVar.f() != 0) {
            return null;
        }
        if (!this.f36602m && !this.f36603n) {
            g gVar = this.f36595f;
            k.c(gVar);
            gVar.g0(D).writeByte(32).g0(str).writeByte(10);
            gVar.flush();
            if (this.f36598i) {
                return null;
            }
            if (cVar == null) {
                cVar = new c(this, str);
                this.f36596g.put(str, cVar);
            }
            b bVar = new b(this, cVar);
            cVar.l(bVar);
            return bVar;
        }
        za.d.j(this.f36605p, this.f36606q, 0L, 2, null);
        return null;
    }

    public final synchronized C0328d r(String str) {
        k.f(str, "key");
        F();
        i();
        b0(str);
        c cVar = (c) this.f36596g.get(str);
        if (cVar == null) {
            return null;
        }
        k.e(cVar, "lruEntries[key] ?: return null");
        C0328d r10 = cVar.r();
        if (r10 == null) {
            return null;
        }
        this.f36597h++;
        g gVar = this.f36595f;
        k.c(gVar);
        gVar.g0(F).writeByte(32).g0(str).writeByte(10);
        if (G()) {
            za.d.j(this.f36605p, this.f36606q, 0L, 2, null);
        }
        return r10;
    }

    public final boolean u() {
        return this.f36601l;
    }

    public final File v() {
        return this.f36608s;
    }

    public final eb.a w() {
        return this.f36607r;
    }
}
