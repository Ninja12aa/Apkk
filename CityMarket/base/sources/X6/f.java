package X6;

import java.security.GeneralSecurityException;
import p055d7.C2684f;
import p055d7.C2686h;
import p055d7.y;
import p055d7.z;

/* JADX INFO: compiled from: AesGcmSivProtoSerialization.java */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f9554a = z.a(new B.l(20), W6.t.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p055d7.w f9555b = new p055d7.w("type.googleapis.com/google.crypto.tink.AesGcmSivKey", new E.z(20));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C2686h f9556c = new C2686h(W6.r.class, new Dc.a(23));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C2684f f9557d = new C2684f("type.googleapis.com/google.crypto.tink.AesGcmSivKey", new B.l(21));

    private f() {
    }

    public static com.google.crypto.tink.c.b a(W6.t.b bVar) {
        if (bVar.equals(W6.t.b.f9128b)) {
            return com.google.crypto.tink.c.b.f21130c;
        }
        if (bVar.equals(W6.t.b.f9129c)) {
            return com.google.crypto.tink.c.b.f21133f;
        }
        if (bVar.equals(W6.t.b.f9130d)) {
            return com.google.crypto.tink.c.b.f21132e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(bVar)));
    }

    public static W6.t.b b(com.google.crypto.tink.c.b bVar) throws GeneralSecurityException {
        if (bVar == com.google.crypto.tink.c.b.f21130c) {
            return W6.t.b.f9128b;
        }
        if (bVar != com.google.crypto.tink.c.b.f21133f && bVar != com.google.crypto.tink.c.b.f21131d) {
            if (bVar == com.google.crypto.tink.c.b.f21132e) {
                return W6.t.b.f9130d;
            }
            throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(bVar)));
        }
        return W6.t.b.f9129c;
    }
}
