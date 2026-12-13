package k4;

import U.B;
import U.D;
import U.L;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import c4.AbstractC0530k;
import com.linn.datcel.R;
import i4.g;
import i4.k;
import java.util.WeakHashMap;
import n4.AbstractC1008a;
import r2.AbstractC1192f;

/* loaded from: classes.dex */
public abstract class c extends FrameLayout {

    /* renamed from: v, reason: collision with root package name */
    public static final b f13686v = new b();

    /* renamed from: a, reason: collision with root package name */
    public final k f13687a;

    /* renamed from: b, reason: collision with root package name */
    public int f13688b;

    /* renamed from: c, reason: collision with root package name */
    public final float f13689c;

    /* renamed from: d, reason: collision with root package name */
    public final float f13690d;

    /* renamed from: e, reason: collision with root package name */
    public final int f13691e;

    /* renamed from: f, reason: collision with root package name */
    public final int f13692f;

    /* renamed from: t, reason: collision with root package name */
    public ColorStateList f13693t;

    /* renamed from: u, reason: collision with root package name */
    public PorterDuff.Mode f13694u;

    /* JADX WARN: Multi-variable type inference failed */
    public c(Context context, AttributeSet attributeSet) {
        super(AbstractC1008a.a(context, attributeSet, 0, 0), attributeSet);
        GradientDrawable gradientDrawable;
        Context context2 = getContext();
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, O3.a.f5008x);
        if (obtainStyledAttributes.hasValue(6)) {
            float dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(6, 0);
            WeakHashMap weakHashMap = L.f6624a;
            D.k(this, dimensionPixelSize);
        }
        this.f13688b = obtainStyledAttributes.getInt(2, 0);
        if (obtainStyledAttributes.hasValue(8) || obtainStyledAttributes.hasValue(9)) {
            this.f13687a = k.b(context2, attributeSet, 0, 0).a();
        }
        this.f13689c = obtainStyledAttributes.getFloat(3, 1.0f);
        setBackgroundTintList(D3.c.E(context2, obtainStyledAttributes, 4));
        setBackgroundTintMode(AbstractC0530k.g(obtainStyledAttributes.getInt(5, -1), PorterDuff.Mode.SRC_IN));
        this.f13690d = obtainStyledAttributes.getFloat(1, 1.0f);
        this.f13691e = obtainStyledAttributes.getDimensionPixelSize(0, -1);
        this.f13692f = obtainStyledAttributes.getDimensionPixelSize(7, -1);
        obtainStyledAttributes.recycle();
        setOnTouchListener(f13686v);
        setFocusable(true);
        if (getBackground() == null) {
            int l = AbstractC1192f.l(getBackgroundOverlayColorAlpha(), AbstractC1192f.g(this, R.attr.colorSurface), AbstractC1192f.g(this, R.attr.colorOnSurface));
            k kVar = this.f13687a;
            if (kVar != null) {
                int i9 = d.f13695a;
                g gVar = new g(kVar);
                gVar.j(ColorStateList.valueOf(l));
                gradientDrawable = gVar;
            } else {
                Resources resources = getResources();
                int i10 = d.f13695a;
                float dimension = resources.getDimension(R.dimen.mtrl_snackbar_background_corner_radius);
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setShape(0);
                gradientDrawable2.setCornerRadius(dimension);
                gradientDrawable2.setColor(l);
                gradientDrawable = gradientDrawable2;
            }
            ColorStateList colorStateList = this.f13693t;
            if (colorStateList != null) {
                gradientDrawable.setTintList(colorStateList);
            }
            WeakHashMap weakHashMap2 = L.f6624a;
            setBackground(gradientDrawable);
        }
    }

    public float getActionTextColorAlpha() {
        return this.f13690d;
    }

    public int getAnimationMode() {
        return this.f13688b;
    }

    public float getBackgroundOverlayColorAlpha() {
        return this.f13689c;
    }

    public int getMaxInlineActionWidth() {
        return this.f13692f;
    }

    public int getMaxWidth() {
        return this.f13691e;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        WeakHashMap weakHashMap = L.f6624a;
        B.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z8, int i9, int i10, int i11, int i12) {
        super.onLayout(z8, i9, i10, i11, i12);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
        int i11 = this.f13691e;
        if (i11 <= 0 || getMeasuredWidth() <= i11) {
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i11, 1073741824), i10);
    }

    public void setAnimationMode(int i9) {
        this.f13688b = i9;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable != null && this.f13693t != null) {
            drawable = drawable.mutate();
            drawable.setTintList(this.f13693t);
            drawable.setTintMode(this.f13694u);
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        this.f13693t = colorStateList;
        if (getBackground() != null) {
            Drawable mutate = getBackground().mutate();
            mutate.setTintList(colorStateList);
            mutate.setTintMode(this.f13694u);
            if (mutate != getBackground()) {
                super.setBackgroundDrawable(mutate);
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        this.f13694u = mode;
        if (getBackground() != null) {
            Drawable mutate = getBackground().mutate();
            mutate.setTintMode(mode);
            if (mutate != getBackground()) {
                super.setBackgroundDrawable(mutate);
            }
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        setOnTouchListener(onClickListener != null ? null : f13686v);
        super.setOnClickListener(onClickListener);
    }

    private void setBaseTransientBottomBar(d dVar) {
    }
}
