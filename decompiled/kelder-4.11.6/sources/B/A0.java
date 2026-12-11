package B;

import android.util.Size;
import android.view.Surface;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes.dex */
public final class A0 extends D.X {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f57o = 0;

    /* renamed from: p, reason: collision with root package name */
    public final Object f58p;

    public A0(Surface surface, Size size, int i5) {
        super(size, i5);
        this.f58p = surface;
    }

    @Override // D.X
    public final ListenableFuture f() {
        switch (this.f57o) {
            case 0:
                return ((E0) this.f58p).f86g;
            default:
                return H.l.e((Surface) this.f58p);
        }
    }

    public A0(Surface surface) {
        super(D.X.f1011k, 0);
        this.f58p = surface;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A0(E0 e02, Size size) {
        super(size, 34);
        this.f58p = e02;
    }
}
