package td;

import nc.d;
import tc.b;

/* loaded from: classes3.dex */
public abstract class a {
    public static byte[] a(tc.a aVar, d dVar) {
        try {
            return b(new b(aVar, dVar));
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] b(b bVar) {
        try {
            return bVar.t("DER");
        } catch (Exception unused) {
            return null;
        }
    }
}
