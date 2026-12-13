package J4;

import D4.B;
import N4.r0;
import com.google.crypto.tink.internal.w;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final com.google.crypto.tink.internal.n f3804a;

    /* renamed from: b, reason: collision with root package name */
    public static final com.google.crypto.tink.internal.m f3805b;

    /* renamed from: c, reason: collision with root package name */
    public static final com.google.crypto.tink.internal.e f3806c;

    /* renamed from: d, reason: collision with root package name */
    public static final com.google.crypto.tink.internal.c f3807d;

    static {
        P4.a b9 = w.b("type.googleapis.com/google.crypto.tink.AesCmacKey");
        f3804a = new com.google.crypto.tink.internal.n(e.class);
        f3805b = new com.google.crypto.tink.internal.m(b9);
        f3806c = new com.google.crypto.tink.internal.e(a.class);
        f3807d = new com.google.crypto.tink.internal.c(b9, new B(12));
    }

    public static d a(r0 r0Var) {
        int ordinal = r0Var.ordinal();
        if (ordinal == 1) {
            return d.f3788c;
        }
        if (ordinal == 2) {
            return d.f3790e;
        }
        if (ordinal == 3) {
            return d.f3791f;
        }
        if (ordinal == 4) {
            return d.f3789d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + r0Var.b());
    }
}
