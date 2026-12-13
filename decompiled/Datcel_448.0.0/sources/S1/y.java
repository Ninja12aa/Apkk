package S1;

import android.view.ViewGroup;
import android.view.WindowId;

/* loaded from: classes.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final WindowId f6286a;

    public y(ViewGroup viewGroup) {
        this.f6286a = viewGroup.getWindowId();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof y) && ((y) obj).f6286a.equals(this.f6286a);
    }

    public final int hashCode() {
        return this.f6286a.hashCode();
    }
}
