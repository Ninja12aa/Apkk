package p087f7;

import androidx.camera.camera2.pipe.internal.j;
import androidx.datastore.preferences.protobuf.C1443e;
import java.security.GeneralSecurityException;
import p055d7.C2684f;
import p055d7.C2686h;
import p055d7.w;
import p055d7.y;
import p055d7.z;
import p071e7.c;

/* JADX INFO: compiled from: AesCmacProtoSerialization.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f27278a = z.a(new j(26), c.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final w f27279b = new w("type.googleapis.com/google.crypto.tink.AesCmacKey", new C1443e(19));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C2686h f27280c = new C2686h(p071e7.a.class, new android.support.v4.media.session.c(21));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C2684f f27281d = new C2684f("type.googleapis.com/google.crypto.tink.AesCmacKey", new j(27));

    private a() {
    }

    public static com.google.crypto.tink.c.b a(c.b bVar) {
        if (bVar.equals(c.b.f26770b)) {
            return com.google.crypto.tink.c.b.f21130c;
        }
        if (bVar.equals(c.b.f26771c)) {
            return com.google.crypto.tink.c.b.f21133f;
        }
        if (bVar.equals(c.b.f26773e)) {
            return com.google.crypto.tink.c.b.f21132e;
        }
        if (bVar.equals(c.b.f26772d)) {
            return com.google.crypto.tink.c.b.f21131d;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(bVar)));
    }

    public static c.b b(com.google.crypto.tink.c.b bVar) throws GeneralSecurityException {
        if (bVar == com.google.crypto.tink.c.b.f21130c) {
            return c.b.f26770b;
        }
        if (bVar == com.google.crypto.tink.c.b.f21133f) {
            return c.b.f26771c;
        }
        if (bVar == com.google.crypto.tink.c.b.f21131d) {
            return c.b.f26772d;
        }
        if (bVar == com.google.crypto.tink.c.b.f21132e) {
            return c.b.f26773e;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(bVar)));
    }
}
