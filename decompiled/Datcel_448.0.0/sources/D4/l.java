package D4;

import N4.O;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    public static final com.google.crypto.tink.internal.n f1478a;

    /* renamed from: b, reason: collision with root package name */
    public static final com.google.crypto.tink.internal.m f1479b;

    /* renamed from: c, reason: collision with root package name */
    public static final com.google.crypto.tink.internal.e f1480c;

    /* renamed from: d, reason: collision with root package name */
    public static final com.google.crypto.tink.internal.c f1481d;

    static {
        P4.a b9 = com.google.crypto.tink.internal.w.b("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        f1478a = new com.google.crypto.tink.internal.n(k.class);
        f1479b = new com.google.crypto.tink.internal.m(b9);
        f1480c = new com.google.crypto.tink.internal.e(f.class);
        f1481d = new com.google.crypto.tink.internal.c(b9, new D0.c(25));
    }

    public static j a(O o8) {
        int ordinal = o8.ordinal();
        if (ordinal == 1) {
            return j.f1450c;
        }
        if (ordinal == 2) {
            return j.f1453f;
        }
        if (ordinal == 3) {
            return j.f1452e;
        }
        if (ordinal == 4) {
            return j.f1454g;
        }
        if (ordinal == 5) {
            return j.f1451d;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + o8.a());
    }
}
