package m3;

import io.sentry.android.core.p0;
import java.security.GeneralSecurityException;
import l3.w;
import q3.EnumC1590j0;
import q3.X0;
import s3.C1668a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    public static final l3.m f11745a;

    /* renamed from: b, reason: collision with root package name */
    public static final l3.l f11746b;

    /* renamed from: c, reason: collision with root package name */
    public static final l3.c f11747c;

    /* renamed from: d, reason: collision with root package name */
    public static final l3.a f11748d;

    static {
        C1668a b6 = w.b("type.googleapis.com/google.crypto.tink.HmacKey");
        f11745a = new l3.m(l.class);
        f11746b = new l3.l(b6);
        f11747c = new l3.c(j.class);
        f11748d = new l3.a(b6, new p0(14));
    }

    public static c a(EnumC1590j0 enumC1590j0) {
        int i6 = m.f11743a[enumC1590j0.ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 != 4) {
                        if (i6 == 5) {
                            return c.f11720k;
                        }
                        throw new GeneralSecurityException("Unable to parse HashType: " + enumC1590j0.a());
                    }
                    return c.j;
                }
                return c.f11719i;
            }
            return c.f11718h;
        }
        return c.f11717g;
    }

    public static c b(X0 x02) {
        int i6 = m.f11744b[x02.ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 == 4) {
                        return c.f11724o;
                    }
                    throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + x02.b());
                }
                return c.f11723n;
            }
            return c.f11722m;
        }
        return c.f11721l;
    }
}
