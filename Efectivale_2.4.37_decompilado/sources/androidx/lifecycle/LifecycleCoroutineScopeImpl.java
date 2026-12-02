package androidx.lifecycle;

import androidx.lifecycle.e;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import x5.l0;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
