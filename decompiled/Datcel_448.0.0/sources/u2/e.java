package u2;

import android.view.View;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f16502a;

    /* renamed from: b, reason: collision with root package name */
    public final String f16503b;

    public e(View view, String viewMapKey) {
        kotlin.jvm.internal.k.f(view, "view");
        kotlin.jvm.internal.k.f(viewMapKey, "viewMapKey");
        this.f16502a = new WeakReference(view);
        this.f16503b = viewMapKey;
    }

    public final View a() {
        WeakReference weakReference = this.f16502a;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }
}
