package androidx.transition;

import android.view.View;
import android.view.WindowId;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
