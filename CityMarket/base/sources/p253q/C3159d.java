package p253q;

import E0.L;
import E0.V;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.WeakHashMap;
import p142j.a;

/* JADX INFO: renamed from: q.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatBackgroundHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class C3159d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f34753a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b0 f34756d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b0 f34757e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b0 f34758f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f34755c = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3165j f34754b = C3165j.a();

    public C3159d(@NonNull View view) {
        this.f34753a = view;
    }

    public final void a() {
        View view = this.f34753a;
        Drawable background = view.getBackground();
        if (background != null) {
            if (this.f34756d != null) {
                if (this.f34758f == null) {
                    this.f34758f = new b0();
                }
                b0 b0Var = this.f34758f;
                b0Var.f34744a = null;
                b0Var.f34747d = false;
                b0Var.f34745b = null;
                b0Var.f34746c = false;
                WeakHashMap<View, V> weakHashMap = L.f1469a;
                ColorStateList colorStateListG = L.d.g(view);
                if (colorStateListG != null) {
                    b0Var.f34747d = true;
                    b0Var.f34744a = colorStateListG;
                }
                PorterDuff.Mode modeH = L.d.h(view);
                if (modeH != null) {
                    b0Var.f34746c = true;
                    b0Var.f34745b = modeH;
                }
                if (b0Var.f34747d || b0Var.f34746c) {
                    C3165j.e(background, b0Var, view.getDrawableState());
                    return;
                }
            }
            b0 b0Var2 = this.f34757e;
            if (b0Var2 != null) {
                C3165j.e(background, b0Var2, view.getDrawableState());
                return;
            }
            b0 b0Var3 = this.f34756d;
            if (b0Var3 != null) {
                C3165j.e(background, b0Var3, view.getDrawableState());
            }
        }
    }

    public final ColorStateList b() {
        b0 b0Var = this.f34757e;
        if (b0Var != null) {
            return b0Var.f34744a;
        }
        return null;
    }

    public final PorterDuff.Mode c() {
        b0 b0Var = this.f34757e;
        if (b0Var != null) {
            return b0Var.f34745b;
        }
        return null;
    }

    public final void d(AttributeSet attributeSet, int i10) {
        ColorStateList colorStateListF;
        View view = this.f34753a;
        Context context = view.getContext();
        int[] iArr = a.f30485B;
        d0 d0VarG = d0.g(context, attributeSet, iArr, i10, 0);
        TypedArray typedArray = d0VarG.f34760b;
        View view2 = this.f34753a;
        L.m(view2, view2.getContext(), iArr, attributeSet, d0VarG.f34760b, i10);
        try {
            if (typedArray.hasValue(0)) {
                this.f34755c = typedArray.getResourceId(0, -1);
                C3165j c3165j = this.f34754b;
                Context context2 = view.getContext();
                int i11 = this.f34755c;
                synchronized (c3165j) {
                    colorStateListF = c3165j.f34790a.f(context2, i11);
                }
                if (colorStateListF != null) {
                    g(colorStateListF);
                }
            }
            if (typedArray.hasValue(1)) {
                L.d.q(view, d0VarG.a(1));
            }
            if (typedArray.hasValue(2)) {
                L.d.r(view, J.c(typedArray.getInt(2, -1), null));
            }
            d0VarG.h();
        } catch (Throwable th) {
            d0VarG.h();
            throw th;
        }
    }

    public final void e() {
        this.f34755c = -1;
        g(null);
        a();
    }

    public final void f(int i10) {
        ColorStateList colorStateListF;
        this.f34755c = i10;
        C3165j c3165j = this.f34754b;
        if (c3165j != null) {
            Context context = this.f34753a.getContext();
            synchronized (c3165j) {
                colorStateListF = c3165j.f34790a.f(context, i10);
            }
        } else {
            colorStateListF = null;
        }
        g(colorStateListF);
        a();
    }

    public final void g(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f34756d == null) {
                this.f34756d = new b0();
            }
            b0 b0Var = this.f34756d;
            b0Var.f34744a = colorStateList;
            b0Var.f34747d = true;
        } else {
            this.f34756d = null;
        }
        a();
    }

    public final void h(ColorStateList colorStateList) {
        if (this.f34757e == null) {
            this.f34757e = new b0();
        }
        b0 b0Var = this.f34757e;
        b0Var.f34744a = colorStateList;
        b0Var.f34747d = true;
        a();
    }

    public final void i(PorterDuff.Mode mode) {
        if (this.f34757e == null) {
            this.f34757e = new b0();
        }
        b0 b0Var = this.f34757e;
        b0Var.f34745b = mode;
        b0Var.f34746c = true;
        a();
    }
}
