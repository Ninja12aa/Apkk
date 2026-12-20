package p087f7;

import android.support.v4.media.session.c;
import androidx.camera.camera2.pipe.internal.j;
import androidx.datastore.preferences.protobuf.C1443e;
import com.google.crypto.tink.proto.HashType;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.Map;
import p055d7.C2681c;
import p055d7.C2684f;
import p055d7.C2686h;
import p055d7.w;
import p055d7.y;
import p055d7.z;
import p071e7.h;

/* JADX INFO: compiled from: HmacProtoSerialization.java */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2681c<HashType, h.b> f27285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y f27286b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w f27287c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C2686h f27288d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C2684f f27289e;

    static {
        C2681c.a aVar = new C2681c.a(0);
        aVar.a(HashType.SHA1, h.b.f26797b);
        aVar.a(HashType.SHA224, h.b.f26798c);
        aVar.a(HashType.SHA256, h.b.f26799d);
        aVar.a(HashType.SHA384, h.b.f26800e);
        aVar.a(HashType.SHA512, h.b.f26801f);
        f27285a = new C2681c<>(Collections.unmodifiableMap(aVar.f26522a), Collections.unmodifiableMap(aVar.f26523b), 0);
        f27286b = z.a(new C1443e(20), h.class);
        f27287c = new w("type.googleapis.com/google.crypto.tink.HmacKey", new c(22));
        f27288d = new C2686h(p071e7.f.class, new j(28));
        f27289e = new C2684f("type.googleapis.com/google.crypto.tink.HmacKey", new C1443e(21));
    }

    private f() {
    }

    public static p134i7.w a(h hVar) {
        i7.w.b bVarN = p134i7.w.N();
        int i10 = hVar.f26790b;
        bVarN.r();
        p134i7.w.I((p134i7.w) bVarN.f21196b, i10);
        Map<h.b, E> map = f27285a.f26521b;
        h.b bVar = hVar.f26792d;
        Enum r10 = (Enum) map.get(bVar);
        if (r10 == null) {
            throw new GeneralSecurityException("Unable to convert object enum: ".concat(String.valueOf(bVar)));
        }
        bVarN.r();
        p134i7.w.H((p134i7.w) bVarN.f21196b, (HashType) r10);
        return bVarN.b();
    }

    public static com.google.crypto.tink.c.b b(h.c cVar) {
        if (cVar == h.c.f26806e) {
            return com.google.crypto.tink.c.b.f21132e;
        }
        if (cVar == h.c.f26803b) {
            return com.google.crypto.tink.c.b.f21130c;
        }
        if (cVar == h.c.f26805d) {
            return com.google.crypto.tink.c.b.f21131d;
        }
        if (cVar == h.c.f26804c) {
            return com.google.crypto.tink.c.b.f21133f;
        }
        throw new GeneralSecurityException("unknown variant: ".concat(String.valueOf(cVar)));
    }

    public static h.c c(com.google.crypto.tink.c.b bVar) throws GeneralSecurityException {
        if (bVar == com.google.crypto.tink.c.b.f21132e) {
            return h.c.f26806e;
        }
        if (bVar == com.google.crypto.tink.c.b.f21130c) {
            return h.c.f26803b;
        }
        if (bVar == com.google.crypto.tink.c.b.f21131d) {
            return h.c.f26805d;
        }
        if (bVar == com.google.crypto.tink.c.b.f21133f) {
            return h.c.f26804c;
        }
        throw new GeneralSecurityException("unknown OutputPrefixType: ".concat(String.valueOf(bVar)));
    }
}
