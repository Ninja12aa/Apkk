package com.google.android.material.snackbar;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import c3.a;
import t2.b;
import t2.d;
import t2.f;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@RestrictTo
/* loaded from: classes.dex */
public class SnackbarContentLayout extends LinearLayout implements ContentViewCallback {

    /* renamed from: b, reason: collision with root package name */
    private TextView f9973b;

    /* renamed from: e, reason: collision with root package name */
    private Button f9974e;

    /* renamed from: f, reason: collision with root package name */
    private final TimeInterpolator f9975f;

    /* renamed from: g, reason: collision with root package name */
    private int f9976g;

    public SnackbarContentLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9975f = a.g(context, b.J, u2.a.f15238b);
    }

    private static void a(View view, int i6, int i7) {
        if (ViewCompat.W(view)) {
            ViewCompat.D0(view, ViewCompat.G(view), i6, ViewCompat.F(view), i7);
        } else {
            view.setPadding(view.getPaddingLeft(), i6, view.getPaddingRight(), i7);
        }
    }

    private boolean b(int i6, int i7, int i8) {
        boolean z6;
        if (i6 != getOrientation()) {
            setOrientation(i6);
            z6 = true;
        } else {
            z6 = false;
        }
        if (this.f9973b.getPaddingTop() == i7 && this.f9973b.getPaddingBottom() == i8) {
            return z6;
        }
        a(this.f9973b, i7, i8);
        return true;
    }

    public Button getActionView() {
        return this.f9974e;
    }

    public TextView getMessageView() {
        return this.f9973b;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f9973b = (TextView) findViewById(f.M);
        this.f9974e = (Button) findViewById(f.L);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i6, int i7) {
        boolean z6;
        super.onMeasure(i6, i7);
        if (getOrientation() != 1) {
            int dimensionPixelSize = getResources().getDimensionPixelSize(d.f14752h);
            int dimensionPixelSize2 = getResources().getDimensionPixelSize(d.f14751g);
            Layout layout = this.f9973b.getLayout();
            if (layout != null && layout.getLineCount() > 1) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z6 && this.f9976g > 0 && this.f9974e.getMeasuredWidth() > this.f9976g) {
                if (!b(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
                    return;
                }
            } else {
                if (!z6) {
                    dimensionPixelSize = dimensionPixelSize2;
                }
                if (!b(0, dimensionPixelSize, dimensionPixelSize)) {
                    return;
                }
            }
            super.onMeasure(i6, i7);
        }
    }

    public void setMaxInlineActionWidth(int i6) {
        this.f9976g = i6;
    }
}
