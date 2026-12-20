package W6;

import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.AbstractC2416i;
import com.google.crypto.tink.shaded.protobuf.C2424q;
import java.security.GeneralSecurityException;
import p055d7.C2684f;
import p055d7.C2686h;

/* JADX INFO: compiled from: LegacyKmsEnvelopeAeadProtoSerialization.java */
/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p055d7.y f8988a = p055d7.z.a(new Dc.a(15), E.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p055d7.w f8989b = new p055d7.w("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", new B.l(15));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C2686h f8990c = new C2686h(D.class, new E.z(12));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C2684f f8991d = new C2684f("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", new Dc.a(16));

    private F() {
    }

    public static E a(p134i7.D d10, com.google.crypto.tink.c.b bVar) throws GeneralSecurityException {
        E.b bVar2;
        E.c cVar;
        i7.x.b bVarP = p134i7.x.P();
        String strN = d10.L().N();
        bVarP.r();
        p134i7.x.I((p134i7.x) bVarP.f21196b, strN);
        AbstractC2416i abstractC2416iO = d10.L().O();
        bVarP.r();
        p134i7.x.J((p134i7.x) bVarP.f21196b, abstractC2416iO);
        OutputPrefixType outputPrefixType = OutputPrefixType.RAW;
        bVarP.r();
        p134i7.x.H((p134i7.x) bVarP.f21196b, outputPrefixType);
        V6.m mVarA = com.google.crypto.tink.e.a(bVarP.b().n());
        if (mVarA instanceof q) {
            bVar2 = E.b.f8978b;
        } else if (mVarA instanceof w) {
            bVar2 = E.b.f8980d;
        } else if (mVarA instanceof M) {
            bVar2 = E.b.f8979c;
        } else if (mVarA instanceof C1256i) {
            bVar2 = E.b.f8981e;
        } else if (mVarA instanceof C1260m) {
            bVar2 = E.b.f8982f;
        } else {
            if (!(mVarA instanceof t)) {
                throw new GeneralSecurityException("Unsupported DEK parameters when parsing ".concat(String.valueOf(mVarA)));
            }
            bVar2 = E.b.f8983g;
        }
        E.a aVar = new E.a(0);
        if (bVar.equals(com.google.crypto.tink.c.b.f21130c)) {
            cVar = E.c.f8985b;
        } else {
            if (!bVar.equals(com.google.crypto.tink.c.b.f21132e)) {
                throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(bVar)));
            }
            cVar = E.c.f8986c;
        }
        aVar.f8974a = cVar;
        String strM = d10.M();
        aVar.f8975b = strM;
        AbstractC1250c abstractC1250c = (AbstractC1250c) mVarA;
        aVar.f8977d = abstractC1250c;
        aVar.f8976c = bVar2;
        if (aVar.f8974a == null) {
            aVar.f8974a = E.c.f8986c;
        }
        if (strM == null) {
            throw new GeneralSecurityException("kekUri must be set");
        }
        if (bVar2 == null) {
            throw new GeneralSecurityException("dekParsingStrategy must be set");
        }
        if (abstractC1250c == null) {
            throw new GeneralSecurityException("dekParametersForNewKeys must be set");
        }
        if (abstractC1250c.a()) {
            throw new GeneralSecurityException("dekParametersForNewKeys must not have ID Requirements");
        }
        E.b bVar3 = aVar.f8976c;
        AbstractC1250c abstractC1250c2 = aVar.f8977d;
        if ((bVar3.equals(E.b.f8978b) && (abstractC1250c2 instanceof q)) || ((bVar3.equals(E.b.f8980d) && (abstractC1250c2 instanceof w)) || ((bVar3.equals(E.b.f8979c) && (abstractC1250c2 instanceof M)) || ((bVar3.equals(E.b.f8981e) && (abstractC1250c2 instanceof C1256i)) || ((bVar3.equals(E.b.f8982f) && (abstractC1250c2 instanceof C1260m)) || (bVar3.equals(E.b.f8983g) && (abstractC1250c2 instanceof t))))))) {
            return new E(aVar.f8974a, aVar.f8975b, aVar.f8976c, aVar.f8977d, 0);
        }
        throw new GeneralSecurityException(androidx.camera.camera2.pipe.internal.j.n("Cannot use parsing strategy ", aVar.f8976c.f8984a, " when new keys are picked according to ", String.valueOf(aVar.f8977d), "."));
    }

    public static p134i7.D b(E e10) {
        try {
            p134i7.x xVarS = p134i7.x.S(com.google.crypto.tink.e.b(e10.f8973d), C2424q.a());
            i7.D.b bVarN = p134i7.D.N();
            String str = e10.f8971b;
            bVarN.r();
            p134i7.D.I((p134i7.D) bVarN.f21196b, str);
            bVarN.r();
            p134i7.D.H((p134i7.D) bVarN.f21196b, xVarS);
            return bVarN.b();
        } catch (com.google.crypto.tink.shaded.protobuf.A e11) {
            throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e11);
        }
    }

    public static com.google.crypto.tink.c.b c(E.c cVar) {
        if (E.c.f8985b.equals(cVar)) {
            return com.google.crypto.tink.c.b.f21130c;
        }
        if (E.c.f8986c.equals(cVar)) {
            return com.google.crypto.tink.c.b.f21132e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(cVar)));
    }
}
