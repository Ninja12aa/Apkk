package p007a7;

import com.google.crypto.tink.config.internal.TinkFipsUtil;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import p023b7.a;
import p055d7.B;
import p055d7.C2683e;
import p055d7.p;
import p055d7.q;
import p055d7.s;
import p055d7.t;
import p055d7.u;
import p055d7.y;
import p134i7.E;

/* JADX INFO: compiled from: DeterministicAeadConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    static {
        int i10 = E.CONFIG_NAME_FIELD_NUMBER;
        try {
            a();
        } catch (GeneralSecurityException e10) {
            throw new ExceptionInInitializerError(e10);
        }
    }

    private d() {
    }

    public static void a() throws GeneralSecurityException {
        g gVar = g.f10596a;
        t tVar = t.f26552b;
        tVar.c(g.f10596a);
        tVar.b(g.f10597b);
        if (TinkFipsUtil.f21137b.get()) {
            return;
        }
        B b10 = b.f10584a;
        if (!TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS.isCompatible()) {
            throw new GeneralSecurityException("Registering AES SIV is not supported in FIPS mode");
        }
        y yVar = a.f16285a;
        u uVar = u.f26554b;
        uVar.f(a.f16285a);
        uVar.e(a.f16286b);
        uVar.d(a.f16287c);
        uVar.c(a.f16288d);
        tVar.b(b.f10584a);
        s sVar = s.f26550b;
        HashMap map = new HashMap();
        map.put("AES256_SIV", h.f10598a);
        c.a aVar = new c.a(0);
        aVar.b(64);
        aVar.f10591b = c.b.f10594d;
        map.put("AES256_SIV_RAW", aVar.a());
        sVar.b(Collections.unmodifiableMap(map));
        q.f26545b.a(b.f10586c, c.class);
        p.f26543b.a(b.f10587d, c.class);
        C2683e.f26525d.d(b.f10585b);
    }
}
