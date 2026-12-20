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
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.p2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2585p2 extends FrameLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final float f25187A = 2.0E-4f;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final float f25188B = 0.002f;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final float f25189C = 0.2f;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f25190y = 255;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final float f25191z = 0.5f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f25192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f25193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f25194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f25195d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f25196e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f25197f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f25198g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f25199h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f25200i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f25201j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int[] f25202k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int[] f25203l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f25204m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f25205n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f25206o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private NinePatchDrawable f25207p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f25208q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private NinePatchDrawable f25209r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f25210s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private NinePatchDrawable f25211t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f25212u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private NinePatchDrawable f25213v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Rect f25214w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int[] f25215x;

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.p2$a */
    public static class a extends View.BaseSavedState implements Parcelable {
        public static final Parcelable.Creator<a> CREATOR = new C0293a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f25216a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f25217b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f25218c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f25219d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f25220e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f25221f;

        /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.p2$a$a, reason: collision with other inner class name */
        public class C0293a implements Parcelable.Creator<a> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public a createFromParcel(Parcel parcel) {
                return new a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public a[] newArray(int i10) {
                return new a[i10];
            }
        }

        public a(Parcel parcel) {
            super(parcel);
            this.f25216a = parcel.readFloat();
            this.f25217b = parcel.readFloat();
            this.f25218c = parcel.readByte() != 0;
            this.f25219d = parcel.readByte() != 0;
            this.f25220e = parcel.readByte() != 0;
            this.f25221f = parcel.readByte() != 0;
        }

        public a(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeFloat(this.f25216a);
            parcel.writeFloat(this.f25217b);
            parcel.writeByte(this.f25218c ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f25219d ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f25220e ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f25221f ? (byte) 1 : (byte) 0);
        }
    }

    @SuppressLint({"CustomViewStyleable"})
    public C2585p2(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10);
        this.f25196e = 0.0f;
        this.f25197f = 0.0f;
        this.f25198g = true;
        this.f25199h = false;
        this.f25200i = true;
        this.f25201j = true;
        this.f25214w = new Rect();
        this.f25215x = new int[2];
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.md_MaterialShadowContainerView, i10, i11);
        float dimension = typedArrayObtainStyledAttributes.getDimension(R.styleable.md_MaterialShadowContainerView_md_shadowTranslationZ, this.f25196e);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(R.styleable.md_MaterialShadowContainerView_md_shadowElevation, this.f25197f);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.md_MaterialShadowContainerView_md_spotShadowDrawablesList, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.md_MaterialShadowContainerView_md_ambientShadowDrawablesList, 0);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.md_MaterialShadowContainerView_md_forceUseCompatShadow, this.f25199h);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.md_MaterialShadowContainerView_md_affectsDisplayedPosition, this.f25198g);
        boolean z12 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.md_MaterialShadowContainerView_md_useAmbientShadow, this.f25200i);
        boolean z13 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.md_MaterialShadowContainerView_md_useSpotShadow, this.f25201j);
        typedArrayObtainStyledAttributes.recycle();
        int[] iArrA = a(getResources(), resourceId);
        this.f25202k = iArrA;
        int[] iArrA2 = a(getResources(), resourceId2);
        this.f25203l = iArrA2;
        this.f25204m = a(iArrA);
        this.f25205n = a(iArrA2);
        float f10 = getResources().getDisplayMetrics().density;
        this.f25192a = f10;
        this.f25193b = 1.0f / f10;
        this.f25196e = dimension;
        this.f25197f = dimension2;
        this.f25199h = z10;
        this.f25198g = z11;
        this.f25200i = z12;
        this.f25201j = z13;
        e(true);
    }

    private static int a(int[] iArr) {
        if (iArr != null) {
            return Math.max(0, iArr.length - 1);
        }
        return 0;
    }

    private NinePatchDrawable a(int i10) {
        Drawable drawableB = (i10 == 0 || S1.c().b() == null) ? null : p270r0.a.C0448a.b(S1.c().b(), i10);
        if (drawableB instanceof NinePatchDrawable) {
            return (NinePatchDrawable) drawableB;
        }
        return null;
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

    private void a(float f10, float f11, boolean z10) {
        float fMax = Math.max((f10 + f11) * this.f25193b, 0.0f);
        int i10 = (int) fMax;
        int iMin = Math.min(i10, this.f25204m);
        int i11 = i10 + 1;
        int iMin2 = Math.min(i11, this.f25204m);
        int iMin3 = Math.min(i10, this.f25205n);
        int iMin4 = Math.min(i11, this.f25205n);
        int[] iArr = this.f25202k;
        int i12 = iArr != null ? iArr[iMin] : 0;
        int i13 = iArr != null ? iArr[iMin2] : 0;
        int[] iArr2 = this.f25203l;
        int i14 = iArr2 != null ? iArr2[iMin3] : 0;
        int i15 = iArr2 != null ? iArr2[iMin4] : 0;
        if (z10 || i12 != this.f25206o || i13 != this.f25208q || i14 != this.f25210s || i15 != this.f25212u) {
            if (i12 != this.f25206o) {
                this.f25207p = a(i12);
                this.f25206o = i12;
            }
            if (i13 != this.f25208q) {
                this.f25209r = i13 == i12 ? null : a(i13);
                if (i13 == i12) {
                    i13 = 0;
                }
                this.f25208q = i13;
            }
            if (i14 != this.f25210s) {
                this.f25211t = a(i14);
                this.f25210s = i14;
            }
            if (i15 != this.f25212u) {
                this.f25213v = i15 != i14 ? a(i15) : null;
                if (i15 == i14) {
                    i15 = 0;
                }
                this.f25212u = i15;
            }
            e();
            f();
            g();
        }
        int iMin5 = 255 - Math.min(Math.max((int) (((fMax - i10) * 255.0f) + f25191z), 0), 255);
        int i16 = 255 - iMin5;
        NinePatchDrawable ninePatchDrawable = this.f25207p;
        if (ninePatchDrawable != null) {
            if (this.f25209r != null) {
                ninePatchDrawable.setAlpha(iMin5);
            } else {
                ninePatchDrawable.setAlpha(255);
            }
        }
        NinePatchDrawable ninePatchDrawable2 = this.f25209r;
        if (ninePatchDrawable2 != null) {
            ninePatchDrawable2.setAlpha(i16);
        }
        NinePatchDrawable ninePatchDrawable3 = this.f25211t;
        if (ninePatchDrawable3 != null) {
            if (this.f25213v != null) {
                ninePatchDrawable3.setAlpha(iMin5);
            } else {
                ninePatchDrawable3.setAlpha(255);
            }
        }
        NinePatchDrawable ninePatchDrawable4 = this.f25213v;
        if (ninePatchDrawable4 != null) {
            ninePatchDrawable4.setAlpha(i16);
        }
        if (willNotDraw()) {
            return;
        }
        WeakHashMap<View, E0.V> weakHashMap = E0.L.f1469a;
        postInvalidateOnAnimation();
    }

    private void a(int i10, int i11) {
        int iMin = Math.min(1, getChildCount());
        boolean z10 = (View.MeasureSpec.getMode(i10) == 1073741824 && View.MeasureSpec.getMode(i11) == 1073741824) ? false : true;
        View view = null;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < iMin; i15++) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8) {
                measureChildWithMargins(childAt, i10, 0, i11, 0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int iMax = Math.max(i13, childAt.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin);
                int iMax2 = Math.max(i14, childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin);
                int measuredState = childAt.getMeasuredState() | i12;
                if (z10 && (layoutParams.width == -1 || layoutParams.height == -1)) {
                    i13 = iMax;
                    i14 = iMax2;
                    i12 = measuredState;
                    view = childAt;
                } else {
                    i13 = iMax;
                    i14 = iMax2;
                    i12 = measuredState;
                }
            }
        }
        int i16 = i12;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int iMax3 = Math.max(i14 + paddingBottom, getSuggestedMinimumHeight());
        int iMax4 = Math.max(i13 + paddingRight, getSuggestedMinimumWidth());
        Drawable foreground = getForeground();
        if (foreground != null) {
            iMax3 = Math.max(iMax3, foreground.getMinimumHeight());
            iMax4 = Math.max(iMax4, foreground.getMinimumWidth());
        }
        setMeasuredDimension(View.resolveSizeAndState(iMax4, i10, i16), View.resolveSizeAndState(iMax3, i11, i16 << 16));
        if (view != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            int i17 = marginLayoutParams.width;
            int iMakeMeasureSpec = i17 == -1 ? View.MeasureSpec.makeMeasureSpec(((getMeasuredWidth() - paddingRight) - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin, 1073741824) : ViewGroup.getChildMeasureSpec(i10, paddingRight + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, i17);
            int i18 = marginLayoutParams.height;
            view.measure(iMakeMeasureSpec, i18 == -1 ? View.MeasureSpec.makeMeasureSpec(((getMeasuredHeight() - paddingBottom) - marginLayoutParams.topMargin) - marginLayoutParams.bottomMargin, 1073741824) : ViewGroup.getChildMeasureSpec(i11, paddingBottom + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, i18));
        }
    }

    private void a(NinePatchDrawable ninePatchDrawable, int i10, int i11, int i12, int i13) {
        if (ninePatchDrawable == null) {
            return;
        }
        Rect rect = this.f25214w;
        ninePatchDrawable.getPadding(rect);
        ninePatchDrawable.setBounds(i10 - rect.left, i11 - rect.top, i12 + rect.right, i13 + rect.bottom);
    }

    private int[] a(Resources resources, int i10) {
        if (i10 == 0 || isInEditMode()) {
            return null;
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i10);
        int length = typedArrayObtainTypedArray.length();
        int[] iArr = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            iArr[i11] = typedArrayObtainTypedArray.getResourceId(i11, 0);
        }
        typedArrayObtainTypedArray.recycle();
        return iArr;
    }

    private void b(float f10, float f11, boolean z10) {
        if (z10) {
            this.f25207p = null;
            this.f25206o = 0;
            this.f25209r = null;
            this.f25208q = 0;
            this.f25211t = null;
            this.f25210s = 0;
            this.f25213v = null;
            this.f25212u = 0;
            g();
        }
        View childAt = getChildCount() > 0 ? getChildAt(0) : null;
        if (childAt != null) {
            WeakHashMap<View, E0.V> weakHashMap = E0.L.f1469a;
            E0.L.d.w(childAt, f10);
            E0.L.d.s(childAt, f11);
        }
    }

    private void e() {
        if (getChildCount() <= 0) {
            return;
        }
        View childAt = getChildAt(0);
        int left = childAt.getLeft();
        int top = childAt.getTop();
        int right = childAt.getRight();
        int bottom = childAt.getBottom();
        a(this.f25207p, left, top, right, bottom);
        NinePatchDrawable ninePatchDrawable = this.f25211t;
        NinePatchDrawable ninePatchDrawable2 = this.f25209r;
        if (ninePatchDrawable != ninePatchDrawable2) {
            a(ninePatchDrawable2, left, top, right, bottom);
        }
        a(this.f25211t, left, top, right, bottom);
        NinePatchDrawable ninePatchDrawable3 = this.f25211t;
        NinePatchDrawable ninePatchDrawable4 = this.f25213v;
        if (ninePatchDrawable3 != ninePatchDrawable4) {
            a(ninePatchDrawable4, left, top, right, bottom);
        }
    }

    private void e(boolean z10) {
        if (i()) {
            a(this.f25196e, this.f25197f, z10);
        } else {
            b(this.f25196e, this.f25197f, z10);
        }
    }

    private void f() {
        float fSqrt;
        float fSqrt2;
        if (getChildCount() < 1) {
            return;
        }
        View childAt = getChildAt(0);
        childAt.getWindowVisibleDisplayFrame(this.f25214w);
        int iWidth = this.f25214w.width() / 2;
        childAt.getLocationInWindow(this.f25215x);
        float f10 = this.f25196e + this.f25197f;
        float translationX = childAt.getTranslationX();
        float translationY = childAt.getTranslationY();
        if (this.f25198g) {
            int width = childAt.getWidth();
            int height = childAt.getHeight();
            int[] iArr = this.f25215x;
            int i10 = (width / 2) + iArr[0];
            int i11 = (height / 2) + iArr[1];
            fSqrt2 = ((float) Math.sqrt((i10 - iWidth) * this.f25193b * f25187A)) * f10;
            fSqrt = ((float) Math.sqrt(i11 * this.f25193b * f25188B)) * f10;
        } else {
            fSqrt = this.f25192a * f25189C * f10;
            fSqrt2 = 0.0f;
        }
        this.f25194c = (int) (fSqrt2 + translationX + f25191z);
        this.f25195d = (int) (fSqrt + translationY + f25191z);
    }

    private boolean g() {
        boolean z10 = false;
        boolean z11 = this.f25200i && !(this.f25211t == null && this.f25213v == null);
        boolean z12 = this.f25201j && !(this.f25207p == null && this.f25209r == null);
        if (!z11 && !z12 && getBackground() == null && getForeground() == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        return z10;
    }

    public void a(float f10) {
        if (this.f25197f == f10) {
            return;
        }
        this.f25197f = f10;
        e(false);
    }

    public void a(boolean z10) {
        if (this.f25198g == z10) {
            return;
        }
        this.f25198g = z10;
        if (i()) {
            e(true);
        }
    }

    public float b() {
        return this.f25197f;
    }

    public void b(float f10) {
        if (this.f25196e == f10) {
            return;
        }
        this.f25196e = f10;
        e(false);
    }

    public void b(boolean z10) {
        if (this.f25199h == z10) {
            return;
        }
        boolean zI = i();
        this.f25199h = z10;
        boolean zI2 = i();
        if (zI != zI2) {
            if (zI2) {
                b(0.0f, 0.0f, true);
            }
            e(true);
        }
    }

    public float c() {
        return this.f25196e;
    }

    public void c(boolean z10) {
        if (this.f25200i == z10) {
            return;
        }
        this.f25200i = z10;
        if (g()) {
            return;
        }
        WeakHashMap<View, E0.V> weakHashMap = E0.L.f1469a;
        postInvalidateOnAnimation();
    }

    public void d(boolean z10) {
        if (this.f25201j == z10) {
            return;
        }
        this.f25201j = z10;
        if (g()) {
            return;
        }
        WeakHashMap<View, E0.V> weakHashMap = E0.L.f1469a;
        postInvalidateOnAnimation();
    }

    public boolean d() {
        return this.f25198g;
    }

    public boolean h() {
        return this.f25200i;
    }

    public boolean i() {
        return this.f25199h;
    }

    public boolean j() {
        return this.f25201j;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (getChildCount() <= 0 || getChildAt(0).getVisibility() != 0) {
            return;
        }
        if (this.f25200i) {
            NinePatchDrawable ninePatchDrawable = this.f25211t;
            if (ninePatchDrawable != null) {
                ninePatchDrawable.draw(canvas);
            }
            NinePatchDrawable ninePatchDrawable2 = this.f25213v;
            if (ninePatchDrawable2 != null) {
                ninePatchDrawable2.draw(canvas);
            }
        }
        if (this.f25201j) {
            if (this.f25207p == null && this.f25209r == null) {
                return;
            }
            int iSave = canvas.save();
            canvas.translate(this.f25194c, this.f25195d);
            NinePatchDrawable ninePatchDrawable3 = this.f25207p;
            if (ninePatchDrawable3 != null) {
                ninePatchDrawable3.draw(canvas);
            }
            NinePatchDrawable ninePatchDrawable4 = this.f25209r;
            if (ninePatchDrawable4 != null) {
                ninePatchDrawable4.draw(canvas);
            }
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        e();
        f();
        if (i()) {
            return;
        }
        b(this.f25196e, this.f25197f, true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.onRestoreInstanceState(aVar.getSuperState());
        this.f25197f = aVar.f25217b;
        this.f25196e = aVar.f25216a;
        this.f25198g = aVar.f25218c;
        this.f25199h = aVar.f25219d;
        this.f25200i = aVar.f25220e;
        this.f25201j = aVar.f25221f;
        e(true);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        a aVar = new a(super.onSaveInstanceState());
        aVar.f25217b = this.f25197f;
        aVar.f25216a = this.f25196e;
        aVar.f25218c = this.f25198g;
        aVar.f25219d = this.f25199h;
        aVar.f25220e = this.f25200i;
        aVar.f25221f = this.f25201j;
        return aVar;
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        e();
        f();
    }
}
