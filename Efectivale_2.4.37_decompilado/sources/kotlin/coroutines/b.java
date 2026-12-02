package kotlin.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class b implements CoroutineContext.Key {

    /* renamed from: b, reason: collision with root package name */
    private final Function1 f13339b;

    /* renamed from: e, reason: collision with root package name */
    private final CoroutineContext.Key f13340e;

    public b(CoroutineContext.Key key, Function1 function1) {
        h.f(key, "baseKey");
        h.f(function1, "safeCast");
        this.f13339b = function1;
        this.f13340e = key instanceof b ? ((b) key).f13340e : key;
    }

    public final boolean a(CoroutineContext.Key key) {
        h.f(key, "key");
        if (key != this && this.f13340e != key) {
            return false;
        }
        return true;
    }

    public final CoroutineContext.Element b(CoroutineContext.Element element) {
        h.f(element, "element");
        return (CoroutineContext.Element) this.f13339b.invoke(element);
    }
}
