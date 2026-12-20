package db;

import aa.t;
import aa.u;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import db.h;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public final class f implements Closeable {
    private static final m C;
    public static final c D = new c(null);
    private final e A;
    private final Set B;

    /* renamed from: a, reason: collision with root package name */
    private final boolean f26257a;

    /* renamed from: b, reason: collision with root package name */
    private final d f26258b;

    /* renamed from: c, reason: collision with root package name */
    private final Map f26259c;

    /* renamed from: d, reason: collision with root package name */
    private final String f26260d;

    /* renamed from: e, reason: collision with root package name */
    private int f26261e;

    /* renamed from: f, reason: collision with root package name */
    private int f26262f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f26263g;

    /* renamed from: h, reason: collision with root package name */
    private final za.e f26264h;

    /* renamed from: i, reason: collision with root package name */
    private final za.d f26265i;

    /* renamed from: j, reason: collision with root package name */
    private final za.d f26266j;

    /* renamed from: k, reason: collision with root package name */
    private final za.d f26267k;

    /* renamed from: l, reason: collision with root package name */
    private final db.l f26268l;

    /* renamed from: m, reason: collision with root package name */
    private long f26269m;

    /* renamed from: n, reason: collision with root package name */
    private long f26270n;

    /* renamed from: o, reason: collision with root package name */
    private long f26271o;

    /* renamed from: p, reason: collision with root package name */
    private long f26272p;

    /* renamed from: q, reason: collision with root package name */
    private long f26273q;

    /* renamed from: r, reason: collision with root package name */
    private long f26274r;

    /* renamed from: s, reason: collision with root package name */
    private final m f26275s;

    /* renamed from: t, reason: collision with root package name */
    private m f26276t;

    /* renamed from: u, reason: collision with root package name */
    private long f26277u;

    /* renamed from: v, reason: collision with root package name */
    private long f26278v;

    /* renamed from: w, reason: collision with root package name */
    private long f26279w;

    /* renamed from: x, reason: collision with root package name */
    private long f26280x;

    /* renamed from: y, reason: collision with root package name */
    private final Socket f26281y;

    /* renamed from: z, reason: collision with root package name */
    private final db.j f26282z;

    public static final class a extends za.a {

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f26283e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ f f26284f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ long f26285g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, f fVar, long j10) {
            super(str2, false, 2, null);
            this.f26283e = str;
            this.f26284f = fVar;
            this.f26285g = j10;
        }

        @Override // za.a
        public long f() {
            boolean z10;
            synchronized (this.f26284f) {
                if (this.f26284f.f26270n < this.f26284f.f26269m) {
                    z10 = true;
                } else {
                    this.f26284f.f26269m++;
                    z10 = false;
                }
            }
            f fVar = this.f26284f;
            if (z10) {
                fVar.G(null);
                return -1L;
            }
            fVar.Y0(false, 1, 0);
            return this.f26285g;
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public Socket f26286a;

        /* renamed from: b, reason: collision with root package name */
        public String f26287b;

        /* renamed from: c, reason: collision with root package name */
        public kb.h f26288c;

        /* renamed from: d, reason: collision with root package name */
        public kb.g f26289d;

        /* renamed from: e, reason: collision with root package name */
        private d f26290e;

        /* renamed from: f, reason: collision with root package name */
        private db.l f26291f;

        /* renamed from: g, reason: collision with root package name */
        private int f26292g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f26293h;

        /* renamed from: i, reason: collision with root package name */
        private final za.e f26294i;

        public b(boolean z10, za.e eVar) {
            aa.k.f(eVar, "taskRunner");
            this.f26293h = z10;
            this.f26294i = eVar;
            this.f26290e = d.f26295a;
            this.f26291f = db.l.f26425a;
        }

        public final f a() {
            return new f(this);
        }

        public final boolean b() {
            return this.f26293h;
        }

        public final String c() {
            String str = this.f26287b;
            if (str == null) {
                aa.k.s("connectionName");
            }
            return str;
        }

        public final d d() {
            return this.f26290e;
        }

        public final int e() {
            return this.f26292g;
        }

        public final db.l f() {
            return this.f26291f;
        }

        public final kb.g g() {
            kb.g gVar = this.f26289d;
            if (gVar == null) {
                aa.k.s("sink");
            }
            return gVar;
        }

        public final Socket h() {
            Socket socket = this.f26286a;
            if (socket == null) {
                aa.k.s("socket");
            }
            return socket;
        }

        public final kb.h i() {
            kb.h hVar = this.f26288c;
            if (hVar == null) {
                aa.k.s("source");
            }
            return hVar;
        }

        public final za.e j() {
            return this.f26294i;
        }

        public final b k(d dVar) {
            aa.k.f(dVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            this.f26290e = dVar;
            return this;
        }

        public final b l(int i10) {
            this.f26292g = i10;
            return this;
        }

        public final b m(Socket socket, String str, kb.h hVar, kb.g gVar) {
            StringBuilder sb2;
            aa.k.f(socket, "socket");
            aa.k.f(str, "peerName");
            aa.k.f(hVar, "source");
            aa.k.f(gVar, "sink");
            this.f26286a = socket;
            if (this.f26293h) {
                sb2 = new StringBuilder();
                sb2.append(wa.c.f35468i);
                sb2.append(PolyshapeWriter.KEY_SEPERATOR);
            } else {
                sb2 = new StringBuilder();
                sb2.append("MockWebServer ");
            }
            sb2.append(str);
            this.f26287b = sb2.toString();
            this.f26288c = hVar;
            this.f26289d = gVar;
            return this;
        }
    }

    public static final class c {
        private c() {
        }

        public /* synthetic */ c(aa.g gVar) {
            this();
        }

        public final m a() {
            return f.C;
        }
    }

    public static abstract class d {

        /* renamed from: b, reason: collision with root package name */
        public static final b f26296b = new b(null);

        /* renamed from: a, reason: collision with root package name */
        public static final d f26295a = new a();

        public static final class a extends d {
            a() {
            }

            @Override // db.f.d
            public void b(db.i iVar) {
                aa.k.f(iVar, "stream");
                iVar.d(db.b.REFUSED_STREAM, null);
            }
        }

        public static final class b {
            private b() {
            }

            public /* synthetic */ b(aa.g gVar) {
                this();
            }
        }

        public void a(f fVar, m mVar) {
            aa.k.f(fVar, "connection");
            aa.k.f(mVar, "settings");
        }

        public abstract void b(db.i iVar);
    }

    public final class e implements h.c, z9.a {

        /* renamed from: a, reason: collision with root package name */
        private final db.h f26297a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f26298b;

        public static final class a extends za.a {

            /* renamed from: e, reason: collision with root package name */
            final /* synthetic */ String f26299e;

            /* renamed from: f, reason: collision with root package name */
            final /* synthetic */ boolean f26300f;

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ e f26301g;

            /* renamed from: h, reason: collision with root package name */
            final /* synthetic */ u f26302h;

            /* renamed from: i, reason: collision with root package name */
            final /* synthetic */ boolean f26303i;

            /* renamed from: j, reason: collision with root package name */
            final /* synthetic */ m f26304j;

            /* renamed from: k, reason: collision with root package name */
            final /* synthetic */ t f26305k;

            /* renamed from: l, reason: collision with root package name */
            final /* synthetic */ u f26306l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, boolean z10, String str2, boolean z11, e eVar, u uVar, boolean z12, m mVar, t tVar, u uVar2) {
                super(str2, z11);
                this.f26299e = str;
                this.f26300f = z10;
                this.f26301g = eVar;
                this.f26302h = uVar;
                this.f26303i = z12;
                this.f26304j = mVar;
                this.f26305k = tVar;
                this.f26306l = uVar2;
            }

            @Override // za.a
            public long f() {
                this.f26301g.f26298b.O().a(this.f26301g.f26298b, (m) this.f26302h.f547a);
                return -1L;
            }
        }

        public static final class b extends za.a {

            /* renamed from: e, reason: collision with root package name */
            final /* synthetic */ String f26307e;

            /* renamed from: f, reason: collision with root package name */
            final /* synthetic */ boolean f26308f;

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ db.i f26309g;

            /* renamed from: h, reason: collision with root package name */
            final /* synthetic */ e f26310h;

            /* renamed from: i, reason: collision with root package name */
            final /* synthetic */ db.i f26311i;

            /* renamed from: j, reason: collision with root package name */
            final /* synthetic */ int f26312j;

            /* renamed from: k, reason: collision with root package name */
            final /* synthetic */ List f26313k;

            /* renamed from: l, reason: collision with root package name */
            final /* synthetic */ boolean f26314l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, boolean z10, String str2, boolean z11, db.i iVar, e eVar, db.i iVar2, int i10, List list, boolean z12) {
                super(str2, z11);
                this.f26307e = str;
                this.f26308f = z10;
                this.f26309g = iVar;
                this.f26310h = eVar;
                this.f26311i = iVar2;
                this.f26312j = i10;
                this.f26313k = list;
                this.f26314l = z12;
            }

            @Override // za.a
            public long f() {
                try {
                    this.f26310h.f26298b.O().b(this.f26309g);
                    return -1L;
                } catch (IOException e10) {
                    fb.m.f27882c.g().k("Http2Connection.Listener failure for " + this.f26310h.f26298b.M(), 4, e10);
                    try {
                        this.f26309g.d(db.b.PROTOCOL_ERROR, e10);
                        return -1L;
                    } catch (IOException unused) {
                        return -1L;
                    }
                }
            }
        }

        public static final class c extends za.a {

            /* renamed from: e, reason: collision with root package name */
            final /* synthetic */ String f26315e;

            /* renamed from: f, reason: collision with root package name */
            final /* synthetic */ boolean f26316f;

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ e f26317g;

            /* renamed from: h, reason: collision with root package name */
            final /* synthetic */ int f26318h;

            /* renamed from: i, reason: collision with root package name */
            final /* synthetic */ int f26319i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, boolean z10, String str2, boolean z11, e eVar, int i10, int i11) {
                super(str2, z11);
                this.f26315e = str;
                this.f26316f = z10;
                this.f26317g = eVar;
                this.f26318h = i10;
                this.f26319i = i11;
            }

            @Override // za.a
            public long f() {
                this.f26317g.f26298b.Y0(true, this.f26318h, this.f26319i);
                return -1L;
            }
        }

        public static final class d extends za.a {

            /* renamed from: e, reason: collision with root package name */
            final /* synthetic */ String f26320e;

            /* renamed from: f, reason: collision with root package name */
            final /* synthetic */ boolean f26321f;

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ e f26322g;

            /* renamed from: h, reason: collision with root package name */
            final /* synthetic */ boolean f26323h;

            /* renamed from: i, reason: collision with root package name */
            final /* synthetic */ m f26324i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(String str, boolean z10, String str2, boolean z11, e eVar, boolean z12, m mVar) {
                super(str2, z11);
                this.f26320e = str;
                this.f26321f = z10;
                this.f26322g = eVar;
                this.f26323h = z12;
                this.f26324i = mVar;
            }

            @Override // za.a
            public long f() {
                this.f26322g.p(this.f26323h, this.f26324i);
                return -1L;
            }
        }

        public e(f fVar, db.h hVar) {
            aa.k.f(hVar, "reader");
            this.f26298b = fVar;
            this.f26297a = hVar;
        }

        @Override // db.h.c
        public void a(int i10, db.b bVar, kb.i iVar) {
            int i11;
            db.i[] iVarArr;
            aa.k.f(bVar, "errorCode");
            aa.k.f(iVar, "debugData");
            iVar.t();
            synchronized (this.f26298b) {
                Object[] array = this.f26298b.a0().values().toArray(new db.i[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                iVarArr = (db.i[]) array;
                this.f26298b.f26263g = true;
                n9.u uVar = n9.u.f31761a;
            }
            for (db.i iVar2 : iVarArr) {
                if (iVar2.j() > i10 && iVar2.t()) {
                    iVar2.y(db.b.REFUSED_STREAM);
                    this.f26298b.E0(iVar2.j());
                }
            }
        }

        @Override // z9.a
        public /* bridge */ /* synthetic */ Object b() {
            q();
            return n9.u.f31761a;
        }

        @Override // db.h.c
        public void d() {
        }

        @Override // db.h.c
        public void e(boolean z10, int i10, kb.h hVar, int i11) {
            aa.k.f(hVar, "source");
            if (this.f26298b.C0(i10)) {
                this.f26298b.v0(i10, hVar, i11, z10);
                return;
            }
            db.i Y = this.f26298b.Y(i10);
            if (Y == null) {
                this.f26298b.a1(i10, db.b.PROTOCOL_ERROR);
                long j10 = i11;
                this.f26298b.U0(j10);
                hVar.skip(j10);
                return;
            }
            Y.w(hVar, i11);
            if (z10) {
                Y.x(wa.c.f35461b, true);
            }
        }

        @Override // db.h.c
        public void f(int i10, db.b bVar) {
            aa.k.f(bVar, "errorCode");
            if (this.f26298b.C0(i10)) {
                this.f26298b.B0(i10, bVar);
                return;
            }
            db.i E0 = this.f26298b.E0(i10);
            if (E0 != null) {
                E0.y(bVar);
            }
        }

        @Override // db.h.c
        public void g(boolean z10, int i10, int i11, List list) {
            aa.k.f(list, "headerBlock");
            if (this.f26298b.C0(i10)) {
                this.f26298b.y0(i10, list, z10);
                return;
            }
            synchronized (this.f26298b) {
                db.i Y = this.f26298b.Y(i10);
                if (Y != null) {
                    n9.u uVar = n9.u.f31761a;
                    Y.x(wa.c.L(list), z10);
                    return;
                }
                if (this.f26298b.f26263g) {
                    return;
                }
                if (i10 <= this.f26298b.N()) {
                    return;
                }
                if (i10 % 2 == this.f26298b.P() % 2) {
                    return;
                }
                db.i iVar = new db.i(i10, this.f26298b, false, z10, wa.c.L(list));
                this.f26298b.I0(i10);
                this.f26298b.a0().put(Integer.valueOf(i10), iVar);
                za.d i12 = this.f26298b.f26264h.i();
                String str = this.f26298b.M() + '[' + i10 + "] onStream";
                i12.i(new b(str, true, str, true, iVar, this, Y, i10, list, z10), 0L);
            }
        }

        @Override // db.h.c
        public void i(int i10, long j10) {
            Object obj;
            if (i10 == 0) {
                Object obj2 = this.f26298b;
                synchronized (obj2) {
                    f fVar = this.f26298b;
                    fVar.f26280x = fVar.b0() + j10;
                    f fVar2 = this.f26298b;
                    if (fVar2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                    }
                    fVar2.notifyAll();
                    n9.u uVar = n9.u.f31761a;
                    obj = obj2;
                }
            } else {
                db.i Y = this.f26298b.Y(i10);
                if (Y == null) {
                    return;
                }
                synchronized (Y) {
                    Y.a(j10);
                    n9.u uVar2 = n9.u.f31761a;
                    obj = Y;
                }
            }
        }

        @Override // db.h.c
        public void k(boolean z10, m mVar) {
            aa.k.f(mVar, "settings");
            za.d dVar = this.f26298b.f26265i;
            String str = this.f26298b.M() + " applyAndAckSettings";
            dVar.i(new d(str, true, str, true, this, z10, mVar), 0L);
        }

        @Override // db.h.c
        public void l(boolean z10, int i10, int i11) {
            if (!z10) {
                za.d dVar = this.f26298b.f26265i;
                String str = this.f26298b.M() + " ping";
                dVar.i(new c(str, true, str, true, this, i10, i11), 0L);
                return;
            }
            synchronized (this.f26298b) {
                try {
                    if (i10 == 1) {
                        this.f26298b.f26270n++;
                    } else if (i10 != 2) {
                        if (i10 == 3) {
                            this.f26298b.f26273q++;
                            f fVar = this.f26298b;
                            if (fVar == null) {
                                throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                            }
                            fVar.notifyAll();
                        }
                        n9.u uVar = n9.u.f31761a;
                    } else {
                        this.f26298b.f26272p++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // db.h.c
        public void m(int i10, int i11, int i12, boolean z10) {
        }

        @Override // db.h.c
        public void o(int i10, int i11, List list) {
            aa.k.f(list, "requestHeaders");
            this.f26298b.z0(i11, list);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(15:6|7|(1:9)(1:54)|10|(2:15|(10:17|18|19|20|21|22|23|24|25|26)(2:51|52))|53|18|19|20|21|22|23|24|25|26) */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00dd, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00de, code lost:
        
            r21.f26298b.G(r0);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void p(boolean z10, m mVar) {
            f fVar;
            m mVar2;
            long c10;
            db.i[] iVarArr;
            aa.k.f(mVar, "settings");
            t tVar = new t();
            u uVar = new u();
            u uVar2 = new u();
            synchronized (this.f26298b.d0()) {
                f fVar2 = this.f26298b;
                synchronized (fVar2) {
                    try {
                        m X = this.f26298b.X();
                        if (z10) {
                            mVar2 = mVar;
                        } else {
                            mVar2 = new m();
                            mVar2.g(X);
                            mVar2.g(mVar);
                            n9.u uVar3 = n9.u.f31761a;
                        }
                        uVar2.f547a = mVar2;
                        c10 = mVar2.c() - X.c();
                        tVar.f546a = c10;
                    } catch (Throwable th) {
                        th = th;
                        fVar = fVar2;
                    }
                    try {
                        if (c10 != 0 && !this.f26298b.a0().isEmpty()) {
                            Object[] array = this.f26298b.a0().values().toArray(new db.i[0]);
                            if (array == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                            }
                            iVarArr = (db.i[]) array;
                            uVar.f547a = iVarArr;
                            this.f26298b.K0((m) uVar2.f547a);
                            za.d dVar = this.f26298b.f26267k;
                            String str = this.f26298b.M() + " onSettings";
                            fVar = fVar2;
                            dVar.i(new a(str, true, str, true, this, uVar2, z10, mVar, tVar, uVar), 0L);
                            n9.u uVar4 = n9.u.f31761a;
                            this.f26298b.d0().a((m) uVar2.f547a);
                            n9.u uVar5 = n9.u.f31761a;
                        }
                        dVar.i(new a(str, true, str, true, this, uVar2, z10, mVar, tVar, uVar), 0L);
                        n9.u uVar42 = n9.u.f31761a;
                        this.f26298b.d0().a((m) uVar2.f547a);
                        n9.u uVar52 = n9.u.f31761a;
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                    iVarArr = null;
                    uVar.f547a = iVarArr;
                    this.f26298b.K0((m) uVar2.f547a);
                    za.d dVar2 = this.f26298b.f26267k;
                    String str2 = this.f26298b.M() + " onSettings";
                    fVar = fVar2;
                }
            }
            Object obj = uVar.f547a;
            if (((db.i[]) obj) != null) {
                db.i[] iVarArr2 = (db.i[]) obj;
                aa.k.c(iVarArr2);
                for (db.i iVar : iVarArr2) {
                    synchronized (iVar) {
                        iVar.a(tVar.f546a);
                        n9.u uVar6 = n9.u.f31761a;
                    }
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [db.b] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v5, types: [db.h, java.io.Closeable] */
        public void q() {
            db.b bVar;
            db.b bVar2 = db.b.INTERNAL_ERROR;
            IOException e10 = null;
            try {
                try {
                    this.f26297a.c(this);
                    while (this.f26297a.b(false, this)) {
                    }
                    db.b bVar3 = db.b.NO_ERROR;
                    try {
                        this.f26298b.F(bVar3, db.b.CANCEL, null);
                        bVar = bVar3;
                    } catch (IOException e11) {
                        e10 = e11;
                        db.b bVar4 = db.b.PROTOCOL_ERROR;
                        f fVar = this.f26298b;
                        fVar.F(bVar4, bVar4, e10);
                        bVar = fVar;
                        bVar2 = this.f26297a;
                        wa.c.j(bVar2);
                    }
                } catch (Throwable th) {
                    th = th;
                    this.f26298b.F(bVar, bVar2, e10);
                    wa.c.j(this.f26297a);
                    throw th;
                }
            } catch (IOException e12) {
                e10 = e12;
            } catch (Throwable th2) {
                th = th2;
                bVar = bVar2;
                this.f26298b.F(bVar, bVar2, e10);
                wa.c.j(this.f26297a);
                throw th;
            }
            bVar2 = this.f26297a;
            wa.c.j(bVar2);
        }
    }

    /* renamed from: db.f$f, reason: collision with other inner class name */
    public static final class C0192f extends za.a {

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f26325e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f26326f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ f f26327g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f26328h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ kb.f f26329i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ int f26330j;

        /* renamed from: k, reason: collision with root package name */
        final /* synthetic */ boolean f26331k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0192f(String str, boolean z10, String str2, boolean z11, f fVar, int i10, kb.f fVar2, int i11, boolean z12) {
            super(str2, z11);
            this.f26325e = str;
            this.f26326f = z10;
            this.f26327g = fVar;
            this.f26328h = i10;
            this.f26329i = fVar2;
            this.f26330j = i11;
            this.f26331k = z12;
        }

        @Override // za.a
        public long f() {
            try {
                boolean c10 = this.f26327g.f26268l.c(this.f26328h, this.f26329i, this.f26330j, this.f26331k);
                if (c10) {
                    this.f26327g.d0().k(this.f26328h, db.b.CANCEL);
                }
                if (!c10 && !this.f26331k) {
                    return -1L;
                }
                synchronized (this.f26327g) {
                    this.f26327g.B.remove(Integer.valueOf(this.f26328h));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    public static final class g extends za.a {

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f26332e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f26333f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ f f26334g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f26335h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ List f26336i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ boolean f26337j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, boolean z10, String str2, boolean z11, f fVar, int i10, List list, boolean z12) {
            super(str2, z11);
            this.f26332e = str;
            this.f26333f = z10;
            this.f26334g = fVar;
            this.f26335h = i10;
            this.f26336i = list;
            this.f26337j = z12;
        }

        @Override // za.a
        public long f() {
            boolean b10 = this.f26334g.f26268l.b(this.f26335h, this.f26336i, this.f26337j);
            if (b10) {
                try {
                    this.f26334g.d0().k(this.f26335h, db.b.CANCEL);
                } catch (IOException unused) {
                    return -1L;
                }
            }
            if (!b10 && !this.f26337j) {
                return -1L;
            }
            synchronized (this.f26334g) {
                this.f26334g.B.remove(Integer.valueOf(this.f26335h));
            }
            return -1L;
        }
    }

    public static final class h extends za.a {

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f26338e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f26339f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ f f26340g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f26341h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ List f26342i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, boolean z10, String str2, boolean z11, f fVar, int i10, List list) {
            super(str2, z11);
            this.f26338e = str;
            this.f26339f = z10;
            this.f26340g = fVar;
            this.f26341h = i10;
            this.f26342i = list;
        }

        @Override // za.a
        public long f() {
            if (!this.f26340g.f26268l.a(this.f26341h, this.f26342i)) {
                return -1L;
            }
            try {
                this.f26340g.d0().k(this.f26341h, db.b.CANCEL);
                synchronized (this.f26340g) {
                    this.f26340g.B.remove(Integer.valueOf(this.f26341h));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    public static final class i extends za.a {

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f26343e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f26344f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ f f26345g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f26346h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ db.b f26347i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, boolean z10, String str2, boolean z11, f fVar, int i10, db.b bVar) {
            super(str2, z11);
            this.f26343e = str;
            this.f26344f = z10;
            this.f26345g = fVar;
            this.f26346h = i10;
            this.f26347i = bVar;
        }

        @Override // za.a
        public long f() {
            this.f26345g.f26268l.d(this.f26346h, this.f26347i);
            synchronized (this.f26345g) {
                this.f26345g.B.remove(Integer.valueOf(this.f26346h));
                n9.u uVar = n9.u.f31761a;
            }
            return -1L;
        }
    }

    public static final class j extends za.a {

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f26348e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f26349f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ f f26350g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str, boolean z10, String str2, boolean z11, f fVar) {
            super(str2, z11);
            this.f26348e = str;
            this.f26349f = z10;
            this.f26350g = fVar;
        }

        @Override // za.a
        public long f() {
            this.f26350g.Y0(false, 2, 0);
            return -1L;
        }
    }

    public static final class k extends za.a {

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f26351e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f26352f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ f f26353g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f26354h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ db.b f26355i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, boolean z10, String str2, boolean z11, f fVar, int i10, db.b bVar) {
            super(str2, z11);
            this.f26351e = str;
            this.f26352f = z10;
            this.f26353g = fVar;
            this.f26354h = i10;
            this.f26355i = bVar;
        }

        @Override // za.a
        public long f() {
            try {
                this.f26353g.Z0(this.f26354h, this.f26355i);
                return -1L;
            } catch (IOException e10) {
                this.f26353g.G(e10);
                return -1L;
            }
        }
    }

    public static final class l extends za.a {

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f26356e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f26357f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ f f26358g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f26359h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ long f26360i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str, boolean z10, String str2, boolean z11, f fVar, int i10, long j10) {
            super(str2, z11);
            this.f26356e = str;
            this.f26357f = z10;
            this.f26358g = fVar;
            this.f26359h = i10;
            this.f26360i = j10;
        }

        @Override // za.a
        public long f() {
            try {
                this.f26358g.d0().p(this.f26359h, this.f26360i);
                return -1L;
            } catch (IOException e10) {
                this.f26358g.G(e10);
                return -1L;
            }
        }
    }

    static {
        m mVar = new m();
        mVar.h(7, 65535);
        mVar.h(5, 16384);
        C = mVar;
    }

    public f(b bVar) {
        aa.k.f(bVar, "builder");
        boolean b10 = bVar.b();
        this.f26257a = b10;
        this.f26258b = bVar.d();
        this.f26259c = new LinkedHashMap();
        String c10 = bVar.c();
        this.f26260d = c10;
        this.f26262f = bVar.b() ? 3 : 2;
        za.e j10 = bVar.j();
        this.f26264h = j10;
        za.d i10 = j10.i();
        this.f26265i = i10;
        this.f26266j = j10.i();
        this.f26267k = j10.i();
        this.f26268l = bVar.f();
        m mVar = new m();
        if (bVar.b()) {
            mVar.h(7, 16777216);
        }
        n9.u uVar = n9.u.f31761a;
        this.f26275s = mVar;
        this.f26276t = C;
        this.f26280x = r2.c();
        this.f26281y = bVar.h();
        this.f26282z = new db.j(bVar.g(), b10);
        this.A = new e(this, new db.h(bVar.i(), b10));
        this.B = new LinkedHashSet();
        if (bVar.e() != 0) {
            long nanos = TimeUnit.MILLISECONDS.toNanos(bVar.e());
            String str = c10 + " ping";
            i10.i(new a(str, str, this, nanos), nanos);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(IOException iOException) {
        db.b bVar = db.b.PROTOCOL_ERROR;
        F(bVar, bVar, iOException);
    }

    public static /* synthetic */ void Q0(f fVar, boolean z10, za.e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            eVar = za.e.f36980h;
        }
        fVar.O0(z10, eVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004c A[Catch: all -> 0x0014, TryCatch #1 {all -> 0x0014, blocks: (B:6:0x0007, B:8:0x000e, B:9:0x0017, B:11:0x001b, B:13:0x002e, B:15:0x0036, B:19:0x0046, B:21:0x004c, B:22:0x0055, B:37:0x0081, B:38:0x0086), top: B:5:0x0007, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final db.i r0(int i10, List list, boolean z10) {
        int i11;
        db.i iVar;
        boolean z11;
        boolean z12 = !z10;
        synchronized (this.f26282z) {
            try {
                synchronized (this) {
                    try {
                        if (this.f26262f > 1073741823) {
                            L0(db.b.REFUSED_STREAM);
                        }
                        if (this.f26263g) {
                            throw new db.a();
                        }
                        i11 = this.f26262f;
                        this.f26262f = i11 + 2;
                        iVar = new db.i(i11, this, z12, false, null);
                        if (z10 && this.f26279w < this.f26280x && iVar.r() < iVar.q()) {
                            z11 = false;
                            if (iVar.u()) {
                                this.f26259c.put(Integer.valueOf(i11), iVar);
                            }
                            n9.u uVar = n9.u.f31761a;
                        }
                        z11 = true;
                        if (iVar.u()) {
                        }
                        n9.u uVar2 = n9.u.f31761a;
                    } finally {
                    }
                }
                if (i10 == 0) {
                    this.f26282z.g(z12, i11, list);
                } else {
                    if (!(true ^ this.f26257a)) {
                        throw new IllegalArgumentException("client streams shouldn't have associated stream IDs".toString());
                    }
                    this.f26282z.j(i10, i11, list);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z11) {
            this.f26282z.flush();
        }
        return iVar;
    }

    public final void B0(int i10, db.b bVar) {
        aa.k.f(bVar, "errorCode");
        za.d dVar = this.f26266j;
        String str = this.f26260d + '[' + i10 + "] onReset";
        dVar.i(new i(str, true, str, true, this, i10, bVar), 0L);
    }

    public final boolean C0(int i10) {
        return i10 != 0 && (i10 & 1) == 0;
    }

    public final synchronized db.i E0(int i10) {
        db.i iVar;
        iVar = (db.i) this.f26259c.remove(Integer.valueOf(i10));
        notifyAll();
        return iVar;
    }

    public final void F(db.b bVar, db.b bVar2, IOException iOException) {
        int i10;
        db.i[] iVarArr;
        aa.k.f(bVar, "connectionCode");
        aa.k.f(bVar2, "streamCode");
        if (wa.c.f35467h && Thread.holdsLock(this)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Thread ");
            Thread currentThread = Thread.currentThread();
            aa.k.e(currentThread, "Thread.currentThread()");
            sb2.append(currentThread.getName());
            sb2.append(" MUST NOT hold lock on ");
            sb2.append(this);
            throw new AssertionError(sb2.toString());
        }
        try {
            L0(bVar);
        } catch (IOException unused) {
        }
        synchronized (this) {
            try {
                if (!this.f26259c.isEmpty()) {
                    Object[] array = this.f26259c.values().toArray(new db.i[0]);
                    if (array == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                    iVarArr = (db.i[]) array;
                    this.f26259c.clear();
                } else {
                    iVarArr = null;
                }
                n9.u uVar = n9.u.f31761a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (iVarArr != null) {
            for (db.i iVar : iVarArr) {
                try {
                    iVar.d(bVar2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.f26282z.close();
        } catch (IOException unused3) {
        }
        try {
            this.f26281y.close();
        } catch (IOException unused4) {
        }
        this.f26265i.n();
        this.f26266j.n();
        this.f26267k.n();
    }

    public final void F0() {
        synchronized (this) {
            long j10 = this.f26272p;
            long j11 = this.f26271o;
            if (j10 < j11) {
                return;
            }
            this.f26271o = j11 + 1;
            this.f26274r = System.nanoTime() + 1000000000;
            n9.u uVar = n9.u.f31761a;
            za.d dVar = this.f26265i;
            String str = this.f26260d + " ping";
            dVar.i(new j(str, true, str, true, this), 0L);
        }
    }

    public final void I0(int i10) {
        this.f26261e = i10;
    }

    public final boolean J() {
        return this.f26257a;
    }

    public final void K0(m mVar) {
        aa.k.f(mVar, "<set-?>");
        this.f26276t = mVar;
    }

    public final void L0(db.b bVar) {
        aa.k.f(bVar, "statusCode");
        synchronized (this.f26282z) {
            synchronized (this) {
                if (this.f26263g) {
                    return;
                }
                this.f26263g = true;
                int i10 = this.f26261e;
                n9.u uVar = n9.u.f31761a;
                this.f26282z.f(i10, bVar, wa.c.f35460a);
            }
        }
    }

    public final String M() {
        return this.f26260d;
    }

    public final int N() {
        return this.f26261e;
    }

    public final d O() {
        return this.f26258b;
    }

    public final void O0(boolean z10, za.e eVar) {
        aa.k.f(eVar, "taskRunner");
        if (z10) {
            this.f26282z.b();
            this.f26282z.n(this.f26275s);
            if (this.f26275s.c() != 65535) {
                this.f26282z.p(0, r7 - 65535);
            }
        }
        za.d i10 = eVar.i();
        String str = this.f26260d;
        i10.i(new za.c(this.A, str, true, str, true), 0L);
    }

    public final int P() {
        return this.f26262f;
    }

    public final synchronized void U0(long j10) {
        long j11 = this.f26277u + j10;
        this.f26277u = j11;
        long j12 = j11 - this.f26278v;
        if (j12 >= this.f26275s.c() / 2) {
            b1(0, j12);
            this.f26278v += j12;
        }
    }

    public final m V() {
        return this.f26275s;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0035, code lost:
    
        r3 = java.lang.Math.min((int) java.lang.Math.min(r12, r5 - r3), r8.f26282z.h());
        r6 = r3;
        r8.f26279w += r6;
        r4 = n9.u.f31761a;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W0(int i10, boolean z10, kb.f fVar, long j10) {
        int min;
        long j11;
        if (j10 == 0) {
            this.f26282z.c(z10, i10, fVar, 0);
            return;
        }
        while (j10 > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            long j12 = this.f26279w;
                            long j13 = this.f26280x;
                            if (j12 < j13) {
                                break;
                            } else {
                                if (!this.f26259c.containsKey(Integer.valueOf(i10))) {
                                    throw new IOException("stream closed");
                                }
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            j10 -= j11;
            this.f26282z.c(z10 && j10 == 0, i10, fVar, min);
        }
    }

    public final m X() {
        return this.f26276t;
    }

    public final void X0(int i10, boolean z10, List list) {
        aa.k.f(list, "alternating");
        this.f26282z.g(z10, i10, list);
    }

    public final synchronized db.i Y(int i10) {
        return (db.i) this.f26259c.get(Integer.valueOf(i10));
    }

    public final void Y0(boolean z10, int i10, int i11) {
        try {
            this.f26282z.i(z10, i10, i11);
        } catch (IOException e10) {
            G(e10);
        }
    }

    public final void Z0(int i10, db.b bVar) {
        aa.k.f(bVar, "statusCode");
        this.f26282z.k(i10, bVar);
    }

    public final Map a0() {
        return this.f26259c;
    }

    public final void a1(int i10, db.b bVar) {
        aa.k.f(bVar, "errorCode");
        za.d dVar = this.f26265i;
        String str = this.f26260d + '[' + i10 + "] writeSynReset";
        dVar.i(new k(str, true, str, true, this, i10, bVar), 0L);
    }

    public final long b0() {
        return this.f26280x;
    }

    public final void b1(int i10, long j10) {
        za.d dVar = this.f26265i;
        String str = this.f26260d + '[' + i10 + "] windowUpdate";
        dVar.i(new l(str, true, str, true, this, i10, j10), 0L);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        F(db.b.NO_ERROR, db.b.CANCEL, null);
    }

    public final db.j d0() {
        return this.f26282z;
    }

    public final void flush() {
        this.f26282z.flush();
    }

    public final synchronized boolean l0(long j10) {
        if (this.f26263g) {
            return false;
        }
        if (this.f26272p < this.f26271o) {
            if (j10 >= this.f26274r) {
                return false;
            }
        }
        return true;
    }

    public final db.i u0(List list, boolean z10) {
        aa.k.f(list, "requestHeaders");
        return r0(0, list, z10);
    }

    public final void v0(int i10, kb.h hVar, int i11, boolean z10) {
        aa.k.f(hVar, "source");
        kb.f fVar = new kb.f();
        long j10 = i11;
        hVar.M0(j10);
        hVar.G0(fVar, j10);
        za.d dVar = this.f26266j;
        String str = this.f26260d + '[' + i10 + "] onData";
        dVar.i(new C0192f(str, true, str, true, this, i10, fVar, i11, z10), 0L);
    }

    public final void y0(int i10, List list, boolean z10) {
        aa.k.f(list, "requestHeaders");
        za.d dVar = this.f26266j;
        String str = this.f26260d + '[' + i10 + "] onHeaders";
        dVar.i(new g(str, true, str, true, this, i10, list, z10), 0L);
    }

    public final void z0(int i10, List list) {
        aa.k.f(list, "requestHeaders");
        synchronized (this) {
            if (this.B.contains(Integer.valueOf(i10))) {
                a1(i10, db.b.PROTOCOL_ERROR);
                return;
            }
            this.B.add(Integer.valueOf(i10));
            za.d dVar = this.f26266j;
            String str = this.f26260d + '[' + i10 + "] onRequest";
            dVar.i(new h(str, true, str, true, this, i10, list), 0L);
        }
    }
}
