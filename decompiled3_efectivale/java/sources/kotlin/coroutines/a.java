package kotlin.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import s5.h;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class a implements CoroutineContext.Element {

    /* renamed from: b, reason: collision with root package name */
    private final CoroutineContext.Key f13335b;

    public a(CoroutineContext.Key key) {
        h.f(key, "key");
        this.f13335b = key;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public /* bridge */ Object W(Object obj, Function2 function2) {
        return CoroutineContext.Element.a.a(this, obj, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public CoroutineContext.Key getKey() {
        return this.f13335b;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public /* bridge */ CoroutineContext.Element m(CoroutineContext.Key key) {
        return CoroutineContext.Element.a.b(this, key);
    }
}
