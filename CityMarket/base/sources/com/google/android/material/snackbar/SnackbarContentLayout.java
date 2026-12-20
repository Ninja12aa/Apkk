package com.google.android.material.snackbar;

import E0.L;
import E0.V;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;
import java.util.WeakHashMap;
import p340v6.i;

/* JADX INFO: loaded from: classes.dex */
public class SnackbarContentLayout extends LinearLayout implements D6.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f20295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Button f20296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TimeInterpolator f20297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f20298d;

    public SnackbarContentLayout(@NonNull Context context) {
        this(context, null);
    }

    public SnackbarContentLayout(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20297c = i.d(context, R.attr.motionEasingEmphasizedInterpolator, p022b6.b.f16264b);
    }

    public final boolean a(int i10, int i11, int i12) {
        boolean z10;
        if (i10 != getOrientation()) {
            setOrientation(i10);
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f20295a.getPaddingTop() == i11 && this.f20295a.getPaddingBottom() == i12) {
            return z10;
        }
        TextView textView = this.f20295a;
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        if (textView.isPaddingRelative()) {
            textView.setPaddingRelative(textView.getPaddingStart(), i11, textView.getPaddingEnd(), i12);
            return true;
        }
        textView.setPadding(textView.getPaddingLeft(), i11, textView.getPaddingRight(), i12);
        return true;
    }

    public Button getActionView() {
        return this.f20296b;
    }

    public TextView getMessageView() {
        return this.f20295a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f20295a = (TextView) findViewById(R.id.snackbar_text);
        this.f20296b = (Button) findViewById(R.id.snackbar_action);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (getOrientation() == 1) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.design_snackbar_padding_vertical_2lines);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.design_snackbar_padding_vertical);
        Layout layout = this.f20295a.getLayout();
        boolean z10 = layout != null && layout.getLineCount() > 1;
        if (!z10 || this.f20298d <= 0 || this.f20296b.getMeasuredWidth() <= this.f20298d) {
            if (!z10) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (!a(0, dimensionPixelSize, dimensionPixelSize)) {
                return;
            }
        } else if (!a(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            return;
        }
        super.onMeasure(i10, i11);
    }

    public void setMaxInlineActionWidth(int i10) {
        this.f20298d = i10;
    }
}
