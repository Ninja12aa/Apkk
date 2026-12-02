package a6;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;
import okhttp3.internal.Internal;
import okhttp3.internal._UtilCommonKt;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: e, reason: collision with root package name */
    public static final b f282e = new b(null);

    /* renamed from: f, reason: collision with root package name */
    private static final List f283f;

    /* renamed from: g, reason: collision with root package name */
    private static final List f284g;

    /* renamed from: h, reason: collision with root package name */
    public static final i f285h;

    /* renamed from: i, reason: collision with root package name */
    public static final i f286i;

    /* renamed from: j, reason: collision with root package name */
    public static final i f287j;

    /* renamed from: k, reason: collision with root package name */
    public static final i f288k;

    /* renamed from: a, reason: collision with root package name */
    private final boolean f289a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f290b;

    /* renamed from: c, reason: collision with root package name */
    private final String[] f291c;

    /* renamed from: d, reason: collision with root package name */
    private final String[] f292d;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b {
        public /* synthetic */ b(s5.f fVar) {
            this();
        }

        private b() {
        }
    }

    static {
        g gVar = g.f253o1;
        g gVar2 = g.f256p1;
        g gVar3 = g.f259q1;
        g gVar4 = g.f211a1;
        g gVar5 = g.f223e1;
        g gVar6 = g.f214b1;
        g gVar7 = g.f226f1;
        g gVar8 = g.f244l1;
        g gVar9 = g.f241k1;
        List m6 = kotlin.collections.m.m(gVar, gVar2, gVar3, gVar4, gVar5, gVar6, gVar7, gVar8, gVar9);
        f283f = m6;
        List m7 = kotlin.collections.m.m(gVar, gVar2, gVar3, gVar4, gVar5, gVar6, gVar7, gVar8, gVar9, g.L0, g.M0, g.f237j0, g.f240k0, g.H, g.L, g.f242l);
        f284g = m7;
        a aVar = new a(true);
        g[] gVarArr = (g[]) m6.toArray(new g[0]);
        a b7 = aVar.b((g[]) Arrays.copyOf(gVarArr, gVarArr.length));
        d0 d0Var = d0.f195f;
        d0 d0Var2 = d0.f196g;
        f285h = b7.e(d0Var, d0Var2).d(true).a();
        a aVar2 = new a(true);
        g[] gVarArr2 = (g[]) m7.toArray(new g[0]);
        f286i = aVar2.b((g[]) Arrays.copyOf(gVarArr2, gVarArr2.length)).e(d0Var, d0Var2).d(true).a();
        a aVar3 = new a(true);
        g[] gVarArr3 = (g[]) m7.toArray(new g[0]);
        f287j = aVar3.b((g[]) Arrays.copyOf(gVarArr3, gVarArr3.length)).e(d0Var, d0Var2, d0.f197h, d0.f198i).d(true).a();
        f288k = new a(false).a();
    }

    public i(boolean z6, boolean z7, String[] strArr, String[] strArr2) {
        this.f289a = z6;
        this.f290b = z7;
        this.f291c = strArr;
        this.f292d = strArr2;
    }

    private final i g(SSLSocket sSLSocket, boolean z6) {
        String[] enabledProtocols;
        String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        s5.h.c(enabledCipherSuites);
        String[] effectiveCipherSuites = Internal.effectiveCipherSuites(this, enabledCipherSuites);
        if (this.f292d != null) {
            String[] enabledProtocols2 = sSLSocket.getEnabledProtocols();
            s5.h.e(enabledProtocols2, "getEnabledProtocols(...)");
            enabledProtocols = _UtilCommonKt.intersect(enabledProtocols2, this.f292d, j5.a.b());
        } else {
            enabledProtocols = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        s5.h.c(supportedCipherSuites);
        int indexOf = _UtilCommonKt.indexOf(supportedCipherSuites, "TLS_FALLBACK_SCSV", g.f212b.c());
        if (z6 && indexOf != -1) {
            String str = supportedCipherSuites[indexOf];
            s5.h.e(str, "get(...)");
            effectiveCipherSuites = _UtilCommonKt.concat(effectiveCipherSuites, str);
        }
        return new a(this).c((String[]) Arrays.copyOf(effectiveCipherSuites, effectiveCipherSuites.length)).f((String[]) Arrays.copyOf(enabledProtocols, enabledProtocols.length)).a();
    }

    public final void b(SSLSocket sSLSocket, boolean z6) {
        s5.h.f(sSLSocket, "sslSocket");
        i g6 = g(sSLSocket, z6);
        if (g6.i() != null) {
            sSLSocket.setEnabledProtocols(g6.f292d);
        }
        if (g6.c() != null) {
            sSLSocket.setEnabledCipherSuites(g6.f291c);
        }
    }

    public final List c() {
        String[] strArr = this.f291c;
        if (strArr != null) {
            ArrayList arrayList = new ArrayList(strArr.length);
            for (String str : strArr) {
                arrayList.add(g.f212b.b(str));
            }
            return arrayList;
        }
        return null;
    }

    public final String[] d() {
        return this.f291c;
    }

    public final boolean e(SSLSocket sSLSocket) {
        s5.h.f(sSLSocket, "socket");
        if (!this.f289a) {
            return false;
        }
        String[] strArr = this.f292d;
        if (strArr != null && !_UtilCommonKt.hasIntersection(strArr, sSLSocket.getEnabledProtocols(), j5.a.b())) {
            return false;
        }
        String[] strArr2 = this.f291c;
        if (strArr2 != null && !_UtilCommonKt.hasIntersection(strArr2, sSLSocket.getEnabledCipherSuites(), g.f212b.c())) {
            return false;
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        boolean z6 = this.f289a;
        i iVar = (i) obj;
        if (z6 != iVar.f289a) {
            return false;
        }
        if (z6 && (!Arrays.equals(this.f291c, iVar.f291c) || !Arrays.equals(this.f292d, iVar.f292d) || this.f290b != iVar.f290b)) {
            return false;
        }
        return true;
    }

    public final boolean f() {
        return this.f289a;
    }

    public final boolean h() {
        return this.f290b;
    }

    public int hashCode() {
        int i6;
        if (this.f289a) {
            String[] strArr = this.f291c;
            int i7 = 0;
            if (strArr != null) {
                i6 = Arrays.hashCode(strArr);
            } else {
                i6 = 0;
            }
            int i8 = (527 + i6) * 31;
            String[] strArr2 = this.f292d;
            if (strArr2 != null) {
                i7 = Arrays.hashCode(strArr2);
            }
            return ((i8 + i7) * 31) + (!this.f290b ? 1 : 0);
        }
        return 17;
    }

    public final List i() {
        String[] strArr = this.f292d;
        if (strArr != null) {
            ArrayList arrayList = new ArrayList(strArr.length);
            for (String str : strArr) {
                arrayList.add(d0.f194e.a(str));
            }
            return arrayList;
        }
        return null;
    }

    public String toString() {
        if (!this.f289a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(c(), "[all enabled]") + ", tlsVersions=" + Objects.toString(i(), "[all enabled]") + ", supportsTlsExtensions=" + this.f290b + ')';
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private boolean f293a;

        /* renamed from: b, reason: collision with root package name */
        private String[] f294b;

        /* renamed from: c, reason: collision with root package name */
        private String[] f295c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f296d;

        public a(boolean z6) {
            this.f293a = z6;
        }

        public final i a() {
            return new i(this.f293a, this.f296d, this.f294b, this.f295c);
        }

        public final a b(g... gVarArr) {
            s5.h.f(gVarArr, "cipherSuites");
            if (this.f293a) {
                ArrayList arrayList = new ArrayList(gVarArr.length);
                for (g gVar : gVarArr) {
                    arrayList.add(gVar.c());
                }
                String[] strArr = (String[]) arrayList.toArray(new String[0]);
                return c((String[]) Arrays.copyOf(strArr, strArr.length));
            }
            throw new IllegalArgumentException("no cipher suites for cleartext connections");
        }

        public final a c(String... strArr) {
            boolean z6;
            s5.h.f(strArr, "cipherSuites");
            if (this.f293a) {
                if (strArr.length == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (!z6) {
                    Object[] copyOf = Arrays.copyOf(strArr, strArr.length);
                    s5.h.e(copyOf, "copyOf(...)");
                    this.f294b = (String[]) copyOf;
                    return this;
                }
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
            throw new IllegalArgumentException("no cipher suites for cleartext connections");
        }

        public final a d(boolean z6) {
            if (this.f293a) {
                this.f296d = z6;
                return this;
            }
            throw new IllegalArgumentException("no TLS extensions for cleartext connections");
        }

        public final a e(d0... d0VarArr) {
            s5.h.f(d0VarArr, "tlsVersions");
            if (this.f293a) {
                ArrayList arrayList = new ArrayList(d0VarArr.length);
                for (d0 d0Var : d0VarArr) {
                    arrayList.add(d0Var.b());
                }
                String[] strArr = (String[]) arrayList.toArray(new String[0]);
                return f((String[]) Arrays.copyOf(strArr, strArr.length));
            }
            throw new IllegalArgumentException("no TLS versions for cleartext connections");
        }

        public final a f(String... strArr) {
            boolean z6;
            s5.h.f(strArr, "tlsVersions");
            if (this.f293a) {
                if (strArr.length == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (!z6) {
                    Object[] copyOf = Arrays.copyOf(strArr, strArr.length);
                    s5.h.e(copyOf, "copyOf(...)");
                    this.f295c = (String[]) copyOf;
                    return this;
                }
                throw new IllegalArgumentException("At least one TLS version is required");
            }
            throw new IllegalArgumentException("no TLS versions for cleartext connections");
        }

        public a(i iVar) {
            s5.h.f(iVar, "connectionSpec");
            this.f293a = iVar.f();
            this.f294b = iVar.d();
            this.f295c = iVar.f292d;
            this.f296d = iVar.h();
        }
    }
}
