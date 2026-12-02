package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import j.c;
import j.d;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class CardView extends FrameLayout {

    /* renamed from: k, reason: collision with root package name */
    private static final int[] f1843k = {R.attr.colorBackground};

    /* renamed from: l, reason: collision with root package name */
    private static final CardViewImpl f1844l;

    /* renamed from: b, reason: collision with root package name */
    private boolean f1845b;

    /* renamed from: e, reason: collision with root package name */
    private boolean f1846e;

    /* renamed from: f, reason: collision with root package name */
    int f1847f;

    /* renamed from: g, reason: collision with root package name */
    int f1848g;

    /* renamed from: h, reason: collision with root package name */
    final Rect f1849h;

    /* renamed from: i, reason: collision with root package name */
    final Rect f1850i;

    /* renamed from: j, reason: collision with root package name */
    private final CardViewDelegate f1851j;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements CardViewDelegate {

        /* renamed from: a, reason: collision with root package name */
        private Drawable f1852a;

        a() {
        }

        @Override // androidx.cardview.widget.CardViewDelegate
        public void a(int i6, int i7, int i8, int i9) {
            CardView.this.f1850i.set(i6, i7, i8, i9);
            CardView cardView = CardView.this;
            Rect rect = cardView.f1849h;
            CardView.super.setPadding(i6 + rect.left, i7 + rect.top, i8 + rect.right, i9 + rect.bottom);
        }

        @Override // androidx.cardview.widget.CardViewDelegate
        public void b(Drawable drawable) {
            this.f1852a = drawable;
            CardView.this.setBackgroundDrawable(drawable);
        }

        @Override // androidx.cardview.widget.CardViewDelegate
        public boolean c() {
            return CardView.this.getPreventCornerOverlap();
        }

        @Override // androidx.cardview.widget.CardViewDelegate
        public boolean d() {
            return CardView.this.getUseCompatPadding();
        }

        @Override // androidx.cardview.widget.CardViewDelegate
        public Drawable e() {
            return this.f1852a;
        }

        @Override // androidx.cardview.widget.CardViewDelegate
        public View f() {
            return CardView.this;
        }
    }

    static {
        androidx.cardview.widget.a aVar = new androidx.cardview.widget.a();
        f1844l = aVar;
        aVar.i();
    }

    public CardView(Context context) {
        this(context, null);
    }

    @NonNull
    public ColorStateList getCardBackgroundColor() {
        return f1844l.h(this.f1851j);
    }

    public float getCardElevation() {
        return f1844l.c(this.f1851j);
    }

    @Px
    public int getContentPaddingBottom() {
        return this.f1849h.bottom;
    }

    @Px
    public int getContentPaddingLeft() {
        return this.f1849h.left;
    }

    @Px
    public int getContentPaddingRight() {
        return this.f1849h.right;
    }

    @Px
    public int getContentPaddingTop() {
        return this.f1849h.top;
    }

    public float getMaxCardElevation() {
        return f1844l.g(this.f1851j);
    }

    public boolean getPreventCornerOverlap() {
        return this.f1846e;
    }

    public float getRadius() {
        return f1844l.d(this.f1851j);
    }

    public boolean getUseCompatPadding() {
        return this.f1845b;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i6, int i7) {
        if (!(f1844l instanceof androidx.cardview.widget.a)) {
            int mode = View.MeasureSpec.getMode(i6);
            if (mode == Integer.MIN_VALUE || mode == 1073741824) {
                i6 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(r0.k(this.f1851j)), View.MeasureSpec.getSize(i6)), mode);
            }
            int mode2 = View.MeasureSpec.getMode(i7);
            if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
                i7 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(r0.j(this.f1851j)), View.MeasureSpec.getSize(i7)), mode2);
            }
            super.onMeasure(i6, i7);
            return;
        }
        super.onMeasure(i6, i7);
    }

    public void setCardBackgroundColor(@ColorInt int i6) {
        f1844l.m(this.f1851j, ColorStateList.valueOf(i6));
    }

    public void setCardElevation(float f6) {
        f1844l.f(this.f1851j, f6);
    }

    public void setMaxCardElevation(float f6) {
        f1844l.n(this.f1851j, f6);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i6) {
        this.f1848g = i6;
        super.setMinimumHeight(i6);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i6) {
        this.f1847f = i6;
        super.setMinimumWidth(i6);
    }

    public void setPreventCornerOverlap(boolean z6) {
        if (z6 != this.f1846e) {
            this.f1846e = z6;
            f1844l.l(this.f1851j);
        }
    }

    public void setRadius(float f6) {
        f1844l.b(this.f1851j, f6);
    }

    public void setUseCompatPadding(boolean z6) {
        if (this.f1845b != z6) {
            this.f1845b = z6;
            f1844l.e(this.f1851j);
        }
    }

    public CardView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, j.a.f12961a);
    }

    public void setCardBackgroundColor(@Nullable ColorStateList colorStateList) {
        f1844l.m(this.f1851j, colorStateList);
    }

    public CardView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        int color;
        ColorStateList valueOf;
        Rect rect = new Rect();
        this.f1849h = rect;
        this.f1850i = new Rect();
        a aVar = new a();
        this.f1851j = aVar;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.f12965a, i6, c.f12964a);
        int i7 = d.f12968d;
        if (obtainStyledAttributes.hasValue(i7)) {
            valueOf = obtainStyledAttributes.getColorStateList(i7);
        } else {
            TypedArray obtainStyledAttributes2 = getContext().obtainStyledAttributes(f1843k);
            int color2 = obtainStyledAttributes2.getColor(0, 0);
            obtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color2, fArr);
            if (fArr[2] > 0.5f) {
                color = getResources().getColor(j.b.f12963b);
            } else {
                color = getResources().getColor(j.b.f12962a);
            }
            valueOf = ColorStateList.valueOf(color);
        }
        ColorStateList colorStateList = valueOf;
        float dimension = obtainStyledAttributes.getDimension(d.f12969e, 0.0f);
        float dimension2 = obtainStyledAttributes.getDimension(d.f12970f, 0.0f);
        float dimension3 = obtainStyledAttributes.getDimension(d.f12971g, 0.0f);
        this.f1845b = obtainStyledAttributes.getBoolean(d.f12973i, false);
        this.f1846e = obtainStyledAttributes.getBoolean(d.f12972h, true);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(d.f12974j, 0);
        rect.left = obtainStyledAttributes.getDimensionPixelSize(d.f12976l, dimensionPixelSize);
        rect.top = obtainStyledAttributes.getDimensionPixelSize(d.f12978n, dimensionPixelSize);
        rect.right = obtainStyledAttributes.getDimensionPixelSize(d.f12977m, dimensionPixelSize);
        rect.bottom = obtainStyledAttributes.getDimensionPixelSize(d.f12975k, dimensionPixelSize);
        float f6 = dimension2 > dimension3 ? dimension2 : dimension3;
        this.f1847f = obtainStyledAttributes.getDimensionPixelSize(d.f12966b, 0);
        this.f1848g = obtainStyledAttributes.getDimensionPixelSize(d.f12967c, 0);
        obtainStyledAttributes.recycle();
        f1844l.a(aVar, context, colorStateList, dimension, dimension2, f6);
    }

    @Override // android.view.View
    public void setPadding(int i6, int i7, int i8, int i9) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i6, int i7, int i8, int i9) {
    }
}
