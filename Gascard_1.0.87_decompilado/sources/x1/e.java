package x1;

import android.view.View;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f14018a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14019b;

    public e(View view, String str) {
        G5.i.f("view", view);
        G5.i.f("viewMapKey", str);
        this.f14018a = new WeakReference(view);
        this.f14019b = str;
    }

    public final View a() {
        WeakReference weakReference = this.f14018a;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }
}
