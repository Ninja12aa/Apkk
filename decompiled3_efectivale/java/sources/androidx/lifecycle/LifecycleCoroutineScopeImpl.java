package androidx.lifecycle;

import androidx.lifecycle.e;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import x5.l0;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Metadata
/* loaded from: classes.dex */
public final class LifecycleCoroutineScopeImpl extends f implements LifecycleEventObserver {

    /* renamed from: b, reason: collision with root package name */
    private final e f3728b;

    /* renamed from: e, reason: collision with root package name */
    private final CoroutineContext f3729e;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void c(LifecycleOwner lifecycleOwner, e.a aVar) {
        s5.h.f(lifecycleOwner, "source");
        s5.h.f(aVar, "event");
        if (f().b().compareTo(e.b.DESTROYED) <= 0) {
            f().c(this);
            l0.b(e(), null, 1, null);
        }
    }

    public CoroutineContext e() {
        return this.f3729e;
    }

    public e f() {
        return this.f3728b;
    }
}
