package ud;

import nc.n;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes3.dex */
abstract class e {
    static n a(String str) {
        if (str.equals(MessageDigestAlgorithms.SHA_256)) {
            return qc.a.f33124c;
        }
        if (str.equals(MessageDigestAlgorithms.SHA_512)) {
            return qc.a.f33128e;
        }
        if (str.equals("SHAKE128")) {
            return qc.a.f33144m;
        }
        if (str.equals("SHAKE256")) {
            return qc.a.f33146n;
        }
        throw new IllegalArgumentException("unrecognized digest: " + str);
    }
}
