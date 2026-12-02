package g5;

import g5.l;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class m {
    public static final Object a(Throwable th) {
        s5.h.f(th, "exception");
        return new l.b(th);
    }

    public static final void b(Object obj) {
        if (!(obj instanceof l.b)) {
        } else {
            throw ((l.b) obj).f11909b;
        }
    }
}
