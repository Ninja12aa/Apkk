package n5;

import android.animation.StateListAnimator;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.view.k0;
import u3.g0;

/* loaded from: classes.dex */
abstract class r {

    /* renamed from: a, reason: collision with root package name */
    private static final int f31586a = i2.t.f29113p0;

    private static class a {

        /* renamed from: a, reason: collision with root package name */
        private final Drawable f31587a;

        /* renamed from: b, reason: collision with root package name */
        private final float f31588b;

        /* renamed from: c, reason: collision with root package name */
        private Typeface f31589c;

        /* renamed from: d, reason: collision with root package name */
        private int f31590d;

        /* renamed from: e, reason: collision with root package name */
        private Float f31591e;

        /* renamed from: f, reason: collision with root package name */
        private ColorStateList f31592f;

        /* renamed from: g, reason: collision with root package name */
        private StateListAnimator f31593g;

        a(View view) {
            this.f31587a = view.getBackground();
            this.f31588b = k0.y(view);
            if (view instanceof TextView) {
                TextView textView = (TextView) view;
                this.f31589c = textView.getTypeface();
                this.f31590d = 0;
                this.f31591e = Float.valueOf(textView.getTextSize());
                this.f31592f = textView.getTextColors();
            }
            if (view instanceof Button) {
                this.f31593g = view.getStateListAnimator();
            }
        }
    }

    static void a(View view) {
        if (c(view, false) == null) {
            view.setTag(f31586a, new a(view));
        }
    }

    static Drawable b(View view) {
        a c10 = c(view, true);
        if (c10 != null) {
            return c10.f31587a;
        }
        return null;
    }

    private static a c(View view, boolean z10) {
        a aVar = (a) d.a(a.class, view.getTag(f31586a));
        if (aVar == null && z10) {
            g0.f34465j.d(String.format("Default style not available for %s (%s). Method beforeSetThemeProperties() should have been called previously but it wasn't.", view.toString(), view.getClass().getName()));
        }
        return aVar;
    }

    static int d(TextView textView) {
        a c10 = c(textView, true);
        if (c10 == null || c10.f31592f == null) {
            return -1;
        }
        return c10.f31592f.getDefaultColor();
    }

    static void e(View view) {
        a c10 = c(view, true);
        if (c10 == null || c10.f31587a == view.getBackground()) {
            return;
        }
        view.setBackground(c10.f31587a);
    }

    static void f(View view) {
        a c10 = c(view, true);
        if (c10 != null) {
            k0.A0(view, c10.f31588b);
        }
        if (!(view instanceof Button) || c10 == null || c10.f31593g == null) {
            return;
        }
        view.setStateListAnimator(c10.f31593g);
    }

    static void g(TextView textView) {
        a c10 = c(textView, true);
        if (c10 != null) {
            textView.setTextColor(c10.f31592f);
        }
    }

    static void h(TextView textView) {
        a c10 = c(textView, true);
        if (c10 != null) {
            textView.setTextSize(0, c10.f31591e.floatValue());
        }
    }

    static void i(TextView textView) {
        a c10 = c(textView, true);
        if (c10 != null) {
            textView.setTypeface(c10.f31589c, c10.f31590d);
        }
    }
}
