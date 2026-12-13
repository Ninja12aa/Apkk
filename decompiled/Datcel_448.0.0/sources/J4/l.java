package J4;

import D4.B;
import N4.O;
import N4.r0;
import com.google.crypto.tink.internal.w;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    public static final com.google.crypto.tink.internal.n f3815a;

    /* renamed from: b, reason: collision with root package name */
    public static final com.google.crypto.tink.internal.m f3816b;

    /* renamed from: c, reason: collision with root package name */
    public static final com.google.crypto.tink.internal.e f3817c;

    /* renamed from: d, reason: collision with root package name */
    public static final com.google.crypto.tink.internal.c f3818d;

    static {
        P4.a b9 = w.b("type.googleapis.com/google.crypto.tink.HmacKey");
        f3815a = new com.google.crypto.tink.internal.n(k.class);
        f3816b = new com.google.crypto.tink.internal.m(b9);
        f3817c = new com.google.crypto.tink.internal.e(j.class);
        f3818d = new com.google.crypto.tink.internal.c(b9, new B(14));
    }

    public static d a(O o8) {
        int ordinal = o8.ordinal();
        if (ordinal == 1) {
            return d.f3792g;
        }
        if (ordinal == 2) {
            return d.f3795j;
        }
        if (ordinal == 3) {
            return d.f3794i;
        }
        if (ordinal == 4) {
            return d.f3796k;
        }
        if (ordinal == 5) {
            return d.f3793h;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + o8.a());
    }

    public static d b(r0 r0Var) {
        int ordinal = r0Var.ordinal();
        if (ordinal == 1) {
            return d.l;
        }
        if (ordinal == 2) {
            return d.f3797n;
        }
        if (ordinal == 3) {
            return d.f3798o;
        }
        if (ordinal == 4) {
            return d.m;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + r0Var.b());
    }
}
