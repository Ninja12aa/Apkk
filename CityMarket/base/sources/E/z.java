package E;

import E0.C0586g;
import J5.C0704d;
import W6.C1252e;
import W6.C1256i;
import W6.C1257j;
import W6.C1260m;
import android.os.SystemClock;
import com.google.android.material.textfield.TextInputLayout;
import com.google.crypto.tink.shaded.protobuf.AbstractC2416i;
import com.google.crypto.tink.shaded.protobuf.C2424q;
import com.google.firebase.datatransport.TransportRegistrar;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import com.huawei.hms.api.ConnectionResult;
import java.security.GeneralSecurityException;
import java.util.Map;
import java.util.Set;
import p055d7.AbstractC2685g;
import p055d7.AbstractC2687i;
import p134i7.C2859e;
import p134i7.C2863i;
import p134i7.C2864j;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z implements C0586g.a, p261q7.d, TextInputLayout.e, R9.d, d7.C.a, d7.z.a, AbstractC2685g.a, AbstractC2687i.a, d7.x.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1457a;

    public /* synthetic */ z(int i10) {
        this.f1457a = i10;
    }

    public static int c(Map map, int i10, int i11) {
        return (map.hashCode() + i10) * i11;
    }

    public static long e(G.w wVar, long j10) {
        wVar.getClass();
        return SystemClock.elapsedRealtimeNanos() - j10;
    }

    public static G7.c.b h(C0704d c0704d, G7.c.b bVar, String str) {
        bVar.b(c0704d.a());
        bVar.a();
        return new G7.c.b(str);
    }

    public static G7.c i(com.google.firebase.encoders.proto.a aVar, G7.c.b bVar) {
        bVar.b(new com.google.firebase.encoders.proto.a.C0270a(aVar.f22133a, aVar.f22134b));
        return bVar.a();
    }

    public static String j(long j10, String str) {
        return str + j10;
    }

    public static StringBuilder k(int i10, String str, String str2) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(i10);
        sb2.append(str2);
        return sb2;
    }

    public static StringBuilder l(String str, int i10, String str2, String str3, int i11) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(i10);
        sb2.append(str2);
        sb2.append(i11);
        sb2.append(str3);
        return sb2;
    }

    @Override // p055d7.AbstractC2685g.a
    public V6.e a(com.google.crypto.tink.c cVar, V6.p pVar) throws GeneralSecurityException {
        W6.B.a aVar;
        switch (this.f1457a) {
            case 11:
                p055d7.y yVar = W6.C.f8963a;
                if (!cVar.f21118a.equals("type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseKey");
                }
                try {
                    p134i7.A aM = p134i7.A.M(C2424q.a(), cVar.f21119b);
                    if (aM.K() != 0) {
                        throw new GeneralSecurityException("KmsAeadKey are only accepted with version 0, got ".concat(String.valueOf(aM)));
                    }
                    String strK = aM.J().K();
                    com.google.crypto.tink.c.b bVar = cVar.f21121d;
                    if (bVar == com.google.crypto.tink.c.b.f21130c) {
                        aVar = W6.B.a.f8960b;
                    } else {
                        if (bVar != com.google.crypto.tink.c.b.f21132e) {
                            throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(bVar)));
                        }
                        aVar = W6.B.a.f8961c;
                    }
                    return W6.A.e(W6.B.b(strK, aVar), cVar.f21122e);
                } catch (com.google.crypto.tink.shaded.protobuf.A e10) {
                    throw new GeneralSecurityException("Parsing KmsAeadKey failed: ", e10);
                }
            case 18:
                p055d7.y yVar2 = X6.b.f9537a;
                if (!cVar.f21118a.equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesEaxProtoSerialization.parseKey");
                }
                try {
                    C2863i c2863iO = C2863i.O(C2424q.a(), cVar.f21119b);
                    if (c2863iO.M() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    C1260m.a aVarB = C1260m.b();
                    aVarB.c(c2863iO.K().size());
                    aVarB.b(c2863iO.L().K());
                    aVarB.d();
                    aVarB.f9083d = X6.b.c(cVar.f21121d);
                    C1260m c1260mA = aVarB.a();
                    C1257j.a aVar2 = new C1257j.a(0);
                    aVar2.f9069a = c1260mA;
                    byte[] bArrP = c2863iO.K().p();
                    V6.p.a(pVar);
                    aVar2.f9070b = p166k7.b.a(bArrP, pVar);
                    aVar2.f9071c = cVar.f21122e;
                    return aVar2.a();
                } catch (com.google.crypto.tink.shaded.protobuf.A unused) {
                    throw new GeneralSecurityException("Parsing AesEaxKey failed");
                }
            default:
                p055d7.y yVar3 = X6.h.f9565a;
                if (!cVar.f21118a.equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
                    throw new IllegalArgumentException("Wrong type URL in call to ChaCha20Poly1305ProtoSerialization.parseKey");
                }
                try {
                    p134i7.r rVarM = p134i7.r.M(C2424q.a(), cVar.f21119b);
                    if (rVarM.K() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    W6.w.a aVarB2 = X6.h.b(cVar.f21121d);
                    byte[] bArrP2 = rVarM.J().p();
                    V6.p.a(pVar);
                    return W6.u.e(aVarB2, p166k7.b.a(bArrP2, pVar), cVar.f21122e);
                } catch (com.google.crypto.tink.shaded.protobuf.A unused2) {
                    throw new GeneralSecurityException("Parsing ChaCha20Poly1305Key failed");
                }
        }
    }

    @Override // p055d7.AbstractC2687i.a
    public com.google.crypto.tink.c b(V6.e eVar, V6.p pVar) throws GeneralSecurityException {
        switch (this.f1457a) {
            case 12:
                W6.D d10 = (W6.D) eVar;
                p055d7.y yVar = W6.F.f8988a;
                i7.C.b bVarL = p134i7.C.L();
                p134i7.D dB = W6.F.b(d10.f8967a);
                bVarL.r();
                p134i7.C.H((p134i7.C) bVarL.f21196b, dB);
                return com.google.crypto.tink.c.a("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", bVarL.b().h(), com.google.crypto.tink.c.a.f21127f, W6.F.c(d10.f8967a.f8970a), d10.f8969c);
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                W6.n nVar = (W6.n) eVar;
                p055d7.y yVar2 = X6.d.f9542a;
                X6.d.c(nVar.f9088a);
                i7.l.b bVarL2 = p134i7.l.L();
                V6.p.a(pVar);
                byte[] bArrC = nVar.f9089b.c(pVar);
                AbstractC2416i.h hVarD = AbstractC2416i.d(0, bArrC.length, bArrC);
                bVarL2.r();
                p134i7.l.H((p134i7.l) bVarL2.f21196b, hVarD);
                return com.google.crypto.tink.c.a("type.googleapis.com/google.crypto.tink.AesGcmKey", bVarL2.b().h(), com.google.crypto.tink.c.a.f21124c, X6.d.a(nVar.f9088a.f9104d), nVar.f9091d);
            default:
                W6.H h10 = (W6.H) eVar;
                p055d7.y yVar3 = X6.v.f9587a;
                i7.F.b bVarN = p134i7.F.N();
                p166k7.b bVar = h10.f9003b;
                V6.p.a(pVar);
                byte[] bArrC2 = bVar.c(pVar);
                AbstractC2416i.h hVarD2 = AbstractC2416i.d(0, bArrC2.length, bArrC2);
                bVarN.r();
                p134i7.F.H((p134i7.F) bVarN.f21196b, hVarD2);
                i7.H.b bVarL3 = p134i7.H.L();
                W6.J j10 = h10.f9002a;
                int i10 = j10.f9009b;
                bVarL3.r();
                p134i7.H.H((p134i7.H) bVarL3.f21196b, i10);
                p134i7.H hO = bVarL3.b();
                bVarN.r();
                p134i7.F.I((p134i7.F) bVarN.f21196b, hO);
                return com.google.crypto.tink.c.a("type.googleapis.com/google.crypto.tink.XAesGcmKey", bVarN.b().h(), com.google.crypto.tink.c.a.f21124c, X6.v.a(j10.f9008a), h10.f9005d);
        }
    }

    @Override // p261q7.d
    public Object create(p261q7.b bVar) {
        switch (this.f1457a) {
            case 2:
                return TransportRegistrar.lambda$getComponents$0((p261q7.t) bVar);
            case 14:
                Set setE = ((p261q7.t) bVar).e(p261q7.s.a(W7.d.class));
                W7.c cVar = W7.c.f9159b;
                if (cVar == null) {
                    synchronized (W7.c.class) {
                        try {
                            cVar = W7.c.f9159b;
                            if (cVar == null) {
                                cVar = new W7.c();
                                W7.c.f9159b = cVar;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                return new W7.b(setE, cVar);
            default:
                return FirebaseSessionsRegistrar.getComponents$lambda$1((p261q7.t) bVar);
        }
    }

    @Override // d7.z.a
    public com.google.crypto.tink.d d(V6.m mVar) {
        switch (this.f1457a) {
            case 10:
                W6.B b10 = (W6.B) mVar;
                p055d7.y yVar = W6.C.f8963a;
                com.google.crypto.tink.c.b bVarA = W6.C.a(b10.f8959b);
                i7.B.b bVarL = p134i7.B.L();
                bVarL.r();
                p134i7.B.H((p134i7.B) bVarL.f21196b, b10.f8958a);
                return com.google.crypto.tink.d.a(bVarL.b().h(), "type.googleapis.com/google.crypto.tink.KmsAeadKey", bVarA);
            case 17:
                C1260m c1260m = (C1260m) mVar;
                p055d7.y yVar2 = X6.b.f9537a;
                com.google.crypto.tink.c.b bVarB = X6.b.b(c1260m.f9079d);
                C2864j.b bVarM = C2864j.M();
                p134i7.k kVarA = X6.b.a(c1260m);
                bVarM.r();
                C2864j.I((C2864j) bVarM.f21196b, kVarA);
                bVarM.r();
                C2864j.H((C2864j) bVarM.f21196b, c1260m.f9076a);
                return com.google.crypto.tink.d.a(bVarM.b().h(), "type.googleapis.com/google.crypto.tink.AesEaxKey", bVarB);
            default:
                p055d7.y yVar3 = X6.h.f9565a;
                return com.google.crypto.tink.d.a(p134i7.s.I().h(), "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", X6.h.a(((W6.w) mVar).f9139a));
        }
    }

    @Override // d7.C.a
    public Object f(V6.e eVar) {
        switch (this.f1457a) {
            case 7:
                return p150j7.h.c((C1252e) eVar);
            case 8:
                return p150j7.b.c((C1257j) eVar);
            case 9:
                W6.u uVar = (W6.u) eVar;
                p055d7.B b10 = W6.v.f9136a;
                try {
                    X6.g.d();
                    return X6.g.c(uVar);
                } catch (GeneralSecurityException unused) {
                    return p150j7.g.c(uVar);
                }
            case 10:
            case 11:
            case 12:
            default:
                p007a7.a aVar = (p007a7.a) eVar;
                p055d7.B b11 = p007a7.b.f10584a;
                p007a7.b.a(aVar.f10577a);
                return p150j7.d.c(aVar);
            case 13:
                return X6.u.c((W6.H) eVar);
        }
    }

    @Override // d7.x.a
    public V6.m g(com.google.crypto.tink.d dVar) throws GeneralSecurityException {
        switch (this.f1457a) {
            case 16:
                p055d7.y yVar = X6.a.f9532a;
                String str = dVar.f21139b;
                if (!str.equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseParameters: " + str);
                }
                try {
                    C2859e c2859eN = C2859e.N(C2424q.a(), dVar.f21138a);
                    if (c2859eN.L().N() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    C1256i.a aVarB = C1256i.b();
                    aVarB.b(c2859eN.K().L());
                    aVarB.c(c2859eN.L().L());
                    aVarB.d(c2859eN.K().M().K());
                    aVarB.e(c2859eN.L().M().M());
                    aVarB.f9053e = X6.a.b(c2859eN.L().M().L());
                    aVarB.f9054f = X6.a.d(dVar.f21140c);
                    return aVarB.a();
                } catch (com.google.crypto.tink.shaded.protobuf.A e10) {
                    throw new GeneralSecurityException("Parsing AesCtrHmacAeadParameters failed: ", e10);
                }
            case 20:
                p055d7.y yVar2 = X6.f.f9554a;
                String str2 = dVar.f21139b;
                if (!str2.equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesGcmSivProtoSerialization.parseParameters: " + str2);
                }
                try {
                    p134i7.o oVarM = p134i7.o.M(C2424q.a(), dVar.f21138a);
                    if (oVarM.K() != 0) {
                        throw new GeneralSecurityException("Only version 0 parameters are accepted");
                    }
                    W6.t.a aVarB2 = W6.t.b();
                    aVarB2.b(oVarM.J());
                    aVarB2.f9127b = X6.f.b(dVar.f21140c);
                    return aVarB2.a();
                } catch (com.google.crypto.tink.shaded.protobuf.A e11) {
                    throw new GeneralSecurityException("Parsing AesGcmSivParameters failed: ", e11);
                }
            default:
                p055d7.y yVar3 = X6.x.f9595a;
                String str3 = dVar.f21139b;
                if (!str3.equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
                    throw new IllegalArgumentException("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseParameters: " + str3);
                }
                try {
                    if (p134i7.J.K(C2424q.a(), dVar.f21138a).J() == 0) {
                        return W6.M.b(X6.x.b(dVar.f21140c));
                    }
                    throw new GeneralSecurityException("Only version 0 parameters are accepted");
                } catch (com.google.crypto.tink.shaded.protobuf.A e12) {
                    throw new GeneralSecurityException("Parsing XChaCha20Poly1305Parameters failed: ", e12);
                }
        }
    }
}
