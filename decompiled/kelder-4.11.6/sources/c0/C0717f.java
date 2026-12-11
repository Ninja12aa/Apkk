package c0;

import java.util.concurrent.atomic.AtomicReference;

/* renamed from: c0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0717f implements androidx.concurrent.futures.l {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f6436S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f6437T;

    public /* synthetic */ C0717f(AtomicReference atomicReference, int i5) {
        this.f6436S = i5;
        this.f6437T = atomicReference;
    }

    @Override // androidx.concurrent.futures.l
    public final Object s(androidx.concurrent.futures.k kVar) {
        switch (this.f6436S) {
            case 0:
                this.f6437T.set(kVar);
                return "Data closed";
            case 1:
                this.f6437T.set(kVar);
                return "Data closed";
            case 2:
                this.f6437T.set(kVar);
                return "acquireInputBuffer";
            case 3:
                this.f6437T.set(kVar);
                return "mReleasedFuture";
            case 4:
                this.f6437T.set(kVar);
                return "Terminate InputBuffer";
            default:
                this.f6437T.set(new I.i(1, kVar));
                return "OnScreenFlashUiApplied";
        }
    }
}
