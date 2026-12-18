package z;

import kotlin.jvm.functions.Function1;
import s5.h;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private final Class f15537a;

    /* renamed from: b, reason: collision with root package name */
    private final Function1 f15538b;

    public d(Class cls, Function1 function1) {
        h.f(cls, "clazz");
        h.f(function1, "initializer");
        this.f15537a = cls;
        this.f15538b = function1;
    }

    public final Class a() {
        return this.f15537a;
    }

    public final Function1 b() {
        return this.f15538b;
    }
}
