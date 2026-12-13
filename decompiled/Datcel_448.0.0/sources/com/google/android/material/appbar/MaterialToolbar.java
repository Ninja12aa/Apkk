package com.google.android.material.appbar;

import D2.e;
import D3.c;
import O3.a;
import U.D;
import U.L;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.Menu;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import c4.AbstractC0530k;
import com.linn.datcel.R;
import i4.g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import n4.AbstractC1008a;
import p.l;

/* loaded from: classes.dex */
public class MaterialToolbar extends Toolbar {

    /* renamed from: m0, reason: collision with root package name */
    public static final ImageView.ScaleType[] f10238m0 = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* renamed from: h0, reason: collision with root package name */
    public Integer f10239h0;

    /* renamed from: i0, reason: collision with root package name */
    public boolean f10240i0;

    /* renamed from: j0, reason: collision with root package name */
    public boolean f10241j0;

    /* renamed from: k0, reason: collision with root package name */
    public ImageView.ScaleType f10242k0;

    /* renamed from: l0, reason: collision with root package name */
    public Boolean f10243l0;

    public MaterialToolbar(Context context, AttributeSet attributeSet) {
        super(AbstractC1008a.a(context, attributeSet, R.attr.toolbarStyle, R.style.Widget_MaterialComponents_Toolbar), attributeSet, 0);
        Context context2 = getContext();
        TypedArray f9 = AbstractC0530k.f(context2, attributeSet, a.f5003s, R.attr.toolbarStyle, R.style.Widget_MaterialComponents_Toolbar, new int[0]);
        if (f9.hasValue(2)) {
            setNavigationIconTint(f9.getColor(2, -1));
        }
        this.f10240i0 = f9.getBoolean(4, false);
        this.f10241j0 = f9.getBoolean(3, false);
        int i9 = f9.getInt(1, -1);
        if (i9 >= 0) {
            ImageView.ScaleType[] scaleTypeArr = f10238m0;
            if (i9 < scaleTypeArr.length) {
                this.f10242k0 = scaleTypeArr[i9];
            }
        }
        if (f9.hasValue(0)) {
            this.f10243l0 = Boolean.valueOf(f9.getBoolean(0, false));
        }
        f9.recycle();
        Drawable background = getBackground();
        ColorStateList valueOf = background == null ? ColorStateList.valueOf(0) : c.G(background);
        if (valueOf != null) {
            g gVar = new g();
            gVar.j(valueOf);
            gVar.h(context2);
            WeakHashMap weakHashMap = L.f6624a;
            gVar.i(D.e(this));
            setBackground(gVar);
        }
    }

    public ImageView.ScaleType getLogoScaleType() {
        return this.f10242k0;
    }

    public Integer getNavigationIconTint() {
        return this.f10239h0;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public final void m(int i9) {
        Menu menu = getMenu();
        boolean z8 = menu instanceof l;
        if (z8) {
            ((l) menu).w();
        }
        super.m(i9);
        if (z8) {
            ((l) menu).v();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof g) {
            e.F(this, (g) background);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z8, int i9, int i10, int i11, int i12) {
        ImageView imageView;
        Drawable drawable;
        super.onLayout(z8, i9, i10, i11, i12);
        int i13 = 0;
        ImageView imageView2 = null;
        if (this.f10240i0 || this.f10241j0) {
            ArrayList d4 = AbstractC0530k.d(this, getTitle());
            boolean isEmpty = d4.isEmpty();
            B.g gVar = AbstractC0530k.f9830c;
            TextView textView = isEmpty ? null : (TextView) Collections.min(d4, gVar);
            ArrayList d7 = AbstractC0530k.d(this, getSubtitle());
            TextView textView2 = d7.isEmpty() ? null : (TextView) Collections.max(d7, gVar);
            if (textView != null || textView2 != null) {
                int measuredWidth = getMeasuredWidth();
                int i14 = measuredWidth / 2;
                int paddingLeft = getPaddingLeft();
                int paddingRight = measuredWidth - getPaddingRight();
                for (int i15 = 0; i15 < getChildCount(); i15++) {
                    View childAt = getChildAt(i15);
                    if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                        if (childAt.getRight() < i14 && childAt.getRight() > paddingLeft) {
                            paddingLeft = childAt.getRight();
                        }
                        if (childAt.getLeft() > i14 && childAt.getLeft() < paddingRight) {
                            paddingRight = childAt.getLeft();
                        }
                    }
                }
                Pair pair = new Pair(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
                if (this.f10240i0 && textView != null) {
                    v(textView, pair);
                }
                if (this.f10241j0 && textView2 != null) {
                    v(textView2, pair);
                }
            }
        }
        Drawable logo = getLogo();
        if (logo != null) {
            while (true) {
                if (i13 >= getChildCount()) {
                    break;
                }
                View childAt2 = getChildAt(i13);
                if ((childAt2 instanceof ImageView) && (drawable = (imageView = (ImageView) childAt2).getDrawable()) != null && drawable.getConstantState() != null && drawable.getConstantState().equals(logo.getConstantState())) {
                    imageView2 = imageView;
                    break;
                }
                i13++;
            }
        }
        if (imageView2 != null) {
            Boolean bool = this.f10243l0;
            if (bool != null) {
                imageView2.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.f10242k0;
            if (scaleType != null) {
                imageView2.setScaleType(scaleType);
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f9) {
        super.setElevation(f9);
        Drawable background = getBackground();
        if (background instanceof g) {
            ((g) background).i(f9);
        }
    }

    public void setLogoAdjustViewBounds(boolean z8) {
        Boolean bool = this.f10243l0;
        if (bool == null || bool.booleanValue() != z8) {
            this.f10243l0 = Boolean.valueOf(z8);
            requestLayout();
        }
    }

    public void setLogoScaleType(ImageView.ScaleType scaleType) {
        if (this.f10242k0 != scaleType) {
            this.f10242k0 = scaleType;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null && this.f10239h0 != null) {
            drawable = drawable.mutate();
            drawable.setTint(this.f10239h0.intValue());
        }
        super.setNavigationIcon(drawable);
    }

    public void setNavigationIconTint(int i9) {
        this.f10239h0 = Integer.valueOf(i9);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z8) {
        if (this.f10241j0 != z8) {
            this.f10241j0 = z8;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z8) {
        if (this.f10240i0 != z8) {
            this.f10240i0 = z8;
            requestLayout();
        }
    }

    public final void v(TextView textView, Pair pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = textView.getMeasuredWidth();
        int i9 = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i10 = measuredWidth2 + i9;
        int max = Math.max(Math.max(((Integer) pair.first).intValue() - i9, 0), Math.max(i10 - ((Integer) pair.second).intValue(), 0));
        if (max > 0) {
            i9 += max;
            i10 -= max;
            textView.measure(View.MeasureSpec.makeMeasureSpec(i10 - i9, 1073741824), textView.getMeasuredHeightAndState());
        }
        textView.layout(i9, textView.getTop(), i10, textView.getBottom());
    }
}
