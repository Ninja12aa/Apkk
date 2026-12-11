package androidx.fragment.app;

import g.AbstractC1337h;
import g.InterfaceC1338i;
import q.InterfaceC1685a;

/* loaded from: classes.dex */
public final class C implements InterfaceC1685a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5819a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5820b;

    public /* synthetic */ C(int i5, Object obj) {
        this.f5819a = i5;
        this.f5820b = obj;
    }

    @Override // q.InterfaceC1685a
    public final Object apply(Object obj) {
        switch (this.f5819a) {
            case 0:
                H h6 = (H) this.f5820b;
                Object obj2 = h6.mHost;
                return obj2 instanceof InterfaceC1338i ? ((InterfaceC1338i) obj2).getActivityResultRegistry() : h6.requireActivity().getActivityResultRegistry();
            default:
                return (AbstractC1337h) this.f5820b;
        }
    }
}
