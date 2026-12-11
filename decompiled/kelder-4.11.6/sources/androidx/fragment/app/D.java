package androidx.fragment.app;

import g.AbstractC1337h;
import g.InterfaceC1331b;
import h.AbstractC1423b;
import java.util.concurrent.atomic.AtomicReference;
import q.InterfaceC1685a;

/* loaded from: classes.dex */
public final class D extends F {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1685a f5823a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f5824b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC1423b f5825c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1331b f5826d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ H f5827e;

    public D(H h6, InterfaceC1685a interfaceC1685a, AtomicReference atomicReference, AbstractC1423b abstractC1423b, InterfaceC1331b interfaceC1331b) {
        this.f5827e = h6;
        this.f5823a = interfaceC1685a;
        this.f5824b = atomicReference;
        this.f5825c = abstractC1423b;
        this.f5826d = interfaceC1331b;
    }

    @Override // androidx.fragment.app.F
    public final void a() {
        H h6 = this.f5827e;
        this.f5824b.set(((AbstractC1337h) this.f5823a.apply(null)).c(h6.generateActivityResultKey(), h6, this.f5825c, this.f5826d));
    }
}
