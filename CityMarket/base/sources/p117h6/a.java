package p117h6;

import B6.g;
import B6.i;
import B6.l;
import B6.q;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import p308t6.s;
import p371x6.c;
import p387y6.b;

/* JADX INFO: compiled from: MaterialCardView.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends CardView implements Checkable, q {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f28654l = {R.attr.state_checkable};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f28655m = {R.attr.state_checked};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f28656n = {com.citymarket.nuevaapp.R.attr.state_dragged};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final d f28657h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f28658i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f28659j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f28660k;

    /* JADX INFO: renamed from: h6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MaterialCardView.java */
    public interface InterfaceC0335a {
    }

    public a(Context context) {
        this(context, null);
    }

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.citymarket.nuevaapp.R.attr.materialCardViewStyle);
    }

    public a(Context context, AttributeSet attributeSet, int i10) {
        super(H6.a.a(context, attributeSet, i10, com.citymarket.nuevaapp.R.style.Widget_MaterialComponents_CardView), attributeSet, i10);
        this.f28659j = false;
        this.f28660k = false;
        this.f28658i = true;
        TypedArray typedArrayD = s.d(getContext(), attributeSet, p006a6.a.f10573w, i10, com.citymarket.nuevaapp.R.style.Widget_MaterialComponents_CardView, new int[0]);
        d dVar = new d(this, attributeSet, i10, com.citymarket.nuevaapp.R.style.Widget_MaterialComponents_CardView);
        this.f28657h = dVar;
        ColorStateList cardBackgroundColor = super.getCardBackgroundColor();
        g gVar = dVar.f28667c;
        gVar.n(cardBackgroundColor);
        dVar.f28666b.set(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        dVar.l();
        a aVar = dVar.f28665a;
        ColorStateList colorStateListA = c.a(aVar.getContext(), typedArrayD, 11);
        dVar.f28678n = colorStateListA;
        if (colorStateListA == null) {
            dVar.f28678n = ColorStateList.valueOf(-1);
        }
        dVar.f28672h = typedArrayD.getDimensionPixelSize(12, 0);
        boolean z10 = typedArrayD.getBoolean(0, false);
        dVar.f28683s = z10;
        aVar.setLongClickable(z10);
        dVar.f28676l = c.a(aVar.getContext(), typedArrayD, 6);
        dVar.g(c.c(aVar.getContext(), typedArrayD, 2));
        dVar.f28670f = typedArrayD.getDimensionPixelSize(5, 0);
        dVar.f28669e = typedArrayD.getDimensionPixelSize(4, 0);
        dVar.f28671g = typedArrayD.getInteger(3, 8388661);
        ColorStateList colorStateListA2 = c.a(aVar.getContext(), typedArrayD, 7);
        dVar.f28675k = colorStateListA2;
        if (colorStateListA2 == null) {
            dVar.f28675k = ColorStateList.valueOf(p212n6.a.a(com.citymarket.nuevaapp.R.attr.colorControlHighlight, aVar));
        }
        ColorStateList colorStateListA3 = c.a(aVar.getContext(), typedArrayD, 1);
        g gVar2 = dVar.f28668d;
        gVar2.n(colorStateListA3 == null ? ColorStateList.valueOf(0) : colorStateListA3);
        int[] iArr = b.f37850a;
        RippleDrawable rippleDrawable = dVar.f28679o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(dVar.f28675k);
        }
        gVar.m(aVar.getCardElevation());
        float f10 = dVar.f28672h;
        ColorStateList colorStateList = dVar.f28678n;
        gVar2.f370a.f403j = f10;
        gVar2.invalidateSelf();
        gVar2.t(colorStateList);
        aVar.setBackgroundInternal(dVar.d(gVar));
        Drawable drawableC = dVar.j() ? dVar.c() : gVar2;
        dVar.f28673i = drawableC;
        aVar.setForeground(dVar.d(drawableC));
        typedArrayD.recycle();
    }

    @NonNull
    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.f28657h.f28667c.getBounds());
        return rectF;
    }

    public final void f() {
        d dVar;
        RippleDrawable rippleDrawable;
        if (Build.VERSION.SDK_INT <= 26 || (rippleDrawable = (dVar = this.f28657h).f28679o) == null) {
            return;
        }
        Rect bounds = rippleDrawable.getBounds();
        int i10 = bounds.bottom;
        dVar.f28679o.setBounds(bounds.left, bounds.top, bounds.right, i10 - 1);
        dVar.f28679o.setBounds(bounds.left, bounds.top, bounds.right, i10);
    }

    @Override // androidx.cardview.widget.CardView
    @NonNull
    public ColorStateList getCardBackgroundColor() {
        return this.f28657h.f28667c.f370a.f396c;
    }

    @NonNull
    public ColorStateList getCardForegroundColor() {
        return this.f28657h.f28668d.f370a.f396c;
    }

    public float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        return this.f28657h.f28674j;
    }

    public int getCheckedIconGravity() {
        return this.f28657h.f28671g;
    }

    public int getCheckedIconMargin() {
        return this.f28657h.f28669e;
    }

    public int getCheckedIconSize() {
        return this.f28657h.f28670f;
    }

    public ColorStateList getCheckedIconTint() {
        return this.f28657h.f28676l;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.f28657h.f28666b.bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.f28657h.f28666b.left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.f28657h.f28666b.right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.f28657h.f28666b.top;
    }

    public float getProgress() {
        return this.f28657h.f28667c.f370a.f402i;
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.f28657h.f28667c.i();
    }

    public ColorStateList getRippleColor() {
        return this.f28657h.f28675k;
    }

    @NonNull
    public l getShapeAppearanceModel() {
        return this.f28657h.f28677m;
    }

    @Deprecated
    public int getStrokeColor() {
        ColorStateList colorStateList = this.f28657h.f28678n;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    public ColorStateList getStrokeColorStateList() {
        return this.f28657h.f28678n;
    }

    public int getStrokeWidth() {
        return this.f28657h.f28672h;
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f28659j;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        d dVar = this.f28657h;
        dVar.k();
        i.b(this, dVar.f28667c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 3);
        d dVar = this.f28657h;
        if (dVar != null && dVar.f28683s) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f28654l);
        }
        if (this.f28659j) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f28655m);
        }
        if (this.f28660k) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f28656n);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(@NonNull AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(this.f28659j);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        d dVar = this.f28657h;
        accessibilityNodeInfo.setCheckable(dVar != null && dVar.f28683s);
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(this.f28659j);
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        this.f28657h.e(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.f28658i) {
            d dVar = this.f28657h;
            if (!dVar.f28682r) {
                Log.i("MaterialCardView", "Setting a custom background is not supported.");
                dVar.f28682r = true;
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(int i10) {
        this.f28657h.f28667c.n(ColorStateList.valueOf(i10));
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(ColorStateList colorStateList) {
        this.f28657h.f28667c.n(colorStateList);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f10) {
        super.setCardElevation(f10);
        d dVar = this.f28657h;
        dVar.f28667c.m(dVar.f28665a.getCardElevation());
    }

    public void setCardForegroundColor(ColorStateList colorStateList) {
        g gVar = this.f28657h.f28668d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        gVar.n(colorStateList);
    }

    public void setCheckable(boolean z10) {
        this.f28657h.f28683s = z10;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        if (this.f28659j != z10) {
            toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        this.f28657h.g(drawable);
    }

    public void setCheckedIconGravity(int i10) {
        d dVar = this.f28657h;
        if (dVar.f28671g != i10) {
            dVar.f28671g = i10;
            a aVar = dVar.f28665a;
            dVar.e(aVar.getMeasuredWidth(), aVar.getMeasuredHeight());
        }
    }

    public void setCheckedIconMargin(int i10) {
        this.f28657h.f28669e = i10;
    }

    public void setCheckedIconMarginResource(int i10) {
        if (i10 != -1) {
            this.f28657h.f28669e = getResources().getDimensionPixelSize(i10);
        }
    }

    public void setCheckedIconResource(int i10) {
        this.f28657h.g(p175l.a.a(getContext(), i10));
    }

    public void setCheckedIconSize(int i10) {
        this.f28657h.f28670f = i10;
    }

    public void setCheckedIconSizeResource(int i10) {
        if (i10 != 0) {
            this.f28657h.f28670f = getResources().getDimensionPixelSize(i10);
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        d dVar = this.f28657h;
        dVar.f28676l = colorStateList;
        Drawable drawable = dVar.f28674j;
        if (drawable != null) {
            p334v0.a.C0478a.h(drawable, colorStateList);
        }
    }

    @Override // android.view.View
    public void setClickable(boolean z10) {
        super.setClickable(z10);
        d dVar = this.f28657h;
        if (dVar != null) {
            dVar.k();
        }
    }

    public void setDragged(boolean z10) {
        if (this.f28660k != z10) {
            this.f28660k = z10;
            refreshDrawableState();
            f();
            invalidate();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f10) {
        super.setMaxCardElevation(f10);
        this.f28657h.m();
    }

    public void setOnCheckedChangeListener(InterfaceC0335a interfaceC0335a) {
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z10) {
        super.setPreventCornerOverlap(z10);
        d dVar = this.f28657h;
        dVar.m();
        dVar.l();
    }

    public void setProgress(float f10) {
        d dVar = this.f28657h;
        dVar.f28667c.o(f10);
        g gVar = dVar.f28668d;
        if (gVar != null) {
            gVar.o(f10);
        }
        g gVar2 = dVar.f28681q;
        if (gVar2 != null) {
            gVar2.o(f10);
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f10) {
        super.setRadius(f10);
        d dVar = this.f28657h;
        l lVar = dVar.f28677m;
        lVar.getClass();
        l.b bVar = new l.b(lVar);
        bVar.e(f10);
        bVar.f(f10);
        bVar.d(f10);
        bVar.c(f10);
        dVar.h(bVar.a());
        dVar.f28673i.invalidateSelf();
        if (dVar.i() || (dVar.f28665a.getPreventCornerOverlap() && !dVar.f28667c.l())) {
            dVar.l();
        }
        if (dVar.i()) {
            dVar.m();
        }
    }

    public void setRippleColor(ColorStateList colorStateList) {
        d dVar = this.f28657h;
        dVar.f28675k = colorStateList;
        int[] iArr = b.f37850a;
        RippleDrawable rippleDrawable = dVar.f28679o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(colorStateList);
        }
    }

    public void setRippleColorResource(int i10) {
        ColorStateList colorStateListB = p270r0.a.b(getContext(), i10);
        d dVar = this.f28657h;
        dVar.f28675k = colorStateListB;
        int[] iArr = b.f37850a;
        RippleDrawable rippleDrawable = dVar.f28679o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(colorStateListB);
        }
    }

    @Override // B6.q
    public void setShapeAppearanceModel(@NonNull l lVar) {
        setClipToOutline(lVar.e(getBoundsAsRectF()));
        this.f28657h.h(lVar);
    }

    public void setStrokeColor(int i10) {
        setStrokeColor(ColorStateList.valueOf(i10));
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        d dVar = this.f28657h;
        if (dVar.f28678n != colorStateList) {
            dVar.f28678n = colorStateList;
            g gVar = dVar.f28668d;
            gVar.f370a.f403j = dVar.f28672h;
            gVar.invalidateSelf();
            gVar.t(colorStateList);
        }
        invalidate();
    }

    public void setStrokeWidth(int i10) {
        d dVar = this.f28657h;
        if (i10 != dVar.f28672h) {
            dVar.f28672h = i10;
            g gVar = dVar.f28668d;
            ColorStateList colorStateList = dVar.f28678n;
            gVar.f370a.f403j = i10;
            gVar.invalidateSelf();
            gVar.t(colorStateList);
        }
        invalidate();
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z10) {
        super.setUseCompatPadding(z10);
        d dVar = this.f28657h;
        dVar.m();
        dVar.l();
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        d dVar = this.f28657h;
        if (dVar != null && dVar.f28683s && isEnabled()) {
            this.f28659j = !this.f28659j;
            refreshDrawableState();
            f();
            dVar.f(this.f28659j, true);
        }
    }
}
