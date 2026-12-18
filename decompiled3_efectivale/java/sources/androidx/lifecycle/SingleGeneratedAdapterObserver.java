package androidx.lifecycle;

import androidx.lifecycle.e;
import kotlin.Metadata;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Metadata
/* loaded from: classes.dex */
public final class SingleGeneratedAdapterObserver implements LifecycleEventObserver {

    /* renamed from: b, reason: collision with root package name */
    private final GeneratedAdapter f3757b;

    public SingleGeneratedAdapterObserver(GeneratedAdapter generatedAdapter) {
        s5.h.f(generatedAdapter, "generatedAdapter");
        this.f3757b = generatedAdapter;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void c(LifecycleOwner lifecycleOwner, e.a aVar) {
        s5.h.f(lifecycleOwner, "source");
        s5.h.f(aVar, "event");
        this.f3757b.a(lifecycleOwner, aVar, false, null);
        this.f3757b.a(lifecycleOwner, aVar, true, null);
    }
}
