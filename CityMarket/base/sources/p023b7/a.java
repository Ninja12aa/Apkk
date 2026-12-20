package p023b7;

import androidx.camera.camera2.pipe.internal.j;
import androidx.datastore.preferences.protobuf.C1443e;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p007a7.c;
import p055d7.C2684f;
import p055d7.C2686h;
import p055d7.w;
import p055d7.y;
import p055d7.z;

/* JADX INFO: compiled from: AesSivProtoSerialization.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f16285a = z.a(new C1443e(1), c.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final w f16286b = new w("type.googleapis.com/google.crypto.tink.AesSivKey", new android.support.v4.media.session.c(4));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C2686h f16287c = new C2686h(p007a7.a.class, new j(6));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C2684f f16288d = new C2684f("type.googleapis.com/google.crypto.tink.AesSivKey", new C1443e(2));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Map<c.b, com.google.crypto.tink.c.b> f16289e;

    static {
        HashMap map = new HashMap();
        map.put(c.b.f10594d, com.google.crypto.tink.c.b.f21132e);
        map.put(c.b.f10592b, com.google.crypto.tink.c.b.f21130c);
        map.put(c.b.f10593c, com.google.crypto.tink.c.b.f21133f);
        f16289e = Collections.unmodifiableMap(map);
    }

    private a() {
    }

    public static c.b a(com.google.crypto.tink.c.b bVar) throws GeneralSecurityException {
        if (bVar == com.google.crypto.tink.c.b.f21132e) {
            return c.b.f10594d;
        }
        if (bVar == com.google.crypto.tink.c.b.f21130c) {
            return c.b.f10592b;
        }
        if (bVar != com.google.crypto.tink.c.b.f21133f && bVar != com.google.crypto.tink.c.b.f21131d) {
            throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(bVar)));
        }
        return c.b.f10593c;
    }
}
