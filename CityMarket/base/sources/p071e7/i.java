package p071e7;

import W6.o;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.proto.HashType;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import p055d7.C2681c;
import p055d7.C2683e;
import p055d7.p;
import p055d7.q;
import p055d7.s;
import p055d7.t;
import p055d7.u;
import p087f7.a;
import p087f7.f;
import p134i7.E;

/* JADX INFO: compiled from: MacConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class i {
    static {
        int i10 = E.CONFIG_NAME_FIELD_NUMBER;
        try {
            a();
        } catch (GeneralSecurityException e10) {
            throw new ExceptionInInitializerError(e10);
        }
    }

    private i() {
    }

    public static void a() {
        l lVar = l.f26808a;
        t tVar = t.f26552b;
        tVar.c(l.f26808a);
        tVar.b(l.f26809b);
        tVar.c(e.f26775a);
        TinkFipsUtil.AlgorithmFipsCompatibility algorithmFipsCompatibility = g.f26788f;
        if (!algorithmFipsCompatibility.isCompatible()) {
            throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        C2681c<HashType, h.b> c2681c = f.f27285a;
        u uVar = u.f26554b;
        uVar.f(f.f27286b);
        uVar.e(f.f27287c);
        uVar.d(f.f27288d);
        uVar.c(f.f27289e);
        tVar.b(g.f26783a);
        tVar.b(g.f26784b);
        s sVar = s.f26550b;
        HashMap map = new HashMap();
        map.put("HMAC_SHA256_128BITTAG", m.f26810a);
        h.a aVarB = h.b();
        aVarB.f26793a = 32;
        aVarB.f26794b = 16;
        h.c cVar = h.c.f26806e;
        aVarB.f26796d = cVar;
        h.b bVar = h.b.f26799d;
        aVarB.f26795c = bVar;
        map.put("HMAC_SHA256_128BITTAG_RAW", aVarB.a());
        h.a aVarB2 = h.b();
        aVarB2.f26793a = 32;
        aVarB2.f26794b = 32;
        h.c cVar2 = h.c.f26803b;
        aVarB2.f26796d = cVar2;
        aVarB2.f26795c = bVar;
        map.put("HMAC_SHA256_256BITTAG", aVarB2.a());
        h.a aVarB3 = h.b();
        aVarB3.f26793a = 32;
        aVarB3.f26794b = 32;
        aVarB3.f26796d = cVar;
        aVarB3.f26795c = bVar;
        map.put("HMAC_SHA256_256BITTAG_RAW", aVarB3.a());
        h.a aVarB4 = h.b();
        aVarB4.f26793a = 64;
        aVarB4.f26794b = 16;
        aVarB4.f26796d = cVar2;
        h.b bVar2 = h.b.f26801f;
        aVarB4.f26795c = bVar2;
        map.put("HMAC_SHA512_128BITTAG", aVarB4.a());
        h.a aVarB5 = h.b();
        aVarB5.f26793a = 64;
        aVarB5.f26794b = 16;
        aVarB5.f26796d = cVar;
        aVarB5.f26795c = bVar2;
        map.put("HMAC_SHA512_128BITTAG_RAW", aVarB5.a());
        h.a aVarB6 = h.b();
        aVarB6.f26793a = 64;
        aVarB6.f26794b = 32;
        aVarB6.f26796d = cVar2;
        aVarB6.f26795c = bVar2;
        map.put("HMAC_SHA512_256BITTAG", aVarB6.a());
        h.a aVarB7 = h.b();
        aVarB7.f26793a = 64;
        aVarB7.f26794b = 32;
        aVarB7.f26796d = cVar;
        aVarB7.f26795c = bVar2;
        map.put("HMAC_SHA512_256BITTAG_RAW", aVarB7.a());
        map.put("HMAC_SHA512_512BITTAG", m.f26811b);
        h.a aVarB8 = h.b();
        aVarB8.f26793a = 64;
        aVarB8.f26794b = 64;
        aVarB8.f26796d = cVar;
        aVarB8.f26795c = bVar2;
        map.put("HMAC_SHA512_512BITTAG_RAW", aVarB8.a());
        sVar.b(Collections.unmodifiableMap(map));
        p pVar = p.f26543b;
        pVar.a(g.f26787e, h.class);
        q.f26545b.a(g.f26786d, h.class);
        C2683e c2683e = C2683e.f26525d;
        c2683e.e(g.f26785c, algorithmFipsCompatibility);
        if (TinkFipsUtil.f21137b.get()) {
            return;
        }
        o oVar = b.f26760a;
        if (!TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS.isCompatible()) {
            throw new GeneralSecurityException("Registering AES CMAC is not supported in FIPS mode");
        }
        uVar.f(a.f27278a);
        uVar.e(a.f27279b);
        uVar.d(a.f27280c);
        uVar.c(a.f27281d);
        pVar.a(b.f26760a, c.class);
        tVar.b(b.f26761b);
        tVar.b(b.f26762c);
        HashMap map2 = new HashMap();
        c cVar3 = m.f26812c;
        map2.put("AES_CMAC", cVar3);
        map2.put("AES256_CMAC", cVar3);
        c.a aVarB9 = c.b();
        aVarB9.b(32);
        aVarB9.c(16);
        aVarB9.f26769c = c.b.f26773e;
        map2.put("AES256_CMAC_RAW", aVarB9.a());
        sVar.b(Collections.unmodifiableMap(map2));
        c2683e.d(b.f26763d);
    }
}
