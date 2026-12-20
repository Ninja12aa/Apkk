package androidx.appcompat.widget;

import E0.L;
import E0.V;
import K0.h;
import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.Property;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import p253q.B;
import p253q.C3168m;
import p253q.J;
import p253q.Y;
import p253q.d0;
import p253q.h0;

/* JADX INFO: loaded from: classes.dex */
public class SwitchCompat extends CompoundButton {

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final a f11359R = new a(Float.class, "thumbPos");

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public static final int[] f11360S = {R.attr.state_checked};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f11361A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f11362B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f11363C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f11364D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f11365E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int f11366F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public int f11367G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f11368H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final TextPaint f11369I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final ColorStateList f11370J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public StaticLayout f11371K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public StaticLayout f11372L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final p205n.a f11373M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public ObjectAnimator f11374N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    @NonNull
    public C3168m f11375O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public b f11376P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final Rect f11377Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Drawable f11378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f11379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PorterDuff.Mode f11380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11381d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f11382e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f11383f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f11384g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f11385h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f11386i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f11387j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f11388k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f11389l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f11390m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f11391n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public CharSequence f11392o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f11393p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f11394q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CharSequence f11395r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f11396s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f11397t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f11398u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f11399v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f11400w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final VelocityTracker f11401x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f11402y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f11403z;

    public class a extends Property<SwitchCompat, Float> {
        public a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public final Float get(SwitchCompat switchCompat) {
            return Float.valueOf(switchCompat.f11403z);
        }

        @Override // android.util.Property
        public final void set(SwitchCompat switchCompat, Float f10) {
            switchCompat.setThumbPosition(f10.floatValue());
        }
    }

    public static class b extends androidx.emoji2.text.d.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference f11404a;

        public b(SwitchCompat switchCompat) {
            this.f11404a = new WeakReference(switchCompat);
        }

        @Override // androidx.emoji2.text.d.f
        public final void a() {
            SwitchCompat switchCompat = (SwitchCompat) this.f11404a.get();
            if (switchCompat != null) {
                switchCompat.c();
            }
        }

        @Override // androidx.emoji2.text.d.f
        public final void b() {
            SwitchCompat switchCompat = (SwitchCompat) this.f11404a.get();
            if (switchCompat != null) {
                switchCompat.c();
            }
        }
    }

    public SwitchCompat(@NonNull Context context) {
        this(context, null);
    }

    public SwitchCompat(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.citymarket.nuevaapp.R.attr.switchStyle);
    }

    public SwitchCompat(@NonNull Context context, AttributeSet attributeSet, int i10) {
        Typeface typeface;
        super(context, attributeSet, i10);
        this.f11379b = null;
        this.f11380c = null;
        this.f11381d = false;
        this.f11382e = false;
        this.f11384g = null;
        this.f11385h = null;
        this.f11386i = false;
        this.f11387j = false;
        this.f11401x = VelocityTracker.obtain();
        this.f11368H = true;
        this.f11377Q = new Rect();
        Y.a(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.f11369I = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        int[] iArr = p142j.a.f30510x;
        d0 d0VarG = d0.g(context, attributeSet, iArr, i10, 0);
        L.m(this, context, iArr, attributeSet, d0VarG.f34760b, i10);
        Drawable drawableB = d0VarG.b(2);
        this.f11378a = drawableB;
        if (drawableB != null) {
            drawableB.setCallback(this);
        }
        Drawable drawableB2 = d0VarG.b(11);
        this.f11383f = drawableB2;
        if (drawableB2 != null) {
            drawableB2.setCallback(this);
        }
        TypedArray typedArray = d0VarG.f34760b;
        setTextOnInternal(typedArray.getText(0));
        setTextOffInternal(typedArray.getText(1));
        this.f11396s = typedArray.getBoolean(3, true);
        this.f11388k = typedArray.getDimensionPixelSize(8, 0);
        this.f11389l = typedArray.getDimensionPixelSize(5, 0);
        this.f11390m = typedArray.getDimensionPixelSize(6, 0);
        this.f11391n = typedArray.getBoolean(4, false);
        ColorStateList colorStateListA = d0VarG.a(9);
        if (colorStateListA != null) {
            this.f11379b = colorStateListA;
            this.f11381d = true;
        }
        PorterDuff.Mode modeC = J.c(typedArray.getInt(10, -1), null);
        if (this.f11380c != modeC) {
            this.f11380c = modeC;
            this.f11382e = true;
        }
        if (this.f11381d || this.f11382e) {
            a();
        }
        ColorStateList colorStateListA2 = d0VarG.a(12);
        if (colorStateListA2 != null) {
            this.f11384g = colorStateListA2;
            this.f11386i = true;
        }
        PorterDuff.Mode modeC2 = J.c(typedArray.getInt(13, -1), null);
        if (this.f11385h != modeC2) {
            this.f11385h = modeC2;
            this.f11387j = true;
        }
        if (this.f11386i || this.f11387j) {
            b();
        }
        int resourceId = typedArray.getResourceId(7, 0);
        if (resourceId != 0) {
            d0 d0VarE = d0.e(context, resourceId, p142j.a.f30511y);
            ColorStateList colorStateListA3 = d0VarE.a(3);
            if (colorStateListA3 != null) {
                this.f11370J = colorStateListA3;
            } else {
                this.f11370J = getTextColors();
            }
            TypedArray typedArray2 = d0VarE.f34760b;
            int dimensionPixelSize = typedArray2.getDimensionPixelSize(0, 0);
            if (dimensionPixelSize != 0) {
                float f10 = dimensionPixelSize;
                if (f10 != textPaint.getTextSize()) {
                    textPaint.setTextSize(f10);
                    requestLayout();
                }
            }
            int i11 = typedArray2.getInt(1, -1);
            int i12 = typedArray2.getInt(2, -1);
            if (i11 == 1) {
                typeface = Typeface.SANS_SERIF;
            } else if (i11 != 2) {
                typeface = i11 != 3 ? null : Typeface.MONOSPACE;
            } else {
                typeface = Typeface.SERIF;
            }
            if (i12 > 0) {
                Typeface typefaceDefaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i12) : Typeface.create(typeface, i12);
                setSwitchTypeface(typefaceDefaultFromStyle);
                int i13 = (~(typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0)) & i12;
                textPaint.setFakeBoldText((i13 & 1) != 0);
                textPaint.setTextSkewX((i13 & 2) != 0 ? -0.25f : 0.0f);
            } else {
                textPaint.setFakeBoldText(false);
                textPaint.setTextSkewX(0.0f);
                setSwitchTypeface(typeface);
            }
            if (typedArray2.getBoolean(14, false)) {
                this.f11373M = new p205n.a(getContext());
            } else {
                this.f11373M = null;
            }
            setTextOnInternal(this.f11392o);
            setTextOffInternal(this.f11394q);
            d0VarE.h();
        }
        new B(this).f(attributeSet, i10);
        d0VarG.h();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f11398u = viewConfiguration.getScaledTouchSlop();
        this.f11402y = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().b(attributeSet, i10);
        refreshDrawableState();
        setChecked(isChecked());
    }

    @NonNull
    private C3168m getEmojiTextViewHelper() {
        if (this.f11375O == null) {
            this.f11375O = new C3168m(this);
        }
        return this.f11375O;
    }

    private boolean getTargetCheckedState() {
        return this.f11403z > 0.5f;
    }

    private int getThumbOffset() {
        boolean z10 = h0.f34779a;
        return (int) (((getLayoutDirection() == 1 ? 1.0f - this.f11403z : this.f11403z) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f11383f;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.f11377Q;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f11378a;
        Rect rectB = drawable2 != null ? J.b(drawable2) : J.f34607c;
        return ((((this.f11361A - this.f11363C) - rect.left) - rect.right) - rectB.left) - rectB.right;
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.f11394q = charSequence;
        C3168m emojiTextViewHelper = getEmojiTextViewHelper();
        TransformationMethod transformationMethodE = emojiTextViewHelper.f34807b.f8734a.e(this.f11373M);
        if (transformationMethodE != null) {
            charSequence = transformationMethodE.getTransformation(charSequence, this);
        }
        this.f11395r = charSequence;
        this.f11372L = null;
        if (this.f11396s) {
            d();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.f11392o = charSequence;
        C3168m emojiTextViewHelper = getEmojiTextViewHelper();
        TransformationMethod transformationMethodE = emojiTextViewHelper.f34807b.f8734a.e(this.f11373M);
        if (transformationMethodE != null) {
            charSequence = transformationMethodE.getTransformation(charSequence, this);
        }
        this.f11393p = charSequence;
        this.f11371K = null;
        if (this.f11396s) {
            d();
        }
    }

    public final void a() {
        Drawable drawable = this.f11378a;
        if (drawable != null) {
            if (this.f11381d || this.f11382e) {
                Drawable drawableMutate = drawable.mutate();
                this.f11378a = drawableMutate;
                if (this.f11381d) {
                    p334v0.a.C0478a.h(drawableMutate, this.f11379b);
                }
                if (this.f11382e) {
                    p334v0.a.C0478a.i(this.f11378a, this.f11380c);
                }
                if (this.f11378a.isStateful()) {
                    this.f11378a.setState(getDrawableState());
                }
            }
        }
    }

    public final void b() {
        Drawable drawable = this.f11383f;
        if (drawable != null) {
            if (this.f11386i || this.f11387j) {
                Drawable drawableMutate = drawable.mutate();
                this.f11383f = drawableMutate;
                if (this.f11386i) {
                    p334v0.a.C0478a.h(drawableMutate, this.f11384g);
                }
                if (this.f11387j) {
                    p334v0.a.C0478a.i(this.f11383f, this.f11385h);
                }
                if (this.f11383f.isStateful()) {
                    this.f11383f.setState(getDrawableState());
                }
            }
        }
    }

    public final void c() {
        setTextOnInternal(this.f11392o);
        setTextOffInternal(this.f11394q);
        requestLayout();
    }

    public final void d() {
        if (this.f11376P == null && this.f11375O.f34807b.f8734a.b() && androidx.emoji2.text.d.f14845k != null) {
            androidx.emoji2.text.d dVarA = androidx.emoji2.text.d.a();
            int iB = dVarA.b();
            if (iB == 3 || iB == 0) {
                b bVar = new b(this);
                this.f11376P = bVar;
                dVarA.g(bVar);
            }
        }
    }

    @Override // android.view.View
    public final void draw(@NonNull Canvas canvas) {
        int i10;
        int i11;
        int i12 = this.f11364D;
        int i13 = this.f11365E;
        int i14 = this.f11366F;
        int i15 = this.f11367G;
        int thumbOffset = getThumbOffset() + i12;
        Drawable drawable = this.f11378a;
        Rect rectB = drawable != null ? J.b(drawable) : J.f34607c;
        Drawable drawable2 = this.f11383f;
        Rect rect = this.f11377Q;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i16 = rect.left;
            thumbOffset += i16;
            if (rectB != null) {
                int i17 = rectB.left;
                if (i17 > i16) {
                    i12 += i17 - i16;
                }
                int i18 = rectB.top;
                int i19 = rect.top;
                i10 = i18 > i19 ? (i18 - i19) + i13 : i13;
                int i20 = rectB.right;
                int i21 = rect.right;
                if (i20 > i21) {
                    i14 -= i20 - i21;
                }
                int i22 = rectB.bottom;
                int i23 = rect.bottom;
                if (i22 > i23) {
                    i11 = i15 - (i22 - i23);
                }
                this.f11383f.setBounds(i12, i10, i14, i11);
            } else {
                i10 = i13;
            }
            i11 = i15;
            this.f11383f.setBounds(i12, i10, i14, i11);
        }
        Drawable drawable3 = this.f11378a;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i24 = thumbOffset - rect.left;
            int i25 = thumbOffset + this.f11363C + rect.right;
            this.f11378a.setBounds(i24, i13, i25, i15);
            Drawable background = getBackground();
            if (background != null) {
                p334v0.a.C0478a.f(background, i24, i13, i25, i15);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableHotspotChanged(float f10, float f11) {
        super.drawableHotspotChanged(f10, f11);
        Drawable drawable = this.f11378a;
        if (drawable != null) {
            p334v0.a.C0478a.e(drawable, f10, f11);
        }
        Drawable drawable2 = this.f11383f;
        if (drawable2 != null) {
            p334v0.a.C0478a.e(drawable2, f10, f11);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f11378a;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f11383f;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        boolean z10 = h0.f34779a;
        if (getLayoutDirection() != 1) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.f11361A;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f11390m : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        boolean z10 = h0.f34779a;
        if (getLayoutDirection() == 1) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f11361A;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f11390m : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return h.f(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.f11396s;
    }

    public boolean getSplitTrack() {
        return this.f11391n;
    }

    public int getSwitchMinWidth() {
        return this.f11389l;
    }

    public int getSwitchPadding() {
        return this.f11390m;
    }

    public CharSequence getTextOff() {
        return this.f11394q;
    }

    public CharSequence getTextOn() {
        return this.f11392o;
    }

    public Drawable getThumbDrawable() {
        return this.f11378a;
    }

    public final float getThumbPosition() {
        return this.f11403z;
    }

    public int getThumbTextPadding() {
        return this.f11388k;
    }

    public ColorStateList getThumbTintList() {
        return this.f11379b;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f11380c;
    }

    public Drawable getTrackDrawable() {
        return this.f11383f;
    }

    public ColorStateList getTrackTintList() {
        return this.f11384g;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f11385h;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f11378a;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f11383f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.f11374N;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.f11374N.end();
        this.f11374N = null;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f11360S);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Drawable drawable = this.f11383f;
        Rect rect = this.f11377Q;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i10 = this.f11365E;
        int i11 = this.f11367G;
        int i12 = i10 + rect.top;
        int i13 = i11 - rect.bottom;
        Drawable drawable2 = this.f11378a;
        if (drawable != null) {
            if (!this.f11391n || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect rectB = J.b(drawable2);
                drawable2.copyBounds(rect);
                rect.left += rectB.left;
                rect.right -= rectB.right;
                int iSave = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        int iSave2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        StaticLayout staticLayout = getTargetCheckedState() ? this.f11371K : this.f11372L;
        if (staticLayout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.f11370J;
            TextPaint textPaint = this.f11369I;
            if (colorStateList != null) {
                textPaint.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            textPaint.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (staticLayout.getWidth() / 2), ((i12 + i13) / 2) - (staticLayout.getHeight() / 2));
            staticLayout.draw(canvas);
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (Build.VERSION.SDK_INT < 30) {
            CharSequence charSequence = isChecked() ? this.f11392o : this.f11394q;
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            CharSequence text = accessibilityNodeInfo.getText();
            if (TextUtils.isEmpty(text)) {
                accessibilityNodeInfo.setText(charSequence);
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(text);
            sb2.append(' ');
            sb2.append(charSequence);
            accessibilityNodeInfo.setText(sb2);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int iMax;
        int width;
        int paddingLeft;
        int height;
        int paddingTop;
        super.onLayout(z10, i10, i11, i12, i13);
        int iMax2 = 0;
        if (this.f11378a != null) {
            Drawable drawable = this.f11383f;
            Rect rect = this.f11377Q;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectB = J.b(this.f11378a);
            iMax = Math.max(0, rectB.left - rect.left);
            iMax2 = Math.max(0, rectB.right - rect.right);
        } else {
            iMax = 0;
        }
        boolean z11 = h0.f34779a;
        if (getLayoutDirection() == 1) {
            paddingLeft = getPaddingLeft() + iMax;
            width = ((this.f11361A + paddingLeft) - iMax) - iMax2;
        } else {
            width = (getWidth() - getPaddingRight()) - iMax2;
            paddingLeft = (width - this.f11361A) + iMax + iMax2;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int height2 = ((getHeight() + getPaddingTop()) - getPaddingBottom()) / 2;
            int i14 = this.f11362B;
            int i15 = height2 - (i14 / 2);
            height = i14 + i15;
            paddingTop = i15;
        } else if (gravity != 80) {
            paddingTop = getPaddingTop();
            height = this.f11362B + paddingTop;
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = height - this.f11362B;
        }
        this.f11364D = paddingLeft;
        this.f11365E = paddingTop;
        this.f11367G = height;
        this.f11366F = width;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i10, int i11) {
        int intrinsicWidth;
        int intrinsicHeight;
        int iMax;
        int intrinsicHeight2 = 0;
        if (this.f11396s) {
            StaticLayout staticLayout = this.f11371K;
            TextPaint textPaint = this.f11369I;
            if (staticLayout == null) {
                CharSequence charSequence = this.f11393p;
                this.f11371K = new StaticLayout(charSequence, textPaint, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
            if (this.f11372L == null) {
                CharSequence charSequence2 = this.f11395r;
                this.f11372L = new StaticLayout(charSequence2, textPaint, charSequence2 != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence2, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
        }
        Drawable drawable = this.f11378a;
        Rect rect = this.f11377Q;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.f11378a.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.f11378a.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        if (this.f11396s) {
            iMax = (this.f11388k * 2) + Math.max(this.f11371K.getWidth(), this.f11372L.getWidth());
        } else {
            iMax = 0;
        }
        this.f11363C = Math.max(iMax, intrinsicWidth);
        Drawable drawable2 = this.f11383f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.f11383f.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax2 = rect.left;
        int iMax3 = rect.right;
        Drawable drawable3 = this.f11378a;
        if (drawable3 != null) {
            Rect rectB = J.b(drawable3);
            iMax2 = Math.max(iMax2, rectB.left);
            iMax3 = Math.max(iMax3, rectB.right);
        }
        int iMax4 = this.f11368H ? Math.max(this.f11389l, (this.f11363C * 2) + iMax2 + iMax3) : this.f11389l;
        int iMax5 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.f11361A = iMax4;
        this.f11362B = iMax5;
        super.onMeasure(i10, i11);
        if (getMeasuredHeight() < iMax5) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax5);
        }
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f11392o : this.f11394q;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x008e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0093  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:52:0x00be  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00db  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f2  */
    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        boolean zIsChecked;
        boolean targetCheckedState;
        float xVelocity;
        float f10;
        VelocityTracker velocityTracker = this.f11401x;
        velocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int i10 = this.f11398u;
        if (actionMasked != 0) {
            float f11 = 0.0f;
            if (actionMasked == 1) {
                if (this.f11397t == 2) {
                    this.f11397t = 0;
                    if (motionEvent.getAction() == 1 || !isEnabled()) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    zIsChecked = isChecked();
                    if (z10) {
                        velocityTracker.computeCurrentVelocity(1000);
                        xVelocity = velocityTracker.getXVelocity();
                        if (Math.abs(xVelocity) > this.f11402y) {
                            boolean z11 = h0.f34779a;
                            targetCheckedState = getLayoutDirection() == 1 ? xVelocity > 0.0f : xVelocity < 0.0f;
                        } else {
                            targetCheckedState = getTargetCheckedState();
                        }
                    } else {
                        targetCheckedState = zIsChecked;
                    }
                    if (targetCheckedState != zIsChecked) {
                        playSoundEffect(0);
                    }
                    setChecked(targetCheckedState);
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.setAction(3);
                    super.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    super.onTouchEvent(motionEvent);
                    return true;
                }
                this.f11397t = 0;
                velocityTracker.clear();
            } else if (actionMasked == 2) {
                int i11 = this.f11397t;
                if (i11 == 1) {
                    float x10 = motionEvent.getX();
                    float y10 = motionEvent.getY();
                    float f12 = i10;
                    if (Math.abs(x10 - this.f11399v) > f12 || Math.abs(y10 - this.f11400w) > f12) {
                        this.f11397t = 2;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        this.f11399v = x10;
                        this.f11400w = y10;
                        return true;
                    }
                } else if (i11 == 2) {
                    float x11 = motionEvent.getX();
                    int thumbScrollRange = getThumbScrollRange();
                    float f13 = x11 - this.f11399v;
                    if (thumbScrollRange != 0) {
                        f10 = f13 / thumbScrollRange;
                    } else {
                        f10 = f13 > 0.0f ? 1.0f : -1.0f;
                    }
                    boolean z12 = h0.f34779a;
                    if (getLayoutDirection() == 1) {
                        f10 = -f10;
                    }
                    float f14 = this.f11403z;
                    float f15 = f10 + f14;
                    if (f15 >= 0.0f) {
                        f11 = f15 > 1.0f ? 1.0f : f15;
                    }
                    if (f11 != f14) {
                        this.f11399v = x11;
                        setThumbPosition(f11);
                    }
                    return true;
                }
            } else if (actionMasked == 3) {
                if (this.f11397t == 2) {
                    this.f11397t = 0;
                    if (motionEvent.getAction() == 1) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    zIsChecked = isChecked();
                    if (z10) {
                        velocityTracker.computeCurrentVelocity(1000);
                        xVelocity = velocityTracker.getXVelocity();
                        if (Math.abs(xVelocity) > this.f11402y) {
                            boolean z13 = h0.f34779a;
                            if (getLayoutDirection() == 1) {
                            }
                        } else {
                            targetCheckedState = getTargetCheckedState();
                        }
                    } else {
                        targetCheckedState = zIsChecked;
                    }
                    if (targetCheckedState != zIsChecked) {
                        playSoundEffect(0);
                    }
                    setChecked(targetCheckedState);
                    MotionEvent motionEventObtain2 = MotionEvent.obtain(motionEvent);
                    motionEventObtain2.setAction(3);
                    super.onTouchEvent(motionEventObtain2);
                    motionEventObtain2.recycle();
                    super.onTouchEvent(motionEvent);
                    return true;
                }
                this.f11397t = 0;
                velocityTracker.clear();
            }
        } else {
            float x12 = motionEvent.getX();
            float y11 = motionEvent.getY();
            if (isEnabled() && this.f11378a != null) {
                int thumbOffset = getThumbOffset();
                Drawable drawable = this.f11378a;
                Rect rect = this.f11377Q;
                drawable.getPadding(rect);
                int i12 = this.f11365E - i10;
                int i13 = (this.f11364D + thumbOffset) - i10;
                int i14 = this.f11363C + i13 + rect.left + rect.right + i10;
                int i15 = this.f11367G + i10;
                if (x12 > i13 && x12 < i14 && y11 > i12 && y11 < i15) {
                    this.f11397t = 1;
                    this.f11399v = x12;
                    this.f11400w = y11;
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().c(z10);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        super.setChecked(z10);
        boolean zIsChecked = isChecked();
        if (zIsChecked) {
            if (Build.VERSION.SDK_INT >= 30) {
                Object string = this.f11392o;
                if (string == null) {
                    string = getResources().getString(com.citymarket.nuevaapp.R.string.abc_capital_on);
                }
                WeakHashMap<View, V> weakHashMap = L.f1469a;
                new E0.J(com.citymarket.nuevaapp.R.id.tag_state_description, CharSequence.class, 64, 30).d(this, string);
            }
        } else if (Build.VERSION.SDK_INT >= 30) {
            Object string2 = this.f11394q;
            if (string2 == null) {
                string2 = getResources().getString(com.citymarket.nuevaapp.R.string.abc_capital_off);
            }
            WeakHashMap<View, V> weakHashMap2 = L.f1469a;
            new E0.J(com.citymarket.nuevaapp.R.id.tag_state_description, CharSequence.class, 64, 30).d(this, string2);
        }
        if (getWindowToken() == null || !isLaidOut()) {
            ObjectAnimator objectAnimator = this.f11374N;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            setThumbPosition(zIsChecked ? 1.0f : 0.0f);
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f11359R, zIsChecked ? 1.0f : 0.0f);
        this.f11374N = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(250L);
        this.f11374N.setAutoCancel(true);
        this.f11374N.start();
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(h.g(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().d(z10);
        setTextOnInternal(this.f11392o);
        setTextOffInternal(this.f11394q);
        requestLayout();
    }

    public final void setEnforceSwitchWidth(boolean z10) {
        this.f11368H = z10;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(@NonNull InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setShowText(boolean z10) {
        if (this.f11396s != z10) {
            this.f11396s = z10;
            requestLayout();
            if (z10) {
                d();
            }
        }
    }

    public void setSplitTrack(boolean z10) {
        this.f11391n = z10;
        invalidate();
    }

    public void setSwitchMinWidth(int i10) {
        this.f11389l = i10;
        requestLayout();
    }

    public void setSwitchPadding(int i10) {
        this.f11390m = i10;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        TextPaint textPaint = this.f11369I;
        if ((textPaint.getTypeface() == null || textPaint.getTypeface().equals(typeface)) && (textPaint.getTypeface() != null || typeface == null)) {
            return;
        }
        textPaint.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void setTextOff(CharSequence charSequence) {
        setTextOffInternal(charSequence);
        requestLayout();
        if (isChecked() || Build.VERSION.SDK_INT < 30) {
            return;
        }
        Object string = this.f11394q;
        if (string == null) {
            string = getResources().getString(com.citymarket.nuevaapp.R.string.abc_capital_off);
        }
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        new E0.J(com.citymarket.nuevaapp.R.id.tag_state_description, CharSequence.class, 64, 30).d(this, string);
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (!isChecked() || Build.VERSION.SDK_INT < 30) {
            return;
        }
        Object string = this.f11392o;
        if (string == null) {
            string = getResources().getString(com.citymarket.nuevaapp.R.string.abc_capital_on);
        }
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        new E0.J(com.citymarket.nuevaapp.R.id.tag_state_description, CharSequence.class, 64, 30).d(this, string);
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f11378a;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f11378a = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f10) {
        this.f11403z = f10;
        invalidate();
    }

    public void setThumbResource(int i10) {
        setThumbDrawable(p175l.a.a(getContext(), i10));
    }

    public void setThumbTextPadding(int i10) {
        this.f11388k = i10;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f11379b = colorStateList;
        this.f11381d = true;
        a();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f11380c = mode;
        this.f11382e = true;
        a();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f11383f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f11383f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i10) {
        setTrackDrawable(p175l.a.a(getContext(), i10));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f11384g = colorStateList;
        this.f11386i = true;
        b();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f11385h = mode;
        this.f11387j = true;
        b();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final boolean verifyDrawable(@NonNull Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f11378a || drawable == this.f11383f;
    }
}
