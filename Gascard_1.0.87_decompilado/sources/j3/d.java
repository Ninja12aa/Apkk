package j3;

import io.sentry.android.core.p0;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import l3.l;
import l3.m;
import l3.w;
import q3.X0;
import s3.C1668a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final m f11365a;

    /* renamed from: b, reason: collision with root package name */
    public static final l f11366b;

    /* renamed from: c, reason: collision with root package name */
    public static final l3.c f11367c;

    /* renamed from: d, reason: collision with root package name */
    public static final l3.a f11368d;

    /* renamed from: e, reason: collision with root package name */
    public static final Map f11369e;

    static {
        C1668a b6 = w.b("type.googleapis.com/google.crypto.tink.AesSivKey");
        f11365a = new m(C1363c.class);
        f11366b = new l(b6);
        f11367c = new l3.c(C1361a.class);
        f11368d = new l3.a(b6, new p0(10));
        HashMap hashMap = new HashMap();
        X0 x02 = X0.RAW;
        C1362b c1362b = C1362b.f11361d;
        hashMap.put(c1362b, x02);
        X0 x03 = X0.TINK;
        C1362b c1362b2 = C1362b.f11359b;
        hashMap.put(c1362b2, x03);
        X0 x04 = X0.CRUNCHY;
        C1362b c1362b3 = C1362b.f11360c;
        hashMap.put(c1362b3, x04);
        Collections.unmodifiableMap(hashMap);
        EnumMap enumMap = new EnumMap(X0.class);
        enumMap.put((EnumMap) x02, (X0) c1362b);
        enumMap.put((EnumMap) x03, (X0) c1362b2);
        enumMap.put((EnumMap) x04, (X0) c1362b3);
        enumMap.put((EnumMap) X0.LEGACY, (X0) c1362b3);
        f11369e = Collections.unmodifiableMap(enumMap);
    }
}
