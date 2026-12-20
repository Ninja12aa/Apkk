package s2;

import i4.k;
import j4.b;
import java.io.InputStream;
import u3.g0;

/* loaded from: classes.dex */
public class a implements k {
    @Override // i4.k
    public b a(InputStream inputStream, String str) {
        try {
            b bVar = new b(str, true);
            new f2.a().a(inputStream);
            return bVar;
        } catch (Exception e10) {
            g0.f34465j.r("KmlDeserializerImpl", "Error deserializing KML", e10);
            return null;
        }
    }
}
