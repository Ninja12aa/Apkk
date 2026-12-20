package X6;

import W6.H;
import W6.J;
import java.security.GeneralSecurityException;
import java.util.Objects;
import p055d7.C2684f;
import p055d7.C2686h;
import p055d7.y;
import p055d7.z;

/* JADX INFO: compiled from: XAesGcmProtoSerialization.java */
/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f9587a = z.a(new Dc.a(25), J.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p055d7.w f9588b = new p055d7.w("type.googleapis.com/google.crypto.tink.XAesGcmKey", new B.l(23));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C2686h f9589c = new C2686h(H.class, new E.z(23));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C2684f f9590d = new C2684f("type.googleapis.com/google.crypto.tink.XAesGcmKey", new Dc.a(26));

    private v() {
    }

    public static com.google.crypto.tink.c.b a(J.a aVar) {
        if (Objects.equals(aVar, J.a.f9010b)) {
            return com.google.crypto.tink.c.b.f21130c;
        }
        if (Objects.equals(aVar, J.a.f9011c)) {
            return com.google.crypto.tink.c.b.f21132e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(aVar)));
    }
}
