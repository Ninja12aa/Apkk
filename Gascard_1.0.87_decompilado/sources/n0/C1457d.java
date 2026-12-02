package n0;

import android.view.DisplayCutout;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: n0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1457d {

    /* renamed from: a, reason: collision with root package name */
    public final DisplayCutout f12078a;

    public C1457d(DisplayCutout displayCutout) {
        this.f12078a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1457d.class == obj.getClass()) {
            return Objects.equals(this.f12078a, ((C1457d) obj).f12078a);
        }
        return false;
    }

    public final int hashCode() {
        DisplayCutout displayCutout = this.f12078a;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f12078a + "}";
    }
}
