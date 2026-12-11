package w0;

import android.view.DisplayCutout;
import java.util.Objects;

/* renamed from: w0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1819d {

    /* renamed from: a, reason: collision with root package name */
    public final DisplayCutout f12338a;

    public C1819d(DisplayCutout displayCutout) {
        this.f12338a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1819d.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f12338a, ((C1819d) obj).f12338a);
    }

    public final int hashCode() {
        int hashCode;
        hashCode = this.f12338a.hashCode();
        return hashCode;
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f12338a + "}";
    }
}
