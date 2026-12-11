package w0;

import android.graphics.Insets;
import android.view.WindowInsets;

/* loaded from: classes.dex */
public class Y extends X {

    /* renamed from: s, reason: collision with root package name */
    public o0.b f12321s;

    /* renamed from: t, reason: collision with root package name */
    public o0.b f12322t;

    /* renamed from: u, reason: collision with root package name */
    public o0.b f12323u;

    public Y(g0 g0Var, WindowInsets windowInsets) {
        super(g0Var, windowInsets);
        this.f12321s = null;
        this.f12322t = null;
        this.f12323u = null;
    }

    @Override // w0.d0
    public o0.b i() {
        Insets mandatorySystemGestureInsets;
        if (this.f12322t == null) {
            mandatorySystemGestureInsets = this.f12311c.getMandatorySystemGestureInsets();
            this.f12322t = o0.b.c(mandatorySystemGestureInsets);
        }
        return this.f12322t;
    }

    @Override // w0.d0
    public o0.b k() {
        Insets systemGestureInsets;
        if (this.f12321s == null) {
            systemGestureInsets = this.f12311c.getSystemGestureInsets();
            this.f12321s = o0.b.c(systemGestureInsets);
        }
        return this.f12321s;
    }

    @Override // w0.d0
    public o0.b m() {
        Insets tappableElementInsets;
        if (this.f12323u == null) {
            tappableElementInsets = this.f12311c.getTappableElementInsets();
            this.f12323u = o0.b.c(tappableElementInsets);
        }
        return this.f12323u;
    }

    @Override // w0.V, w0.d0
    public g0 p(int i5, int i6, int i7, int i8) {
        WindowInsets inset;
        inset = this.f12311c.inset(i5, i6, i7, i8);
        return g0.c(inset, null);
    }

    @Override // w0.W, w0.d0
    public void w(o0.b bVar) {
    }
}
