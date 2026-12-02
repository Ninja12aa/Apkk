package kotlin.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a implements CoroutineContext.Element {

    /* renamed from: b, reason: collision with root package name */
    private final CoroutineContext.Key f13338b;

    public a(CoroutineContext.Key key) {
        h.f(key, "key");
        this.f13338b = key;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public /* bridge */ Object W(Object obj, Function2 function2) {
        return CoroutineContext.Element.a.a(this, obj, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public CoroutineContext.Key getKey() {
        return this.f13338b;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public /* bridge */ CoroutineContext.Element m(CoroutineContext.Key key) {
        return CoroutineContext.Element.a.b(this, key);
    }
}
