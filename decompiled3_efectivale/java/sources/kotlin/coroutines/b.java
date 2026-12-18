package kotlin.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import s5.h;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class b implements CoroutineContext.Key {

    /* renamed from: b, reason: collision with root package name */
    private final Function1 f13336b;

    /* renamed from: e, reason: collision with root package name */
    private final CoroutineContext.Key f13337e;

    public b(CoroutineContext.Key key, Function1 function1) {
        h.f(key, "baseKey");
        h.f(function1, "safeCast");
        this.f13336b = function1;
        this.f13337e = key instanceof b ? ((b) key).f13337e : key;
    }

    public final boolean a(CoroutineContext.Key key) {
        h.f(key, "key");
        if (key != this && this.f13337e != key) {
            return false;
        }
        return true;
    }

    public final CoroutineContext.Element b(CoroutineContext.Element element) {
        h.f(element, "element");
        return (CoroutineContext.Element) this.f13336b.invoke(element);
    }
}
