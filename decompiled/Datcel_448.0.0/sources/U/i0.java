package U;

import android.graphics.Insets;
import android.view.WindowInsets;

/* loaded from: classes.dex */
public class i0 extends h0 {

    /* renamed from: o, reason: collision with root package name */
    public L.c f6695o;

    /* renamed from: p, reason: collision with root package name */
    public L.c f6696p;

    /* renamed from: q, reason: collision with root package name */
    public L.c f6697q;

    public i0(q0 q0Var, WindowInsets windowInsets) {
        super(q0Var, windowInsets);
        this.f6695o = null;
        this.f6696p = null;
        this.f6697q = null;
    }

    @Override // U.m0
    public L.c g() {
        Insets mandatorySystemGestureInsets;
        if (this.f6696p == null) {
            mandatorySystemGestureInsets = this.f6679c.getMandatorySystemGestureInsets();
            this.f6696p = L.c.c(mandatorySystemGestureInsets);
        }
        return this.f6696p;
    }

    @Override // U.m0
    public L.c i() {
        Insets systemGestureInsets;
        if (this.f6695o == null) {
            systemGestureInsets = this.f6679c.getSystemGestureInsets();
            this.f6695o = L.c.c(systemGestureInsets);
        }
        return this.f6695o;
    }

    @Override // U.m0
    public L.c k() {
        Insets tappableElementInsets;
        if (this.f6697q == null) {
            tappableElementInsets = this.f6679c.getTappableElementInsets();
            this.f6697q = L.c.c(tappableElementInsets);
        }
        return this.f6697q;
    }

    @Override // U.f0, U.m0
    public q0 l(int i9, int i10, int i11, int i12) {
        WindowInsets inset;
        inset = this.f6679c.inset(i9, i10, i11, i12);
        return q0.g(null, inset);
    }

    @Override // U.g0, U.m0
    public void r(L.c cVar) {
    }
}
