package m3;

import B0.AbstractC0050m;
import com.google.crypto.tink.shaded.protobuf.AbstractC0873a;
import com.google.crypto.tink.shaded.protobuf.AbstractC0880h;
import com.google.crypto.tink.shaded.protobuf.C0888p;
import f3.C0955g;
import f3.C0956h;
import i3.EnumC1053c;
import io.sentry.android.core.p0;
import java.security.GeneralSecurityException;
import q3.C1575c;
import q3.C1581f;
import q3.C1587i;
import q3.C1596m0;
import q3.C1600o0;
import q3.C1602p0;
import q3.C1605r0;
import q3.C1607s0;
import q3.EnumC1590j0;
import q3.EnumC1613v0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b extends l3.e {

    /* renamed from: e, reason: collision with root package name */
    public static final l3.n f11710e = new l3.n(C1401a.class, new p0(11));

    /* renamed from: f, reason: collision with root package name */
    public static final l3.n f11711f = new l3.n(j.class, new p0(13));

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f11712d = 1;

    public /* synthetic */ b(Class cls, C0955g[] c0955gArr) {
        super(cls, c0955gArr);
    }

    public static l3.d j(int i6, int i7, EnumC1590j0 enumC1590j0, e3.i iVar) {
        C1600o0 B6 = C1602p0.B();
        C1605r0 B7 = C1607s0.B();
        B7.e();
        C1607s0.w((C1607s0) B7.f7077L, enumC1590j0);
        B7.e();
        C1607s0.x((C1607s0) B7.f7077L, i7);
        C1607s0 c1607s0 = (C1607s0) B7.b();
        B6.e();
        C1602p0.w((C1602p0) B6.f7077L, c1607s0);
        B6.e();
        C1602p0.x((C1602p0) B6.f7077L, i6);
        return new l3.d((C1602p0) B6.b(), iVar);
    }

    public static void k(C1587i c1587i) {
        if (c1587i.y() >= 10) {
            if (c1587i.y() <= 16) {
                return;
            } else {
                throw new GeneralSecurityException("tag size too long");
            }
        }
        throw new GeneralSecurityException("tag size too short");
    }

    public static void l(C1607s0 c1607s0) {
        if (c1607s0.A() >= 10) {
            int i6 = k.f11738a[c1607s0.z().ordinal()];
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        if (i6 != 4) {
                            if (i6 == 5) {
                                if (c1607s0.A() > 64) {
                                    throw new GeneralSecurityException("tag size too big");
                                }
                                return;
                            }
                            throw new GeneralSecurityException("unknown hash type");
                        }
                        if (c1607s0.A() > 48) {
                            throw new GeneralSecurityException("tag size too big");
                        }
                        return;
                    }
                    if (c1607s0.A() > 32) {
                        throw new GeneralSecurityException("tag size too big");
                    }
                    return;
                }
                if (c1607s0.A() > 28) {
                    throw new GeneralSecurityException("tag size too big");
                }
                return;
            }
            if (c1607s0.A() <= 20) {
                return;
            } else {
                throw new GeneralSecurityException("tag size too big");
            }
        }
        throw new GeneralSecurityException("tag size too small");
    }

    @Override // l3.e
    public EnumC1053c b() {
        switch (this.f11712d) {
            case 1:
                return EnumC1053c.ALGORITHM_REQUIRES_BORINGCRYPTO;
            default:
                return super.b();
        }
    }

    @Override // l3.e
    public final String c() {
        switch (this.f11712d) {
            case 0:
                return "type.googleapis.com/google.crypto.tink.AesCmacKey";
            default:
                return "type.googleapis.com/google.crypto.tink.HmacKey";
        }
    }

    @Override // l3.e
    public final AbstractC0050m e() {
        switch (this.f11712d) {
            case 0:
                return new C0956h(C1581f.class);
            default:
                return new C0956h(this);
        }
    }

    @Override // l3.e
    public final EnumC1613v0 f() {
        switch (this.f11712d) {
            case 0:
                return EnumC1613v0.SYMMETRIC;
            default:
                return EnumC1613v0.SYMMETRIC;
        }
    }

    @Override // l3.e
    public final AbstractC0873a g(AbstractC0880h abstractC0880h) {
        switch (this.f11712d) {
            case 0:
                return C1575c.D(abstractC0880h, C0888p.a());
            default:
                return C1596m0.E(abstractC0880h, C0888p.a());
        }
    }

    @Override // l3.e
    public final void i(AbstractC0873a abstractC0873a) {
        switch (this.f11712d) {
            case 0:
                C1575c c1575c = (C1575c) abstractC0873a;
                r3.r.c(c1575c.B());
                if (c1575c.z().size() == 32) {
                    k(c1575c.A());
                    return;
                }
                throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
            default:
                C1596m0 c1596m0 = (C1596m0) abstractC0873a;
                r3.r.c(c1596m0.C());
                if (c1596m0.A().size() >= 16) {
                    l(c1596m0.B());
                    return;
                }
                throw new GeneralSecurityException("key too short");
        }
    }

    public b() {
        super(C1596m0.class, new C0955g(e3.o.class, 11));
    }
}
