package U;

import android.view.DisplayCutout;
import java.util.Objects;

/* renamed from: U.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0283h {

    /* renamed from: a, reason: collision with root package name */
    public final DisplayCutout f6694a;

    public C0283h(DisplayCutout displayCutout) {
        this.f6694a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0283h.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f6694a, ((C0283h) obj).f6694a);
    }

    public final int hashCode() {
        int hashCode;
        hashCode = this.f6694a.hashCode();
        return hashCode;
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f6694a + "}";
    }
}
