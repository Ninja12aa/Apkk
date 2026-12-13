package D4;

import N4.C0172h;
import N4.C0173i;
import N4.C0174j;
import N4.C0176l;
import N4.C0177m;
import N4.C0178n;
import N4.C0179o;
import N4.C0180p;
import N4.C0182s;
import N4.C0183t;
import N4.C0184u;
import N4.C0185v;
import N4.C0187x;
import N4.C0188y;
import N4.C0189z;
import N4.D;
import N4.F;
import N4.J;
import N4.O;
import N4.Q;
import N4.S;
import N4.T;
import N4.U;
import N4.V;
import N4.X;
import N4.m0;
import N4.p0;
import N4.u0;
import com.google.crypto.tink.shaded.protobuf.AbstractC0585a;
import com.google.crypto.tink.shaded.protobuf.AbstractC0593i;
import com.google.crypto.tink.shaded.protobuf.C0600p;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class i extends com.google.crypto.tink.internal.h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1449d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(Class cls, g[] gVarArr, int i9) {
        super(cls, gVarArr);
        this.f1449d = i9;
    }

    public static com.google.crypto.tink.internal.f h(int i9, int i10) {
        C0182s A8 = C0183t.A();
        A8.e();
        C0183t.x((C0183t) A8.f10919b, i9);
        C0184u z8 = C0185v.z();
        z8.e();
        C0185v.w((C0185v) z8.f10919b);
        C0185v c0185v = (C0185v) z8.b();
        A8.e();
        C0183t.w((C0183t) A8.f10919b, c0185v);
        return new com.google.crypto.tink.internal.f((C0183t) A8.b(), i10);
    }

    public static com.google.crypto.tink.internal.f i(int i9, int i10, int i11) {
        O o8 = O.SHA256;
        C0177m B8 = C0178n.B();
        C0179o z8 = C0180p.z();
        z8.e();
        C0180p.w((C0180p) z8.f10919b);
        C0180p c0180p = (C0180p) z8.b();
        B8.e();
        C0178n.w((C0178n) B8.f10919b, c0180p);
        B8.e();
        C0178n.x((C0178n) B8.f10919b, i9);
        C0178n c0178n = (C0178n) B8.b();
        S B9 = T.B();
        U B10 = V.B();
        B10.e();
        V.w((V) B10.f10919b, o8);
        B10.e();
        V.x((V) B10.f10919b, i10);
        V v9 = (V) B10.b();
        B9.e();
        T.w((T) B9.f10919b, v9);
        B9.e();
        T.x((T) B9.f10919b, 32);
        T t5 = (T) B9.b();
        C0173i A8 = C0174j.A();
        A8.e();
        C0174j.w((C0174j) A8.f10919b, c0178n);
        A8.e();
        C0174j.x((C0174j) A8.f10919b, t5);
        return new com.google.crypto.tink.internal.f((C0174j) A8.b(), i11);
    }

    public static com.google.crypto.tink.internal.f j(int i9, int i10) {
        C0188y y8 = C0189z.y();
        y8.e();
        C0189z.w((C0189z) y8.f10919b, i9);
        return new com.google.crypto.tink.internal.f((C0189z) y8.b(), i10);
    }

    public static com.google.crypto.tink.internal.f k(int i9, int i10) {
        N4.C y8 = D.y();
        y8.e();
        D.w((D) y8.f10919b, i9);
        return new com.google.crypto.tink.internal.f((D) y8.b(), i10);
    }

    @Override // com.google.crypto.tink.internal.h
    public int a() {
        switch (this.f1449d) {
            case 0:
                return 2;
            case 1:
            default:
                return super.a();
            case 2:
                return 2;
        }
    }

    @Override // com.google.crypto.tink.internal.h
    public final String b() {
        switch (this.f1449d) {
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
            case 6:
                return "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey";
            case 7:
                return "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key";
            default:
                return "type.googleapis.com/google.crypto.tink.AesSivKey";
        }
    }

    @Override // com.google.crypto.tink.internal.h
    public final com.google.crypto.tink.internal.g d() {
        switch (this.f1449d) {
            case 0:
                return new h(this);
            case 1:
                return new h(this, (byte) 0);
            case 2:
                return new h(this, (char) 0);
            case 3:
                return new h(this, 0);
            case 4:
                return new h(this, (short) 0);
            case 5:
                return new h(this, (byte) 0, false);
            case 6:
                return new h(this, (byte) 0, (byte) 0);
            case 7:
                return new h(this, (byte) 0, (char) 0);
            default:
                return new h(this, (byte) 0, 0);
        }
    }

    @Override // com.google.crypto.tink.internal.h
    public final X e() {
        switch (this.f1449d) {
        }
        return X.SYMMETRIC;
    }

    @Override // com.google.crypto.tink.internal.h
    public final AbstractC0585a f(AbstractC0593i abstractC0593i) {
        switch (this.f1449d) {
            case 0:
                return C0172h.D(abstractC0593i, C0600p.a());
            case 1:
                return N4.r.D(abstractC0593i, C0600p.a());
            case 2:
                return C0187x.B(abstractC0593i, C0600p.a());
            case 3:
                return N4.B.B(abstractC0593i, C0600p.a());
            case 4:
                return J.B(abstractC0593i, C0600p.a());
            case 5:
                return m0.B(abstractC0593i, C0600p.a());
            case 6:
                return p0.B(abstractC0593i, C0600p.a());
            case 7:
                return u0.B(abstractC0593i, C0600p.a());
            default:
                return F.B(abstractC0593i, C0600p.a());
        }
    }

    @Override // com.google.crypto.tink.internal.h
    public final void g(AbstractC0585a abstractC0585a) {
        switch (this.f1449d) {
            case 0:
                C0172h c0172h = (C0172h) abstractC0585a;
                O4.o.c(c0172h.B());
                g[] gVarArr = {new g(1, O4.k.class)};
                HashMap hashMap = new HashMap();
                for (int i9 = 0; i9 < 1; i9++) {
                    g gVar = gVarArr[i9];
                    boolean containsKey = hashMap.containsKey(gVar.f1445a);
                    Class cls = gVar.f1445a;
                    if (containsKey) {
                        throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls.getCanonicalName());
                    }
                    hashMap.put(cls, gVar);
                }
                Class cls2 = gVarArr[0].f1445a;
                Collections.unmodifiableMap(hashMap);
                C0176l z8 = c0172h.z();
                O4.o.c(z8.C());
                O4.o.a(z8.A().size());
                C0180p B8 = z8.B();
                if (B8.y() < 12 || B8.y() > 16) {
                    throw new GeneralSecurityException("invalid IV size");
                }
                g[] gVarArr2 = {new g(11, C4.j.class)};
                HashMap hashMap2 = new HashMap();
                g gVar2 = gVarArr2[0];
                boolean containsKey2 = hashMap2.containsKey(gVar2.f1445a);
                Class cls3 = gVar2.f1445a;
                if (containsKey2) {
                    throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls3.getCanonicalName());
                }
                hashMap2.put(cls3, gVar2);
                Class cls4 = gVarArr2[0].f1445a;
                Collections.unmodifiableMap(hashMap2);
                Q A8 = c0172h.A();
                O4.o.c(A8.C());
                if (A8.A().size() < 16) {
                    throw new GeneralSecurityException("key too short");
                }
                J4.c.j(A8.B());
                return;
            case 1:
                N4.r rVar = (N4.r) abstractC0585a;
                O4.o.c(rVar.B());
                O4.o.a(rVar.z().size());
                if (rVar.A().y() != 12 && rVar.A().y() != 16) {
                    throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
                }
                return;
            case 2:
                C0187x c0187x = (C0187x) abstractC0585a;
                O4.o.c(c0187x.z());
                O4.o.a(c0187x.y().size());
                return;
            case 3:
                N4.B b9 = (N4.B) abstractC0585a;
                O4.o.c(b9.z());
                O4.o.a(b9.y().size());
                return;
            case 4:
                J j9 = (J) abstractC0585a;
                O4.o.c(j9.z());
                if (j9.y().size() != 32) {
                    throw new GeneralSecurityException("invalid ChaCha20Poly1305Key: incorrect key length");
                }
                return;
            case 5:
                O4.o.c(((m0) abstractC0585a).z());
                return;
            case 6:
                O4.o.c(((p0) abstractC0585a).z());
                return;
            case 7:
                u0 u0Var = (u0) abstractC0585a;
                O4.o.c(u0Var.z());
                if (u0Var.y().size() != 32) {
                    throw new GeneralSecurityException("invalid XChaCha20Poly1305Key: incorrect key length");
                }
                return;
            default:
                F f9 = (F) abstractC0585a;
                O4.o.c(f9.z());
                if (f9.y().size() == 64) {
                    return;
                }
                throw new InvalidKeyException("invalid key size: " + f9.y().size() + ". Valid keys must have 64 bytes.");
        }
    }
}
