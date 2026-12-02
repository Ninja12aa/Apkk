package androidx.lifecycle;

import androidx.lifecycle.e;
import kotlin.Metadata;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
