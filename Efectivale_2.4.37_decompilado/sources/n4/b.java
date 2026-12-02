package n4;

import java.lang.reflect.AccessibleObject;
import k4.e;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static final b f13937a;

    static {
        b cVar;
        if (e.c() < 9) {
            cVar = new a();
        } else {
            cVar = new c();
        }
        f13937a = cVar;
    }

    public static b a() {
        return f13937a;
    }

    public abstract void b(AccessibleObject accessibleObject);
}
