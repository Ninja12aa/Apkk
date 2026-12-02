package f3;

import com.google.crypto.tink.shaded.protobuf.AbstractC0873a;
import h3.C1036a;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.spec.SecretKeySpec;
import q3.C1568A;
import q3.C1575c;
import q3.C1576c0;
import q3.C1593l;
import q3.C1596m0;
import q3.EnumC1590j0;
import q3.J;
import q3.P;
import q3.P0;
import q3.U0;
import q3.W;
import q3.c1;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: f3.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0955g {

    /* renamed from: a, reason: collision with root package name */
    public final Class f7425a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7426b;

    public C0955g(Class cls, int i6) {
        this.f7426b = i6;
        this.f7425a = cls;
    }

    public final Object a(AbstractC0873a abstractC0873a) {
        switch (this.f7426b) {
            case 0:
                C1593l c1593l = (C1593l) abstractC0873a;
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
                Map unmodifiableMap = Collections.unmodifiableMap(hashMap);
                q3.r z3 = c1593l.z();
                C0955g c0955g2 = (C0955g) unmodifiableMap.get(r3.l.class);
                if (c0955g2 != null) {
                    r3.l lVar = (r3.l) c0955g2.a(z3);
                    C0955g[] c0955gArr2 = {new C0955g(e3.o.class, 11)};
                    HashMap hashMap2 = new HashMap();
                    for (C0955g c0955g3 : c0955gArr2) {
                        Class cls3 = c0955g3.f7425a;
                        if (!hashMap2.containsKey(cls3)) {
                            hashMap2.put(cls3, c0955g3);
                        } else {
                            throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls3.getCanonicalName());
                        }
                    }
                    if (c0955gArr2.length > 0) {
                        Class cls4 = c0955gArr2[0].f7425a;
                    }
                    Map unmodifiableMap2 = Collections.unmodifiableMap(hashMap2);
                    C1596m0 A6 = c1593l.A();
                    C0955g c0955g4 = (C0955g) unmodifiableMap2.get(e3.o.class);
                    if (c0955g4 != null) {
                        return new r3.h(lVar, (e3.o) c0955g4.a(A6), c1593l.A().B().A());
                    }
                    throw new IllegalArgumentException("Requested primitive class " + e3.o.class.getCanonicalName() + " not supported.");
                }
                throw new IllegalArgumentException("Requested primitive class " + r3.l.class.getCanonicalName() + " not supported.");
            case 1:
                q3.r rVar = (q3.r) abstractC0873a;
                return new r3.a(rVar.A().h(), rVar.B().y());
            case 2:
                C1568A c1568a = (C1568A) abstractC0873a;
                return new r3.b(c1568a.z().h(), c1568a.A().y());
            case 3:
                return new r3.c(((J) abstractC0873a).y().h());
            case 4:
                return new C1036a(((P) abstractC0873a).y().h());
            case 5:
                return new r3.g(((C1576c0) abstractC0873a).y().h(), 0);
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                String x6 = ((P0) abstractC0873a).y().x();
                return e3.n.a(x6).c(x6);
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                U0 u02 = (U0) abstractC0873a;
                String y2 = u02.y().y();
                return new C0944E(u02.y().x(), e3.n.a(y2).c(y2));
            case 8:
                return new r3.g(((c1) abstractC0873a).y().h(), 1);
            case 9:
                return new r3.d(((W) abstractC0873a).y().h());
            case 10:
                C1575c c1575c = (C1575c) abstractC0873a;
                return new r3.p(new r3.m(c1575c.z().h()), c1575c.A().y());
            default:
                C1596m0 c1596m0 = (C1596m0) abstractC0873a;
                EnumC1590j0 z4 = c1596m0.B().z();
                SecretKeySpec secretKeySpec = new SecretKeySpec(c1596m0.A().h(), "HMAC");
                int A7 = c1596m0.B().A();
                int i6 = m3.k.f11738a[z4.ordinal()];
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            if (i6 != 4) {
                                if (i6 == 5) {
                                    return new r3.p(new r3.o("HMACSHA512", secretKeySpec), A7);
                                }
                                throw new GeneralSecurityException("unknown hash");
                            }
                            return new r3.p(new r3.o("HMACSHA384", secretKeySpec), A7);
                        }
                        return new r3.p(new r3.o("HMACSHA256", secretKeySpec), A7);
                    }
                    return new r3.p(new r3.o("HMACSHA224", secretKeySpec), A7);
                }
                return new r3.p(new r3.o("HMACSHA1", secretKeySpec), A7);
        }
    }
}
