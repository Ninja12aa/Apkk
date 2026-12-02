package androidx.lifecycle;

import androidx.lifecycle.e;
import kotlin.Metadata;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
