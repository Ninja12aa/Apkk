package J4;

import D4.B;
import N4.C0166b;
import N4.C0168d;
import N4.C0170f;
import N4.O;
import N4.Q;
import N4.S;
import N4.T;
import N4.U;
import N4.V;
import N4.X;
import com.google.crypto.tink.shaded.protobuf.AbstractC0585a;
import com.google.crypto.tink.shaded.protobuf.AbstractC0593i;
import com.google.crypto.tink.shaded.protobuf.C0600p;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class c extends com.google.crypto.tink.internal.h {

    /* renamed from: e, reason: collision with root package name */
    public static final com.google.crypto.tink.internal.o f3785e = new com.google.crypto.tink.internal.o(a.class, new B(11));

    /* renamed from: f, reason: collision with root package name */
    public static final com.google.crypto.tink.internal.o f3786f = new com.google.crypto.tink.internal.o(j.class, new B(13));

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3787d = 1;

    public /* synthetic */ c(Class cls, D4.g[] gVarArr) {
        super(cls, gVarArr);
    }

    public static com.google.crypto.tink.internal.f h(int i9, int i10, O o8, int i11) {
        S B8 = T.B();
        U B9 = V.B();
        B9.e();
        V.w((V) B9.f10919b, o8);
        B9.e();
        V.x((V) B9.f10919b, i10);
        V v9 = (V) B9.b();
        B8.e();
        T.w((T) B8.f10919b, v9);
        B8.e();
        T.x((T) B8.f10919b, i9);
        return new com.google.crypto.tink.internal.f((T) B8.b(), i11);
    }

    public static void i(C0170f c0170f) {
        if (c0170f.y() < 10) {
            throw new GeneralSecurityException("tag size too short");
        }
        if (c0170f.y() > 16) {
            throw new GeneralSecurityException("tag size too long");
        }
    }

    public static void j(V v9) {
        if (v9.A() < 10) {
            throw new GeneralSecurityException("tag size too small");
        }
        int ordinal = v9.z().ordinal();
        if (ordinal == 1) {
            if (v9.A() > 20) {
                throw new GeneralSecurityException("tag size too big");
            }
            return;
        }
        if (ordinal == 2) {
            if (v9.A() > 48) {
                throw new GeneralSecurityException("tag size too big");
            }
            return;
        }
        if (ordinal == 3) {
            if (v9.A() > 32) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else if (ordinal == 4) {
            if (v9.A() > 64) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else {
            if (ordinal != 5) {
                throw new GeneralSecurityException("unknown hash type");
            }
            if (v9.A() > 28) {
                throw new GeneralSecurityException("tag size too big");
            }
        }
    }

    @Override // com.google.crypto.tink.internal.h
    public int a() {
        switch (this.f3787d) {
            case 1:
                return 2;
            default:
                return super.a();
        }
    }

    @Override // com.google.crypto.tink.internal.h
    public final String b() {
        switch (this.f3787d) {
            case 0:
                return "type.googleapis.com/google.crypto.tink.AesCmacKey";
            default:
                return "type.googleapis.com/google.crypto.tink.HmacKey";
        }
    }

    @Override // com.google.crypto.tink.internal.h
    public final com.google.crypto.tink.internal.g d() {
        switch (this.f3787d) {
            case 0:
                return new b(C0168d.class);
            default:
                return new D4.h(this);
        }
    }

    @Override // com.google.crypto.tink.internal.h
    public final X e() {
        switch (this.f3787d) {
        }
        return X.SYMMETRIC;
    }

    @Override // com.google.crypto.tink.internal.h
    public final AbstractC0585a f(AbstractC0593i abstractC0593i) {
        switch (this.f3787d) {
            case 0:
                return C0166b.D(abstractC0593i, C0600p.a());
            default:
                return Q.E(abstractC0593i, C0600p.a());
        }
    }

    @Override // com.google.crypto.tink.internal.h
    public final void g(AbstractC0585a abstractC0585a) {
        switch (this.f3787d) {
            case 0:
                C0166b c0166b = (C0166b) abstractC0585a;
                O4.o.c(c0166b.B());
                if (c0166b.z().size() != 32) {
                    throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
                }
                i(c0166b.A());
                return;
            default:
                Q q4 = (Q) abstractC0585a;
                O4.o.c(q4.C());
                if (q4.A().size() < 16) {
                    throw new GeneralSecurityException("key too short");
                }
                j(q4.B());
                return;
        }
    }

    public c() {
        super(Q.class, new D4.g(11, C4.j.class));
    }
}
