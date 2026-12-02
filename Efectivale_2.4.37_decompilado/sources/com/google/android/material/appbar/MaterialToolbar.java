package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.ViewCompat;
import com.google.android.material.internal.m;
import com.google.android.material.internal.n;
import com.google.android.material.shape.MaterialShapeDrawable;
import t2.j;
import t2.k;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class MaterialToolbar extends Toolbar {

    /* renamed from: f0, reason: collision with root package name */
    private static final int f9054f0 = j.f14880t;

    /* renamed from: g0, reason: collision with root package name */
    private static final ImageView.ScaleType[] f9055g0 = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* renamed from: a0, reason: collision with root package name */
    private Integer f9056a0;

    /* renamed from: b0, reason: collision with root package name */
    private boolean f9057b0;

    /* renamed from: c0, reason: collision with root package name */
    private boolean f9058c0;

    /* renamed from: d0, reason: collision with root package name */
    private ImageView.ScaleType f9059d0;

    /* renamed from: e0, reason: collision with root package name */
    private Boolean f9060e0;

    public MaterialToolbar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, t2.b.Z);
    }

    private Pair S(TextView textView, TextView textView2) {
        int measuredWidth = getMeasuredWidth();
        int i6 = measuredWidth / 2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = measuredWidth - getPaddingRight();
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                if (childAt.getRight() < i6 && childAt.getRight() > paddingLeft) {
                    paddingLeft = childAt.getRight();
                }
                if (childAt.getLeft() > i6 && childAt.getLeft() < paddingRight) {
                    paddingRight = childAt.getLeft();
                }
            }
        }
        return new Pair(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
    }

    private void T(Context context) {
        int i6;
        Drawable background = getBackground();
        if (background != null && !(background instanceof ColorDrawable)) {
            return;
        }
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
        if (background != null) {
            i6 = ((ColorDrawable) background).getColor();
        } else {
            i6 = 0;
        }
        materialShapeDrawable.T(ColorStateList.valueOf(i6));
        materialShapeDrawable.J(context);
        materialShapeDrawable.S(ViewCompat.w(this));
        ViewCompat.t0(this, materialShapeDrawable);
    }

    private void U(View view, Pair pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = view.getMeasuredWidth();
        int i6 = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i7 = measuredWidth2 + i6;
        int max = Math.max(Math.max(((Integer) pair.first).intValue() - i6, 0), Math.max(i7 - ((Integer) pair.second).intValue(), 0));
        if (max > 0) {
            i6 += max;
            i7 -= max;
            view.measure(View.MeasureSpec.makeMeasureSpec(i7 - i6, 1073741824), view.getMeasuredHeightAndState());
        }
        view.layout(i6, view.getTop(), i7, view.getBottom());
    }

    private void V() {
        if (this.f9057b0 || this.f9058c0) {
            TextView e6 = n.e(this);
            TextView c7 = n.c(this);
            if (e6 != null || c7 != null) {
                Pair S = S(e6, c7);
                if (this.f9057b0 && e6 != null) {
                    U(e6, S);
                }
                if (this.f9058c0 && c7 != null) {
                    U(c7, S);
                }
            }
        }
    }

    private Drawable W(Drawable drawable) {
        if (drawable != null && this.f9056a0 != null) {
            Drawable r6 = androidx.core.graphics.drawable.a.r(drawable.mutate());
            androidx.core.graphics.drawable.a.n(r6, this.f9056a0.intValue());
            return r6;
        }
        return drawable;
    }

    private void X() {
        ImageView b7 = n.b(this);
        if (b7 != null) {
            Boolean bool = this.f9060e0;
            if (bool != null) {
                b7.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.f9059d0;
            if (scaleType != null) {
                b7.setScaleType(scaleType);
            }
        }
    }

    @Nullable
    public ImageView.ScaleType getLogoScaleType() {
        return this.f9059d0;
    }

    @Nullable
    @ColorInt
    public Integer getNavigationIconTint() {
        return this.f9056a0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.google.android.material.shape.c.e(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z6, int i6, int i7, int i8, int i9) {
        super.onLayout(z6, i6, i7, i8, i9);
        V();
        X();
    }

    @Override // android.view.View
    @RequiresApi
    public void setElevation(float f6) {
        super.setElevation(f6);
        com.google.android.material.shape.c.d(this, f6);
    }

    public void setLogoAdjustViewBounds(boolean z6) {
        Boolean bool = this.f9060e0;
        if (bool != null && bool.booleanValue() == z6) {
            return;
        }
        this.f9060e0 = Boolean.valueOf(z6);
        requestLayout();
    }

    public void setLogoScaleType(@NonNull ImageView.ScaleType scaleType) {
        if (this.f9059d0 != scaleType) {
            this.f9059d0 = scaleType;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(@Nullable Drawable drawable) {
        super.setNavigationIcon(W(drawable));
    }

    public void setNavigationIconTint(@ColorInt int i6) {
        this.f9056a0 = Integer.valueOf(i6);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z6) {
        if (this.f9058c0 != z6) {
            this.f9058c0 = z6;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z6) {
        if (this.f9057b0 != z6) {
            this.f9057b0 = z6;
            requestLayout();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MaterialToolbar(Context context, AttributeSet attributeSet, int i6) {
        super(j3.a.c(context, attributeSet, i6, r4), attributeSet, i6);
        int i7 = f9054f0;
        Context context2 = getContext();
        TypedArray i8 = m.i(context2, attributeSet, k.W3, i6, i7, new int[0]);
        int i9 = k.Z3;
        if (i8.hasValue(i9)) {
            setNavigationIconTint(i8.getColor(i9, -1));
        }
        this.f9057b0 = i8.getBoolean(k.f14894b4, false);
        this.f9058c0 = i8.getBoolean(k.f14886a4, false);
        int i10 = i8.getInt(k.Y3, -1);
        if (i10 >= 0) {
            ImageView.ScaleType[] scaleTypeArr = f9055g0;
            if (i10 < scaleTypeArr.length) {
                this.f9059d0 = scaleTypeArr[i10];
            }
        }
        int i11 = k.X3;
        if (i8.hasValue(i11)) {
            this.f9060e0 = Boolean.valueOf(i8.getBoolean(i11, false));
        }
        i8.recycle();
        T(context2);
    }
}
