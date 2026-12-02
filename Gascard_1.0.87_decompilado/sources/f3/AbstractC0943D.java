package f3;

import java.security.GeneralSecurityException;
import q3.X0;
import s3.C1668a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: f3.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0943D {

    /* renamed from: a, reason: collision with root package name */
    public static final l3.m f7408a;

    /* renamed from: b, reason: collision with root package name */
    public static final l3.l f7409b;

    /* renamed from: c, reason: collision with root package name */
    public static final l3.c f7410c;

    /* renamed from: d, reason: collision with root package name */
    public static final l3.a f7411d;

    static {
        C1668a b6 = l3.w.b("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        f7408a = new l3.m(AbstractC0941B.class);
        f7409b = new l3.l(b6);
        f7410c = new l3.c(C0940A.class);
        f7411d = new l3.a(b6, new p(3));
    }

    public static C0958j a(X0 x02) {
        int i6 = AbstractC0942C.f7407a[x02.ordinal()];
        if (i6 != 1) {
            if (i6 != 2 && i6 != 3) {
                if (i6 == 4) {
                    return C0958j.f7447v;
                }
                throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + x02.b());
            }
            return C0958j.f7446u;
        }
        return C0958j.f7445t;
    }
}
