package n0;

import android.view.WindowInsets;
import f0.C0929b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class J extends AbstractC1453I {

    /* renamed from: n, reason: collision with root package name */
    public C0929b f12053n;

    public J(T t6, WindowInsets windowInsets) {
        super(t6, windowInsets);
        this.f12053n = null;
    }

    @Override // n0.P
    public T b() {
        return T.c(null, this.f12047c.consumeStableInsets());
    }

    @Override // n0.P
    public T c() {
        return T.c(null, this.f12047c.consumeSystemWindowInsets());
    }

    @Override // n0.P
    public final C0929b g() {
        if (this.f12053n == null) {
            WindowInsets windowInsets = this.f12047c;
            this.f12053n = C0929b.a(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.f12053n;
    }

    @Override // n0.P
    public boolean l() {
        return this.f12047c.isConsumed();
    }

    @Override // n0.P
    public void q(C0929b c0929b) {
        this.f12053n = c0929b;
    }
}
