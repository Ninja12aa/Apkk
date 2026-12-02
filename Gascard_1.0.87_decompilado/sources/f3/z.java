package f3;

import java.security.GeneralSecurityException;
import q3.X0;
import s3.C1668a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class z {

    /* renamed from: a, reason: collision with root package name */
    public static final l3.m f7486a;

    /* renamed from: b, reason: collision with root package name */
    public static final l3.l f7487b;

    /* renamed from: c, reason: collision with root package name */
    public static final l3.c f7488c;

    /* renamed from: d, reason: collision with root package name */
    public static final l3.a f7489d;

    static {
        C1668a b6 = l3.w.b("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        f7486a = new l3.m(x.class);
        f7487b = new l3.l(b6);
        f7488c = new l3.c(w.class);
        f7489d = new l3.a(b6, new p(2));
    }

    public static C0958j a(X0 x02) {
        int i6 = y.f7485a[x02.ordinal()];
        if (i6 != 1) {
            if (i6 != 2 && i6 != 3) {
                if (i6 == 4) {
                    return C0958j.f7444s;
                }
                throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + x02.b());
            }
            return C0958j.f7443r;
        }
        return C0958j.f7442q;
    }
}
