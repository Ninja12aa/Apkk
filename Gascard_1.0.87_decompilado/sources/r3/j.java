package r3;

import i3.AbstractC1054d;
import io.sentry.C1174q;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: b, reason: collision with root package name */
    public static final j f12563b;

    /* renamed from: c, reason: collision with root package name */
    public static final j f12564c = new j(new Object());

    /* renamed from: a, reason: collision with root package name */
    public final i f12565a;

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, r3.k] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, r3.k] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, r3.k] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object, r3.k] */
    static {
        int i6 = 15;
        f12563b = new j(new F3.f(i6));
        new j(new Object());
        new j(new n1.h(i6));
        new j(new Object());
        new j(new Object());
        new j(new io.sentry.hints.j(i6));
    }

    public j(k kVar) {
        if (AbstractC1054d.a()) {
            this.f12565a = new io.flutter.plugins.googlemaps.r(kVar);
        } else if ("The Android Project".equals(System.getProperty("java.vendor"))) {
            this.f12565a = new C1174q(kVar);
        } else {
            this.f12565a = new io.flutter.plugin.editing.a(12, kVar);
        }
    }
}
