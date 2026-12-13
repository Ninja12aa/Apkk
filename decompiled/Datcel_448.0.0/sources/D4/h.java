package D4;

import N4.C0171g;
import N4.C0172h;
import N4.C0174j;
import N4.C0175k;
import N4.C0176l;
import N4.C0178n;
import N4.C0180p;
import N4.C0181q;
import N4.C0183t;
import N4.C0185v;
import N4.C0186w;
import N4.C0187x;
import N4.C0189z;
import N4.D;
import N4.E;
import N4.F;
import N4.G;
import N4.H;
import N4.I;
import N4.J;
import N4.L;
import N4.O;
import N4.P;
import N4.Q;
import N4.T;
import N4.V;
import N4.l0;
import N4.m0;
import N4.n0;
import N4.o0;
import N4.p0;
import N4.q0;
import N4.t0;
import N4.u0;
import N4.v0;
import com.google.crypto.tink.shaded.protobuf.AbstractC0585a;
import com.google.crypto.tink.shaded.protobuf.AbstractC0593i;
import com.google.crypto.tink.shaded.protobuf.C0592h;
import com.google.crypto.tink.shaded.protobuf.C0600p;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.apache.tika.fork.ContentHandlerProxy;

/* loaded from: classes.dex */
public final class h extends com.google.crypto.tink.internal.g {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1447b = 0;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.crypto.tink.internal.h f1448c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, byte b9, boolean z8) {
        super(n0.class);
        this.f1448c = iVar;
    }

    @Override // com.google.crypto.tink.internal.g
    public final AbstractC0585a a(AbstractC0585a abstractC0585a) {
        switch (this.f1447b) {
            case 0:
                C0174j c0174j = (C0174j) abstractC0585a;
                g[] gVarArr = {new g(1, O4.k.class)};
                HashMap hashMap = new HashMap();
                for (g gVar : gVarArr) {
                    boolean containsKey = hashMap.containsKey(gVar.f1445a);
                    Class cls = gVar.f1445a;
                    if (containsKey) {
                        throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls.getCanonicalName());
                    }
                    hashMap.put(cls, gVar);
                }
                if (gVarArr.length > 0) {
                    Class cls2 = gVarArr[0].f1445a;
                }
                Collections.unmodifiableMap(hashMap);
                C0178n y8 = c0174j.y();
                C0175k D8 = C0176l.D();
                C0180p A8 = y8.A();
                D8.e();
                C0176l.x((C0176l) D8.f10919b, A8);
                byte[] a2 = O4.n.a(y8.z());
                C0592h w9 = AbstractC0593i.w(a2, 0, a2.length);
                D8.e();
                C0176l.y((C0176l) D8.f10919b, w9);
                D8.e();
                C0176l.w((C0176l) D8.f10919b);
                C0176l c0176l = (C0176l) D8.b();
                g[] gVarArr2 = {new g(11, C4.j.class)};
                HashMap hashMap2 = new HashMap();
                for (g gVar2 : gVarArr2) {
                    boolean containsKey2 = hashMap2.containsKey(gVar2.f1445a);
                    Class cls3 = gVar2.f1445a;
                    if (containsKey2) {
                        throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls3.getCanonicalName());
                    }
                    hashMap2.put(cls3, gVar2);
                }
                if (gVarArr2.length > 0) {
                    Class cls4 = gVarArr2[0].f1445a;
                }
                Collections.unmodifiableMap(hashMap2);
                T z8 = c0174j.z();
                P D9 = Q.D();
                D9.e();
                Q.w((Q) D9.f10919b);
                V A9 = z8.A();
                D9.e();
                Q.x((Q) D9.f10919b, A9);
                byte[] a4 = O4.n.a(z8.z());
                C0592h w10 = AbstractC0593i.w(a4, 0, a4.length);
                D9.e();
                Q.y((Q) D9.f10919b, w10);
                Q q4 = (Q) D9.b();
                C0171g C8 = C0172h.C();
                C8.e();
                C0172h.x((C0172h) C8.f10919b, c0176l);
                C8.e();
                C0172h.y((C0172h) C8.f10919b, q4);
                ((i) this.f1448c).getClass();
                C8.e();
                C0172h.w((C0172h) C8.f10919b);
                return (C0172h) C8.b();
            case 1:
                C0183t c0183t = (C0183t) abstractC0585a;
                C0181q C9 = N4.r.C();
                byte[] a6 = O4.n.a(c0183t.y());
                C0592h w11 = AbstractC0593i.w(a6, 0, a6.length);
                C9.e();
                N4.r.y((N4.r) C9.f10919b, w11);
                C0185v z9 = c0183t.z();
                C9.e();
                N4.r.x((N4.r) C9.f10919b, z9);
                ((i) this.f1448c).getClass();
                C9.e();
                N4.r.w((N4.r) C9.f10919b);
                return (N4.r) C9.b();
            case 2:
                C0186w A10 = C0187x.A();
                byte[] a9 = O4.n.a(((C0189z) abstractC0585a).x());
                C0592h w12 = AbstractC0593i.w(a9, 0, a9.length);
                A10.e();
                C0187x.x((C0187x) A10.f10919b, w12);
                ((i) this.f1448c).getClass();
                A10.e();
                C0187x.w((C0187x) A10.f10919b);
                return (C0187x) A10.b();
            case 3:
                N4.A A11 = N4.B.A();
                byte[] a10 = O4.n.a(((D) abstractC0585a).x());
                C0592h w13 = AbstractC0593i.w(a10, 0, a10.length);
                A11.e();
                N4.B.x((N4.B) A11.f10919b, w13);
                ((i) this.f1448c).getClass();
                A11.e();
                N4.B.w((N4.B) A11.f10919b);
                return (N4.B) A11.b();
            case 4:
                I A12 = J.A();
                ((i) this.f1448c).getClass();
                A12.e();
                J.w((J) A12.f10919b);
                byte[] a11 = O4.n.a(32);
                C0592h w14 = AbstractC0593i.w(a11, 0, a11.length);
                A12.e();
                J.x((J) A12.f10919b, w14);
                return (J) A12.b();
            case 5:
                l0 A13 = m0.A();
                A13.e();
                m0.x((m0) A13.f10919b, (n0) abstractC0585a);
                ((i) this.f1448c).getClass();
                A13.e();
                m0.w((m0) A13.f10919b);
                return (m0) A13.b();
            case 6:
                o0 A14 = p0.A();
                A14.e();
                p0.x((p0) A14.f10919b, (q0) abstractC0585a);
                ((i) this.f1448c).getClass();
                A14.e();
                p0.w((p0) A14.f10919b);
                return (p0) A14.b();
            case 7:
                t0 A15 = u0.A();
                ((i) this.f1448c).getClass();
                A15.e();
                u0.w((u0) A15.f10919b);
                byte[] a12 = O4.n.a(32);
                C0592h w15 = AbstractC0593i.w(a12, 0, a12.length);
                A15.e();
                u0.x((u0) A15.f10919b, w15);
                return (u0) A15.b();
            case 8:
                E A16 = F.A();
                byte[] a13 = O4.n.a(((H) abstractC0585a).x());
                C0592h w16 = AbstractC0593i.w(a13, 0, a13.length);
                A16.e();
                F.x((F) A16.f10919b, w16);
                ((i) this.f1448c).getClass();
                A16.e();
                F.w((F) A16.f10919b);
                return (F) A16.b();
            default:
                T t5 = (T) abstractC0585a;
                P D10 = Q.D();
                ((J4.c) this.f1448c).getClass();
                D10.e();
                Q.w((Q) D10.f10919b);
                V A17 = t5.A();
                D10.e();
                Q.x((Q) D10.f10919b, A17);
                byte[] a14 = O4.n.a(t5.z());
                C0592h w17 = AbstractC0593i.w(a14, 0, a14.length);
                D10.e();
                Q.y((Q) D10.f10919b, w17);
                return (Q) D10.b();
        }
    }

    @Override // com.google.crypto.tink.internal.g
    public Map e() {
        switch (this.f1447b) {
            case 0:
                HashMap hashMap = new HashMap();
                hashMap.put("AES128_CTR_HMAC_SHA256", i.i(16, 16, 1));
                hashMap.put("AES128_CTR_HMAC_SHA256_RAW", i.i(16, 16, 3));
                hashMap.put("AES256_CTR_HMAC_SHA256", i.i(32, 32, 1));
                hashMap.put("AES256_CTR_HMAC_SHA256_RAW", i.i(32, 32, 3));
                return Collections.unmodifiableMap(hashMap);
            case 1:
                HashMap hashMap2 = new HashMap();
                hashMap2.put("AES128_EAX", i.h(16, 1));
                hashMap2.put("AES128_EAX_RAW", i.h(16, 3));
                hashMap2.put("AES256_EAX", i.h(32, 1));
                hashMap2.put("AES256_EAX_RAW", i.h(32, 3));
                return Collections.unmodifiableMap(hashMap2);
            case 2:
                HashMap hashMap3 = new HashMap();
                hashMap3.put("AES128_GCM", i.j(16, 1));
                hashMap3.put("AES128_GCM_RAW", i.j(16, 3));
                hashMap3.put("AES256_GCM", i.j(32, 1));
                hashMap3.put("AES256_GCM_RAW", i.j(32, 3));
                return Collections.unmodifiableMap(hashMap3);
            case 3:
                HashMap hashMap4 = new HashMap();
                hashMap4.put("AES128_GCM_SIV", i.k(16, 1));
                hashMap4.put("AES128_GCM_SIV_RAW", i.k(16, 3));
                hashMap4.put("AES256_GCM_SIV", i.k(32, 1));
                hashMap4.put("AES256_GCM_SIV_RAW", i.k(32, 3));
                return Collections.unmodifiableMap(hashMap4);
            case 4:
                HashMap hashMap5 = new HashMap();
                hashMap5.put("CHACHA20_POLY1305", new com.google.crypto.tink.internal.f(L.w(), 1));
                hashMap5.put("CHACHA20_POLY1305_RAW", new com.google.crypto.tink.internal.f(L.w(), 3));
                return Collections.unmodifiableMap(hashMap5);
            case 5:
            case 6:
            default:
                return super.e();
            case 7:
                HashMap hashMap6 = new HashMap();
                hashMap6.put("XCHACHA20_POLY1305", new com.google.crypto.tink.internal.f(v0.w(), 1));
                hashMap6.put("XCHACHA20_POLY1305_RAW", new com.google.crypto.tink.internal.f(v0.w(), 3));
                return Collections.unmodifiableMap(hashMap6);
            case 8:
                HashMap hashMap7 = new HashMap();
                G y8 = H.y();
                y8.e();
                H.w((H) y8.f10919b);
                hashMap7.put("AES256_SIV", new com.google.crypto.tink.internal.f((H) y8.b(), 1));
                G y9 = H.y();
                y9.e();
                H.w((H) y9.f10919b);
                hashMap7.put("AES256_SIV_RAW", new com.google.crypto.tink.internal.f((H) y9.b(), 3));
                return Collections.unmodifiableMap(hashMap7);
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                HashMap hashMap8 = new HashMap();
                O o8 = O.SHA256;
                hashMap8.put("HMAC_SHA256_128BITTAG", J4.c.h(32, 16, o8, 1));
                hashMap8.put("HMAC_SHA256_128BITTAG_RAW", J4.c.h(32, 16, o8, 3));
                hashMap8.put("HMAC_SHA256_256BITTAG", J4.c.h(32, 32, o8, 1));
                hashMap8.put("HMAC_SHA256_256BITTAG_RAW", J4.c.h(32, 32, o8, 3));
                O o9 = O.SHA512;
                hashMap8.put("HMAC_SHA512_128BITTAG", J4.c.h(64, 16, o9, 1));
                hashMap8.put("HMAC_SHA512_128BITTAG_RAW", J4.c.h(64, 16, o9, 3));
                hashMap8.put("HMAC_SHA512_256BITTAG", J4.c.h(64, 32, o9, 1));
                hashMap8.put("HMAC_SHA512_256BITTAG_RAW", J4.c.h(64, 32, o9, 3));
                hashMap8.put("HMAC_SHA512_512BITTAG", J4.c.h(64, 64, o9, 1));
                hashMap8.put("HMAC_SHA512_512BITTAG_RAW", J4.c.h(64, 64, o9, 3));
                return Collections.unmodifiableMap(hashMap8);
        }
    }

    @Override // com.google.crypto.tink.internal.g
    public final AbstractC0585a g(AbstractC0593i abstractC0593i) {
        switch (this.f1447b) {
            case 0:
                return C0174j.B(abstractC0593i, C0600p.a());
            case 1:
                return C0183t.B(abstractC0593i, C0600p.a());
            case 2:
                return C0189z.z(abstractC0593i, C0600p.a());
            case 3:
                return D.z(abstractC0593i, C0600p.a());
            case 4:
                return L.x(abstractC0593i, C0600p.a());
            case 5:
                return n0.y(abstractC0593i, C0600p.a());
            case 6:
                return q0.A(abstractC0593i, C0600p.a());
            case 7:
                return v0.x(abstractC0593i, C0600p.a());
            case 8:
                return H.z(abstractC0593i, C0600p.a());
            default:
                return T.C(abstractC0593i, C0600p.a());
        }
    }

    @Override // com.google.crypto.tink.internal.g
    public final void k(AbstractC0585a abstractC0585a) {
        switch (this.f1447b) {
            case 0:
                C0174j c0174j = (C0174j) abstractC0585a;
                g[] gVarArr = {new g(1, O4.k.class)};
                HashMap hashMap = new HashMap();
                for (g gVar : gVarArr) {
                    boolean containsKey = hashMap.containsKey(gVar.f1445a);
                    Class cls = gVar.f1445a;
                    if (containsKey) {
                        throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls.getCanonicalName());
                    }
                    hashMap.put(cls, gVar);
                }
                if (gVarArr.length > 0) {
                    Class cls2 = gVarArr[0].f1445a;
                }
                Collections.unmodifiableMap(hashMap);
                C0178n y8 = c0174j.y();
                O4.o.a(y8.z());
                C0180p A8 = y8.A();
                if (A8.y() < 12 || A8.y() > 16) {
                    throw new GeneralSecurityException("invalid IV size");
                }
                g[] gVarArr2 = {new g(11, C4.j.class)};
                HashMap hashMap2 = new HashMap();
                for (g gVar2 : gVarArr2) {
                    boolean containsKey2 = hashMap2.containsKey(gVar2.f1445a);
                    Class cls3 = gVar2.f1445a;
                    if (containsKey2) {
                        throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls3.getCanonicalName());
                    }
                    hashMap2.put(cls3, gVar2);
                }
                if (gVarArr2.length > 0) {
                    Class cls4 = gVarArr2[0].f1445a;
                }
                Collections.unmodifiableMap(hashMap2);
                T z8 = c0174j.z();
                if (z8.z() < 16) {
                    throw new GeneralSecurityException("key too short");
                }
                J4.c.j(z8.A());
                O4.o.a(c0174j.y().z());
                return;
            case 1:
                C0183t c0183t = (C0183t) abstractC0585a;
                O4.o.a(c0183t.y());
                if (c0183t.z().y() != 12 && c0183t.z().y() != 16) {
                    throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
                }
                return;
            case 2:
                O4.o.a(((C0189z) abstractC0585a).x());
                return;
            case 3:
                O4.o.a(((D) abstractC0585a).x());
                return;
            case 4:
                return;
            case 5:
                return;
            case 6:
                q0 q0Var = (q0) abstractC0585a;
                if (q0Var.y().isEmpty() || !q0Var.z()) {
                    throw new GeneralSecurityException("invalid key format: missing KEK URI or DEK template");
                }
                return;
            case 7:
                return;
            case 8:
                H h9 = (H) abstractC0585a;
                if (h9.x() == 64) {
                    return;
                }
                throw new InvalidAlgorithmParameterException("invalid key size: " + h9.x() + ". Valid keys must have 64 bytes.");
            default:
                T t5 = (T) abstractC0585a;
                if (t5.z() < 16) {
                    throw new GeneralSecurityException("key too short");
                }
                J4.c.j(t5.A());
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, byte b9, byte b10) {
        super(q0.class);
        this.f1448c = iVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, char c3) {
        super(C0189z.class);
        this.f1448c = iVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, byte b9) {
        super(C0183t.class);
        this.f1448c = iVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, int i9) {
        super(D.class);
        this.f1448c = iVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, short s5) {
        super(L.class);
        this.f1448c = iVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, byte b9, char c3) {
        super(v0.class);
        this.f1448c = iVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, byte b9, int i9) {
        super(H.class);
        this.f1448c = iVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar) {
        super(C0174j.class);
        this.f1448c = iVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(J4.c cVar) {
        super(T.class);
        this.f1448c = cVar;
    }
}
