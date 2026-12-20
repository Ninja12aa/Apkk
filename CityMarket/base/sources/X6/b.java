package X6;

import W6.C1257j;
import W6.C1260m;
import java.security.GeneralSecurityException;
import p055d7.C2684f;
import p055d7.C2686h;
import p055d7.y;
import p055d7.z;

/* JADX INFO: compiled from: AesEaxProtoSerialization.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f9537a = z.a(new E.z(17), C1260m.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p055d7.w f9538b = new p055d7.w("type.googleapis.com/google.crypto.tink.AesEaxKey", new Dc.a(20));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C2686h f9539c = new C2686h(C1257j.class, new B.l(18));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C2684f f9540d = new C2684f("type.googleapis.com/google.crypto.tink.AesEaxKey", new E.z(18));

    private b() {
    }

    public static p134i7.k a(C1260m c1260m) {
        if (c1260m.f9078c != 16) {
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d. Currently Tink only supports aes eax keys with tag size equal to 16 bytes.", Integer.valueOf(c1260m.f9078c)));
        }
        i7.k.b bVarL = p134i7.k.L();
        bVarL.r();
        p134i7.k.H((p134i7.k) bVarL.f21196b, c1260m.f9077b);
        return bVarL.b();
    }

    public static com.google.crypto.tink.c.b b(C1260m.b bVar) {
        if (bVar.equals(C1260m.b.f9084b)) {
            return com.google.crypto.tink.c.b.f21130c;
        }
        if (bVar.equals(C1260m.b.f9085c)) {
            return com.google.crypto.tink.c.b.f21133f;
        }
        if (bVar.equals(C1260m.b.f9086d)) {
            return com.google.crypto.tink.c.b.f21132e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(bVar)));
    }

    public static C1260m.b c(com.google.crypto.tink.c.b bVar) throws GeneralSecurityException {
        if (bVar == com.google.crypto.tink.c.b.f21130c) {
            return C1260m.b.f9084b;
        }
        if (bVar != com.google.crypto.tink.c.b.f21133f && bVar != com.google.crypto.tink.c.b.f21131d) {
            if (bVar == com.google.crypto.tink.c.b.f21132e) {
                return C1260m.b.f9086d;
            }
            throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(bVar)));
        }
        return C1260m.b.f9085c;
    }
}
