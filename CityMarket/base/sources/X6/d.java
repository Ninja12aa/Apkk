package X6;

import java.security.GeneralSecurityException;
import p055d7.C2684f;
import p055d7.C2686h;
import p055d7.y;
import p055d7.z;

/* JADX INFO: compiled from: AesGcmProtoSerialization.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f9542a = z.a(new Dc.a(21), W6.q.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p055d7.w f9543b = new p055d7.w("type.googleapis.com/google.crypto.tink.AesGcmKey", new B.l(19));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C2686h f9544c = new C2686h(W6.n.class, new E.z(19));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C2684f f9545d = new C2684f("type.googleapis.com/google.crypto.tink.AesGcmKey", new Dc.a(22));

    private d() {
    }

    public static com.google.crypto.tink.c.b a(W6.q.b bVar) {
        if (bVar.equals(W6.q.b.f9109b)) {
            return com.google.crypto.tink.c.b.f21130c;
        }
        if (bVar.equals(W6.q.b.f9110c)) {
            return com.google.crypto.tink.c.b.f21133f;
        }
        if (bVar.equals(W6.q.b.f9111d)) {
            return com.google.crypto.tink.c.b.f21132e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(bVar)));
    }

    public static W6.q.b b(com.google.crypto.tink.c.b bVar) throws GeneralSecurityException {
        if (bVar == com.google.crypto.tink.c.b.f21130c) {
            return W6.q.b.f9109b;
        }
        if (bVar != com.google.crypto.tink.c.b.f21133f && bVar != com.google.crypto.tink.c.b.f21131d) {
            if (bVar == com.google.crypto.tink.c.b.f21132e) {
                return W6.q.b.f9111d;
            }
            throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(bVar)));
        }
        return W6.q.b.f9110c;
    }

    public static void c(W6.q qVar) {
        if (qVar.f9103c != 16) {
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d. Currently Tink only supports serialization of AES GCM keys with tag size equal to 16 bytes.", Integer.valueOf(qVar.f9103c)));
        }
        int i10 = qVar.f9102b;
        if (i10 != 12) {
            throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d. Currently Tink only supports serialization of AES GCM keys with IV size equal to 12 bytes.", Integer.valueOf(i10)));
        }
    }
}
