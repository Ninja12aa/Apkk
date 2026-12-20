package kd;

import java.util.HashMap;
import java.util.Map;
import nc.n;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import vc.f;
import vc.h;
import vc.i;

/* loaded from: classes3.dex */
abstract class e {

    /* renamed from: a, reason: collision with root package name */
    static final tc.a f30314a;

    /* renamed from: b, reason: collision with root package name */
    static final tc.a f30315b;

    /* renamed from: c, reason: collision with root package name */
    static final tc.a f30316c;

    /* renamed from: d, reason: collision with root package name */
    static final tc.a f30317d;

    /* renamed from: e, reason: collision with root package name */
    static final tc.a f30318e;

    /* renamed from: f, reason: collision with root package name */
    static final tc.a f30319f;

    /* renamed from: g, reason: collision with root package name */
    static final tc.a f30320g;

    /* renamed from: h, reason: collision with root package name */
    static final tc.a f30321h;

    /* renamed from: i, reason: collision with root package name */
    static final Map f30322i;

    static {
        n nVar = cd.e.X;
        f30314a = new tc.a(nVar);
        n nVar2 = cd.e.Y;
        f30315b = new tc.a(nVar2);
        f30316c = new tc.a(qc.a.f33138j);
        f30317d = new tc.a(qc.a.f33134h);
        f30318e = new tc.a(qc.a.f33124c);
        f30319f = new tc.a(qc.a.f33128e);
        f30320g = new tc.a(qc.a.f33144m);
        f30321h = new tc.a(qc.a.f33146n);
        HashMap hashMap = new HashMap();
        f30322i = hashMap;
        hashMap.put(nVar, xd.d.a(5));
        hashMap.put(nVar2, xd.d.a(6));
    }

    static uc.a a(n nVar) {
        if (nVar.x(qc.a.f33124c)) {
            return new f();
        }
        if (nVar.x(qc.a.f33128e)) {
            return new h();
        }
        if (nVar.x(qc.a.f33144m)) {
            return new i(128);
        }
        if (nVar.x(qc.a.f33146n)) {
            return new i(256);
        }
        throw new IllegalArgumentException("unrecognized digest OID: " + nVar);
    }

    static tc.a b(int i10) {
        if (i10 == 5) {
            return f30314a;
        }
        if (i10 == 6) {
            return f30315b;
        }
        throw new IllegalArgumentException("unknown security category: " + i10);
    }

    static int c(tc.a aVar) {
        return ((Integer) f30322i.get(aVar.u())).intValue();
    }

    static tc.a d(String str) {
        if (str.equals(MessageDigestAlgorithms.SHA3_256)) {
            return f30316c;
        }
        if (str.equals("SHA-512/256")) {
            return f30317d;
        }
        throw new IllegalArgumentException("unknown tree digest: " + str);
    }

    static String e(cd.h hVar) {
        tc.a v10 = hVar.v();
        if (v10.u().x(f30316c.u())) {
            return MessageDigestAlgorithms.SHA3_256;
        }
        if (v10.u().x(f30317d.u())) {
            return "SHA-512/256";
        }
        throw new IllegalArgumentException("unknown tree digest: " + v10.u());
    }

    static tc.a f(String str) {
        if (str.equals(MessageDigestAlgorithms.SHA_256)) {
            return f30318e;
        }
        if (str.equals(MessageDigestAlgorithms.SHA_512)) {
            return f30319f;
        }
        if (str.equals("SHAKE128")) {
            return f30320g;
        }
        if (str.equals("SHAKE256")) {
            return f30321h;
        }
        throw new IllegalArgumentException("unknown tree digest: " + str);
    }
}
