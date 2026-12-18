package n4;

import java.lang.reflect.AccessibleObject;
import k4.e;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static final b f13934a;

    static {
        b cVar;
        if (e.c() < 9) {
            cVar = new a();
        } else {
            cVar = new c();
        }
        f13934a = cVar;
    }

    public static b a() {
        return f13934a;
    }

    public abstract void b(AccessibleObject accessibleObject);
}
