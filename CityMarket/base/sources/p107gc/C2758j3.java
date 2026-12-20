package p107gc;

import java.io.Serializable;
import java.security.spec.ECParameterSpec;
import net.jcip.annotations.Immutable;

/* JADX INFO: renamed from: gc.j3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
@Immutable
public final class C2758j3 implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C2758j3 f28295b = new C2758j3("P-256", "secp256r1", "1.2.840.10045.3.1.7");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C2758j3 f28296c = new C2758j3("P-256K", "secp256k1", "1.3.132.0.10");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C2758j3 f28297d = new C2758j3("P-384", "secp384r1", "1.3.132.0.34");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C2758j3 f28298e = new C2758j3("P-521", "secp521r1", "1.3.132.0.35");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C2758j3 f28299f = new C2758j3("Ed25519", "Ed25519", null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C2758j3 f28300g = new C2758j3("Ed448", "Ed448", null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C2758j3 f28301h = new C2758j3("X25519", "X25519", null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C2758j3 f28302i = new C2758j3("X448", "X448", null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28303a;

    public C2758j3(String str) {
        this(str, null, null);
    }

    public C2758j3(String str, String str2, String str3) {
        if (str == null) {
            throw new IllegalArgumentException("The JOSE cryptographic curve name must not be null");
        }
        this.f28303a = str;
    }

    public static C2758j3 a(String str) {
        if (str == null || str.trim().isEmpty()) {
            throw new IllegalArgumentException("The cryptographic curve string must not be null or empty");
        }
        C2758j3 c2758j3 = f28295b;
        if (str.equals(c2758j3.f28303a)) {
            return c2758j3;
        }
        C2758j3 c2758j4 = f28296c;
        if (str.equals(c2758j4.f28303a)) {
            return c2758j4;
        }
        C2758j3 c2758j5 = f28297d;
        if (str.equals(c2758j5.f28303a)) {
            return c2758j5;
        }
        C2758j3 c2758j6 = f28298e;
        if (str.equals(c2758j6.f28303a)) {
            return c2758j6;
        }
        C2758j3 c2758j7 = f28299f;
        if (str.equals(c2758j7.f28303a)) {
            return c2758j7;
        }
        C2758j3 c2758j8 = f28300g;
        if (str.equals(c2758j8.f28303a)) {
            return c2758j8;
        }
        C2758j3 c2758j9 = f28301h;
        if (str.equals(c2758j9.f28303a)) {
            return c2758j9;
        }
        C2758j3 c2758j10 = f28302i;
        return str.equals(c2758j10.f28303a) ? c2758j10 : new C2758j3(str);
    }

    public final ECParameterSpec b() {
        ECParameterSpec eCParameterSpec = C2716c3.f28162a;
        if (f28295b.equals(this)) {
            return C2716c3.f28162a;
        }
        if (f28296c.equals(this)) {
            return C2716c3.f28163b;
        }
        if (f28297d.equals(this)) {
            return C2716c3.f28164c;
        }
        if (f28298e.equals(this)) {
            return C2716c3.f28165d;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2758j3) {
            if (this.f28303a.equals(((C2758j3) obj).f28303a)) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        return this.f28303a;
    }
}
