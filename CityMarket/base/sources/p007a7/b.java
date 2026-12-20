package p007a7;

import E.z;
import V6.d;
import W6.C1253f;
import W6.C1258k;
import com.google.crypto.tink.proto.KeyData;
import java.security.InvalidAlgorithmParameterException;
import p055d7.B;
import p055d7.C2688j;
import p134i7.p;
import p183l7.h;

/* JADX INFO: compiled from: AesSivKeyManager.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final B f10584a = new B(a.class, d.class, new z(26));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C2688j f10585b = new C2688j("type.googleapis.com/google.crypto.tink.AesSivKey", d.class, KeyData.KeyMaterialType.SYMMETRIC, p.N());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C1253f f10586c = new C1253f();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C1258k f10587d = new C1258k(3);

    private b() {
    }

    public static void a(c cVar) {
        if (cVar.f10588a != 64) {
            throw new InvalidAlgorithmParameterException(h.g(new StringBuilder("invalid key size: "), cVar.f10588a, ". Valid keys must have 64 bytes."));
        }
    }
}
