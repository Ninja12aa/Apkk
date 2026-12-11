package androidx.cardview.widget;

import E1.g;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import f0.AbstractC1317a;
import g0.C1341a;

/* loaded from: classes.dex */
public class CardView extends FrameLayout {

    /* renamed from: a0, reason: collision with root package name */
    public static final int[] f5563a0 = {R.attr.colorBackground};

    /* renamed from: b0, reason: collision with root package name */
    public static final g f5564b0 = new g(18);

    /* renamed from: S, reason: collision with root package name */
    public boolean f5565S;

    /* renamed from: T, reason: collision with root package name */
    public boolean f5566T;

    /* renamed from: U, reason: collision with root package name */
    public final Rect f5567U;

    /* renamed from: V, reason: collision with root package name */
    public final Rect f5568V;

    /* renamed from: W, reason: collision with root package name */
    public final U.g f5569W;

    public CardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, mx.kelder.R.attr.cardViewStyle);
        ColorStateList valueOf;
        Rect rect = new Rect();
        this.f5567U = rect;
        this.f5568V = new Rect();
        U.g gVar = new U.g(this);
        this.f5569W = gVar;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1317a.f8804a, mx.kelder.R.attr.cardViewStyle, mx.kelder.R.style.CardView);
        if (obtainStyledAttributes.hasValue(2)) {
            valueOf = obtainStyledAttributes.getColorStateList(2);
        } else {
            TypedArray obtainStyledAttributes2 = getContext().obtainStyledAttributes(f5563a0);
            int color = obtainStyledAttributes2.getColor(0, 0);
            obtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            valueOf = ColorStateList.valueOf(fArr[2] > 0.5f ? getResources().getColor(mx.kelder.R.color.cardview_light_background) : getResources().getColor(mx.kelder.R.color.cardview_dark_background));
        }
        float dimension = obtainStyledAttributes.getDimension(3, 0.0f);
        float dimension2 = obtainStyledAttributes.getDimension(4, 0.0f);
        float dimension3 = obtainStyledAttributes.getDimension(5, 0.0f);
        this.f5565S = obtainStyledAttributes.getBoolean(7, false);
        this.f5566T = obtainStyledAttributes.getBoolean(6, true);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(8, 0);
        rect.left = obtainStyledAttributes.getDimensionPixelSize(10, dimensionPixelSize);
        rect.top = obtainStyledAttributes.getDimensionPixelSize(12, dimensionPixelSize);
        rect.right = obtainStyledAttributes.getDimensionPixelSize(11, dimensionPixelSize);
        rect.bottom = obtainStyledAttributes.getDimensionPixelSize(9, dimensionPixelSize);
        dimension3 = dimension2 > dimension3 ? dimension2 : dimension3;
        obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.getDimensionPixelSize(1, 0);
        obtainStyledAttributes.recycle();
        g gVar2 = f5564b0;
        C1341a c1341a = new C1341a(valueOf, dimension);
        gVar.f3121T = c1341a;
        setBackgroundDrawable(c1341a);
        setClipToOutline(true);
        setElevation(dimension2);
        gVar2.o(gVar, dimension3);
    }

    public ColorStateList getCardBackgroundColor() {
        return ((C1341a) ((Drawable) this.f5569W.f3121T)).f8947h;
    }

    public float getCardElevation() {
        return ((CardView) this.f5569W.f3122U).getElevation();
    }

    public int getContentPaddingBottom() {
        return this.f5567U.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f5567U.left;
    }

    public int getContentPaddingRight() {
        return this.f5567U.right;
    }

    public int getContentPaddingTop() {
        return this.f5567U.top;
    }

    public float getMaxCardElevation() {
        return ((C1341a) ((Drawable) this.f5569W.f3121T)).f8944e;
    }

    public boolean getPreventCornerOverlap() {
        return this.f5566T;
    }

    public float getRadius() {
        return ((C1341a) ((Drawable) this.f5569W.f3121T)).f8940a;
    }

    public boolean getUseCompatPadding() {
        return this.f5565S;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i5, int i6) {
        super.onMeasure(i5, i6);
    }

    public void setCardBackgroundColor(int i5) {
        ColorStateList valueOf = ColorStateList.valueOf(i5);
        C1341a c1341a = (C1341a) ((Drawable) this.f5569W.f3121T);
        if (valueOf == null) {
            c1341a.getClass();
            valueOf = ColorStateList.valueOf(0);
        }
        c1341a.f8947h = valueOf;
        c1341a.f8941b.setColor(valueOf.getColorForState(c1341a.getState(), c1341a.f8947h.getDefaultColor()));
        c1341a.invalidateSelf();
    }

    public void setCardElevation(float f6) {
        ((CardView) this.f5569W.f3122U).setElevation(f6);
    }

    public void setMaxCardElevation(float f6) {
        f5564b0.o(this.f5569W, f6);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i5) {
        super.setMinimumHeight(i5);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i5) {
        super.setMinimumWidth(i5);
    }

    @Override // android.view.View
    public final void setPadding(int i5, int i6, int i7, int i8) {
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i5, int i6, int i7, int i8) {
    }

    public void setPreventCornerOverlap(boolean z2) {
        if (z2 != this.f5566T) {
            this.f5566T = z2;
            g gVar = f5564b0;
            U.g gVar2 = this.f5569W;
            gVar.o(gVar2, ((C1341a) ((Drawable) gVar2.f3121T)).f8944e);
        }
    }

    public void setRadius(float f6) {
        C1341a c1341a = (C1341a) ((Drawable) this.f5569W.f3121T);
        if (f6 == c1341a.f8940a) {
            return;
        }
        c1341a.f8940a = f6;
        c1341a.b(null);
        c1341a.invalidateSelf();
    }

    public void setUseCompatPadding(boolean z2) {
        if (this.f5565S != z2) {
            this.f5565S = z2;
            g gVar = f5564b0;
            U.g gVar2 = this.f5569W;
            gVar.o(gVar2, ((C1341a) ((Drawable) gVar2.f3121T)).f8944e);
        }
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        C1341a c1341a = (C1341a) ((Drawable) this.f5569W.f3121T);
        if (colorStateList == null) {
            c1341a.getClass();
            colorStateList = ColorStateList.valueOf(0);
        }
        c1341a.f8947h = colorStateList;
        c1341a.f8941b.setColor(colorStateList.getColorForState(c1341a.getState(), c1341a.f8947h.getDefaultColor()));
        c1341a.invalidateSelf();
    }
}
