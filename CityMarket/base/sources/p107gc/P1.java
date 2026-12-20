package p107gc;

import java.io.Serializable;
import java.security.PrivateKey;
import java.util.List;
import net.jcip.annotations.Immutable;

/* JADX INFO: loaded from: classes3.dex */
@Immutable
public final class P1 extends AbstractC2722d3 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b5 f27900l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final b5 f27901m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final b5 f27902n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final b5 f27903o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final b5 f27904p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final b5 f27905q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final b5 f27906r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final b5 f27907s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final List<a> f27908t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final PrivateKey f27909u;

    @Immutable
    public static class a implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b5 f27910a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b5 f27911b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final b5 f27912c;

        public a(b5 b5Var, b5 b5Var2, b5 b5Var3) {
            if (b5Var == null) {
                throw new IllegalArgumentException("The prime factor must not be null");
            }
            this.f27910a = b5Var;
            if (b5Var2 == null) {
                throw new IllegalArgumentException("The factor CRT exponent must not be null");
            }
            this.f27911b = b5Var2;
            if (b5Var3 == null) {
                throw new IllegalArgumentException("The factor CRT coefficient must not be null");
            }
            this.f27912c = b5Var3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00da  */
    /* JADX WARN: Code duplicated, block: B:53:0x00de  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00fa  */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x006c, code lost:
    
        if (r17.b().equals(r0.getModulus()) != false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public P1(p107gc.b5 r17, p107gc.b5 r18, p107gc.b5 r19, p107gc.b5 r20, p107gc.b5 r21, p107gc.b5 r22, p107gc.b5 r23, p107gc.b5 r24, java.util.List<gc.P1.a> r25, java.security.PrivateKey r26, p107gc.G4 r27, java.util.Set<com.usdk_nimbusds.jose.jwk.KeyOperation> r28, p107gc.M r29, java.lang.String r30, java.net.URI r31, p107gc.b5 r32, p107gc.b5 r33, java.util.List<p107gc.Q4> r34, java.security.KeyStore r35) {
        /*
            Method dump skipped, instruction units count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p107gc.P1.<init>(gc.b5, gc.b5, gc.b5, gc.b5, gc.b5, gc.b5, gc.b5, gc.b5, java.util.List, java.security.PrivateKey, gc.G4, java.util.Set, gc.M, java.lang.String, java.net.URI, gc.b5, gc.b5, java.util.List, java.security.KeyStore):void");
    }

    @Override // p107gc.AbstractC2722d3
    public final boolean d() {
        return (this.f27902n == null && this.f27903o == null && this.f27909u == null) ? false : true;
    }

    @Override // p107gc.AbstractC2722d3
    public final N1 e() {
        N1 n1E = super.e();
        n1E.put("n", this.f27900l.f27951a);
        n1E.put("e", this.f27901m.f27951a);
        b5 b5Var = this.f27902n;
        if (b5Var != null) {
            n1E.put("d", b5Var.f27951a);
        }
        b5 b5Var2 = this.f27903o;
        if (b5Var2 != null) {
            n1E.put("p", b5Var2.f27951a);
        }
        b5 b5Var3 = this.f27904p;
        if (b5Var3 != null) {
            n1E.put("q", b5Var3.f27951a);
        }
        b5 b5Var4 = this.f27905q;
        if (b5Var4 != null) {
            n1E.put("dp", b5Var4.f27951a);
        }
        b5 b5Var5 = this.f27906r;
        if (b5Var5 != null) {
            n1E.put("dq", b5Var5.f27951a);
        }
        b5 b5Var6 = this.f27907s;
        if (b5Var6 != null) {
            n1E.put("qi", b5Var6.f27951a);
        }
        List<a> list = this.f27908t;
        if (list != null && !list.isEmpty()) {
            H1 h10 = new H1();
            for (a aVar : list) {
                N1 n10 = new N1();
                n10.put("r", aVar.f27910a.f27951a);
                n10.put("d", aVar.f27911b.f27951a);
                n10.put("t", aVar.f27912c.f27951a);
                h10.add(n10);
            }
            n1E.put("oth", h10);
        }
        return n1E;
    }
}
