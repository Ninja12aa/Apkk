package g5;

import g5.l;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class m {
    public static final Object a(Throwable th) {
        s5.h.f(th, "exception");
        return new l.b(th);
    }

    public static final void b(Object obj) {
        if (!(obj instanceof l.b)) {
        } else {
            throw ((l.b) obj).f11906b;
        }
    }
}
