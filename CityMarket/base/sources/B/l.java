package B;

import E0.C0586g;
import J5.C0704d;
import W6.AbstractC1250c;
import W6.C1252e;
import W6.C1256i;
import W6.C1257j;
import W6.D;
import W6.E;
import W6.F;
import W6.K;
import W6.M;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import androidx.camera.core.l0;
import androidx.camera.core.y0;
import com.google.crypto.tink.shaded.protobuf.A;
import com.google.crypto.tink.shaded.protobuf.AbstractC2416i;
import com.google.crypto.tink.shaded.protobuf.C2424q;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.datatransport.TransportRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import com.huawei.hms.api.ConnectionResult;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import p055d7.AbstractC2685g;
import p055d7.AbstractC2687i;
import p055d7.C;
import p055d7.C2688j;
import p055d7.z;
import p134i7.B;
import p134i7.C2858d;
import p134i7.C2859e;
import p134i7.C2861g;
import p134i7.C2862h;
import p134i7.C2863i;
import p134i7.G;
import p134i7.I;
import p134i7.J;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements U4.h, C0586g.b, p261q7.d, l0.c, com.google.crypto.tink.a.c.InterfaceC0246a, C.a, AbstractC2687i.a, d7.x.a, z.a, AbstractC2685g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f225a;

    public /* synthetic */ l(int i10) {
        this.f225a = i10;
    }

    public static int h(long j10, int i10, int i11) {
        return (Long.hashCode(j10) + i10) * i11;
    }

    public static G7.c i(C0704d c0704d, G7.c.b bVar) {
        bVar.b(c0704d.a());
        return bVar.a();
    }

    public static dagger.internal.d j(j jVar, m mVar, int i10) {
        return dagger.internal.b.a(new m.a(jVar, mVar, i10));
    }

    public static String k(String str, String str2) {
        return str + str2;
    }

    public static StringBuilder l(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(str2);
        return sb2;
    }

    public static StringBuilder m(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
        sb2.append(str5);
        return sb2;
    }

    @Override // p055d7.AbstractC2685g.a
    public V6.e a(com.google.crypto.tink.c cVar, V6.p pVar) throws GeneralSecurityException {
        int i10 = 0;
        switch (this.f225a) {
            case 17:
                p055d7.y yVar = X6.a.f9532a;
                if (!cVar.f21118a.equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseKey");
                }
                try {
                    C2858d c2858dO = C2858d.O(C2424q.a(), cVar.f21119b);
                    if (c2858dO.M() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    if (c2858dO.K().N() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys inner AES CTR keys are accepted");
                    }
                    if (c2858dO.L().N() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys inner HMAC keys are accepted");
                    }
                    C1256i.a aVarB = C1256i.b();
                    aVarB.b(c2858dO.K().L().size());
                    aVarB.c(c2858dO.L().L().size());
                    aVarB.d(c2858dO.K().M().K());
                    aVarB.e(c2858dO.L().M().M());
                    aVarB.f9053e = X6.a.b(c2858dO.L().M().L());
                    aVarB.f9054f = X6.a.d(cVar.f21121d);
                    C1256i c1256iA = aVarB.a();
                    C1252e.a aVar = new C1252e.a(i10);
                    aVar.f9033a = c1256iA;
                    byte[] bArrP = c2858dO.K().L().p();
                    V6.p.a(pVar);
                    aVar.f9034b = p166k7.b.a(bArrP, pVar);
                    aVar.f9035c = p166k7.b.a(c2858dO.L().L().p(), pVar);
                    aVar.f9036d = cVar.f21122e;
                    return aVar.a();
                } catch (A unused) {
                    throw new GeneralSecurityException("Parsing AesCtrHmacAeadKey failed");
                }
            case 21:
                p055d7.y yVar2 = X6.f.f9554a;
                if (!cVar.f21118a.equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesGcmSivProtoSerialization.parseKey");
                }
                try {
                    p134i7.n nVarM = p134i7.n.M(C2424q.a(), cVar.f21119b);
                    if (nVarM.K() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    W6.t.a aVarB2 = W6.t.b();
                    aVarB2.b(nVarM.J().size());
                    aVarB2.f9127b = X6.f.b(cVar.f21121d);
                    W6.t tVarA = aVarB2.a();
                    W6.r.a aVar2 = new W6.r.a(i10);
                    aVar2.f9117a = tVarA;
                    byte[] bArrP2 = nVarM.J().p();
                    V6.p.a(pVar);
                    aVar2.f9118b = p166k7.b.a(bArrP2, pVar);
                    aVar2.f9119c = cVar.f21122e;
                    return aVar2.a();
                } catch (A unused2) {
                    throw new GeneralSecurityException("Parsing AesGcmSivKey failed");
                }
            default:
                p055d7.y yVar3 = X6.x.f9595a;
                if (!cVar.f21118a.equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
                    throw new IllegalArgumentException("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseKey");
                }
                try {
                    I iM = I.M(C2424q.a(), cVar.f21119b);
                    if (iM.K() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    M.a aVarB3 = X6.x.b(cVar.f21121d);
                    byte[] bArrP3 = iM.J().p();
                    V6.p.a(pVar);
                    return K.e(aVarB3, p166k7.b.a(bArrP3, pVar), cVar.f21122e);
                } catch (A unused3) {
                    throw new GeneralSecurityException("Parsing XChaCha20Poly1305Key failed");
                }
        }
    }

    @Override // U4.h
    public Object apply(Object obj) {
        B7.a.f484b.getClass();
        return p388y7.a.f37852a.a((CrashlyticsReport) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override // p055d7.AbstractC2687i.a
    public com.google.crypto.tink.c b(V6.e eVar, V6.p pVar) throws GeneralSecurityException {
        switch (this.f225a) {
            case 14:
                W6.A a10 = (W6.A) eVar;
                p055d7.y yVar = W6.C.f8963a;
                i7.A.b bVarL = p134i7.A.L();
                B.b bVarL2 = B.L();
                String str = a10.f8955a.f8958a;
                bVarL2.r();
                B.H((B) bVarL2.f21196b, str);
                B bO = bVarL2.b();
                bVarL.r();
                p134i7.A.H((p134i7.A) bVarL.f21196b, bO);
                return com.google.crypto.tink.c.a("type.googleapis.com/google.crypto.tink.KmsAeadKey", bVarL.b().h(), com.google.crypto.tink.c.a.f21127f, W6.C.a(a10.f8955a.f8959b), a10.f8957c);
            case 18:
                C1257j c1257j = (C1257j) eVar;
                p055d7.y yVar2 = X6.b.f9537a;
                C2863i.b bVarN = C2863i.N();
                p134i7.k kVarA = X6.b.a(c1257j.f9065a);
                bVarN.r();
                C2863i.I((C2863i) bVarN.f21196b, kVarA);
                V6.p.a(pVar);
                byte[] bArrC = c1257j.f9066b.c(pVar);
                AbstractC2416i.h hVarD = AbstractC2416i.d(0, bArrC.length, bArrC);
                bVarN.r();
                C2863i.H((C2863i) bVarN.f21196b, hVarD);
                return com.google.crypto.tink.c.a("type.googleapis.com/google.crypto.tink.AesEaxKey", bVarN.b().h(), com.google.crypto.tink.c.a.f21124c, X6.b.b(c1257j.f9065a.f9079d), c1257j.f9068d);
            default:
                W6.u uVar = (W6.u) eVar;
                p055d7.y yVar3 = X6.h.f9565a;
                i7.r.b bVarL3 = p134i7.r.L();
                p166k7.b bVar = uVar.f9133b;
                V6.p.a(pVar);
                byte[] bArrC2 = bVar.c(pVar);
                AbstractC2416i.h hVarD2 = AbstractC2416i.d(0, bArrC2.length, bArrC2);
                bVarL3.r();
                p134i7.r.H((p134i7.r) bVarL3.f21196b, hVarD2);
                return com.google.crypto.tink.c.a("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", bVarL3.b().h(), com.google.crypto.tink.c.a.f21124c, X6.h.a(uVar.f9132a.f9139a), uVar.f9135d);
        }
    }

    @Override // com.google.crypto.tink.a.c.InterfaceC0246a
    public void c(com.google.crypto.tink.a.c cVar) {
    }

    @Override // p261q7.d
    public Object create(p261q7.b bVar) {
        p261q7.t tVar = (p261q7.t) bVar;
        switch (this.f225a) {
            case 4:
                return TransportRegistrar.lambda$getComponents$2(tVar);
            case 5:
            default:
                return FirebaseSessionsRegistrar.getComponents$lambda$0(tVar);
            case 6:
                return FirebaseInstallationsRegistrar.lambda$getComponents$0(tVar);
        }
    }

    @Override // d7.z.a
    public com.google.crypto.tink.d d(V6.m mVar) {
        switch (this.f225a) {
            case 16:
                C1256i c1256i = (C1256i) mVar;
                p055d7.y yVar = X6.a.f9532a;
                com.google.crypto.tink.c.b bVarC = X6.a.c(c1256i.f9047e);
                C2859e.b bVarM = C2859e.M();
                C2861g.b bVarN = C2861g.N();
                C2862h.b bVarL = C2862h.L();
                bVarL.r();
                C2862h.H((C2862h) bVarL.f21196b, c1256i.f9045c);
                C2862h c2862hO = bVarL.b();
                bVarN.r();
                C2861g.I((C2861g) bVarN.f21196b, c2862hO);
                bVarN.r();
                C2861g.H((C2861g) bVarN.f21196b, c1256i.f9043a);
                C2861g c2861gO = bVarN.b();
                bVarM.r();
                C2859e.H((C2859e) bVarM.f21196b, c2861gO);
                i7.v.b bVarO = p134i7.v.O();
                p134i7.w wVarA = X6.a.a(c1256i);
                bVarO.r();
                p134i7.v.I((p134i7.v) bVarO.f21196b, wVarA);
                bVarO.r();
                p134i7.v.H((p134i7.v) bVarO.f21196b, c1256i.f9044b);
                p134i7.v vVarO = bVarO.b();
                bVarM.r();
                C2859e.I((C2859e) bVarM.f21196b, vVarO);
                return com.google.crypto.tink.d.a(bVarM.b().h(), "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", bVarC);
            case 20:
                W6.t tVar = (W6.t) mVar;
                p055d7.y yVar2 = X6.f.f9554a;
                com.google.crypto.tink.c.b bVarA = X6.f.a(tVar.f9125b);
                i7.o.b bVarL2 = p134i7.o.L();
                bVarL2.r();
                p134i7.o.H((p134i7.o) bVarL2.f21196b, tVar.f9124a);
                return com.google.crypto.tink.d.a(bVarL2.b().h(), "type.googleapis.com/google.crypto.tink.AesGcmSivKey", bVarA);
            default:
                p055d7.y yVar3 = X6.x.f9595a;
                return com.google.crypto.tink.d.a(J.I().h(), "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", X6.x.a(((M) mVar).f9021a));
        }
    }

    @Override // androidx.camera.core.l0.c
    public void e(y0 y0Var) {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(y0Var.f13979b.getWidth(), y0Var.f13979b.getHeight());
        surfaceTexture.detachFromGLContext();
        Surface surface = new Surface(surfaceTexture);
        y0Var.a(surface, androidx.camera.core.impl.utils.executor.a.a(), new K1.f(1, surface, surfaceTexture));
    }

    @Override // d7.C.a
    public Object f(V6.e eVar) throws GeneralSecurityException {
        switch (this.f225a) {
            case 10:
                return X6.q.d((p055d7.k) eVar);
            case 11:
                return p150j7.c.c((W6.n) eVar);
            case 12:
                W6.A a10 = (W6.A) eVar;
                p055d7.B b10 = W6.x.f9144a;
                return X6.q.c(V6.j.a(a10.f8955a.f8958a).b(a10.f8955a.f8958a), a10.f8956b);
            case 13:
                D d10 = (D) eVar;
                C2688j c2688j = W6.z.f9152a;
                E e10 = d10.f8967a;
                String str = e10.f8971b;
                AbstractC1250c abstractC1250c = e10.f8973d;
                p039c7.c cVarB = V6.j.a(str).b(str);
                byte[] bArr = W6.y.f9147d;
                try {
                    return X6.q.c(new W6.y(p134i7.x.S(com.google.crypto.tink.e.b(abstractC1250c), C2424q.a()), cVarB), d10.f8968b);
                } catch (A e11) {
                    throw new GeneralSecurityException(e11);
                }
            default:
                return p023b7.b.c((p055d7.k) eVar);
        }
    }

    @Override // d7.x.a
    public V6.m g(com.google.crypto.tink.d dVar) throws GeneralSecurityException {
        W6.J.a aVar;
        switch (this.f225a) {
            case 15:
                p055d7.y yVar = F.f8988a;
                String str = dVar.f21139b;
                if (!str.equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseParameters: " + str);
                }
                try {
                    return F.a(p134i7.D.O(C2424q.a(), dVar.f21138a), dVar.f21140c);
                } catch (A e10) {
                    throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e10);
                }
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                p055d7.y yVar2 = X6.d.f9542a;
                String str2 = dVar.f21139b;
                if (!str2.equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesGcmProtoSerialization.parseParameters: " + str2);
                }
                try {
                    p134i7.m mVarM = p134i7.m.M(C2424q.a(), dVar.f21138a);
                    if (mVarM.K() != 0) {
                        throw new GeneralSecurityException("Only version 0 parameters are accepted");
                    }
                    W6.q.a aVarB = W6.q.b();
                    aVarB.c(mVarM.J());
                    aVarB.b();
                    aVarB.d();
                    aVarB.f9108d = X6.d.b(dVar.f21140c);
                    return aVarB.a();
                } catch (A e11) {
                    throw new GeneralSecurityException("Parsing AesGcmParameters failed: ", e11);
                }
            default:
                p055d7.y yVar3 = X6.v.f9587a;
                String str3 = dVar.f21139b;
                if (!str3.equals("type.googleapis.com/google.crypto.tink.XAesGcmKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to XAesGcmProtoSerialization.parseParameters: " + str3);
                }
                try {
                    G gM = G.M(C2424q.a(), dVar.f21138a);
                    if (gM.K() != 0) {
                        throw new GeneralSecurityException("Only version 0 parameters are accepted");
                    }
                    com.google.crypto.tink.c.b bVar = com.google.crypto.tink.c.b.f21130c;
                    com.google.crypto.tink.c.b bVar2 = dVar.f21140c;
                    if (bVar2 == bVar) {
                        aVar = W6.J.a.f9010b;
                    } else {
                        if (bVar2 != com.google.crypto.tink.c.b.f21132e) {
                            throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(bVar2)));
                        }
                        aVar = W6.J.a.f9011c;
                    }
                    return W6.J.b(aVar, gM.J().K());
                } catch (A e12) {
                    throw new GeneralSecurityException("Parsing XAesGcmParameters failed: ", e12);
                }
        }
    }
}
