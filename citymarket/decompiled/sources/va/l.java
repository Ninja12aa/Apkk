package va;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public final class l {

    /* renamed from: e, reason: collision with root package name */
    private static final i[] f35051e;

    /* renamed from: f, reason: collision with root package name */
    private static final i[] f35052f;

    /* renamed from: g, reason: collision with root package name */
    public static final l f35053g;

    /* renamed from: h, reason: collision with root package name */
    public static final l f35054h;

    /* renamed from: i, reason: collision with root package name */
    public static final l f35055i;

    /* renamed from: j, reason: collision with root package name */
    public static final l f35056j;

    /* renamed from: k, reason: collision with root package name */
    public static final b f35057k = new b(null);

    /* renamed from: a, reason: collision with root package name */
    private final boolean f35058a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f35059b;

    /* renamed from: c, reason: collision with root package name */
    private final String[] f35060c;

    /* renamed from: d, reason: collision with root package name */
    private final String[] f35061d;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private boolean f35062a;

        /* renamed from: b, reason: collision with root package name */
        private String[] f35063b;

        /* renamed from: c, reason: collision with root package name */
        private String[] f35064c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f35065d;

        public a(l lVar) {
            aa.k.f(lVar, "connectionSpec");
            this.f35062a = lVar.f();
            this.f35063b = lVar.f35060c;
            this.f35064c = lVar.f35061d;
            this.f35065d = lVar.h();
        }

        public final l a() {
            return new l(this.f35062a, this.f35065d, this.f35063b, this.f35064c);
        }

        public final a b(String... strArr) {
            aa.k.f(strArr, "cipherSuites");
            if (!this.f35062a) {
                throw new IllegalArgumentException("no cipher suites for cleartext connections".toString());
            }
            if (!(!(strArr.length == 0))) {
                throw new IllegalArgumentException("At least one cipher suite is required".toString());
            }
            Object clone = strArr.clone();
            if (clone == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.String>");
            }
            this.f35063b = (String[]) clone;
            return this;
        }

        public final a c(i... iVarArr) {
            aa.k.f(iVarArr, "cipherSuites");
            if (!this.f35062a) {
                throw new IllegalArgumentException("no cipher suites for cleartext connections".toString());
            }
            ArrayList arrayList = new ArrayList(iVarArr.length);
            for (i iVar : iVarArr) {
                arrayList.add(iVar.c());
            }
            Object[] array = arrayList.toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            String[] strArr = (String[]) array;
            return b((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        public final a d(boolean z10) {
            if (!this.f35062a) {
                throw new IllegalArgumentException("no TLS extensions for cleartext connections".toString());
            }
            this.f35065d = z10;
            return this;
        }

        public final a e(String... strArr) {
            aa.k.f(strArr, "tlsVersions");
            if (!this.f35062a) {
                throw new IllegalArgumentException("no TLS versions for cleartext connections".toString());
            }
            if (!(!(strArr.length == 0))) {
                throw new IllegalArgumentException("At least one TLS version is required".toString());
            }
            Object clone = strArr.clone();
            if (clone == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.String>");
            }
            this.f35064c = (String[]) clone;
            return this;
        }

        public final a f(g0... g0VarArr) {
            aa.k.f(g0VarArr, "tlsVersions");
            if (!this.f35062a) {
                throw new IllegalArgumentException("no TLS versions for cleartext connections".toString());
            }
            ArrayList arrayList = new ArrayList(g0VarArr.length);
            for (g0 g0Var : g0VarArr) {
                arrayList.add(g0Var.a());
            }
            Object[] array = arrayList.toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            String[] strArr = (String[]) array;
            return e((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        public a(boolean z10) {
            this.f35062a = z10;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(aa.g gVar) {
            this();
        }
    }

    static {
        i iVar = i.f35019n1;
        i iVar2 = i.f35022o1;
        i iVar3 = i.f35025p1;
        i iVar4 = i.Z0;
        i iVar5 = i.f34989d1;
        i iVar6 = i.f34980a1;
        i iVar7 = i.f34992e1;
        i iVar8 = i.f35010k1;
        i iVar9 = i.f35007j1;
        i[] iVarArr = {iVar, iVar2, iVar3, iVar4, iVar5, iVar6, iVar7, iVar8, iVar9};
        f35051e = iVarArr;
        i[] iVarArr2 = {iVar, iVar2, iVar3, iVar4, iVar5, iVar6, iVar7, iVar8, iVar9, i.K0, i.L0, i.f35003i0, i.f35006j0, i.G, i.K, i.f35008k};
        f35052f = iVarArr2;
        a c10 = new a(true).c((i[]) Arrays.copyOf(iVarArr, iVarArr.length));
        g0 g0Var = g0.TLS_1_3;
        g0 g0Var2 = g0.TLS_1_2;
        f35053g = c10.f(g0Var, g0Var2).d(true).a();
        f35054h = new a(true).c((i[]) Arrays.copyOf(iVarArr2, iVarArr2.length)).f(g0Var, g0Var2).d(true).a();
        f35055i = new a(true).c((i[]) Arrays.copyOf(iVarArr2, iVarArr2.length)).f(g0Var, g0Var2, g0.TLS_1_1, g0.TLS_1_0).d(true).a();
        f35056j = new a(false).a();
    }

    public l(boolean z10, boolean z11, String[] strArr, String[] strArr2) {
        this.f35058a = z10;
        this.f35059b = z11;
        this.f35060c = strArr;
        this.f35061d = strArr2;
    }

    private final l g(SSLSocket sSLSocket, boolean z10) {
        String[] enabledCipherSuites;
        String[] enabledProtocols;
        Comparator b10;
        if (this.f35060c != null) {
            String[] enabledCipherSuites2 = sSLSocket.getEnabledCipherSuites();
            aa.k.e(enabledCipherSuites2, "sslSocket.enabledCipherSuites");
            enabledCipherSuites = wa.c.B(enabledCipherSuites2, this.f35060c, i.f35034s1.c());
        } else {
            enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        }
        if (this.f35061d != null) {
            String[] enabledProtocols2 = sSLSocket.getEnabledProtocols();
            aa.k.e(enabledProtocols2, "sslSocket.enabledProtocols");
            String[] strArr = this.f35061d;
            b10 = q9.b.b();
            enabledProtocols = wa.c.B(enabledProtocols2, strArr, b10);
        } else {
            enabledProtocols = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        aa.k.e(supportedCipherSuites, "supportedCipherSuites");
        int u10 = wa.c.u(supportedCipherSuites, "TLS_FALLBACK_SCSV", i.f35034s1.c());
        if (z10 && u10 != -1) {
            aa.k.e(enabledCipherSuites, "cipherSuitesIntersection");
            String str = supportedCipherSuites[u10];
            aa.k.e(str, "supportedCipherSuites[indexOfFallbackScsv]");
            enabledCipherSuites = wa.c.l(enabledCipherSuites, str);
        }
        a aVar = new a(this);
        aa.k.e(enabledCipherSuites, "cipherSuitesIntersection");
        a b11 = aVar.b((String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length));
        aa.k.e(enabledProtocols, "tlsVersionsIntersection");
        return b11.e((String[]) Arrays.copyOf(enabledProtocols, enabledProtocols.length)).a();
    }

    public final void c(SSLSocket sSLSocket, boolean z10) {
        aa.k.f(sSLSocket, "sslSocket");
        l g10 = g(sSLSocket, z10);
        if (g10.i() != null) {
            sSLSocket.setEnabledProtocols(g10.f35061d);
        }
        if (g10.d() != null) {
            sSLSocket.setEnabledCipherSuites(g10.f35060c);
        }
    }

    public final List d() {
        String[] strArr = this.f35060c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(i.f35034s1.b(str));
        }
        return o9.w.U(arrayList);
    }

    public final boolean e(SSLSocket sSLSocket) {
        Comparator b10;
        aa.k.f(sSLSocket, "socket");
        if (!this.f35058a) {
            return false;
        }
        String[] strArr = this.f35061d;
        if (strArr != null) {
            String[] enabledProtocols = sSLSocket.getEnabledProtocols();
            b10 = q9.b.b();
            if (!wa.c.r(strArr, enabledProtocols, b10)) {
                return false;
            }
        }
        String[] strArr2 = this.f35060c;
        return strArr2 == null || wa.c.r(strArr2, sSLSocket.getEnabledCipherSuites(), i.f35034s1.c());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        boolean z10 = this.f35058a;
        l lVar = (l) obj;
        if (z10 != lVar.f35058a) {
            return false;
        }
        return !z10 || (Arrays.equals(this.f35060c, lVar.f35060c) && Arrays.equals(this.f35061d, lVar.f35061d) && this.f35059b == lVar.f35059b);
    }

    public final boolean f() {
        return this.f35058a;
    }

    public final boolean h() {
        return this.f35059b;
    }

    public int hashCode() {
        if (!this.f35058a) {
            return 17;
        }
        String[] strArr = this.f35060c;
        int hashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.f35061d;
        return ((hashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.f35059b ? 1 : 0);
    }

    public final List i() {
        String[] strArr = this.f35061d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(g0.f34975h.a(str));
        }
        return o9.w.U(arrayList);
    }

    public String toString() {
        if (!this.f35058a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(d(), "[all enabled]") + ", tlsVersions=" + Objects.toString(i(), "[all enabled]") + ", supportsTlsExtensions=" + this.f35059b + PolyshapeWriter.KEY_ARG_END;
    }
}
