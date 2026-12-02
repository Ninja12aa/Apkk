package x5;

import kotlinx.coroutines.Delay;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class x {

    /* renamed from: a, reason: collision with root package name */
    private static final boolean f15517a = kotlinx.coroutines.internal.o.e("kotlinx.coroutines.main.delay", false);

    /* renamed from: b, reason: collision with root package name */
    private static final Delay f15518b = b();

    public static final Delay a() {
        return f15518b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final Delay b() {
        if (!f15517a) {
            return w.f15515k;
        }
        o0 c7 = b0.c();
        if (!kotlinx.coroutines.internal.j.c(c7) && (c7 instanceof Delay)) {
            return (Delay) c7;
        }
        return w.f15515k;
    }
}
