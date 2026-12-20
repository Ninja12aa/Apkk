package W6;

import java.security.GeneralSecurityException;
import p055d7.InterfaceC2682d;

/* JADX INFO: renamed from: W6.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1254g implements InterfaceC2682d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9037a;

    @Override // p055d7.InterfaceC2682d
    public final V6.e a(V6.m mVar, Integer num) throws GeneralSecurityException {
        switch (this.f9037a) {
            case 0:
                C1256i c1256i = (C1256i) mVar;
                p055d7.B b10 = C1255h.f9038a;
                int i10 = c1256i.f9043a;
                if (i10 != 16 && i10 != 32) {
                    throw new GeneralSecurityException("AES key size must be 16 or 32 bytes");
                }
                C1252e.a aVar = new C1252e.a(0);
                aVar.f9033a = c1256i;
                aVar.f9036d = num;
                aVar.f9034b = p166k7.b.b(c1256i.f9043a);
                aVar.f9035c = p166k7.b.b(c1256i.f9044b);
                return aVar.a();
            case 1:
                t tVar = (t) mVar;
                p055d7.B b11 = s.f9120a;
                r.a aVar2 = new r.a(0);
                aVar2.f9117a = tVar;
                aVar2.f9119c = num;
                aVar2.f9118b = p166k7.b.b(tVar.f9124a);
                return aVar2.a();
            case 2:
                C1254g c1254g = I.f9006a;
                return H.e((J) mVar, p166k7.b.b(32), num);
            case 3:
                p055d7.B b12 = L.f9017a;
                return K.e(((M) mVar).f9021a, p166k7.b.b(32), num);
            default:
                p071e7.h hVar = (p071e7.h) mVar;
                p055d7.B b13 = p071e7.g.f26783a;
                e7.f.a aVar3 = new e7.f.a(0);
                aVar3.f26780a = hVar;
                aVar3.f26781b = p166k7.b.b(hVar.f26789a);
                aVar3.f26782c = num;
                return aVar3.a();
        }
    }
}
