package S1;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;

/* loaded from: classes.dex */
public abstract class t {

    /* renamed from: a, reason: collision with root package name */
    public static final u f6270a;

    /* renamed from: b, reason: collision with root package name */
    public static final c f6271b;

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            f6270a = new v(4);
        } else {
            f6270a = new u(4);
        }
        f6271b = new c(Float.class, "translationAlpha", 5);
        new c(Rect.class, "clipBounds", 6);
    }

    public static void a(View view, int i9, int i10, int i11, int i12) {
        f6270a.B(view, i9, i10, i11, i12);
    }
}
