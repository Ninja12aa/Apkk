package W6;

import com.google.crypto.tink.config.internal.TinkFipsUtil;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import p055d7.C2683e;
import p055d7.C2688j;

/* JADX INFO: renamed from: W6.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AeadConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1248a {
    static {
        int i10 = p134i7.E.CONFIG_NAME_FIELD_NUMBER;
        try {
            a();
        } catch (GeneralSecurityException e10) {
            throw new ExceptionInInitializerError(e10);
        }
    }

    private C1248a() {
    }

    public static void a() throws GeneralSecurityException {
        C1251d c1251d = C1251d.f9026a;
        p055d7.t tVar = p055d7.t.f26552b;
        tVar.c(C1251d.f9026a);
        tVar.b(C1251d.f9027b);
        p071e7.i.a();
        TinkFipsUtil.AlgorithmFipsCompatibility algorithmFipsCompatibility = C1255h.f9042e;
        if (!algorithmFipsCompatibility.isCompatible()) {
            throw new GeneralSecurityException("Can not use AES-CTR-HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        p055d7.y yVar = X6.a.f9532a;
        p055d7.u uVar = p055d7.u.f26554b;
        uVar.f(X6.a.f9532a);
        uVar.e(X6.a.f9533b);
        uVar.d(X6.a.f9534c);
        uVar.c(X6.a.f9535d);
        tVar.b(C1255h.f9038a);
        p055d7.s sVar = p055d7.s.f26550b;
        HashMap map = new HashMap();
        map.put("AES128_CTR_HMAC_SHA256", G.f8996e);
        C1256i.a aVarB = C1256i.b();
        aVarB.b(16);
        aVarB.c(32);
        aVarB.e(16);
        aVarB.d(16);
        C1256i.b bVar = C1256i.b.f9057d;
        aVarB.f9053e = bVar;
        C1256i.c cVar = C1256i.c.f9063d;
        aVarB.f9054f = cVar;
        map.put("AES128_CTR_HMAC_SHA256_RAW", aVarB.a());
        map.put("AES256_CTR_HMAC_SHA256", G.f8997f);
        C1256i.a aVarB2 = C1256i.b();
        aVarB2.b(32);
        aVarB2.c(32);
        aVarB2.e(32);
        aVarB2.d(16);
        aVarB2.f9053e = bVar;
        aVarB2.f9054f = cVar;
        map.put("AES256_CTR_HMAC_SHA256_RAW", aVarB2.a());
        sVar.b(Collections.unmodifiableMap(map));
        p055d7.q qVar = p055d7.q.f26545b;
        qVar.a(C1255h.f9040c, C1256i.class);
        p055d7.p pVar = p055d7.p.f26543b;
        pVar.a(C1255h.f9041d, C1256i.class);
        C2683e c2683e = C2683e.f26525d;
        c2683e.e(C1255h.f9039b, algorithmFipsCompatibility);
        TinkFipsUtil.AlgorithmFipsCompatibility algorithmFipsCompatibility2 = p.f9100e;
        if (!algorithmFipsCompatibility2.isCompatible()) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        uVar.f(X6.d.f9542a);
        uVar.e(X6.d.f9543b);
        uVar.d(X6.d.f9544c);
        uVar.c(X6.d.f9545d);
        tVar.b(p.f9096a);
        HashMap map2 = new HashMap();
        map2.put("AES128_GCM", G.f8992a);
        q.a aVarB3 = q.b();
        aVarB3.b();
        aVarB3.c(16);
        aVarB3.d();
        q.b bVar2 = q.b.f9111d;
        aVarB3.f9108d = bVar2;
        map2.put("AES128_GCM_RAW", aVarB3.a());
        map2.put("AES256_GCM", G.f8993b);
        q.a aVarB4 = q.b();
        aVarB4.b();
        aVarB4.c(32);
        aVarB4.d();
        aVarB4.f9108d = bVar2;
        map2.put("AES256_GCM_RAW", aVarB4.a());
        sVar.b(Collections.unmodifiableMap(map2));
        qVar.a(p.f9098c, q.class);
        pVar.a(p.f9099d, q.class);
        c2683e.e(p.f9097b, algorithmFipsCompatibility2);
        if (TinkFipsUtil.f21137b.get()) {
            return;
        }
        p055d7.B b10 = C1259l.f9073a;
        TinkFipsUtil.AlgorithmFipsCompatibility algorithmFipsCompatibility3 = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS;
        if (!algorithmFipsCompatibility3.isCompatible()) {
            throw new GeneralSecurityException("Registering AES EAX is not supported in FIPS mode");
        }
        uVar.f(X6.b.f9537a);
        uVar.e(X6.b.f9538b);
        uVar.d(X6.b.f9539c);
        uVar.c(X6.b.f9540d);
        tVar.b(C1259l.f9073a);
        HashMap map3 = new HashMap();
        map3.put("AES128_EAX", G.f8994c);
        C1260m.a aVarB5 = C1260m.b();
        aVarB5.b(16);
        aVarB5.c(16);
        aVarB5.d();
        C1260m.b bVar3 = C1260m.b.f9086d;
        aVarB5.f9083d = bVar3;
        map3.put("AES128_EAX_RAW", aVarB5.a());
        map3.put("AES256_EAX", G.f8995d);
        C1260m.a aVarB6 = C1260m.b();
        aVarB6.b(16);
        aVarB6.c(32);
        aVarB6.d();
        aVarB6.f9083d = bVar3;
        map3.put("AES256_EAX_RAW", aVarB6.a());
        sVar.b(Collections.unmodifiableMap(map3));
        pVar.a(C1259l.f9075c, C1260m.class);
        c2683e.d(C1259l.f9074b);
        p055d7.B b11 = s.f9120a;
        if (!algorithmFipsCompatibility3.isCompatible()) {
            throw new GeneralSecurityException("Registering AES GCM SIV is not supported in FIPS mode");
        }
        uVar.f(X6.f.f9554a);
        uVar.e(X6.f.f9555b);
        uVar.d(X6.f.f9556c);
        uVar.c(X6.f.f9557d);
        HashMap map4 = new HashMap();
        t.a aVarB7 = t.b();
        aVarB7.b(16);
        t.b bVar4 = t.b.f9128b;
        aVarB7.f9127b = bVar4;
        map4.put("AES128_GCM_SIV", aVarB7.a());
        t.a aVarB8 = t.b();
        aVarB8.b(16);
        t.b bVar5 = t.b.f9130d;
        aVarB8.f9127b = bVar5;
        map4.put("AES128_GCM_SIV_RAW", aVarB8.a());
        t.a aVarB9 = t.b();
        aVarB9.b(32);
        aVarB9.f9127b = bVar4;
        map4.put("AES256_GCM_SIV", aVarB9.a());
        t.a aVarB10 = t.b();
        aVarB10.b(32);
        aVarB10.f9127b = bVar5;
        map4.put("AES256_GCM_SIV_RAW", aVarB10.a());
        sVar.b(Collections.unmodifiableMap(map4));
        qVar.a(s.f9122c, t.class);
        pVar.a(s.f9121b, t.class);
        tVar.b(s.f9120a);
        c2683e.d(s.f9123d);
        p055d7.B b12 = v.f9136a;
        if (!algorithmFipsCompatibility3.isCompatible()) {
            throw new GeneralSecurityException("Registering ChaCha20Poly1305 is not supported in FIPS mode");
        }
        uVar.f(X6.h.f9565a);
        uVar.e(X6.h.f9566b);
        uVar.d(X6.h.f9567c);
        uVar.c(X6.h.f9568d);
        p055d7.t tVar2 = p055d7.t.f26552b;
        tVar2.b(v.f9136a);
        pVar.a(v.f9137b, w.class);
        HashMap map5 = new HashMap();
        map5.put("CHACHA20_POLY1305", w.b(w.a.f9140b));
        map5.put("CHACHA20_POLY1305_RAW", w.b(w.a.f9142d));
        sVar.b(Collections.unmodifiableMap(map5));
        c2683e.d(v.f9138c);
        p055d7.B b13 = x.f9144a;
        if (!algorithmFipsCompatibility3.isCompatible()) {
            throw new GeneralSecurityException("Registering KMS AEAD is not supported in FIPS mode");
        }
        uVar.f(C.f8963a);
        uVar.e(C.f8964b);
        uVar.d(C.f8965c);
        uVar.c(C.f8966d);
        tVar2.b(x.f9144a);
        pVar.a(x.f9146c, B.class);
        c2683e.d(x.f9145b);
        C2688j c2688j = z.f9152a;
        if (!algorithmFipsCompatibility3.isCompatible()) {
            throw new GeneralSecurityException("Registering KMS Envelope AEAD is not supported in FIPS mode");
        }
        uVar.f(F.f8988a);
        uVar.e(F.f8989b);
        uVar.d(F.f8990c);
        uVar.c(F.f8991d);
        pVar.a(z.f9153b, E.class);
        tVar2.b(z.f9154c);
        c2683e.d(z.f9152a);
        p055d7.B b14 = L.f9017a;
        if (!algorithmFipsCompatibility3.isCompatible()) {
            throw new GeneralSecurityException("Registering XChaCha20Poly1305 is not supported in FIPS mode");
        }
        uVar.f(X6.x.f9595a);
        uVar.e(X6.x.f9596b);
        uVar.d(X6.x.f9597c);
        uVar.c(X6.x.f9598d);
        tVar2.b(L.f9017a);
        HashMap map6 = new HashMap();
        map6.put("XCHACHA20_POLY1305", M.b(M.a.f9022b));
        map6.put("XCHACHA20_POLY1305_RAW", M.b(M.a.f9024d));
        sVar.b(Collections.unmodifiableMap(map6));
        pVar.a(L.f9020d, M.class);
        qVar.a(L.f9019c, M.class);
        c2683e.d(L.f9018b);
        C1254g c1254g = I.f9006a;
        uVar.f(X6.v.f9587a);
        uVar.e(X6.v.f9588b);
        uVar.d(X6.v.f9589c);
        uVar.c(X6.v.f9590d);
        HashMap map7 = new HashMap();
        map7.put("XAES_256_GCM_192_BIT_NONCE", G.f8998g);
        map7.put("XAES_256_GCM_192_BIT_NONCE_NO_PREFIX", G.f8999h);
        map7.put("XAES_256_GCM_160_BIT_NONCE_NO_PREFIX", G.f9000i);
        map7.put("X_AES_GCM_8_BYTE_SALT_NO_PREFIX", G.f9001j);
        sVar.b(Collections.unmodifiableMap(map7));
        tVar2.b(I.f9007b);
        pVar.a(I.f9006a, J.class);
    }
}
