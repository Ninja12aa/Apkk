package f3;

import B0.AbstractC0050m;
import com.google.crypto.tink.shaded.protobuf.AbstractC0873a;
import com.google.crypto.tink.shaded.protobuf.AbstractC0880h;
import com.google.crypto.tink.shaded.protobuf.C0888p;
import i3.EnumC1053c;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.Collections;
import java.util.HashMap;
import q3.C1568A;
import q3.C1570C;
import q3.C1576c0;
import q3.C1593l;
import q3.C1596m0;
import q3.C1597n;
import q3.C1599o;
import q3.C1600o0;
import q3.C1602p0;
import q3.C1605r0;
import q3.C1607s0;
import q3.C1608t;
import q3.C1610u;
import q3.C1614w;
import q3.C1616x;
import q3.EnumC1590j0;
import q3.EnumC1613v0;
import q3.J;
import q3.L;
import q3.M;
import q3.P;
import q3.P0;
import q3.S;
import q3.T;
import q3.U0;
import q3.W;
import q3.c1;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: f3.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0957i extends l3.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f7428d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0957i(Class cls, C0955g[] c0955gArr, int i6) {
        super(cls, c0955gArr);
        this.f7428d = i6;
    }

    public static l3.d j(int i6, int i7, EnumC1590j0 enumC1590j0, e3.i iVar) {
        C1608t B6 = C1610u.B();
        C1614w z3 = C1616x.z();
        z3.e();
        C1616x.w((C1616x) z3.f7077L);
        C1616x c1616x = (C1616x) z3.b();
        B6.e();
        C1610u.w((C1610u) B6.f7077L, c1616x);
        B6.e();
        C1610u.x((C1610u) B6.f7077L, i6);
        C1610u c1610u = (C1610u) B6.b();
        C1600o0 B7 = C1602p0.B();
        C1605r0 B8 = C1607s0.B();
        B8.e();
        C1607s0.w((C1607s0) B8.f7077L, enumC1590j0);
        B8.e();
        C1607s0.x((C1607s0) B8.f7077L, i7);
        C1607s0 c1607s0 = (C1607s0) B8.b();
        B7.e();
        C1602p0.w((C1602p0) B7.f7077L, c1607s0);
        B7.e();
        C1602p0.x((C1602p0) B7.f7077L, 32);
        C1602p0 c1602p0 = (C1602p0) B7.b();
        C1597n A6 = C1599o.A();
        A6.e();
        C1599o.w((C1599o) A6.f7077L, c1610u);
        A6.e();
        C1599o.x((C1599o) A6.f7077L, c1602p0);
        return new l3.d((C1599o) A6.b(), iVar);
    }

    public static l3.d k(int i6, e3.i iVar) {
        C1570C A6 = q3.D.A();
        A6.e();
        q3.D.x((q3.D) A6.f7077L, i6);
        q3.F z3 = q3.G.z();
        z3.e();
        q3.G.w((q3.G) z3.f7077L);
        q3.G g6 = (q3.G) z3.b();
        A6.e();
        q3.D.w((q3.D) A6.f7077L, g6);
        return new l3.d((q3.D) A6.b(), iVar);
    }

    public static l3.d l(int i6, e3.i iVar) {
        L y2 = M.y();
        y2.e();
        M.w((M) y2.f7077L, i6);
        return new l3.d((M) y2.b(), iVar);
    }

    public static l3.d m(int i6, e3.i iVar) {
        S y2 = T.y();
        y2.e();
        T.w((T) y2.f7077L, i6);
        return new l3.d((T) y2.b(), iVar);
    }

    @Override // l3.e
    public EnumC1053c b() {
        switch (this.f7428d) {
            case 0:
                return EnumC1053c.ALGORITHM_REQUIRES_BORINGCRYPTO;
            case 1:
            default:
                return super.b();
            case 2:
                return EnumC1053c.ALGORITHM_REQUIRES_BORINGCRYPTO;
        }
    }

    @Override // l3.e
    public final String c() {
        switch (this.f7428d) {
            case 0:
                return "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey";
            case 1:
                return "type.googleapis.com/google.crypto.tink.AesEaxKey";
            case 2:
                return "type.googleapis.com/google.crypto.tink.AesGcmKey";
            case 3:
                return "type.googleapis.com/google.crypto.tink.AesGcmSivKey";
            case 4:
                return "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key";
            case 5:
                return "type.googleapis.com/google.crypto.tink.KmsAeadKey";
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey";
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                return "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key";
            default:
                return "type.googleapis.com/google.crypto.tink.AesSivKey";
        }
    }

    @Override // l3.e
    public final AbstractC0050m e() {
        switch (this.f7428d) {
            case 0:
                return new C0956h(this);
            case 1:
                return new C0956h(this, (byte) 0);
            case 2:
                return new C0956h(this, (char) 0);
            case 3:
                return new C0956h(this, 0);
            case 4:
                return new C0956h(this, (short) 0);
            case 5:
                return new C0956h(this, (byte) 0, false);
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return new C0956h(this, (byte) 0, (byte) 0);
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                return new C0956h(this, (byte) 0, (char) 0);
            default:
                return new C0956h(this, (byte) 0, 0);
        }
    }

    @Override // l3.e
    public final EnumC1613v0 f() {
        switch (this.f7428d) {
            case 0:
                return EnumC1613v0.SYMMETRIC;
            case 1:
                return EnumC1613v0.SYMMETRIC;
            case 2:
                return EnumC1613v0.SYMMETRIC;
            case 3:
                return EnumC1613v0.SYMMETRIC;
            case 4:
                return EnumC1613v0.SYMMETRIC;
            case 5:
                return EnumC1613v0.REMOTE;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return EnumC1613v0.REMOTE;
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                return EnumC1613v0.SYMMETRIC;
            default:
                return EnumC1613v0.SYMMETRIC;
        }
    }

    @Override // l3.e
    public final AbstractC0873a g(AbstractC0880h abstractC0880h) {
        switch (this.f7428d) {
            case 0:
                return C1593l.D(abstractC0880h, C0888p.a());
            case 1:
                return C1568A.D(abstractC0880h, C0888p.a());
            case 2:
                return J.B(abstractC0880h, C0888p.a());
            case 3:
                return P.B(abstractC0880h, C0888p.a());
            case 4:
                return C1576c0.B(abstractC0880h, C0888p.a());
            case 5:
                return P0.B(abstractC0880h, C0888p.a());
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return U0.B(abstractC0880h, C0888p.a());
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                return c1.B(abstractC0880h, C0888p.a());
            default:
                return W.B(abstractC0880h, C0888p.a());
        }
    }

    @Override // l3.e
    public final void i(AbstractC0873a abstractC0873a) {
        switch (this.f7428d) {
            case 0:
                C1593l c1593l = (C1593l) abstractC0873a;
                r3.r.c(c1593l.B());
                C0955g[] c0955gArr = {new C0955g(r3.l.class, 1)};
                HashMap hashMap = new HashMap();
                C0955g c0955g = c0955gArr[0];
                Class cls = c0955g.f7425a;
                if (!hashMap.containsKey(cls)) {
                    hashMap.put(cls, c0955g);
                    Class cls2 = c0955gArr[0].f7425a;
                    Collections.unmodifiableMap(hashMap);
                    q3.r z3 = c1593l.z();
                    r3.r.c(z3.C());
                    r3.r.a(z3.A().size());
                    C1616x B6 = z3.B();
                    if (B6.y() >= 12 && B6.y() <= 16) {
                        C0955g[] c0955gArr2 = {new C0955g(e3.o.class, 11)};
                        HashMap hashMap2 = new HashMap();
                        C0955g c0955g2 = c0955gArr2[0];
                        Class cls3 = c0955g2.f7425a;
                        if (!hashMap2.containsKey(cls3)) {
                            hashMap2.put(cls3, c0955g2);
                            Class cls4 = c0955gArr2[0].f7425a;
                            Collections.unmodifiableMap(hashMap2);
                            C1596m0 A6 = c1593l.A();
                            r3.r.c(A6.C());
                            if (A6.A().size() >= 16) {
                                m3.b.l(A6.B());
                                return;
                            }
                            throw new GeneralSecurityException("key too short");
                        }
                        throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls3.getCanonicalName());
                    }
                    throw new GeneralSecurityException("invalid IV size");
                }
                throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls.getCanonicalName());
            case 1:
                C1568A c1568a = (C1568A) abstractC0873a;
                r3.r.c(c1568a.B());
                r3.r.a(c1568a.z().size());
                if (c1568a.A().y() != 12 && c1568a.A().y() != 16) {
                    throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
                }
                return;
            case 2:
                J j = (J) abstractC0873a;
                r3.r.c(j.z());
                r3.r.a(j.y().size());
                return;
            case 3:
                P p6 = (P) abstractC0873a;
                r3.r.c(p6.z());
                r3.r.a(p6.y().size());
                return;
            case 4:
                C1576c0 c1576c0 = (C1576c0) abstractC0873a;
                r3.r.c(c1576c0.z());
                if (c1576c0.y().size() == 32) {
                    return;
                } else {
                    throw new GeneralSecurityException("invalid ChaCha20Poly1305Key: incorrect key length");
                }
            case 5:
                r3.r.c(((P0) abstractC0873a).z());
                return;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                r3.r.c(((U0) abstractC0873a).z());
                return;
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                c1 c1Var = (c1) abstractC0873a;
                r3.r.c(c1Var.z());
                if (c1Var.y().size() == 32) {
                    return;
                } else {
                    throw new GeneralSecurityException("invalid XChaCha20Poly1305Key: incorrect key length");
                }
            default:
                W w6 = (W) abstractC0873a;
                r3.r.c(w6.z());
                if (w6.y().size() == 64) {
                    return;
                }
                throw new InvalidKeyException("invalid key size: " + w6.y().size() + ". Valid keys must have 64 bytes.");
        }
    }
}
