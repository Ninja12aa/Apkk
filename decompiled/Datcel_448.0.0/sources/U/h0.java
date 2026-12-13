package U;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* loaded from: classes.dex */
public class h0 extends g0 {
    public h0(q0 q0Var, WindowInsets windowInsets) {
        super(q0Var, windowInsets);
    }

    @Override // U.m0
    public q0 a() {
        WindowInsets consumeDisplayCutout;
        consumeDisplayCutout = this.f6679c.consumeDisplayCutout();
        return q0.g(null, consumeDisplayCutout);
    }

    @Override // U.m0
    public C0283h e() {
        DisplayCutout displayCutout;
        displayCutout = this.f6679c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new C0283h(displayCutout);
    }

    @Override // U.f0, U.m0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return Objects.equals(this.f6679c, h0Var.f6679c) && Objects.equals(this.f6683g, h0Var.f6683g) && f0.A(this.f6684h, h0Var.f6684h);
    }

    @Override // U.m0
    public int hashCode() {
        return this.f6679c.hashCode();
    }
}
