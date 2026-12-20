package androidx.transition;

import android.view.View;
import android.view.WindowId;

/* loaded from: classes.dex */
class p0 implements q0 {

    /* renamed from: a, reason: collision with root package name */
    private final WindowId f4771a;

    p0(View view) {
        this.f4771a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof p0) && ((p0) obj).f4771a.equals(this.f4771a);
    }

    public int hashCode() {
        return this.f4771a.hashCode();
    }
}
