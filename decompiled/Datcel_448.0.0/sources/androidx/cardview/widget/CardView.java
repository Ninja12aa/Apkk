package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import l5.g;
import q.C1124m;
import v.AbstractC1337a;
import w.C1400a;

/* loaded from: classes.dex */
public class CardView extends FrameLayout {

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f8760f = {R.attr.colorBackground};

    /* renamed from: t, reason: collision with root package name */
    public static final C1124m f8761t = new C1124m();

    /* renamed from: a, reason: collision with root package name */
    public boolean f8762a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f8763b;

    /* renamed from: c, reason: collision with root package name */
    public final Rect f8764c;

    /* renamed from: d, reason: collision with root package name */
    public final Rect f8765d;

    /* renamed from: e, reason: collision with root package name */
    public final g f8766e;

    public CardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.linn.datcel.R.attr.cardViewStyle);
        ColorStateList valueOf;
        Rect rect = new Rect();
        this.f8764c = rect;
        this.f8765d = new Rect();
        g gVar = new g(this);
        this.f8766e = gVar;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1337a.f16728a, com.linn.datcel.R.attr.cardViewStyle, com.linn.datcel.R.style.CardView);
        if (obtainStyledAttributes.hasValue(2)) {
            valueOf = obtainStyledAttributes.getColorStateList(2);
        } else {
            TypedArray obtainStyledAttributes2 = getContext().obtainStyledAttributes(f8760f);
            int color = obtainStyledAttributes2.getColor(0, 0);
            obtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            valueOf = ColorStateList.valueOf(fArr[2] > 0.5f ? getResources().getColor(com.linn.datcel.R.color.cardview_light_background) : getResources().getColor(com.linn.datcel.R.color.cardview_dark_background));
        }
        float dimension = obtainStyledAttributes.getDimension(3, 0.0f);
        float dimension2 = obtainStyledAttributes.getDimension(4, 0.0f);
        float dimension3 = obtainStyledAttributes.getDimension(5, 0.0f);
        this.f8762a = obtainStyledAttributes.getBoolean(7, false);
        this.f8763b = obtainStyledAttributes.getBoolean(6, true);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(8, 0);
        rect.left = obtainStyledAttributes.getDimensionPixelSize(10, dimensionPixelSize);
        rect.top = obtainStyledAttributes.getDimensionPixelSize(12, dimensionPixelSize);
        rect.right = obtainStyledAttributes.getDimensionPixelSize(11, dimensionPixelSize);
        rect.bottom = obtainStyledAttributes.getDimensionPixelSize(9, dimensionPixelSize);
        dimension3 = dimension2 > dimension3 ? dimension2 : dimension3;
        obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.getDimensionPixelSize(1, 0);
        obtainStyledAttributes.recycle();
        C1124m c1124m = f8761t;
        C1400a c1400a = new C1400a(valueOf, dimension);
        gVar.f14178b = c1400a;
        setBackgroundDrawable(c1400a);
        setClipToOutline(true);
        setElevation(dimension2);
        c1124m.o(gVar, dimension3);
    }

    public ColorStateList getCardBackgroundColor() {
        return ((C1400a) ((Drawable) this.f8766e.f14178b)).f17219h;
    }

    public float getCardElevation() {
        return ((CardView) this.f8766e.f14179c).getElevation();
    }

    public int getContentPaddingBottom() {
        return this.f8764c.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f8764c.left;
    }

    public int getContentPaddingRight() {
        return this.f8764c.right;
    }

    public int getContentPaddingTop() {
        return this.f8764c.top;
    }

    public float getMaxCardElevation() {
        return ((C1400a) ((Drawable) this.f8766e.f14178b)).f17216e;
    }

    public boolean getPreventCornerOverlap() {
        return this.f8763b;
    }

    public float getRadius() {
        return ((C1400a) ((Drawable) this.f8766e.f14178b)).f17212a;
    }

    public boolean getUseCompatPadding() {
        return this.f8762a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
    }

    public void setCardBackgroundColor(int i9) {
        ColorStateList valueOf = ColorStateList.valueOf(i9);
        C1400a c1400a = (C1400a) ((Drawable) this.f8766e.f14178b);
        if (valueOf == null) {
            c1400a.getClass();
            valueOf = ColorStateList.valueOf(0);
        }
        c1400a.f17219h = valueOf;
        c1400a.f17213b.setColor(valueOf.getColorForState(c1400a.getState(), c1400a.f17219h.getDefaultColor()));
        c1400a.invalidateSelf();
    }

    public void setCardElevation(float f9) {
        ((CardView) this.f8766e.f14179c).setElevation(f9);
    }

    public void setMaxCardElevation(float f9) {
        f8761t.o(this.f8766e, f9);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i9) {
        super.setMinimumHeight(i9);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i9) {
        super.setMinimumWidth(i9);
    }

    @Override // android.view.View
    public final void setPadding(int i9, int i10, int i11, int i12) {
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i9, int i10, int i11, int i12) {
    }

    public void setPreventCornerOverlap(boolean z8) {
        if (z8 != this.f8763b) {
            this.f8763b = z8;
            C1124m c1124m = f8761t;
            g gVar = this.f8766e;
            c1124m.o(gVar, ((C1400a) ((Drawable) gVar.f14178b)).f17216e);
        }
    }

    public void setRadius(float f9) {
        C1400a c1400a = (C1400a) ((Drawable) this.f8766e.f14178b);
        if (f9 == c1400a.f17212a) {
            return;
        }
        c1400a.f17212a = f9;
        c1400a.b(null);
        c1400a.invalidateSelf();
    }

    public void setUseCompatPadding(boolean z8) {
        if (this.f8762a != z8) {
            this.f8762a = z8;
            C1124m c1124m = f8761t;
            g gVar = this.f8766e;
            c1124m.o(gVar, ((C1400a) ((Drawable) gVar.f14178b)).f17216e);
        }
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        C1400a c1400a = (C1400a) ((Drawable) this.f8766e.f14178b);
        if (colorStateList == null) {
            c1400a.getClass();
            colorStateList = ColorStateList.valueOf(0);
        }
        c1400a.f17219h = colorStateList;
        c1400a.f17213b.setColor(colorStateList.getColorForState(c1400a.getState(), c1400a.f17219h.getDefaultColor()));
        c1400a.invalidateSelf();
    }
}
