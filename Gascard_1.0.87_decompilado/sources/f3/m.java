package f3;

import java.security.GeneralSecurityException;
import q3.EnumC1590j0;
import q3.X0;
import s3.C1668a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public static final l3.m f7460a;

    /* renamed from: b, reason: collision with root package name */
    public static final l3.l f7461b;

    /* renamed from: c, reason: collision with root package name */
    public static final l3.c f7462c;

    /* renamed from: d, reason: collision with root package name */
    public static final l3.a f7463d;

    static {
        C1668a b6 = l3.w.b("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        f7460a = new l3.m(k.class);
        f7461b = new l3.l(b6);
        f7462c = new l3.c(C0954f.class);
        f7463d = new l3.a(b6, new B1.a(29));
    }

    public static C0958j a(EnumC1590j0 enumC1590j0) {
        int i6 = l.f7459b[enumC1590j0.ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 != 4) {
                        if (i6 == 5) {
                            return C0958j.f7433g;
                        }
                        throw new GeneralSecurityException("Unable to parse HashType: " + enumC1590j0.a());
                    }
                    return C0958j.f7432f;
                }
                return C0958j.f7431e;
            }
            return C0958j.f7430d;
        }
        return C0958j.f7429c;
    }

    public static C0958j b(X0 x02) {
        int i6 = l.f7458a[x02.ordinal()];
        if (i6 != 1) {
            if (i6 != 2 && i6 != 3) {
                if (i6 == 4) {
                    return C0958j.j;
                }
                throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + x02.b());
            }
            return C0958j.f7435i;
        }
        return C0958j.f7434h;
    }
}
