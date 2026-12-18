package androidx.lifecycle;

import androidx.lifecycle.e;
import kotlin.Metadata;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Metadata
/* loaded from: classes.dex */
public final class SavedStateHandleAttacher implements LifecycleEventObserver {

    /* renamed from: b, reason: collision with root package name */
    private final r f3753b;

    public SavedStateHandleAttacher(r rVar) {
        s5.h.f(rVar, "provider");
        this.f3753b = rVar;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void c(LifecycleOwner lifecycleOwner, e.a aVar) {
        s5.h.f(lifecycleOwner, "source");
        s5.h.f(aVar, "event");
        if (aVar == e.a.ON_CREATE) {
            lifecycleOwner.getLifecycle().c(this);
            this.f3753b.d();
        } else {
            throw new IllegalStateException(("Next event must be ON_CREATE, it was " + aVar).toString());
        }
    }
}
