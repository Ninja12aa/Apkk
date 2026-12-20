package X6;

import java.security.GeneralSecurityException;
import p055d7.C2684f;
import p055d7.C2686h;
import p055d7.y;
import p055d7.z;

/* JADX INFO: compiled from: ChaCha20Poly1305ProtoSerialization.java */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f9565a = z.a(new E.z(21), W6.w.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p055d7.w f9566b = new p055d7.w("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", new Dc.a(24));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C2686h f9567c = new C2686h(W6.u.class, new B.l(22));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C2684f f9568d = new C2684f("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", new E.z(22));

    private h() {
    }

    public static com.google.crypto.tink.c.b a(W6.w.a aVar) {
        if (aVar.equals(W6.w.a.f9140b)) {
            return com.google.crypto.tink.c.b.f21130c;
        }
        if (aVar.equals(W6.w.a.f9141c)) {
            return com.google.crypto.tink.c.b.f21133f;
        }
        if (aVar.equals(W6.w.a.f9142d)) {
            return com.google.crypto.tink.c.b.f21132e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(aVar)));
    }

    public static W6.w.a b(com.google.crypto.tink.c.b bVar) {
        if (bVar == com.google.crypto.tink.c.b.f21130c) {
            return W6.w.a.f9140b;
        }
        if (bVar != com.google.crypto.tink.c.b.f21133f && bVar != com.google.crypto.tink.c.b.f21131d) {
            if (bVar == com.google.crypto.tink.c.b.f21132e) {
                return W6.w.a.f9142d;
            }
            throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(bVar)));
        }
        return W6.w.a.f9141c;
    }
}
