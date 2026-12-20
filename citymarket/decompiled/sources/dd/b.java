package dd;

import java.util.HashMap;
import java.util.Map;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes3.dex */
abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static Map f26432a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private static Map f26433b = new HashMap();

    static {
        Map map = f26432a;
        nc.n nVar = qc.a.f33124c;
        map.put(MessageDigestAlgorithms.SHA_256, nVar);
        Map map2 = f26432a;
        nc.n nVar2 = qc.a.f33128e;
        map2.put(MessageDigestAlgorithms.SHA_512, nVar2);
        Map map3 = f26432a;
        nc.n nVar3 = qc.a.f33144m;
        map3.put("SHAKE128", nVar3);
        Map map4 = f26432a;
        nc.n nVar4 = qc.a.f33146n;
        map4.put("SHAKE256", nVar4);
        f26433b.put(nVar, MessageDigestAlgorithms.SHA_256);
        f26433b.put(nVar2, MessageDigestAlgorithms.SHA_512);
        f26433b.put(nVar3, "SHAKE128");
        f26433b.put(nVar4, "SHAKE256");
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
}
