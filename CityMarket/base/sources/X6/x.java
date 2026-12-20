package X6;

import W6.K;
import W6.M;
import java.security.GeneralSecurityException;
import p055d7.C2684f;
import p055d7.C2686h;
import p055d7.y;
import p055d7.z;

/* JADX INFO: compiled from: XChaCha20Poly1305ProtoSerialization.java */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f9595a = z.a(new B.l(24), M.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p055d7.w f9596b = new p055d7.w("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", new E.z(24));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C2686h f9597c = new C2686h(K.class, new Dc.a(27));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C2684f f9598d = new C2684f("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", new B.l(25));

    private x() {
    }

    public static com.google.crypto.tink.c.b a(M.a aVar) {
        if (aVar.equals(M.a.f9022b)) {
            return com.google.crypto.tink.c.b.f21130c;
        }
        if (aVar.equals(M.a.f9023c)) {
            return com.google.crypto.tink.c.b.f21133f;
        }
        if (aVar.equals(M.a.f9024d)) {
            return com.google.crypto.tink.c.b.f21132e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(aVar)));
    }

    public static M.a b(com.google.crypto.tink.c.b bVar) {
        if (bVar == com.google.crypto.tink.c.b.f21130c) {
            return M.a.f9022b;
        }
        if (bVar != com.google.crypto.tink.c.b.f21133f && bVar != com.google.crypto.tink.c.b.f21131d) {
            if (bVar == com.google.crypto.tink.c.b.f21132e) {
                return M.a.f9024d;
            }
            throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(bVar)));
        }
        return M.a.f9023c;
    }
}
