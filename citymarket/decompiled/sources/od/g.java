package od;

import nc.u0;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes3.dex */
abstract class g {
    static tc.a a(String str) {
        if (str.equals(MessageDigestAlgorithms.SHA_1)) {
            return new tc.a(rc.a.f33498i, u0.f32026a);
        }
        if (str.equals(MessageDigestAlgorithms.SHA_224)) {
            return new tc.a(qc.a.f33130f, u0.f32026a);
        }
        if (str.equals(MessageDigestAlgorithms.SHA_256)) {
            return new tc.a(qc.a.f33124c, u0.f32026a);
        }
        if (str.equals(MessageDigestAlgorithms.SHA_384)) {
            return new tc.a(qc.a.f33126d, u0.f32026a);
        }
        if (str.equals(MessageDigestAlgorithms.SHA_512)) {
            return new tc.a(qc.a.f33128e, u0.f32026a);
        }
        throw new IllegalArgumentException("unrecognised digest algorithm: " + str);
    }

    static uc.a b(tc.a aVar) {
        if (aVar.u().x(rc.a.f33498i)) {
            return xc.a.a();
        }
        if (aVar.u().x(qc.a.f33130f)) {
            return xc.a.b();
        }
        if (aVar.u().x(qc.a.f33124c)) {
            return xc.a.c();
        }
        if (aVar.u().x(qc.a.f33126d)) {
            return xc.a.d();
        }
        if (aVar.u().x(qc.a.f33128e)) {
            return xc.a.e();
        }
        throw new IllegalArgumentException("unrecognised OID in digest algorithm identifier: " + aVar.u());
    }
}
