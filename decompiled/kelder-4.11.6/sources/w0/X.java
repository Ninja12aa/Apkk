package w0;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* loaded from: classes.dex */
public class X extends W {
    public X(g0 g0Var, WindowInsets windowInsets) {
        super(g0Var, windowInsets);
    }

    @Override // w0.d0
    public g0 a() {
        WindowInsets consumeDisplayCutout;
        consumeDisplayCutout = this.f12311c.consumeDisplayCutout();
        return g0.c(consumeDisplayCutout, null);
    }

    @Override // w0.V, w0.d0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof X)) {
            return false;
        }
        X x6 = (X) obj;
        return Objects.equals(this.f12311c, x6.f12311c) && Objects.equals(this.f12315g, x6.f12315g) && V.L(this.f12316h, x6.f12316h);
    }

    @Override // w0.d0
    public C1819d g() {
        DisplayCutout displayCutout;
        displayCutout = this.f12311c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new C1819d(displayCutout);
    }

    @Override // w0.d0
    public int hashCode() {
        return this.f12311c.hashCode();
    }
}
