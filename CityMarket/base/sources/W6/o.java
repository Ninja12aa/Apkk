package W6;

import com.google.crypto.tink.proto.KeyData;
import java.security.GeneralSecurityException;
import p055d7.C2683e;
import p055d7.InterfaceC2682d;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements InterfaceC2682d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9095a;

    @Override // p055d7.InterfaceC2682d
    public final V6.e a(V6.m mVar, Integer num) throws GeneralSecurityException {
        switch (this.f9095a) {
            case 0:
                q qVar = (q) mVar;
                p055d7.B b10 = p.f9096a;
                if (qVar.f9101a == 24) {
                    throw new GeneralSecurityException("192 bit AES GCM Parameters are not valid");
                }
                n.a aVar = new n.a(0);
                aVar.f9092a = qVar;
                aVar.f9094c = num;
                aVar.f9093b = p166k7.b.b(qVar.f9101a);
                return aVar.a();
            case 1:
                p055d7.B b11 = x.f9144a;
                return A.e((B) mVar, num);
            case 2:
                p055d7.p pVar = p055d7.p.f26543b;
                com.google.crypto.tink.d dVar = ((p055d7.l) mVar).f26539a;
                C2683e c2683e = C2683e.f26525d;
                V6.f<?> fVarB = c2683e.b(dVar.f21139b);
                if (!((Boolean) c2683e.f26527b.get(dVar.f21139b)).booleanValue()) {
                    throw new GeneralSecurityException("Creating new keys is not allowed.");
                }
                KeyData keyDataB = fVarB.b(dVar.f21138a);
                return new p055d7.k(com.google.crypto.tink.c.a(keyDataB.N(), keyDataB.O(), p055d7.F.a(keyDataB.M()), dVar.f21140c, num), V6.p.f8546a);
            default:
                p071e7.c cVar = (p071e7.c) mVar;
                o oVar = p071e7.b.f26760a;
                if (cVar.f26764a != 32) {
                    throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
                }
                p071e7.a.C0319a c0319a = new p071e7.a.C0319a(0);
                c0319a.f26757a = cVar;
                c0319a.f26758b = p166k7.b.b(cVar.f26764a);
                c0319a.f26759c = num;
                return c0319a.a();
        }
    }
}
