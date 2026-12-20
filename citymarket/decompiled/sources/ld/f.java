package ld;

import java.util.HashMap;
import java.util.Map;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes3.dex */
abstract class f {

    /* renamed from: a, reason: collision with root package name */
    private static Map f30616a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private static Map f30617b = new HashMap();

    static {
        Map map = f30616a;
        nc.n nVar = qc.a.f33124c;
        map.put(MessageDigestAlgorithms.SHA_256, nVar);
        Map map2 = f30616a;
        nc.n nVar2 = qc.a.f33128e;
        map2.put(MessageDigestAlgorithms.SHA_512, nVar2);
        Map map3 = f30616a;
        nc.n nVar3 = qc.a.f33144m;
        map3.put("SHAKE128", nVar3);
        Map map4 = f30616a;
        nc.n nVar4 = qc.a.f33146n;
        map4.put("SHAKE256", nVar4);
        f30617b.put(nVar, MessageDigestAlgorithms.SHA_256);
        f30617b.put(nVar2, MessageDigestAlgorithms.SHA_512);
        f30617b.put(nVar3, "SHAKE128");
        f30617b.put(nVar4, "SHAKE256");
    }

    static uc.a a(nc.n nVar) {
        if (nVar.x(qc.a.f33124c)) {
            return new vc.f();
        }
        if (nVar.x(qc.a.f33128e)) {
            return new vc.h();
        }
        if (nVar.x(qc.a.f33144m)) {
            return new vc.i(128);
        }
        if (nVar.x(qc.a.f33146n)) {
            return new vc.i(256);
        }
        throw new IllegalArgumentException("unrecognized digest OID: " + nVar);
    }

    static String b(nc.n nVar) {
        String str = (String) f30617b.get(nVar);
        if (str != null) {
            return str;
        }
        throw new IllegalArgumentException("unrecognized digest oid: " + nVar);
    }

    static nc.n c(String str) {
        nc.n nVar = (nc.n) f30616a.get(str);
        if (nVar != null) {
            return nVar;
        }
        throw new IllegalArgumentException("unrecognized digest name: " + str);
    }
}
