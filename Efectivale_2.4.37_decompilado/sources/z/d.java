package z;

import kotlin.jvm.functions.Function1;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private final Class f15551a;

    /* renamed from: b, reason: collision with root package name */
    private final Function1 f15552b;

    public d(Class cls, Function1 function1) {
        h.f(cls, "clazz");
        h.f(function1, "initializer");
        this.f15551a = cls;
        this.f15552b = function1;
    }

    public final Class a() {
        return this.f15551a;
    }

    public final Function1 b() {
        return this.f15552b;
    }
}
