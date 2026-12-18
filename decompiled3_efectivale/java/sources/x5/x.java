package x5;

import kotlinx.coroutines.Delay;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class x {

    /* renamed from: a, reason: collision with root package name */
    private static final boolean f15503a = kotlinx.coroutines.internal.o.e("kotlinx.coroutines.main.delay", false);

    /* renamed from: b, reason: collision with root package name */
    private static final Delay f15504b = b();

    public static final Delay a() {
        return f15504b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final Delay b() {
        if (!f15503a) {
            return w.f15501k;
        }
        o0 c7 = b0.c();
        if (!kotlinx.coroutines.internal.j.c(c7) && (c7 instanceof Delay)) {
            return (Delay) c7;
        }
        return w.f15501k;
    }
}
