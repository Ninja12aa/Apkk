package m3;

import io.sentry.android.core.p0;
import java.security.GeneralSecurityException;
import l3.w;
import q3.X0;
import s3.C1668a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final l3.m f11731a;

    /* renamed from: b, reason: collision with root package name */
    public static final l3.l f11732b;

    /* renamed from: c, reason: collision with root package name */
    public static final l3.c f11733c;

    /* renamed from: d, reason: collision with root package name */
    public static final l3.a f11734d;

    static {
        C1668a b6 = w.b("type.googleapis.com/google.crypto.tink.AesCmacKey");
        f11731a = new l3.m(d.class);
        f11732b = new l3.l(b6);
        f11733c = new l3.c(C1401a.class);
        f11734d = new l3.a(b6, new p0(12));
    }

    public static c a(X0 x02) {
        int i6 = e.f11730a[x02.ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 == 4) {
                        return c.f11716f;
                    }
                    throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + x02.b());
                }
                return c.f11715e;
            }
            return c.f11714d;
        }
        return c.f11713c;
    }
}
