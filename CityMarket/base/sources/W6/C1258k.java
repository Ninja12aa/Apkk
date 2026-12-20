package W6;

import java.security.GeneralSecurityException;
import p055d7.C2688j;
import p055d7.InterfaceC2682d;

/* JADX INFO: renamed from: W6.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1258k implements InterfaceC2682d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9072a;

    @Override // p055d7.InterfaceC2682d
    public final V6.e a(V6.m mVar, Integer num) throws GeneralSecurityException {
        switch (this.f9072a) {
            case 0:
                C1260m c1260m = (C1260m) mVar;
                p055d7.B b10 = C1259l.f9073a;
                if (c1260m.f9076a == 24) {
                    throw new GeneralSecurityException("192 bit AES EAX Parameters are not valid");
                }
                C1257j.a aVar = new C1257j.a(0);
                aVar.f9069a = c1260m;
                aVar.f9071c = num;
                aVar.f9070b = p166k7.b.b(c1260m.f9076a);
                return aVar.a();
            case 1:
                p055d7.B b11 = v.f9136a;
                return u.e(((w) mVar).f9139a, p166k7.b.b(32), num);
            case 2:
                C2688j c2688j = z.f9152a;
                return D.e((E) mVar, num);
            default:
                p007a7.c cVar = (p007a7.c) mVar;
                p007a7.b.a(cVar);
                p007a7.a.C0146a c0146a = new p007a7.a.C0146a(0);
                c0146a.f10581a = cVar;
                c0146a.f10583c = num;
                c0146a.f10582b = p166k7.b.b(cVar.f10588a);
                return c0146a.a();
        }
    }
}
