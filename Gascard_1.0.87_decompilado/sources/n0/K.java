package n0;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class K extends J {
    public K(T t6, WindowInsets windowInsets) {
        super(t6, windowInsets);
    }

    @Override // n0.P
    public T a() {
        return T.c(null, this.f12047c.consumeDisplayCutout());
    }

    @Override // n0.P
    public C1457d e() {
        DisplayCutout displayCutout = this.f12047c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new C1457d(displayCutout);
    }

    @Override // n0.AbstractC1453I, n0.P
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K)) {
            return false;
        }
        K k6 = (K) obj;
        if (Objects.equals(this.f12047c, k6.f12047c) && Objects.equals(this.f12051g, k6.f12051g) && AbstractC1453I.y(this.f12052h, k6.f12052h)) {
            return true;
        }
        return false;
    }

    @Override // n0.P
    public int hashCode() {
        return this.f12047c.hashCode();
    }
}
