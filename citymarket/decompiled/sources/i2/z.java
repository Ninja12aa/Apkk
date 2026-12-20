package i2;

import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes.dex */
public abstract class z {

    class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f29211a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Runnable f29212b;

        a(View view, Runnable runnable) {
            this.f29211a = view;
            this.f29212b = runnable;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (this.f29211a.getMeasuredWidth() <= 0 || this.f29211a.getMeasuredHeight() <= 0) {
                return;
            }
            this.f29211a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            this.f29212b.run();
        }
    }

    public static void a(View view, Runnable runnable) {
        if (view.getMeasuredWidth() <= 0 || view.getMeasuredHeight() <= 0) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(new a(view, runnable));
        } else {
            runnable.run();
        }
    }
}
