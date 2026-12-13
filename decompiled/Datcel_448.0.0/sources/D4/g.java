package D4;

import N4.C0166b;
import N4.C0172h;
import N4.C0176l;
import N4.C0187x;
import N4.F;
import N4.J;
import N4.O;
import N4.Q;
import N4.m0;
import N4.p0;
import N4.u0;
import com.google.crypto.tink.shaded.protobuf.AbstractC0585a;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.spec.SecretKeySpec;
import org.apache.tika.fork.ContentHandlerProxy;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final Class f1445a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1446b;

    public g(int i9, Class cls) {
        this.f1446b = i9;
        this.f1445a = cls;
    }

    public final Object a(AbstractC0585a abstractC0585a) {
        switch (this.f1446b) {
            case 0:
                C0172h c0172h = (C0172h) abstractC0585a;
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
                Map unmodifiableMap = Collections.unmodifiableMap(hashMap);
                C0176l z8 = c0172h.z();
                g gVar2 = (g) unmodifiableMap.get(O4.k.class);
                if (gVar2 == null) {
                    throw new IllegalArgumentException("Requested primitive class " + O4.k.class.getCanonicalName() + " not supported.");
                }
                O4.k kVar = (O4.k) gVar2.a(z8);
                g[] gVarArr2 = {new g(11, C4.j.class)};
                HashMap hashMap2 = new HashMap();
                for (g gVar3 : gVarArr2) {
                    boolean containsKey2 = hashMap2.containsKey(gVar3.f1445a);
                    Class cls3 = gVar3.f1445a;
                    if (containsKey2) {
                        throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls3.getCanonicalName());
                    }
                    hashMap2.put(cls3, gVar3);
                }
                if (gVarArr2.length > 0) {
                    Class cls4 = gVarArr2[0].f1445a;
                }
                Map unmodifiableMap2 = Collections.unmodifiableMap(hashMap2);
                Q A8 = c0172h.A();
                g gVar4 = (g) unmodifiableMap2.get(C4.j.class);
                if (gVar4 != null) {
                    return new O4.g(kVar, (C4.j) gVar4.a(A8), c0172h.A().B().A());
                }
                throw new IllegalArgumentException("Requested primitive class " + C4.j.class.getCanonicalName() + " not supported.");
            case 1:
                C0176l c0176l = (C0176l) abstractC0585a;
                return new O4.a(c0176l.A().y(), c0176l.B().y());
            case 2:
                N4.r rVar = (N4.r) abstractC0585a;
                return new O4.b(rVar.z().y(), rVar.A().y());
            case 3:
                return new O4.c(((C0187x) abstractC0585a).y().y(), 0);
            case 4:
                return new F4.a(((N4.B) abstractC0585a).y().y());
            case 5:
                return new O4.c(((J) abstractC0585a).y().y(), 1);
            case 6:
                String x8 = ((m0) abstractC0585a).y().x();
                return C4.i.a(x8).c(x8);
            case 7:
                p0 p0Var = (p0) abstractC0585a;
                String y8 = p0Var.y().y();
                return new y(p0Var.y().x(), C4.i.a(y8).c(y8));
            case 8:
                return new O4.c(((u0) abstractC0585a).y().y(), 2);
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                return new O4.d(((F) abstractC0585a).y().y());
            case 10:
                C0166b c0166b = (C0166b) abstractC0585a;
                return new O4.m(new s3.k(c0166b.z().y()), c0166b.A().y());
            default:
                Q q4 = (Q) abstractC0585a;
                O z9 = q4.B().z();
                SecretKeySpec secretKeySpec = new SecretKeySpec(q4.A().y(), "HMAC");
                int A9 = q4.B().A();
                int ordinal = z9.ordinal();
                if (ordinal == 1) {
                    return new O4.m(new t3.o("HMACSHA1", secretKeySpec), A9);
                }
                if (ordinal == 2) {
                    return new O4.m(new t3.o("HMACSHA384", secretKeySpec), A9);
                }
                if (ordinal == 3) {
                    return new O4.m(new t3.o("HMACSHA256", secretKeySpec), A9);
                }
                if (ordinal == 4) {
                    return new O4.m(new t3.o("HMACSHA512", secretKeySpec), A9);
                }
                if (ordinal == 5) {
                    return new O4.m(new t3.o("HMACSHA224", secretKeySpec), A9);
                }
                throw new GeneralSecurityException("unknown hash");
        }
    }
}
