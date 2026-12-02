package f3;

import B0.AbstractC0050m;
import com.google.crypto.tink.shaded.protobuf.AbstractC0873a;
import com.google.crypto.tink.shaded.protobuf.AbstractC0880h;
import com.google.crypto.tink.shaded.protobuf.C0879g;
import com.google.crypto.tink.shaded.protobuf.C0888p;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import q3.C1568A;
import q3.C1573b;
import q3.C1574b0;
import q3.C1575c;
import q3.C1576c0;
import q3.C1579e;
import q3.C1581f;
import q3.C1582f0;
import q3.C1585h;
import q3.C1587i;
import q3.C1591k;
import q3.C1593l;
import q3.C1594l0;
import q3.C1596m0;
import q3.C1599o;
import q3.C1602p0;
import q3.C1603q;
import q3.C1607s0;
import q3.C1610u;
import q3.C1616x;
import q3.C1620z;
import q3.EnumC1590j0;
import q3.J;
import q3.M;
import q3.O;
import q3.O0;
import q3.P;
import q3.P0;
import q3.R0;
import q3.T;
import q3.T0;
import q3.U0;
import q3.V;
import q3.W;
import q3.W0;
import q3.Y;
import q3.Z;
import q3.b1;
import q3.c1;
import q3.e1;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: f3.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0956h extends AbstractC0050m {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7427b = 0;

    public /* synthetic */ C0956h(Class cls) {
        super(cls);
    }

    @Override // B0.AbstractC0050m
    public final AbstractC0873a b(AbstractC0873a abstractC0873a) {
        switch (this.f7427b) {
            case 0:
                C1599o c1599o = (C1599o) abstractC0873a;
                C0955g[] c0955gArr = {new C0955g(r3.l.class, 1)};
                HashMap hashMap = new HashMap();
                for (C0955g c0955g : c0955gArr) {
                    Class cls = c0955g.f7425a;
                    if (!hashMap.containsKey(cls)) {
                        hashMap.put(cls, c0955g);
                    } else {
                        throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls.getCanonicalName());
                    }
                }
                if (c0955gArr.length > 0) {
                    Class cls2 = c0955gArr[0].f7425a;
                }
                Collections.unmodifiableMap(hashMap);
                C1610u y2 = c1599o.y();
                C1603q D4 = q3.r.D();
                C1616x A6 = y2.A();
                D4.e();
                q3.r.x((q3.r) D4.f7077L, A6);
                byte[] a6 = r3.q.a(y2.z());
                C0879g f2 = AbstractC0880h.f(a6, 0, a6.length);
                D4.e();
                q3.r.y((q3.r) D4.f7077L, f2);
                D4.e();
                q3.r.w((q3.r) D4.f7077L);
                q3.r rVar = (q3.r) D4.b();
                C0955g[] c0955gArr2 = {new C0955g(e3.o.class, 11)};
                HashMap hashMap2 = new HashMap();
                for (C0955g c0955g2 : c0955gArr2) {
                    Class cls3 = c0955g2.f7425a;
                    if (!hashMap2.containsKey(cls3)) {
                        hashMap2.put(cls3, c0955g2);
                    } else {
                        throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls3.getCanonicalName());
                    }
                }
                if (c0955gArr2.length > 0) {
                    Class cls4 = c0955gArr2[0].f7425a;
                }
                Collections.unmodifiableMap(hashMap2);
                C1602p0 z3 = c1599o.z();
                C1594l0 D5 = C1596m0.D();
                D5.e();
                C1596m0.w((C1596m0) D5.f7077L);
                C1607s0 A7 = z3.A();
                D5.e();
                C1596m0.x((C1596m0) D5.f7077L, A7);
                byte[] a7 = r3.q.a(z3.z());
                C0879g f6 = AbstractC0880h.f(a7, 0, a7.length);
                D5.e();
                C1596m0.y((C1596m0) D5.f7077L, f6);
                C1596m0 c1596m0 = (C1596m0) D5.b();
                C1591k C6 = C1593l.C();
                C6.e();
                C1593l.x((C1593l) C6.f7077L, rVar);
                C6.e();
                C1593l.y((C1593l) C6.f7077L, c1596m0);
                C6.e();
                C1593l.w((C1593l) C6.f7077L);
                return (C1593l) C6.b();
            case 1:
                q3.D d6 = (q3.D) abstractC0873a;
                C1620z C7 = C1568A.C();
                byte[] a8 = r3.q.a(d6.y());
                C0879g f7 = AbstractC0880h.f(a8, 0, a8.length);
                C7.e();
                C1568A.y((C1568A) C7.f7077L, f7);
                q3.G z4 = d6.z();
                C7.e();
                C1568A.x((C1568A) C7.f7077L, z4);
                C7.e();
                C1568A.w((C1568A) C7.f7077L);
                return (C1568A) C7.b();
            case 2:
                q3.I A8 = J.A();
                byte[] a9 = r3.q.a(((M) abstractC0873a).x());
                C0879g f8 = AbstractC0880h.f(a9, 0, a9.length);
                A8.e();
                J.x((J) A8.f7077L, f8);
                A8.e();
                J.w((J) A8.f7077L);
                return (J) A8.b();
            case 3:
                O A9 = P.A();
                byte[] a10 = r3.q.a(((T) abstractC0873a).x());
                C0879g f9 = AbstractC0880h.f(a10, 0, a10.length);
                A9.e();
                P.x((P) A9.f7077L, f9);
                A9.e();
                P.w((P) A9.f7077L);
                return (P) A9.b();
            case 4:
                C1574b0 A10 = C1576c0.A();
                A10.e();
                C1576c0.w((C1576c0) A10.f7077L);
                byte[] a11 = r3.q.a(32);
                C0879g f10 = AbstractC0880h.f(a11, 0, a11.length);
                A10.e();
                C1576c0.x((C1576c0) A10.f7077L, f10);
                return (C1576c0) A10.b();
            case 5:
                O0 A11 = P0.A();
                A11.e();
                P0.x((P0) A11.f7077L, (R0) abstractC0873a);
                A11.e();
                P0.w((P0) A11.f7077L);
                return (P0) A11.b();
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                T0 A12 = U0.A();
                A12.e();
                U0.x((U0) A12.f7077L, (W0) abstractC0873a);
                A12.e();
                U0.w((U0) A12.f7077L);
                return (U0) A12.b();
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                b1 A13 = c1.A();
                A13.e();
                c1.w((c1) A13.f7077L);
                byte[] a12 = r3.q.a(32);
                C0879g f11 = AbstractC0880h.f(a12, 0, a12.length);
                A13.e();
                c1.x((c1) A13.f7077L, f11);
                return (c1) A13.b();
            case 8:
                V A14 = W.A();
                byte[] a13 = r3.q.a(((Z) abstractC0873a).x());
                C0879g f12 = AbstractC0880h.f(a13, 0, a13.length);
                A14.e();
                W.x((W) A14.f7077L, f12);
                A14.e();
                W.w((W) A14.f7077L);
                return (W) A14.b();
            case 9:
                C1581f c1581f = (C1581f) abstractC0873a;
                C1573b C8 = C1575c.C();
                C8.e();
                C1575c.w((C1575c) C8.f7077L);
                byte[] a14 = r3.q.a(c1581f.y());
                C0879g f13 = AbstractC0880h.f(a14, 0, a14.length);
                C8.e();
                C1575c.x((C1575c) C8.f7077L, f13);
                C1587i z6 = c1581f.z();
                C8.e();
                C1575c.y((C1575c) C8.f7077L, z6);
                return (C1575c) C8.b();
            default:
                C1602p0 c1602p0 = (C1602p0) abstractC0873a;
                C1594l0 D6 = C1596m0.D();
                D6.e();
                C1596m0.w((C1596m0) D6.f7077L);
                C1607s0 A15 = c1602p0.A();
                D6.e();
                C1596m0.x((C1596m0) D6.f7077L, A15);
                byte[] a15 = r3.q.a(c1602p0.z());
                C0879g f14 = AbstractC0880h.f(a15, 0, a15.length);
                D6.e();
                C1596m0.y((C1596m0) D6.f7077L, f14);
                return (C1596m0) D6.b();
        }
    }

    @Override // B0.AbstractC0050m
    public Map k() {
        switch (this.f7427b) {
            case 0:
                HashMap hashMap = new HashMap();
                EnumC1590j0 enumC1590j0 = EnumC1590j0.SHA256;
                e3.i iVar = e3.i.TINK;
                hashMap.put("AES128_CTR_HMAC_SHA256", C0957i.j(16, 16, enumC1590j0, iVar));
                e3.i iVar2 = e3.i.RAW;
                hashMap.put("AES128_CTR_HMAC_SHA256_RAW", C0957i.j(16, 16, enumC1590j0, iVar2));
                hashMap.put("AES256_CTR_HMAC_SHA256", C0957i.j(32, 32, enumC1590j0, iVar));
                hashMap.put("AES256_CTR_HMAC_SHA256_RAW", C0957i.j(32, 32, enumC1590j0, iVar2));
                return Collections.unmodifiableMap(hashMap);
            case 1:
                HashMap hashMap2 = new HashMap();
                e3.i iVar3 = e3.i.TINK;
                hashMap2.put("AES128_EAX", C0957i.k(16, iVar3));
                e3.i iVar4 = e3.i.RAW;
                hashMap2.put("AES128_EAX_RAW", C0957i.k(16, iVar4));
                hashMap2.put("AES256_EAX", C0957i.k(32, iVar3));
                hashMap2.put("AES256_EAX_RAW", C0957i.k(32, iVar4));
                return Collections.unmodifiableMap(hashMap2);
            case 2:
                HashMap hashMap3 = new HashMap();
                e3.i iVar5 = e3.i.TINK;
                hashMap3.put("AES128_GCM", C0957i.l(16, iVar5));
                e3.i iVar6 = e3.i.RAW;
                hashMap3.put("AES128_GCM_RAW", C0957i.l(16, iVar6));
                hashMap3.put("AES256_GCM", C0957i.l(32, iVar5));
                hashMap3.put("AES256_GCM_RAW", C0957i.l(32, iVar6));
                return Collections.unmodifiableMap(hashMap3);
            case 3:
                HashMap hashMap4 = new HashMap();
                e3.i iVar7 = e3.i.TINK;
                hashMap4.put("AES128_GCM_SIV", C0957i.m(16, iVar7));
                e3.i iVar8 = e3.i.RAW;
                hashMap4.put("AES128_GCM_SIV_RAW", C0957i.m(16, iVar8));
                hashMap4.put("AES256_GCM_SIV", C0957i.m(32, iVar7));
                hashMap4.put("AES256_GCM_SIV_RAW", C0957i.m(32, iVar8));
                return Collections.unmodifiableMap(hashMap4);
            case 4:
                HashMap hashMap5 = new HashMap();
                hashMap5.put("CHACHA20_POLY1305", new l3.d(C1582f0.w(), e3.i.TINK));
                hashMap5.put("CHACHA20_POLY1305_RAW", new l3.d(C1582f0.w(), e3.i.RAW));
                return Collections.unmodifiableMap(hashMap5);
            case 5:
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
            default:
                return super.k();
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                HashMap hashMap6 = new HashMap();
                hashMap6.put("XCHACHA20_POLY1305", new l3.d(e1.w(), e3.i.TINK));
                hashMap6.put("XCHACHA20_POLY1305_RAW", new l3.d(e1.w(), e3.i.RAW));
                return Collections.unmodifiableMap(hashMap6);
            case 8:
                HashMap hashMap7 = new HashMap();
                Y y2 = Z.y();
                y2.e();
                Z.w((Z) y2.f7077L);
                hashMap7.put("AES256_SIV", new l3.d((Z) y2.b(), e3.i.TINK));
                Y y6 = Z.y();
                y6.e();
                Z.w((Z) y6.f7077L);
                hashMap7.put("AES256_SIV_RAW", new l3.d((Z) y6.b(), e3.i.RAW));
                return Collections.unmodifiableMap(hashMap7);
            case 9:
                HashMap hashMap8 = new HashMap();
                C1579e A6 = C1581f.A();
                A6.e();
                C1581f.w((C1581f) A6.f7077L);
                C1585h z3 = C1587i.z();
                z3.e();
                C1587i.w((C1587i) z3.f7077L);
                C1587i c1587i = (C1587i) z3.b();
                A6.e();
                C1581f.x((C1581f) A6.f7077L, c1587i);
                C1581f c1581f = (C1581f) A6.b();
                e3.i iVar9 = e3.i.TINK;
                hashMap8.put("AES_CMAC", new l3.d(c1581f, iVar9));
                C1579e A7 = C1581f.A();
                A7.e();
                C1581f.w((C1581f) A7.f7077L);
                C1585h z4 = C1587i.z();
                z4.e();
                C1587i.w((C1587i) z4.f7077L);
                C1587i c1587i2 = (C1587i) z4.b();
                A7.e();
                C1581f.x((C1581f) A7.f7077L, c1587i2);
                hashMap8.put("AES256_CMAC", new l3.d((C1581f) A7.b(), iVar9));
                C1579e A8 = C1581f.A();
                A8.e();
                C1581f.w((C1581f) A8.f7077L);
                C1585h z6 = C1587i.z();
                z6.e();
                C1587i.w((C1587i) z6.f7077L);
                C1587i c1587i3 = (C1587i) z6.b();
                A8.e();
                C1581f.x((C1581f) A8.f7077L, c1587i3);
                hashMap8.put("AES256_CMAC_RAW", new l3.d((C1581f) A8.b(), e3.i.RAW));
                return Collections.unmodifiableMap(hashMap8);
            case 10:
                HashMap hashMap9 = new HashMap();
                EnumC1590j0 enumC1590j02 = EnumC1590j0.SHA256;
                e3.i iVar10 = e3.i.TINK;
                hashMap9.put("HMAC_SHA256_128BITTAG", m3.b.j(32, 16, enumC1590j02, iVar10));
                e3.i iVar11 = e3.i.RAW;
                hashMap9.put("HMAC_SHA256_128BITTAG_RAW", m3.b.j(32, 16, enumC1590j02, iVar11));
                hashMap9.put("HMAC_SHA256_256BITTAG", m3.b.j(32, 32, enumC1590j02, iVar10));
                hashMap9.put("HMAC_SHA256_256BITTAG_RAW", m3.b.j(32, 32, enumC1590j02, iVar11));
                EnumC1590j0 enumC1590j03 = EnumC1590j0.SHA512;
                hashMap9.put("HMAC_SHA512_128BITTAG", m3.b.j(64, 16, enumC1590j03, iVar10));
                hashMap9.put("HMAC_SHA512_128BITTAG_RAW", m3.b.j(64, 16, enumC1590j03, iVar11));
                hashMap9.put("HMAC_SHA512_256BITTAG", m3.b.j(64, 32, enumC1590j03, iVar10));
                hashMap9.put("HMAC_SHA512_256BITTAG_RAW", m3.b.j(64, 32, enumC1590j03, iVar11));
                hashMap9.put("HMAC_SHA512_512BITTAG", m3.b.j(64, 64, enumC1590j03, iVar10));
                hashMap9.put("HMAC_SHA512_512BITTAG_RAW", m3.b.j(64, 64, enumC1590j03, iVar11));
                return Collections.unmodifiableMap(hashMap9);
        }
    }

    @Override // B0.AbstractC0050m
    public final AbstractC0873a l(AbstractC0880h abstractC0880h) {
        switch (this.f7427b) {
            case 0:
                return C1599o.B(abstractC0880h, C0888p.a());
            case 1:
                return q3.D.B(abstractC0880h, C0888p.a());
            case 2:
                return M.z(abstractC0880h, C0888p.a());
            case 3:
                return T.z(abstractC0880h, C0888p.a());
            case 4:
                return C1582f0.x(abstractC0880h, C0888p.a());
            case 5:
                return R0.y(abstractC0880h, C0888p.a());
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return W0.A(abstractC0880h, C0888p.a());
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                return e1.x(abstractC0880h, C0888p.a());
            case 8:
                return Z.z(abstractC0880h, C0888p.a());
            case 9:
                return C1581f.B(abstractC0880h, C0888p.a());
            default:
                return C1602p0.C(abstractC0880h, C0888p.a());
        }
    }

    @Override // B0.AbstractC0050m
    public final void n(AbstractC0873a abstractC0873a) {
        switch (this.f7427b) {
            case 0:
                C1599o c1599o = (C1599o) abstractC0873a;
                C0955g[] c0955gArr = {new C0955g(r3.l.class, 1)};
                HashMap hashMap = new HashMap();
                for (C0955g c0955g : c0955gArr) {
                    Class cls = c0955g.f7425a;
                    if (!hashMap.containsKey(cls)) {
                        hashMap.put(cls, c0955g);
                    } else {
                        throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls.getCanonicalName());
                    }
                }
                if (c0955gArr.length > 0) {
                    Class cls2 = c0955gArr[0].f7425a;
                }
                Collections.unmodifiableMap(hashMap);
                C1610u y2 = c1599o.y();
                r3.r.a(y2.z());
                C1616x A6 = y2.A();
                if (A6.y() >= 12 && A6.y() <= 16) {
                    C0955g[] c0955gArr2 = {new C0955g(e3.o.class, 11)};
                    HashMap hashMap2 = new HashMap();
                    for (C0955g c0955g2 : c0955gArr2) {
                        Class cls3 = c0955g2.f7425a;
                        if (!hashMap2.containsKey(cls3)) {
                            hashMap2.put(cls3, c0955g2);
                        } else {
                            throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls3.getCanonicalName());
                        }
                    }
                    if (c0955gArr2.length > 0) {
                        Class cls4 = c0955gArr2[0].f7425a;
                    }
                    Collections.unmodifiableMap(hashMap2);
                    C1602p0 z3 = c1599o.z();
                    if (z3.z() >= 16) {
                        m3.b.l(z3.A());
                        r3.r.a(c1599o.y().z());
                        return;
                    }
                    throw new GeneralSecurityException("key too short");
                }
                throw new GeneralSecurityException("invalid IV size");
            case 1:
                q3.D d6 = (q3.D) abstractC0873a;
                r3.r.a(d6.y());
                if (d6.z().y() != 12 && d6.z().y() != 16) {
                    throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
                }
                return;
            case 2:
                r3.r.a(((M) abstractC0873a).x());
                return;
            case 3:
                r3.r.a(((T) abstractC0873a).x());
                return;
            case 4:
                return;
            case 5:
                return;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                W0 w02 = (W0) abstractC0873a;
                if (!w02.y().isEmpty() && w02.z()) {
                    return;
                } else {
                    throw new GeneralSecurityException("invalid key format: missing KEK URI or DEK template");
                }
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                return;
            case 8:
                Z z4 = (Z) abstractC0873a;
                if (z4.x() == 64) {
                    return;
                }
                throw new InvalidAlgorithmParameterException("invalid key size: " + z4.x() + ". Valid keys must have 64 bytes.");
            case 9:
                C1581f c1581f = (C1581f) abstractC0873a;
                m3.b.k(c1581f.z());
                if (c1581f.y() == 32) {
                    return;
                } else {
                    throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
                }
            default:
                C1602p0 c1602p0 = (C1602p0) abstractC0873a;
                if (c1602p0.z() >= 16) {
                    m3.b.l(c1602p0.A());
                    return;
                }
                throw new GeneralSecurityException("key too short");
        }
    }

    public C0956h(C0957i c0957i, byte b6, boolean z3) {
        super(R0.class);
    }

    public C0956h(C0957i c0957i, byte b6, byte b7) {
        super(W0.class);
    }

    public C0956h(C0957i c0957i, char c6) {
        super(M.class);
    }

    public C0956h(C0957i c0957i, byte b6) {
        super(q3.D.class);
    }

    public C0956h(C0957i c0957i, int i6) {
        super(T.class);
    }

    public C0956h(C0957i c0957i, short s6) {
        super(C1582f0.class);
    }

    public C0956h(C0957i c0957i, byte b6, char c6) {
        super(e1.class);
    }

    public C0956h(C0957i c0957i, byte b6, int i6) {
        super(Z.class);
    }

    public C0956h(C0957i c0957i) {
        super(C1599o.class);
    }

    public C0956h(m3.b bVar) {
        super(C1602p0.class);
    }
}
