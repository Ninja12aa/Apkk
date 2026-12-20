package Dc;

import F.t;
import G7.c;
import J5.C0704d;
import S5.p6;
import U4.k;
import V6.p;
import W6.C1252e;
import W6.C1256i;
import W6.C1260m;
import W6.E;
import W6.F;
import W6.H;
import W6.J;
import W6.K;
import W6.L;
import W6.n;
import W6.q;
import W6.r;
import X6.e;
import X6.f;
import X6.g;
import X6.h;
import X6.v;
import android.view.View;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.shaded.protobuf.A;
import com.google.crypto.tink.shaded.protobuf.AbstractC2416i;
import com.google.crypto.tink.shaded.protobuf.C2424q;
import com.google.firebase.datatransport.TransportRegistrar;
import com.huawei.hms.api.ConnectionResult;
import dagger.internal.b;
import io.flutter.Build;
import io.flutter.util.ViewUtils;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.List;
import javax.crypto.Cipher;
import p055d7.AbstractC2685g;
import p055d7.AbstractC2687i;
import p055d7.B;
import p055d7.C;
import p055d7.m;
import p055d7.o;
import p055d7.x;
import p055d7.y;
import p055d7.z;
import p134i7.C2858d;
import p134i7.C2860f;
import p134i7.C2862h;
import p134i7.C2864j;
import p134i7.D;
import p134i7.G;
import p134i7.I;
import p134i7.l;
import p134i7.s;
import p134i7.u;
import p134i7.w;
import p174kotlin.Pair;
import p261q7.d;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements ViewUtils.ViewVisitor, d, com.google.crypto.tink.a.c.InterfaceC0246a, C.a, x.a, z.a, AbstractC2685g.a, k, AbstractC2687i.a, e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1296a;

    public /* synthetic */ a(int i10) {
        this.f1296a = i10;
    }

    public /* synthetic */ a(com.google.crypto.tink.a aVar, m mVar) {
        this.f1296a = 12;
    }

    public static int h(int i10, int i11, List list) {
        return (list.hashCode() + i10) * i11;
    }

    public static dagger.internal.d i(t tVar, int i10) {
        return b.a(new t.a(tVar, i10));
    }

    public static String j(char c10, String str, String str2) {
        return str + str2 + c10;
    }

    public static String k(int i10, String str) {
        return str + i10;
    }

    public static String l(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String m(StringBuilder sb2, String str, String str2, String str3) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        return sb2.toString();
    }

    public static void n(C0704d c0704d, c.b bVar) {
        bVar.b(c0704d.a());
        bVar.a();
    }

    public static void o(p6 p6Var) {
        p6Var.e().g();
        p6Var.m0();
    }

    public static void p(String str, String str2, ArrayList arrayList) {
        arrayList.add(new Pair(str, str2));
    }

    public static void q(StringBuilder sb2, String str, String str2, String str3, String str4) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
    }

    public static void r(Throwable th, StringBuilder sb2, Throwable th2) {
        sb2.append(th.getMessage());
        S9.a.i(sb2.toString(), th2);
    }

    @Override // p055d7.AbstractC2685g.a
    public V6.e a(com.google.crypto.tink.c cVar, p pVar) throws GeneralSecurityException {
        J.a aVar;
        switch (this.f1296a) {
            case 16:
                y yVar = F.f8988a;
                if (!cVar.f21118a.equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseKey");
                }
                try {
                    p134i7.C cM = p134i7.C.M(C2424q.a(), cVar.f21119b);
                    if (cM.K() != 0) {
                        throw new GeneralSecurityException("KmsEnvelopeAeadKeys are only accepted with version 0, got ".concat(String.valueOf(cM)));
                    }
                    D dJ = cM.J();
                    com.google.crypto.tink.c.b bVar = cVar.f21121d;
                    com.google.crypto.tink.c.b bVar2 = com.google.crypto.tink.c.b.f21130c;
                    if (bVar != bVar2 && bVar != (bVar2 = com.google.crypto.tink.c.b.f21132e)) {
                        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(bVar)));
                    }
                    return W6.D.e(F.a(dJ, bVar2), cVar.f21122e);
                } catch (A e10) {
                    throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKey failed: ", e10);
                }
            case Build.API_LEVELS.API_22 /* 22 */:
                y yVar2 = X6.d.f9542a;
                if (!cVar.f21118a.equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesGcmProtoSerialization.parseKey");
                }
                try {
                    l lVarM = l.M(C2424q.a(), cVar.f21119b);
                    if (lVarM.K() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    q.a aVarB = q.b();
                    aVarB.c(lVarM.J().size());
                    aVarB.b();
                    aVarB.d();
                    aVarB.f9108d = X6.d.b(cVar.f21121d);
                    q qVarA = aVarB.a();
                    n.a aVar2 = new n.a(0);
                    aVar2.f9092a = qVarA;
                    byte[] bArrP = lVarM.J().p();
                    p.a(pVar);
                    aVar2.f9093b = p166k7.b.a(bArrP, pVar);
                    aVar2.f9094c = cVar.f21122e;
                    return aVar2.a();
                } catch (A unused) {
                    throw new GeneralSecurityException("Parsing AesGcmKey failed");
                }
            default:
                y yVar3 = v.f9587a;
                if (!cVar.f21118a.equals("type.googleapis.com/google.crypto.tink.XAesGcmKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to XAesGcmProtoSerialization.parseKey");
                }
                try {
                    p134i7.F fO = p134i7.F.O(C2424q.a(), cVar.f21119b);
                    if (fO.M() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    if (fO.K().size() != 32) {
                        throw new GeneralSecurityException("Only 32 byte key size is accepted");
                    }
                    com.google.crypto.tink.c.b bVar3 = cVar.f21121d;
                    if (bVar3 == com.google.crypto.tink.c.b.f21130c) {
                        aVar = J.a.f9010b;
                    } else {
                        if (bVar3 != com.google.crypto.tink.c.b.f21132e) {
                            throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(bVar3)));
                        }
                        aVar = J.a.f9011c;
                    }
                    J jB = J.b(aVar, fO.L().K());
                    byte[] bArrP2 = fO.K().p();
                    p.a(pVar);
                    return H.e(jB, p166k7.b.a(bArrP2, pVar), cVar.f21122e);
                } catch (A unused2) {
                    throw new GeneralSecurityException("Parsing XAesGcmKey failed");
                }
        }
    }

    @Override // p055d7.AbstractC2687i.a
    public com.google.crypto.tink.c b(V6.e eVar, p pVar) throws GeneralSecurityException {
        switch (this.f1296a) {
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                C1252e c1252e = (C1252e) eVar;
                y yVar = X6.a.f9532a;
                C2858d.b bVarN = C2858d.N();
                C2860f.b bVarO = C2860f.O();
                C2862h.b bVarL = C2862h.L();
                int i10 = c1252e.f9028a.f9045c;
                bVarL.r();
                C2862h.H((C2862h) bVarL.f21196b, i10);
                C2862h c2862hO = bVarL.b();
                bVarO.r();
                C2860f.I((C2860f) bVarO.f21196b, c2862hO);
                p.a(pVar);
                byte[] bArrC = c1252e.f9029b.c(pVar);
                AbstractC2416i.h hVarD = AbstractC2416i.d(0, bArrC.length, bArrC);
                bVarO.r();
                C2860f.H((C2860f) bVarO.f21196b, hVarD);
                C2860f c2860fO = bVarO.b();
                bVarN.r();
                C2858d.H((C2858d) bVarN.f21196b, c2860fO);
                u.b bVarO2 = u.O();
                C1256i c1256i = c1252e.f9028a;
                w wVarA = X6.a.a(c1256i);
                bVarO2.r();
                u.I((u) bVarO2.f21196b, wVarA);
                byte[] bArrC2 = c1252e.f9030c.c(pVar);
                AbstractC2416i.h hVarD2 = AbstractC2416i.d(0, bArrC2.length, bArrC2);
                bVarO2.r();
                u.H((u) bVarO2.f21196b, hVarD2);
                u uVarO = bVarO2.b();
                bVarN.r();
                C2858d.I((C2858d) bVarN.f21196b, uVarO);
                return com.google.crypto.tink.c.a("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", bVarN.b().h(), com.google.crypto.tink.c.a.f21124c, X6.a.c(c1256i.f9047e), c1252e.f9032e);
            case Build.API_LEVELS.API_23 /* 23 */:
                r rVar = (r) eVar;
                y yVar2 = f.f9554a;
                i7.n.b bVarL2 = p134i7.n.L();
                p166k7.b bVar = rVar.f9114b;
                p.a(pVar);
                byte[] bArrC3 = bVar.c(pVar);
                AbstractC2416i.h hVarD3 = AbstractC2416i.d(0, bArrC3.length, bArrC3);
                bVarL2.r();
                p134i7.n.H((p134i7.n) bVarL2.f21196b, hVarD3);
                return com.google.crypto.tink.c.a("type.googleapis.com/google.crypto.tink.AesGcmSivKey", bVarL2.b().h(), com.google.crypto.tink.c.a.f21124c, f.a(rVar.f9113a.f9125b), rVar.f9116d);
            default:
                K k10 = (K) eVar;
                y yVar3 = X6.x.f9595a;
                I.b bVarL3 = I.L();
                p166k7.b bVar2 = k10.f9014b;
                p.a(pVar);
                byte[] bArrC4 = bVar2.c(pVar);
                AbstractC2416i.h hVarD4 = AbstractC2416i.d(0, bArrC4.length, bArrC4);
                bVarL3.r();
                I.H((I) bVarL3.f21196b, hVarD4);
                return com.google.crypto.tink.c.a("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", bVarL3.b().h(), com.google.crypto.tink.c.a.f21124c, X6.x.a(k10.f9013a.f9021a), k10.f9016d);
        }
    }

    @Override // com.google.crypto.tink.a.c.InterfaceC0246a
    public void c(com.google.crypto.tink.a.c cVar) {
        p055d7.n nVar = p055d7.r.f26547b.f26549a.get();
        if (nVar == null) {
            nVar = p055d7.r.f26548c;
        }
        o.a aVarA = nVar.a();
        int i10 = cVar.f21113d;
        aVarA.getClass();
    }

    @Override // p261q7.d
    public Object create(p261q7.b bVar) {
        return TransportRegistrar.lambda$getComponents$1((p261q7.t) bVar);
    }

    @Override // d7.z.a
    public com.google.crypto.tink.d d(V6.m mVar) {
        switch (this.f1296a) {
            case 15:
                E e10 = (E) mVar;
                y yVar = F.f8988a;
                return com.google.crypto.tink.d.a(F.b(e10).h(), "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", F.c(e10.f8970a));
            case 21:
                q qVar = (q) mVar;
                X6.d.c(qVar);
                com.google.crypto.tink.c.b bVarA = X6.d.a(qVar.f9104d);
                i7.m.b bVarL = p134i7.m.L();
                bVarL.r();
                p134i7.m.H((p134i7.m) bVarL.f21196b, qVar.f9101a);
                return com.google.crypto.tink.d.a(bVarL.b().h(), "type.googleapis.com/google.crypto.tink.AesGcmKey", bVarA);
            default:
                J j10 = (J) mVar;
                y yVar2 = v.f9587a;
                com.google.crypto.tink.c.b bVarA2 = v.a(j10.f9008a);
                G.b bVarL2 = G.L();
                i7.H.b bVarL3 = p134i7.H.L();
                bVarL3.r();
                p134i7.H.H((p134i7.H) bVarL3.f21196b, j10.f9009b);
                p134i7.H hO = bVarL3.b();
                bVarL2.r();
                G.H((G) bVarL2.f21196b, hO);
                return com.google.crypto.tink.d.a(bVarL2.b().h(), "type.googleapis.com/google.crypto.tink.XAesGcmKey", bVarA2);
        }
    }

    @Override // U4.k
    public void e(Exception exc) {
    }

    @Override // d7.C.a
    public Object f(V6.e eVar) {
        switch (this.f1296a) {
            case 13:
                Y6.a.C0137a c0137a = Y6.a.f9906b;
                return e.c((r) eVar, new a(28));
            default:
                K k10 = (K) eVar;
                B b10 = L.f9017a;
                TinkFipsUtil.AlgorithmFipsCompatibility algorithmFipsCompatibility = X6.w.f9591d;
                try {
                    g.d();
                    return X6.w.c(k10);
                } catch (GeneralSecurityException unused) {
                    return p150j7.q.c(k10);
                }
        }
    }

    @Override // d7.x.a
    public V6.m g(com.google.crypto.tink.d dVar) throws GeneralSecurityException {
        W6.B.a aVar;
        switch (this.f1296a) {
            case 14:
                y yVar = W6.C.f8963a;
                String str = dVar.f21139b;
                if (!str.equals("type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseParameters: " + str);
                }
                try {
                    String strK = p134i7.B.M(C2424q.a(), dVar.f21138a).K();
                    com.google.crypto.tink.c.b bVar = com.google.crypto.tink.c.b.f21130c;
                    com.google.crypto.tink.c.b bVar2 = dVar.f21140c;
                    if (bVar2 == bVar) {
                        aVar = W6.B.a.f8960b;
                    } else {
                        if (bVar2 != com.google.crypto.tink.c.b.f21132e) {
                            throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(bVar2)));
                        }
                        aVar = W6.B.a.f8961c;
                    }
                    return W6.B.b(strK, aVar);
                } catch (A e10) {
                    throw new GeneralSecurityException("Parsing KmsAeadKeyFormat failed: ", e10);
                }
            case 20:
                y yVar2 = X6.b.f9537a;
                String str2 = dVar.f21139b;
                if (!str2.equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesEaxProtoSerialization.parseParameters: " + str2);
                }
                try {
                    C2864j c2864jN = C2864j.N(C2424q.a(), dVar.f21138a);
                    C1260m.a aVarB = C1260m.b();
                    aVarB.c(c2864jN.K());
                    aVarB.b(c2864jN.L().K());
                    aVarB.d();
                    aVarB.f9083d = X6.b.c(dVar.f21140c);
                    return aVarB.a();
                } catch (A e11) {
                    throw new GeneralSecurityException("Parsing AesEaxParameters failed: ", e11);
                }
            default:
                y yVar3 = h.f9565a;
                String str3 = dVar.f21139b;
                if (!str3.equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
                    throw new IllegalArgumentException("Wrong type URL in call to ChaCha20Poly1305ProtoSerialization.parseParameters: " + str3);
                }
                try {
                    s.J(C2424q.a(), dVar.f21138a);
                    return W6.w.b(h.b(dVar.f21140c));
                } catch (A e12) {
                    throw new GeneralSecurityException("Parsing ChaCha20Poly1305Parameters failed: ", e12);
                }
        }
    }

    @Override // X6.e.a
    public Cipher get() {
        return Y6.a.c();
    }

    @Override // io.flutter.util.ViewUtils.ViewVisitor
    public boolean run(View view) {
        return view.hasFocus();
    }
}
