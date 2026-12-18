package androidx.lifecycle;

import androidx.lifecycle.e;
import kotlin.Metadata;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Metadata
/* loaded from: classes.dex */
public final class CompositeGeneratedAdaptersObserver implements LifecycleEventObserver {

    /* renamed from: b, reason: collision with root package name */
    private final GeneratedAdapter[] f3721b;

    public CompositeGeneratedAdaptersObserver(GeneratedAdapter[] generatedAdapterArr) {
        s5.h.f(generatedAdapterArr, "generatedAdapters");
        this.f3721b = generatedAdapterArr;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void c(LifecycleOwner lifecycleOwner, e.a aVar) {
        s5.h.f(lifecycleOwner, "source");
        s5.h.f(aVar, "event");
        k kVar = new k();
        for (GeneratedAdapter generatedAdapter : this.f3721b) {
            generatedAdapter.a(lifecycleOwner, aVar, false, kVar);
        }
        for (GeneratedAdapter generatedAdapter2 : this.f3721b) {
            generatedAdapter2.a(lifecycleOwner, aVar, true, kVar);
        }
    }
}
