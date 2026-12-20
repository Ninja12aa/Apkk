package jb;

import aa.k;
import aa.s;
import aa.u;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.gms.location.places.Place;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.api.client.http.HttpMethods;
import com.google.common.net.HttpHeaders;
import ha.q;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import jb.g;
import kb.i;
import o9.n;
import org.locationtech.spatial4j.io.PolyshapeWriter;
import va.a0;
import va.b0;
import va.d0;
import va.h0;
import va.i0;
import va.r;
import va.z;

/* loaded from: classes3.dex */
public final class d implements h0, g.a {
    public static final b A = new b(null);

    /* renamed from: z, reason: collision with root package name */
    private static final List f29784z = n.d(a0.HTTP_1_1);

    /* renamed from: a, reason: collision with root package name */
    private final String f29785a;

    /* renamed from: b, reason: collision with root package name */
    private va.e f29786b;

    /* renamed from: c, reason: collision with root package name */
    private za.a f29787c;

    /* renamed from: d, reason: collision with root package name */
    private jb.g f29788d;

    /* renamed from: e, reason: collision with root package name */
    private jb.h f29789e;

    /* renamed from: f, reason: collision with root package name */
    private za.d f29790f;

    /* renamed from: g, reason: collision with root package name */
    private String f29791g;

    /* renamed from: h, reason: collision with root package name */
    private AbstractC0239d f29792h;

    /* renamed from: i, reason: collision with root package name */
    private final ArrayDeque f29793i;

    /* renamed from: j, reason: collision with root package name */
    private final ArrayDeque f29794j;

    /* renamed from: k, reason: collision with root package name */
    private long f29795k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f29796l;

    /* renamed from: m, reason: collision with root package name */
    private int f29797m;

    /* renamed from: n, reason: collision with root package name */
    private String f29798n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f29799o;

    /* renamed from: p, reason: collision with root package name */
    private int f29800p;

    /* renamed from: q, reason: collision with root package name */
    private int f29801q;

    /* renamed from: r, reason: collision with root package name */
    private int f29802r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f29803s;

    /* renamed from: t, reason: collision with root package name */
    private final b0 f29804t;

    /* renamed from: u, reason: collision with root package name */
    private final i0 f29805u;

    /* renamed from: v, reason: collision with root package name */
    private final Random f29806v;

    /* renamed from: w, reason: collision with root package name */
    private final long f29807w;

    /* renamed from: x, reason: collision with root package name */
    private jb.e f29808x;

    /* renamed from: y, reason: collision with root package name */
    private long f29809y;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final int f29810a;

        /* renamed from: b, reason: collision with root package name */
        private final i f29811b;

        /* renamed from: c, reason: collision with root package name */
        private final long f29812c;

        public a(int i10, i iVar, long j10) {
            this.f29810a = i10;
            this.f29811b = iVar;
            this.f29812c = j10;
        }

        public final long a() {
            return this.f29812c;
        }

        public final int b() {
            return this.f29810a;
        }

        public final i c() {
            return this.f29811b;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(aa.g gVar) {
            this();
        }
    }

    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        private final int f29813a;

        /* renamed from: b, reason: collision with root package name */
        private final i f29814b;

        public c(int i10, i iVar) {
            k.f(iVar, "data");
            this.f29813a = i10;
            this.f29814b = iVar;
        }

        public final i a() {
            return this.f29814b;
        }

        public final int b() {
            return this.f29813a;
        }
    }

    /* renamed from: jb.d$d, reason: collision with other inner class name */
    public static abstract class AbstractC0239d implements Closeable {

        /* renamed from: a, reason: collision with root package name */
        private final boolean f29815a;

        /* renamed from: b, reason: collision with root package name */
        private final kb.h f29816b;

        /* renamed from: c, reason: collision with root package name */
        private final kb.g f29817c;

        public AbstractC0239d(boolean z10, kb.h hVar, kb.g gVar) {
            k.f(hVar, "source");
            k.f(gVar, "sink");
            this.f29815a = z10;
            this.f29816b = hVar;
            this.f29817c = gVar;
        }

        public final boolean a() {
            return this.f29815a;
        }

        public final kb.g b() {
            return this.f29817c;
        }

        public final kb.h c() {
            return this.f29816b;
        }
    }

    private final class e extends za.a {
        public e() {
            super(d.this.f29791g + " writer", false, 2, null);
        }

        @Override // za.a
        public long f() {
            try {
                return d.this.w() ? 0L : -1L;
            } catch (IOException e10) {
                d.this.p(e10, null);
                return -1L;
            }
        }
    }

    public static final class f implements va.f {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ b0 f29820b;

        f(b0 b0Var) {
            this.f29820b = b0Var;
        }

        @Override // va.f
        public void a(va.e eVar, IOException iOException) {
            k.f(eVar, "call");
            k.f(iOException, "e");
            d.this.p(iOException, null);
        }

        @Override // va.f
        public void b(va.e eVar, d0 d0Var) {
            k.f(eVar, "call");
            k.f(d0Var, "response");
            ab.c f10 = d0Var.f();
            try {
                d.this.m(d0Var, f10);
                k.c(f10);
                AbstractC0239d m10 = f10.m();
                jb.e a10 = jb.e.f29838g.a(d0Var.k());
                d.this.f29808x = a10;
                if (!d.this.s(a10)) {
                    synchronized (d.this) {
                        d.this.f29794j.clear();
                        d.this.f(Place.TYPE_NATURAL_FEATURE, "unexpected Sec-WebSocket-Extensions in response header");
                    }
                }
                try {
                    d.this.r(wa.c.f35468i + " WebSocket " + this.f29820b.j().o(), m10);
                    d.this.q().i(d.this, d0Var);
                    d.this.t();
                } catch (Exception e10) {
                    d.this.p(e10, null);
                }
            } catch (IOException e11) {
                if (f10 != null) {
                    f10.u();
                }
                d.this.p(e11, d0Var);
                wa.c.j(d0Var);
            }
        }
    }

    public static final class g extends za.a {

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f29821e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f29822f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ d f29823g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f29824h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ AbstractC0239d f29825i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ jb.e f29826j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, String str2, long j10, d dVar, String str3, AbstractC0239d abstractC0239d, jb.e eVar) {
            super(str2, false, 2, null);
            this.f29821e = str;
            this.f29822f = j10;
            this.f29823g = dVar;
            this.f29824h = str3;
            this.f29825i = abstractC0239d;
            this.f29826j = eVar;
        }

        @Override // za.a
        public long f() {
            this.f29823g.x();
            return this.f29822f;
        }
    }

    public static final class h extends za.a {

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f29827e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f29828f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ d f29829g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ jb.h f29830h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ i f29831i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ u f29832j;

        /* renamed from: k, reason: collision with root package name */
        final /* synthetic */ s f29833k;

        /* renamed from: l, reason: collision with root package name */
        final /* synthetic */ u f29834l;

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ u f29835m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ u f29836n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ u f29837o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, boolean z10, String str2, boolean z11, d dVar, jb.h hVar, i iVar, u uVar, s sVar, u uVar2, u uVar3, u uVar4, u uVar5) {
            super(str2, z11);
            this.f29827e = str;
            this.f29828f = z10;
            this.f29829g = dVar;
            this.f29830h = hVar;
            this.f29831i = iVar;
            this.f29832j = uVar;
            this.f29833k = sVar;
            this.f29834l = uVar2;
            this.f29835m = uVar3;
            this.f29836n = uVar4;
            this.f29837o = uVar5;
        }

        @Override // za.a
        public long f() {
            this.f29829g.cancel();
            return -1L;
        }
    }

    public d(za.e eVar, b0 b0Var, i0 i0Var, Random random, long j10, jb.e eVar2, long j11) {
        k.f(eVar, "taskRunner");
        k.f(b0Var, "originalRequest");
        k.f(i0Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        k.f(random, "random");
        this.f29804t = b0Var;
        this.f29805u = i0Var;
        this.f29806v = random;
        this.f29807w = j10;
        this.f29808x = eVar2;
        this.f29809y = j11;
        this.f29790f = eVar.i();
        this.f29793i = new ArrayDeque();
        this.f29794j = new ArrayDeque();
        this.f29797m = -1;
        if (!k.a(HttpMethods.GET, b0Var.h())) {
            throw new IllegalArgumentException(("Request must be GET: " + b0Var.h()).toString());
        }
        i.a aVar = i.f30244e;
        byte[] bArr = new byte[16];
        random.nextBytes(bArr);
        n9.u uVar = n9.u.f31761a;
        this.f29785a = i.a.f(aVar, bArr, 0, 0, 3, null).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean s(jb.e eVar) {
        if (eVar.f29844f || eVar.f29840b != null) {
            return false;
        }
        Integer num = eVar.f29842d;
        if (num == null) {
            return true;
        }
        int intValue = num.intValue();
        return 8 <= intValue && 15 >= intValue;
    }

    private final void u() {
        if (!wa.c.f35467h || Thread.holdsLock(this)) {
            za.a aVar = this.f29787c;
            if (aVar != null) {
                za.d.j(this.f29790f, aVar, 0L, 2, null);
                return;
            }
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Thread ");
        Thread currentThread = Thread.currentThread();
        k.e(currentThread, "Thread.currentThread()");
        sb2.append(currentThread.getName());
        sb2.append(" MUST hold lock on ");
        sb2.append(this);
        throw new AssertionError(sb2.toString());
    }

    private final synchronized boolean v(i iVar, int i10) {
        if (!this.f29799o && !this.f29796l) {
            if (this.f29795k + iVar.t() > 16777216) {
                f(1001, null);
                return false;
            }
            this.f29795k += iVar.t();
            this.f29794j.add(new c(i10, iVar));
            u();
            return true;
        }
        return false;
    }

    @Override // va.h0
    public b0 a() {
        return this.f29804t;
    }

    @Override // jb.g.a
    public synchronized void b(i iVar) {
        k.f(iVar, "payload");
        this.f29802r++;
        this.f29803s = false;
    }

    @Override // va.h0
    public boolean c(String str) {
        k.f(str, "text");
        return v(i.f30244e.d(str), 1);
    }

    @Override // va.h0
    public void cancel() {
        va.e eVar = this.f29786b;
        k.c(eVar);
        eVar.cancel();
    }

    @Override // jb.g.a
    public void d(String str) {
        k.f(str, "text");
        this.f29805u.g(this, str);
    }

    @Override // jb.g.a
    public void e(i iVar) {
        k.f(iVar, "bytes");
        this.f29805u.h(this, iVar);
    }

    @Override // va.h0
    public boolean f(int i10, String str) {
        return n(i10, str, 60000L);
    }

    @Override // jb.g.a
    public synchronized void g(i iVar) {
        try {
            k.f(iVar, "payload");
            if (!this.f29799o && (!this.f29796l || !this.f29794j.isEmpty())) {
                this.f29793i.add(iVar);
                u();
                this.f29801q++;
            }
        } finally {
        }
    }

    @Override // jb.g.a
    public void h(int i10, String str) {
        AbstractC0239d abstractC0239d;
        jb.g gVar;
        jb.h hVar;
        k.f(str, "reason");
        if (!(i10 != -1)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        synchronized (this) {
            try {
                if (!(this.f29797m == -1)) {
                    throw new IllegalStateException("already closed".toString());
                }
                this.f29797m = i10;
                this.f29798n = str;
                abstractC0239d = null;
                if (this.f29796l && this.f29794j.isEmpty()) {
                    AbstractC0239d abstractC0239d2 = this.f29792h;
                    this.f29792h = null;
                    gVar = this.f29788d;
                    this.f29788d = null;
                    hVar = this.f29789e;
                    this.f29789e = null;
                    this.f29790f.n();
                    abstractC0239d = abstractC0239d2;
                } else {
                    gVar = null;
                    hVar = null;
                }
                n9.u uVar = n9.u.f31761a;
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            this.f29805u.e(this, i10, str);
            if (abstractC0239d != null) {
                this.f29805u.d(this, i10, str);
            }
        } finally {
            if (abstractC0239d != null) {
                wa.c.j(abstractC0239d);
            }
            if (gVar != null) {
                wa.c.j(gVar);
            }
            if (hVar != null) {
                wa.c.j(hVar);
            }
        }
    }

    public final void m(d0 d0Var, ab.c cVar) {
        k.f(d0Var, "response");
        if (d0Var.e() != 101) {
            throw new ProtocolException("Expected HTTP 101 response but was '" + d0Var.e() + PolyshapeWriter.KEY_SEPERATOR + d0Var.n() + '\'');
        }
        String j10 = d0.j(d0Var, HttpHeaders.CONNECTION, null, 2, null);
        if (!q.n(HttpHeaders.UPGRADE, j10, true)) {
            throw new ProtocolException("Expected 'Connection' header value 'Upgrade' but was '" + j10 + '\'');
        }
        String j11 = d0.j(d0Var, HttpHeaders.UPGRADE, null, 2, null);
        if (!q.n("websocket", j11, true)) {
            throw new ProtocolException("Expected 'Upgrade' header value 'websocket' but was '" + j11 + '\'');
        }
        String j12 = d0.j(d0Var, "Sec-WebSocket-Accept", null, 2, null);
        String a10 = i.f30244e.d(this.f29785a + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").r().a();
        if (!(!k.a(a10, j12))) {
            if (cVar == null) {
                throw new ProtocolException("Web Socket exchange missing: bad interceptor?");
            }
            return;
        }
        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + a10 + "' but was '" + j12 + '\'');
    }

    public final synchronized boolean n(int i10, String str, long j10) {
        i iVar;
        try {
            jb.f.f29845a.c(i10);
            if (str != null) {
                iVar = i.f30244e.d(str);
                if (!(((long) iVar.t()) <= 123)) {
                    throw new IllegalArgumentException(("reason.size() > 123: " + str).toString());
                }
            } else {
                iVar = null;
            }
            if (!this.f29799o && !this.f29796l) {
                this.f29796l = true;
                this.f29794j.add(new a(i10, iVar, j10));
                u();
                return true;
            }
            return false;
        } finally {
        }
    }

    public final void o(z zVar) {
        k.f(zVar, "client");
        if (this.f29804t.d("Sec-WebSocket-Extensions") != null) {
            p(new ProtocolException("Request header not permitted: 'Sec-WebSocket-Extensions'"), null);
            return;
        }
        z b10 = zVar.x().h(r.f35101a).N(f29784z).b();
        b0 b11 = this.f29804t.i().g(HttpHeaders.UPGRADE, "websocket").g(HttpHeaders.CONNECTION, HttpHeaders.UPGRADE).g("Sec-WebSocket-Key", this.f29785a).g("Sec-WebSocket-Version", "13").g("Sec-WebSocket-Extensions", "permessage-deflate").b();
        ab.e eVar = new ab.e(b10, b11, true);
        this.f29786b = eVar;
        k.c(eVar);
        eVar.V(new f(b11));
    }

    public final void p(Exception exc, d0 d0Var) {
        k.f(exc, "e");
        synchronized (this) {
            if (this.f29799o) {
                return;
            }
            this.f29799o = true;
            AbstractC0239d abstractC0239d = this.f29792h;
            this.f29792h = null;
            jb.g gVar = this.f29788d;
            this.f29788d = null;
            jb.h hVar = this.f29789e;
            this.f29789e = null;
            this.f29790f.n();
            n9.u uVar = n9.u.f31761a;
            try {
                this.f29805u.f(this, exc, d0Var);
            } finally {
                if (abstractC0239d != null) {
                    wa.c.j(abstractC0239d);
                }
                if (gVar != null) {
                    wa.c.j(gVar);
                }
                if (hVar != null) {
                    wa.c.j(hVar);
                }
            }
        }
    }

    public final i0 q() {
        return this.f29805u;
    }

    public final void r(String str, AbstractC0239d abstractC0239d) {
        k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        k.f(abstractC0239d, "streams");
        jb.e eVar = this.f29808x;
        k.c(eVar);
        synchronized (this) {
            try {
                this.f29791g = str;
                this.f29792h = abstractC0239d;
                this.f29789e = new jb.h(abstractC0239d.a(), abstractC0239d.b(), this.f29806v, eVar.f29839a, eVar.a(abstractC0239d.a()), this.f29809y);
                this.f29787c = new e();
                long j10 = this.f29807w;
                if (j10 != 0) {
                    long nanos = TimeUnit.MILLISECONDS.toNanos(j10);
                    String str2 = str + " ping";
                    this.f29790f.i(new g(str2, str2, nanos, this, str, abstractC0239d, eVar), nanos);
                }
                if (!this.f29794j.isEmpty()) {
                    u();
                }
                n9.u uVar = n9.u.f31761a;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f29788d = new jb.g(abstractC0239d.a(), abstractC0239d.c(), this, eVar.f29839a, eVar.a(!abstractC0239d.a()));
    }

    public final void t() {
        while (this.f29797m == -1) {
            jb.g gVar = this.f29788d;
            k.c(gVar);
            gVar.a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00fe A[Catch: all -> 0x010a, TRY_ENTER, TryCatch #2 {all -> 0x010a, blocks: (B:25:0x00fe, B:38:0x0113, B:41:0x011d, B:42:0x012d, B:45:0x013c, B:49:0x013f, B:50:0x0140, B:51:0x0141, B:52:0x0148, B:53:0x0149, B:57:0x014f, B:44:0x012e), top: B:23:0x00fc, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0113 A[Catch: all -> 0x010a, TryCatch #2 {all -> 0x010a, blocks: (B:25:0x00fe, B:38:0x0113, B:41:0x011d, B:42:0x012d, B:45:0x013c, B:49:0x013f, B:50:0x0140, B:51:0x0141, B:52:0x0148, B:53:0x0149, B:57:0x014f, B:44:0x012e), top: B:23:0x00fc, inners: #3 }] */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Object, jb.h] */
    /* JADX WARN: Type inference failed for: r1v19, types: [jb.h] */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v3, types: [kb.i] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean w() {
        i iVar;
        jb.h hVar;
        u uVar;
        u uVar2;
        u uVar3;
        u uVar4;
        s sVar;
        ?? r32;
        u uVar5;
        u uVar6;
        u uVar7;
        u uVar8;
        AbstractC0239d abstractC0239d;
        jb.g gVar;
        jb.h hVar2;
        u uVar9 = new u();
        uVar9.f547a = null;
        s sVar2 = new s();
        sVar2.f545a = -1;
        u uVar10 = new u();
        uVar10.f547a = null;
        u uVar11 = new u();
        uVar11.f547a = null;
        u uVar12 = new u();
        uVar12.f547a = null;
        u uVar13 = new u();
        uVar13.f547a = null;
        synchronized (this) {
            try {
                if (this.f29799o) {
                    return false;
                }
                jb.h hVar3 = this.f29789e;
                i iVar2 = (i) this.f29793i.poll();
                try {
                    if (iVar2 == null) {
                        Object poll = this.f29794j.poll();
                        uVar9.f547a = poll;
                        if (poll instanceof a) {
                            int i10 = this.f29797m;
                            sVar2.f545a = i10;
                            uVar10.f547a = this.f29798n;
                            if (i10 != -1) {
                                uVar11.f547a = this.f29792h;
                                this.f29792h = null;
                                uVar12.f547a = this.f29788d;
                                this.f29788d = null;
                                uVar13.f547a = this.f29789e;
                                this.f29789e = null;
                                this.f29790f.n();
                            } else {
                                Object obj = uVar9.f547a;
                                if (obj == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type okhttp3.internal.ws.RealWebSocket.Close");
                                }
                                long a10 = ((a) obj).a();
                                za.d dVar = this.f29790f;
                                String str = this.f29791g + " cancel";
                                iVar = iVar2;
                                hVar = hVar3;
                                uVar = uVar13;
                                uVar2 = uVar12;
                                uVar3 = uVar11;
                                uVar4 = uVar10;
                                sVar = sVar2;
                                dVar.i(new h(str, true, str, true, this, hVar3, iVar2, uVar9, sVar2, uVar10, uVar11, uVar2, uVar), TimeUnit.MILLISECONDS.toNanos(a10));
                            }
                        } else {
                            iVar = iVar2;
                            hVar = hVar3;
                            uVar = uVar13;
                            uVar2 = uVar12;
                            uVar3 = uVar11;
                            uVar4 = uVar10;
                            sVar = sVar2;
                            if (poll == null) {
                                return false;
                            }
                        }
                        n9.u uVar14 = n9.u.f31761a;
                        r32 = iVar;
                        if (r32 == 0) {
                            k.c(hVar);
                            hVar.e(r32);
                        } else {
                            ?? r12 = hVar;
                            Object obj2 = uVar9.f547a;
                            if (!(obj2 instanceof c)) {
                                ?? r22 = obj2 instanceof a;
                                try {
                                    if (r22 == 0) {
                                        throw new AssertionError();
                                    }
                                    if (obj2 == null) {
                                        throw new NullPointerException("null cannot be cast to non-null type okhttp3.internal.ws.RealWebSocket.Close");
                                    }
                                    a aVar = (a) obj2;
                                    k.c(r12);
                                    r12.a(aVar.b(), aVar.c());
                                    u uVar15 = uVar3;
                                    try {
                                        AbstractC0239d abstractC0239d2 = (AbstractC0239d) uVar15.f547a;
                                        uVar8 = uVar15;
                                        if (abstractC0239d2 != null) {
                                            i0 i0Var = this.f29805u;
                                            int i11 = sVar.f545a;
                                            String str2 = (String) uVar4.f547a;
                                            k.c(str2);
                                            i0Var.d(this, i11, str2);
                                            uVar8 = uVar15;
                                        }
                                        abstractC0239d = (AbstractC0239d) uVar8.f547a;
                                        if (abstractC0239d != null) {
                                            wa.c.j(abstractC0239d);
                                        }
                                        gVar = (jb.g) uVar2.f547a;
                                        if (gVar != null) {
                                            wa.c.j(gVar);
                                        }
                                        hVar2 = (jb.h) uVar.f547a;
                                        if (hVar2 == null) {
                                            return true;
                                        }
                                        wa.c.j(hVar2);
                                        return true;
                                    } catch (Throwable th) {
                                        th = th;
                                        uVar5 = uVar;
                                        uVar6 = uVar2;
                                        uVar7 = uVar15;
                                        AbstractC0239d abstractC0239d3 = (AbstractC0239d) uVar7.f547a;
                                        if (abstractC0239d3 != null) {
                                            wa.c.j(abstractC0239d3);
                                        }
                                        jb.g gVar2 = (jb.g) uVar6.f547a;
                                        if (gVar2 != null) {
                                            wa.c.j(gVar2);
                                        }
                                        jb.h hVar4 = (jb.h) uVar5.f547a;
                                        if (hVar4 != null) {
                                            wa.c.j(hVar4);
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    uVar7 = r12;
                                    uVar6 = r22;
                                    uVar5 = r32;
                                }
                            } else {
                                if (obj2 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type okhttp3.internal.ws.RealWebSocket.Message");
                                }
                                c cVar = (c) obj2;
                                k.c(r12);
                                r12.c(cVar.b(), cVar.a());
                                synchronized (this) {
                                    this.f29795k -= cVar.a().t();
                                }
                            }
                        }
                        uVar8 = uVar3;
                        abstractC0239d = (AbstractC0239d) uVar8.f547a;
                        if (abstractC0239d != null) {
                        }
                        gVar = (jb.g) uVar2.f547a;
                        if (gVar != null) {
                        }
                        hVar2 = (jb.h) uVar.f547a;
                        if (hVar2 == null) {
                        }
                    }
                    if (r32 == 0) {
                    }
                    uVar8 = uVar3;
                    abstractC0239d = (AbstractC0239d) uVar8.f547a;
                    if (abstractC0239d != null) {
                    }
                    gVar = (jb.g) uVar2.f547a;
                    if (gVar != null) {
                    }
                    hVar2 = (jb.h) uVar.f547a;
                    if (hVar2 == null) {
                    }
                } catch (Throwable th3) {
                    th = th3;
                    uVar5 = uVar;
                    uVar6 = uVar2;
                    uVar7 = uVar3;
                }
                iVar = iVar2;
                hVar = hVar3;
                uVar = uVar13;
                uVar2 = uVar12;
                uVar3 = uVar11;
                uVar4 = uVar10;
                sVar = sVar2;
                n9.u uVar142 = n9.u.f31761a;
                r32 = iVar;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public final void x() {
        synchronized (this) {
            try {
                if (this.f29799o) {
                    return;
                }
                jb.h hVar = this.f29789e;
                if (hVar != null) {
                    int i10 = this.f29803s ? this.f29800p : -1;
                    this.f29800p++;
                    this.f29803s = true;
                    n9.u uVar = n9.u.f31761a;
                    if (i10 == -1) {
                        try {
                            hVar.d(i.f30243d);
                            return;
                        } catch (IOException e10) {
                            p(e10, null);
                            return;
                        }
                    }
                    p(new SocketTimeoutException("sent ping but didn't receive pong within " + this.f29807w + "ms (after " + (i10 - 1) + " successful ping/pongs)"), null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
