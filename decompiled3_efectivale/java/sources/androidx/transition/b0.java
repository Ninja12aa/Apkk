package androidx.transition;

import android.view.View;
import android.view.WindowId;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
class b0 implements WindowIdImpl {

    /* renamed from: a, reason: collision with root package name */
    private final WindowId f4614a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b0(View view) {
        this.f4614a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        if ((obj instanceof b0) && ((b0) obj).f4614a.equals(this.f4614a)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.f4614a.hashCode();
    }
}
