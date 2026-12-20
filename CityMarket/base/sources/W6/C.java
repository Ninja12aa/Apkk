package W6;

import java.security.GeneralSecurityException;
import p055d7.C2684f;
import p055d7.C2686h;

/* JADX INFO: compiled from: LegacyKmsAeadProtoSerialization.java */
/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p055d7.y f8963a = p055d7.z.a(new E.z(10), B.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p055d7.w f8964b = new p055d7.w("type.googleapis.com/google.crypto.tink.KmsAeadKey", new Dc.a(14));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C2686h f8965c = new C2686h(A.class, new B.l(14));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C2684f f8966d = new C2684f("type.googleapis.com/google.crypto.tink.KmsAeadKey", new E.z(11));

    private C() {
    }

    public static com.google.crypto.tink.c.b a(B.a aVar) {
        if (aVar.equals(B.a.f8960b)) {
            return com.google.crypto.tink.c.b.f21130c;
        }
        if (aVar.equals(B.a.f8961c)) {
            return com.google.crypto.tink.c.b.f21132e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(aVar)));
    }
}
