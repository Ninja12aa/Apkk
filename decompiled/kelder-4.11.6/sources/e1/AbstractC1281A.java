package e1;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;

/* renamed from: e1.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1281A {

    /* renamed from: a, reason: collision with root package name */
    public static final C1282B f8523a;

    /* renamed from: b, reason: collision with root package name */
    public static final C1290c f8524b;

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            f8523a = new C1283C();
        } else {
            f8523a = new C1282B();
        }
        f8524b = new C1290c(Float.class, "translationAlpha", 5);
        new C1290c(Rect.class, "clipBounds", 6);
    }

    public static void a(View view, int i5, int i6, int i7, int i8) {
        f8523a.d(view, i5, i6, i7, i8);
    }
}
