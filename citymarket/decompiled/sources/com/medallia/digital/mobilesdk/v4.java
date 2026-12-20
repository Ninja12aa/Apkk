package com.medallia.digital.mobilesdk;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.common.primitives.Ints;

/* loaded from: classes3.dex */
class v4 extends FrameLayout {
    private static final float A = 2.0E-4f;
    private static final float B = 0.002f;
    private static final float C = 0.2f;

    /* renamed from: y, reason: collision with root package name */
    private static final int f24486y = 255;

    /* renamed from: z, reason: collision with root package name */
    private static final float f24487z = 0.5f;

    /* renamed from: a, reason: collision with root package name */
    private final float f24488a;

    /* renamed from: b, reason: collision with root package name */
    private final float f24489b;

    /* renamed from: c, reason: collision with root package name */
    private int f24490c;

    /* renamed from: d, reason: collision with root package name */
    private int f24491d;

    /* renamed from: e, reason: collision with root package name */
    private float f24492e;

    /* renamed from: f, reason: collision with root package name */
    private float f24493f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f24494g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f24495h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f24496i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f24497j;

    /* renamed from: k, reason: collision with root package name */
    private final int[] f24498k;

    /* renamed from: l, reason: collision with root package name */
    private final int[] f24499l;

    /* renamed from: m, reason: collision with root package name */
    private final int f24500m;

    /* renamed from: n, reason: collision with root package name */
    private final int f24501n;

    /* renamed from: o, reason: collision with root package name */
    private int f24502o;

    /* renamed from: p, reason: collision with root package name */
    private NinePatchDrawable f24503p;

    /* renamed from: q, reason: collision with root package name */
    private int f24504q;

    /* renamed from: r, reason: collision with root package name */
    private NinePatchDrawable f24505r;

    /* renamed from: s, reason: collision with root package name */
    private int f24506s;

    /* renamed from: t, reason: collision with root package name */
    private NinePatchDrawable f24507t;

    /* renamed from: u, reason: collision with root package name */
    private int f24508u;

    /* renamed from: v, reason: collision with root package name */
    private NinePatchDrawable f24509v;

    /* renamed from: w, reason: collision with root package name */
    private final Rect f24510w;

    /* renamed from: x, reason: collision with root package name */
    private final int[] f24511x;

    private static class a extends View.BaseSavedState implements Parcelable {
        public static final Parcelable.Creator<a> CREATOR = new C0172a();

        /* renamed from: a, reason: collision with root package name */
        float f24512a;

        /* renamed from: b, reason: collision with root package name */
        float f24513b;

        /* renamed from: c, reason: collision with root package name */
        boolean f24514c;

        /* renamed from: d, reason: collision with root package name */
        boolean f24515d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f24516e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f24517f;

        /* renamed from: com.medallia.digital.mobilesdk.v4$a$a, reason: collision with other inner class name */
        static class C0172a implements Parcelable.Creator<a> {
            C0172a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public a createFromParcel(Parcel parcel) {
                return new a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public a[] newArray(int i10) {
                return new a[i10];
            }
        }

        a(Parcel parcel) {
            super(parcel);
            this.f24512a = parcel.readFloat();
            this.f24513b = parcel.readFloat();
            this.f24514c = parcel.readByte() != 0;
            this.f24515d = parcel.readByte() != 0;
            this.f24516e = parcel.readByte() != 0;
            this.f24517f = parcel.readByte() != 0;
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeFloat(this.f24512a);
            parcel.writeFloat(this.f24513b);
            parcel.writeByte(this.f24514c ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f24515d ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f24516e ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f24517f ? (byte) 1 : (byte) 0);
        }

        a(Parcelable parcelable) {
            super(parcelable);
        }
    }

    @SuppressLint({"CustomViewStyleable"})
    v4(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10);
        this.f24492e = 0.0f;
        this.f24493f = 0.0f;
        this.f24494g = true;
        this.f24495h = false;
        this.f24496i = true;
        this.f24497j = true;
        this.f24510w = new Rect();
        this.f24511x = new int[2];
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.md_MaterialShadowContainerView, i10, i11);
        float dimension = obtainStyledAttributes.getDimension(R.styleable.md_MaterialShadowContainerView_md_shadowTranslationZ, this.f24492e);
        float dimension2 = obtainStyledAttributes.getDimension(R.styleable.md_MaterialShadowContainerView_md_shadowElevation, this.f24493f);
        int resourceId = obtainStyledAttributes.getResourceId(R.styleable.md_MaterialShadowContainerView_md_spotShadowDrawablesList, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(R.styleable.md_MaterialShadowContainerView_md_ambientShadowDrawablesList, 0);
        boolean z10 = obtainStyledAttributes.getBoolean(R.styleable.md_MaterialShadowContainerView_md_forceUseCompatShadow, this.f24495h);
        boolean z11 = obtainStyledAttributes.getBoolean(R.styleable.md_MaterialShadowContainerView_md_affectsDisplayedPosition, this.f24494g);
        boolean z12 = obtainStyledAttributes.getBoolean(R.styleable.md_MaterialShadowContainerView_md_useAmbientShadow, this.f24496i);
        boolean z13 = obtainStyledAttributes.getBoolean(R.styleable.md_MaterialShadowContainerView_md_useSpotShadow, this.f24497j);
        obtainStyledAttributes.recycle();
        int[] a10 = a(getResources(), resourceId);
        this.f24498k = a10;
        int[] a11 = a(getResources(), resourceId2);
        this.f24499l = a11;
        this.f24500m = a(a10);
        this.f24501n = a(a11);
        float f10 = getResources().getDisplayMetrics().density;
        this.f24488a = f10;
        this.f24489b = 1.0f / f10;
        this.f24492e = dimension;
        this.f24493f = dimension2;
        this.f24495h = z10;
        this.f24494g = z11;
        this.f24496i = z12;
        this.f24497j = z13;
        e(true);
    }

    private static int a(int[] iArr) {
        if (iArr != null) {
            return Math.max(0, iArr.length - 1);
        }
        return 0;
    }

    private void e(boolean z10) {
        if (j()) {
            a(this.f24492e, this.f24493f, z10);
        } else {
            b(this.f24492e, this.f24493f, z10);
        }
    }

    private void f() {
        if (getChildCount() <= 0) {
            return;
        }
        View childAt = getChildAt(0);
        int left = childAt.getLeft();
        int top = childAt.getTop();
        int right = childAt.getRight();
        int bottom = childAt.getBottom();
        a(this.f24503p, left, top, right, bottom);
        NinePatchDrawable ninePatchDrawable = this.f24507t;
        NinePatchDrawable ninePatchDrawable2 = this.f24505r;
        if (ninePatchDrawable != ninePatchDrawable2) {
            a(ninePatchDrawable2, left, top, right, bottom);
        }
        a(this.f24507t, left, top, right, bottom);
        NinePatchDrawable ninePatchDrawable3 = this.f24507t;
        NinePatchDrawable ninePatchDrawable4 = this.f24509v;
        if (ninePatchDrawable3 != ninePatchDrawable4) {
            a(ninePatchDrawable4, left, top, right, bottom);
        }
    }

    private void g() {
        float f10;
        float f11;
        if (getChildCount() < 1) {
            return;
        }
        View childAt = getChildAt(0);
        childAt.getWindowVisibleDisplayFrame(this.f24510w);
        int width = this.f24510w.width() / 2;
        childAt.getLocationInWindow(this.f24511x);
        float f12 = this.f24492e + this.f24493f;
        float translationX = childAt.getTranslationX();
        float translationY = childAt.getTranslationY();
        if (this.f24494g) {
            int width2 = childAt.getWidth();
            int height = childAt.getHeight();
            int[] iArr = this.f24511x;
            int i10 = iArr[0] + (width2 / 2);
            int i11 = iArr[1] + (height / 2);
            f11 = ((float) Math.sqrt((i10 - width) * this.f24489b * A)) * f12;
            f10 = ((float) Math.sqrt(i11 * this.f24489b * B)) * f12;
        } else {
            f10 = this.f24488a * C * f12;
            f11 = 0.0f;
        }
        this.f24490c = (int) (f11 + translationX + f24487z);
        this.f24491d = (int) (f10 + translationY + f24487z);
    }

    private boolean h() {
        boolean z10 = false;
        boolean z11 = this.f24496i && !(this.f24507t == null && this.f24509v == null);
        boolean z12 = this.f24497j && !(this.f24503p == null && this.f24505r == null);
        if (!z11 && !z12 && getBackground() == null && getForeground() == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        return z10;
    }

    public float b() {
        return this.f24493f;
    }

    public float c() {
        return this.f24492e;
    }

    public void d(boolean z10) {
        if (this.f24497j == z10) {
            return;
        }
        this.f24497j = z10;
        if (h()) {
            return;
        }
        androidx.core.view.k0.j0(this);
    }

    public boolean i() {
        return this.f24496i;
    }

    public boolean j() {
        if (e()) {
            return this.f24495h;
        }
        return true;
    }

    public boolean k() {
        return this.f24497j;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (getChildCount() <= 0 || getChildAt(0).getVisibility() != 0) {
            return;
        }
        if (this.f24496i) {
            NinePatchDrawable ninePatchDrawable = this.f24507t;
            if (ninePatchDrawable != null) {
                ninePatchDrawable.draw(canvas);
            }
            NinePatchDrawable ninePatchDrawable2 = this.f24509v;
            if (ninePatchDrawable2 != null) {
                ninePatchDrawable2.draw(canvas);
            }
        }
        if (this.f24497j) {
            if (this.f24503p == null && this.f24505r == null) {
                return;
            }
            int save = canvas.save();
            canvas.translate(this.f24490c, this.f24491d);
            NinePatchDrawable ninePatchDrawable3 = this.f24503p;
            if (ninePatchDrawable3 != null) {
                ninePatchDrawable3.draw(canvas);
            }
            NinePatchDrawable ninePatchDrawable4 = this.f24505r;
            if (ninePatchDrawable4 != null) {
                ninePatchDrawable4.draw(canvas);
            }
            canvas.restoreToCount(save);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        f();
        g();
        if (j()) {
            return;
        }
        b(this.f24492e, this.f24493f, true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.onRestoreInstanceState(aVar.getSuperState());
        this.f24493f = aVar.f24513b;
        this.f24492e = aVar.f24512a;
        this.f24494g = aVar.f24514c;
        this.f24495h = aVar.f24515d;
        this.f24496i = aVar.f24516e;
        this.f24497j = aVar.f24517f;
        e(true);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        a aVar = new a(super.onSaveInstanceState());
        aVar.f24513b = this.f24493f;
        aVar.f24512a = this.f24492e;
        aVar.f24514c = this.f24494g;
        aVar.f24515d = this.f24495h;
        aVar.f24516e = this.f24496i;
        aVar.f24517f = this.f24497j;
        return aVar;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        f();
        g();
    }

    private NinePatchDrawable a(int i10) {
        Drawable drawable = i10 != 0 ? getResources().getDrawable(i10) : null;
        if (drawable instanceof NinePatchDrawable) {
            return (NinePatchDrawable) drawable;
        }
        return null;
    }

    public static boolean e() {
        return true;
    }

    public void b(float f10) {
        if (this.f24492e == f10) {
            return;
        }
        this.f24492e = f10;
        e(false);
    }

    public void c(boolean z10) {
        if (this.f24496i == z10) {
            return;
        }
        this.f24496i = z10;
        if (h()) {
            return;
        }
        androidx.core.view.k0.j0(this);
    }

    public boolean d() {
        return this.f24494g;
    }

    @SuppressLint({"RtlHardcoded"})
    private void a() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (layoutParams.gravity == -1) {
                layoutParams.gravity = 51;
            }
            childAt.setLayoutParams(layoutParams);
        }
    }

    private void b(float f10, float f11, boolean z10) {
        if (z10) {
            this.f24503p = null;
            this.f24502o = 0;
            this.f24505r = null;
            this.f24504q = 0;
            this.f24507t = null;
            this.f24506s = 0;
            this.f24509v = null;
            this.f24508u = 0;
            h();
        }
        View childAt = getChildCount() > 0 ? getChildAt(0) : null;
        if (childAt != null) {
            androidx.core.view.k0.N0(childAt, f10);
            androidx.core.view.k0.A0(childAt, f11);
        }
    }

    public void a(float f10) {
        if (this.f24493f == f10) {
            return;
        }
        this.f24493f = f10;
        e(false);
    }

    public void b(boolean z10) {
        if (this.f24495h == z10) {
            return;
        }
        boolean j10 = j();
        this.f24495h = z10;
        boolean j11 = j();
        if (j10 != j11) {
            if (j11 && e()) {
                b(0.0f, 0.0f, true);
            }
            e(true);
        }
    }

    private void a(float f10, float f11, boolean z10) {
        float max = Math.max((f10 + f11) * this.f24489b, 0.0f);
        int i10 = (int) max;
        int min = Math.min(i10, this.f24500m);
        int i11 = i10 + 1;
        int min2 = Math.min(i11, this.f24500m);
        int min3 = Math.min(i10, this.f24501n);
        int min4 = Math.min(i11, this.f24501n);
        int[] iArr = this.f24498k;
        int i12 = iArr != null ? iArr[min] : 0;
        int i13 = iArr != null ? iArr[min2] : 0;
        int[] iArr2 = this.f24499l;
        int i14 = iArr2 != null ? iArr2[min3] : 0;
        int i15 = iArr2 != null ? iArr2[min4] : 0;
        if (z10 || i12 != this.f24502o || i13 != this.f24504q || i14 != this.f24506s || i15 != this.f24508u) {
            if (i12 != this.f24502o) {
                this.f24503p = a(i12);
                this.f24502o = i12;
            }
            if (i13 != this.f24504q) {
                this.f24505r = i13 == i12 ? null : a(i13);
                if (i13 == i12) {
                    i13 = 0;
                }
                this.f24504q = i13;
            }
            if (i14 != this.f24506s) {
                this.f24507t = a(i14);
                this.f24506s = i14;
            }
            if (i15 != this.f24508u) {
                this.f24509v = i15 != i14 ? a(i15) : null;
                if (i15 == i14) {
                    i15 = 0;
                }
                this.f24508u = i15;
            }
            f();
            g();
            h();
        }
        int min5 = 255 - Math.min(Math.max((int) (((max - i10) * 255.0f) + f24487z), 0), 255);
        int i16 = 255 - min5;
        NinePatchDrawable ninePatchDrawable = this.f24503p;
        if (ninePatchDrawable != null) {
            if (this.f24505r != null) {
                ninePatchDrawable.setAlpha(min5);
            } else {
                ninePatchDrawable.setAlpha(255);
            }
        }
        NinePatchDrawable ninePatchDrawable2 = this.f24505r;
        if (ninePatchDrawable2 != null) {
            ninePatchDrawable2.setAlpha(i16);
        }
        NinePatchDrawable ninePatchDrawable3 = this.f24507t;
        if (ninePatchDrawable3 != null) {
            if (this.f24509v != null) {
                ninePatchDrawable3.setAlpha(min5);
            } else {
                ninePatchDrawable3.setAlpha(255);
            }
        }
        NinePatchDrawable ninePatchDrawable4 = this.f24509v;
        if (ninePatchDrawable4 != null) {
            ninePatchDrawable4.setAlpha(i16);
        }
        if (willNotDraw()) {
            return;
        }
        androidx.core.view.k0.j0(this);
    }

    private void a(int i10, int i11) {
        int min = Math.min(1, getChildCount());
        boolean z10 = (View.MeasureSpec.getMode(i10) == 1073741824 && View.MeasureSpec.getMode(i11) == 1073741824) ? false : true;
        View view = null;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < min; i15++) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8) {
                measureChildWithMargins(childAt, i10, 0, i11, 0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int max = Math.max(i13, childAt.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin);
                int max2 = Math.max(i14, childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin);
                int measuredState = childAt.getMeasuredState() | i12;
                if (z10 && (layoutParams.width == -1 || layoutParams.height == -1)) {
                    i13 = max;
                    i14 = max2;
                    i12 = measuredState;
                    view = childAt;
                } else {
                    i13 = max;
                    i14 = max2;
                    i12 = measuredState;
                }
            }
        }
        int i16 = i12;
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int max3 = Math.max(i14 + paddingTop, getSuggestedMinimumHeight());
        int max4 = Math.max(i13 + paddingLeft, getSuggestedMinimumWidth());
        Drawable foreground = getForeground();
        if (foreground != null) {
            max3 = Math.max(max3, foreground.getMinimumHeight());
            max4 = Math.max(max4, foreground.getMinimumWidth());
        }
        setMeasuredDimension(View.resolveSizeAndState(max4, i10, i16), View.resolveSizeAndState(max3, i11, i16 << 16));
        if (view != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            int i17 = marginLayoutParams.width;
            int makeMeasureSpec = i17 == -1 ? View.MeasureSpec.makeMeasureSpec(((getMeasuredWidth() - paddingLeft) - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin, Ints.MAX_POWER_OF_TWO) : ViewGroup.getChildMeasureSpec(i10, paddingLeft + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, i17);
            int i18 = marginLayoutParams.height;
            view.measure(makeMeasureSpec, i18 == -1 ? View.MeasureSpec.makeMeasureSpec(((getMeasuredHeight() - paddingTop) - marginLayoutParams.topMargin) - marginLayoutParams.bottomMargin, Ints.MAX_POWER_OF_TWO) : ViewGroup.getChildMeasureSpec(i11, paddingTop + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, i18));
        }
    }

    private void a(NinePatchDrawable ninePatchDrawable, int i10, int i11, int i12, int i13) {
        if (ninePatchDrawable == null) {
            return;
        }
        Rect rect = this.f24510w;
        ninePatchDrawable.getPadding(rect);
        ninePatchDrawable.setBounds(i10 - rect.left, i11 - rect.top, i12 + rect.right, i13 + rect.bottom);
    }

    public void a(boolean z10) {
        if (this.f24494g == z10) {
            return;
        }
        this.f24494g = z10;
        if (j()) {
            e(true);
        }
    }

    private int[] a(Resources resources, int i10) {
        if (i10 == 0 || isInEditMode()) {
            return null;
        }
        TypedArray obtainTypedArray = resources.obtainTypedArray(i10);
        int length = obtainTypedArray.length();
        int[] iArr = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            iArr[i11] = obtainTypedArray.getResourceId(i11, 0);
        }
        obtainTypedArray.recycle();
        return iArr;
    }
}
