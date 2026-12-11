package androidx.appcompat.widget;

import H0.i;
import J0.h;
import X2.A2;
import X2.AbstractC0322s4;
import Y2.AbstractC0371a5;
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
import android.view.ActionMode;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import e1.C1290c;
import g3.J1;
import i.AbstractC1449a;
import java.lang.reflect.Field;
import k.C1479a;
import n.C1612p;
import n.C1618w;
import n.H0;
import n.K;
import n.p0;
import w0.C1838x;
import w0.I;

/* loaded from: classes.dex */
public class SwitchCompat extends CompoundButton {

    /* renamed from: M0, reason: collision with root package name */
    public static final C1290c f5424M0 = new C1290c(Float.class, "thumbPos", 7);

    /* renamed from: N0, reason: collision with root package name */
    public static final int[] f5425N0 = {R.attr.state_checked};

    /* renamed from: A0, reason: collision with root package name */
    public int f5426A0;
    public int B0;

    /* renamed from: C0, reason: collision with root package name */
    public boolean f5427C0;

    /* renamed from: D0, reason: collision with root package name */
    public final TextPaint f5428D0;

    /* renamed from: E0, reason: collision with root package name */
    public final ColorStateList f5429E0;

    /* renamed from: F0, reason: collision with root package name */
    public StaticLayout f5430F0;

    /* renamed from: G0, reason: collision with root package name */
    public StaticLayout f5431G0;

    /* renamed from: H0, reason: collision with root package name */
    public final C1479a f5432H0;

    /* renamed from: I0, reason: collision with root package name */
    public ObjectAnimator f5433I0;

    /* renamed from: J0, reason: collision with root package name */
    public C1612p f5434J0;

    /* renamed from: K0, reason: collision with root package name */
    public h f5435K0;

    /* renamed from: L0, reason: collision with root package name */
    public final Rect f5436L0;

    /* renamed from: S, reason: collision with root package name */
    public Drawable f5437S;

    /* renamed from: T, reason: collision with root package name */
    public ColorStateList f5438T;

    /* renamed from: U, reason: collision with root package name */
    public PorterDuff.Mode f5439U;

    /* renamed from: V, reason: collision with root package name */
    public boolean f5440V;

    /* renamed from: W, reason: collision with root package name */
    public boolean f5441W;

    /* renamed from: a0, reason: collision with root package name */
    public Drawable f5442a0;

    /* renamed from: b0, reason: collision with root package name */
    public ColorStateList f5443b0;

    /* renamed from: c0, reason: collision with root package name */
    public PorterDuff.Mode f5444c0;

    /* renamed from: d0, reason: collision with root package name */
    public boolean f5445d0;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f5446e0;

    /* renamed from: f0, reason: collision with root package name */
    public int f5447f0;

    /* renamed from: g0, reason: collision with root package name */
    public int f5448g0;

    /* renamed from: h0, reason: collision with root package name */
    public int f5449h0;

    /* renamed from: i0, reason: collision with root package name */
    public boolean f5450i0;

    /* renamed from: j0, reason: collision with root package name */
    public CharSequence f5451j0;

    /* renamed from: k0, reason: collision with root package name */
    public CharSequence f5452k0;

    /* renamed from: l0, reason: collision with root package name */
    public CharSequence f5453l0;
    public CharSequence m0;

    /* renamed from: n0, reason: collision with root package name */
    public boolean f5454n0;

    /* renamed from: o0, reason: collision with root package name */
    public int f5455o0;
    public final int p0;
    public float q0;

    /* renamed from: r0, reason: collision with root package name */
    public float f5456r0;

    /* renamed from: s0, reason: collision with root package name */
    public final VelocityTracker f5457s0;

    /* renamed from: t0, reason: collision with root package name */
    public final int f5458t0;

    /* renamed from: u0, reason: collision with root package name */
    public float f5459u0;

    /* renamed from: v0, reason: collision with root package name */
    public int f5460v0;

    /* renamed from: w0, reason: collision with root package name */
    public int f5461w0;

    /* renamed from: x0, reason: collision with root package name */
    public int f5462x0;

    /* renamed from: y0, reason: collision with root package name */
    public int f5463y0;

    /* renamed from: z0, reason: collision with root package name */
    public int f5464z0;

    public SwitchCompat(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, mx.kelder.R.attr.switchStyle);
        int resourceId;
        this.f5438T = null;
        this.f5439U = null;
        this.f5440V = false;
        this.f5441W = false;
        this.f5443b0 = null;
        this.f5444c0 = null;
        this.f5445d0 = false;
        this.f5446e0 = false;
        this.f5457s0 = VelocityTracker.obtain();
        this.f5427C0 = true;
        this.f5436L0 = new Rect();
        p0.a(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.f5428D0 = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        int[] iArr = AbstractC1449a.f9973q;
        J1 h6 = J1.h(context, attributeSet, iArr, mx.kelder.R.attr.switchStyle);
        I.d(this, context, iArr, attributeSet, (TypedArray) h6.f9191V, mx.kelder.R.attr.switchStyle);
        Drawable e6 = h6.e(2);
        this.f5437S = e6;
        if (e6 != null) {
            e6.setCallback(this);
        }
        Drawable e7 = h6.e(11);
        this.f5442a0 = e7;
        if (e7 != null) {
            e7.setCallback(this);
        }
        TypedArray typedArray = (TypedArray) h6.f9191V;
        setTextOnInternal(typedArray.getText(0));
        setTextOffInternal(typedArray.getText(1));
        this.f5454n0 = typedArray.getBoolean(3, true);
        this.f5447f0 = typedArray.getDimensionPixelSize(8, 0);
        this.f5448g0 = typedArray.getDimensionPixelSize(5, 0);
        this.f5449h0 = typedArray.getDimensionPixelSize(6, 0);
        this.f5450i0 = typedArray.getBoolean(4, false);
        ColorStateList d4 = h6.d(9);
        if (d4 != null) {
            this.f5438T = d4;
            this.f5440V = true;
        }
        PorterDuff.Mode c6 = K.c(typedArray.getInt(10, -1), null);
        if (this.f5439U != c6) {
            this.f5439U = c6;
            this.f5441W = true;
        }
        if (this.f5440V || this.f5441W) {
            a();
        }
        ColorStateList d6 = h6.d(12);
        if (d6 != null) {
            this.f5443b0 = d6;
            this.f5445d0 = true;
        }
        PorterDuff.Mode c7 = K.c(typedArray.getInt(13, -1), null);
        if (this.f5444c0 != c7) {
            this.f5444c0 = c7;
            this.f5446e0 = true;
        }
        if (this.f5445d0 || this.f5446e0) {
            b();
        }
        int resourceId2 = typedArray.getResourceId(7, 0);
        if (resourceId2 != 0) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(resourceId2, AbstractC1449a.f9974r);
            ColorStateList colorStateList = (!obtainStyledAttributes.hasValue(3) || (resourceId = obtainStyledAttributes.getResourceId(3, 0)) == 0 || (colorStateList = AbstractC0322s4.a(context, resourceId)) == null) ? obtainStyledAttributes.getColorStateList(3) : colorStateList;
            if (colorStateList != null) {
                this.f5429E0 = colorStateList;
            } else {
                this.f5429E0 = getTextColors();
            }
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(0, 0);
            if (dimensionPixelSize != 0) {
                float f6 = dimensionPixelSize;
                if (f6 != textPaint.getTextSize()) {
                    textPaint.setTextSize(f6);
                    requestLayout();
                }
            }
            int i5 = obtainStyledAttributes.getInt(1, -1);
            int i6 = obtainStyledAttributes.getInt(2, -1);
            Typeface typeface = i5 != 1 ? i5 != 2 ? i5 != 3 ? null : Typeface.MONOSPACE : Typeface.SERIF : Typeface.SANS_SERIF;
            if (i6 > 0) {
                Typeface defaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i6) : Typeface.create(typeface, i6);
                setSwitchTypeface(defaultFromStyle);
                int i7 = (~(defaultFromStyle != null ? defaultFromStyle.getStyle() : 0)) & i6;
                textPaint.setFakeBoldText((i7 & 1) != 0);
                textPaint.setTextSkewX((2 & i7) != 0 ? -0.25f : 0.0f);
            } else {
                textPaint.setFakeBoldText(false);
                textPaint.setTextSkewX(0.0f);
                setSwitchTypeface(typeface);
            }
            if (obtainStyledAttributes.getBoolean(14, false)) {
                Context context2 = getContext();
                C1479a c1479a = new C1479a();
                c1479a.f10401a = context2.getResources().getConfiguration().locale;
                this.f5432H0 = c1479a;
            } else {
                this.f5432H0 = null;
            }
            setTextOnInternal(this.f5451j0);
            setTextOffInternal(this.f5453l0);
            obtainStyledAttributes.recycle();
        }
        new C1618w(this).d(attributeSet, mx.kelder.R.attr.switchStyle);
        h6.j();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.p0 = viewConfiguration.getScaledTouchSlop();
        this.f5458t0 = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().a(attributeSet, mx.kelder.R.attr.switchStyle);
        refreshDrawableState();
        setChecked(isChecked());
    }

    private C1612p getEmojiTextViewHelper() {
        if (this.f5434J0 == null) {
            this.f5434J0 = new C1612p(this);
        }
        return this.f5434J0;
    }

    private boolean getTargetCheckedState() {
        return this.f5459u0 > 0.5f;
    }

    private int getThumbOffset() {
        boolean z2 = H0.f11056a;
        return (int) (((getLayoutDirection() == 1 ? 1.0f - this.f5459u0 : this.f5459u0) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f5442a0;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.f5436L0;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f5437S;
        Rect b2 = drawable2 != null ? K.b(drawable2) : K.f11065c;
        return ((((this.f5460v0 - this.f5462x0) - rect.left) - rect.right) - b2.left) - b2.right;
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.f5453l0 = charSequence;
        C1612p emojiTextViewHelper = getEmojiTextViewHelper();
        TransformationMethod e6 = ((A2) emojiTextViewHelper.f11199b.f2167T).e(this.f5432H0);
        if (e6 != null) {
            charSequence = e6.getTransformation(charSequence, this);
        }
        this.m0 = charSequence;
        this.f5431G0 = null;
        if (this.f5454n0) {
            d();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.f5451j0 = charSequence;
        C1612p emojiTextViewHelper = getEmojiTextViewHelper();
        TransformationMethod e6 = ((A2) emojiTextViewHelper.f11199b.f2167T).e(this.f5432H0);
        if (e6 != null) {
            charSequence = e6.getTransformation(charSequence, this);
        }
        this.f5452k0 = charSequence;
        this.f5430F0 = null;
        if (this.f5454n0) {
            d();
        }
    }

    public final void a() {
        Drawable drawable = this.f5437S;
        if (drawable != null) {
            if (this.f5440V || this.f5441W) {
                Drawable mutate = drawable.mutate();
                this.f5437S = mutate;
                if (this.f5440V) {
                    mutate.setTintList(this.f5438T);
                }
                if (this.f5441W) {
                    this.f5437S.setTintMode(this.f5439U);
                }
                if (this.f5437S.isStateful()) {
                    this.f5437S.setState(getDrawableState());
                }
            }
        }
    }

    public final void b() {
        Drawable drawable = this.f5442a0;
        if (drawable != null) {
            if (this.f5445d0 || this.f5446e0) {
                Drawable mutate = drawable.mutate();
                this.f5442a0 = mutate;
                if (this.f5445d0) {
                    mutate.setTintList(this.f5443b0);
                }
                if (this.f5446e0) {
                    this.f5442a0.setTintMode(this.f5444c0);
                }
                if (this.f5442a0.isStateful()) {
                    this.f5442a0.setState(getDrawableState());
                }
            }
        }
    }

    public final void c() {
        setTextOnInternal(this.f5451j0);
        setTextOffInternal(this.f5453l0);
        requestLayout();
    }

    public final void d() {
        if (this.f5435K0 == null && ((A2) this.f5434J0.f11199b.f2167T).b() && i.f1776k != null) {
            i a3 = i.a();
            int b2 = a3.b();
            if (b2 == 3 || b2 == 0) {
                h hVar = new h(this);
                this.f5435K0 = hVar;
                a3.f(hVar);
            }
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i5;
        int i6;
        int i7 = this.f5463y0;
        int i8 = this.f5464z0;
        int i9 = this.f5426A0;
        int i10 = this.B0;
        int thumbOffset = getThumbOffset() + i7;
        Drawable drawable = this.f5437S;
        Rect b2 = drawable != null ? K.b(drawable) : K.f11065c;
        Drawable drawable2 = this.f5442a0;
        Rect rect = this.f5436L0;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i11 = rect.left;
            thumbOffset += i11;
            if (b2 != null) {
                int i12 = b2.left;
                if (i12 > i11) {
                    i7 += i12 - i11;
                }
                int i13 = b2.top;
                int i14 = rect.top;
                i5 = i13 > i14 ? (i13 - i14) + i8 : i8;
                int i15 = b2.right;
                int i16 = rect.right;
                if (i15 > i16) {
                    i9 -= i15 - i16;
                }
                int i17 = b2.bottom;
                int i18 = rect.bottom;
                if (i17 > i18) {
                    i6 = i10 - (i17 - i18);
                    this.f5442a0.setBounds(i7, i5, i9, i6);
                }
            } else {
                i5 = i8;
            }
            i6 = i10;
            this.f5442a0.setBounds(i7, i5, i9, i6);
        }
        Drawable drawable3 = this.f5437S;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i19 = thumbOffset - rect.left;
            int i20 = thumbOffset + this.f5462x0 + rect.right;
            this.f5437S.setBounds(i19, i8, i20, i10);
            Drawable background = getBackground();
            if (background != null) {
                background.setHotspotBounds(i19, i8, i20, i10);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableHotspotChanged(float f6, float f7) {
        super.drawableHotspotChanged(f6, f7);
        Drawable drawable = this.f5437S;
        if (drawable != null) {
            drawable.setHotspot(f6, f7);
        }
        Drawable drawable2 = this.f5442a0;
        if (drawable2 != null) {
            drawable2.setHotspot(f6, f7);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f5437S;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f5442a0;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        boolean z2 = H0.f11056a;
        if (getLayoutDirection() != 1) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.f5460v0;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f5449h0 : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        boolean z2 = H0.f11056a;
        if (getLayoutDirection() == 1) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f5460v0;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f5449h0 : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return AbstractC0371a5.e(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.f5454n0;
    }

    public boolean getSplitTrack() {
        return this.f5450i0;
    }

    public int getSwitchMinWidth() {
        return this.f5448g0;
    }

    public int getSwitchPadding() {
        return this.f5449h0;
    }

    public CharSequence getTextOff() {
        return this.f5453l0;
    }

    public CharSequence getTextOn() {
        return this.f5451j0;
    }

    public Drawable getThumbDrawable() {
        return this.f5437S;
    }

    public final float getThumbPosition() {
        return this.f5459u0;
    }

    public int getThumbTextPadding() {
        return this.f5447f0;
    }

    public ColorStateList getThumbTintList() {
        return this.f5438T;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f5439U;
    }

    public Drawable getTrackDrawable() {
        return this.f5442a0;
    }

    public ColorStateList getTrackTintList() {
        return this.f5443b0;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f5444c0;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f5437S;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f5442a0;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.f5433I0;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.f5433I0.end();
        this.f5433I0 = null;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i5) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i5 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f5425N0);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Drawable drawable = this.f5442a0;
        Rect rect = this.f5436L0;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i5 = this.f5464z0;
        int i6 = this.B0;
        int i7 = i5 + rect.top;
        int i8 = i6 - rect.bottom;
        Drawable drawable2 = this.f5437S;
        if (drawable != null) {
            if (!this.f5450i0 || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect b2 = K.b(drawable2);
                drawable2.copyBounds(rect);
                rect.left += b2.left;
                rect.right -= b2.right;
                int save = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(save);
            }
        }
        int save2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        StaticLayout staticLayout = getTargetCheckedState() ? this.f5430F0 : this.f5431G0;
        if (staticLayout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.f5429E0;
            TextPaint textPaint = this.f5428D0;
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
            canvas.translate((width / 2) - (staticLayout.getWidth() / 2), ((i7 + i8) / 2) - (staticLayout.getHeight() / 2));
            staticLayout.draw(canvas);
        }
        canvas.restoreToCount(save2);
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
            CharSequence charSequence = isChecked() ? this.f5451j0 : this.f5453l0;
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            CharSequence text = accessibilityNodeInfo.getText();
            if (TextUtils.isEmpty(text)) {
                accessibilityNodeInfo.setText(charSequence);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(text);
            sb.append(' ');
            sb.append(charSequence);
            accessibilityNodeInfo.setText(sb);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z2, int i5, int i6, int i7, int i8) {
        int i9;
        int width;
        int i10;
        int i11;
        int i12;
        super.onLayout(z2, i5, i6, i7, i8);
        int i13 = 0;
        if (this.f5437S != null) {
            Drawable drawable = this.f5442a0;
            Rect rect = this.f5436L0;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect b2 = K.b(this.f5437S);
            i9 = Math.max(0, b2.left - rect.left);
            i13 = Math.max(0, b2.right - rect.right);
        } else {
            i9 = 0;
        }
        boolean z6 = H0.f11056a;
        if (getLayoutDirection() == 1) {
            i10 = getPaddingLeft() + i9;
            width = ((this.f5460v0 + i10) - i9) - i13;
        } else {
            width = (getWidth() - getPaddingRight()) - i13;
            i10 = (width - this.f5460v0) + i9 + i13;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int height = ((getHeight() + getPaddingTop()) - getPaddingBottom()) / 2;
            int i14 = this.f5461w0;
            int i15 = height - (i14 / 2);
            i11 = i14 + i15;
            i12 = i15;
        } else if (gravity != 80) {
            i12 = getPaddingTop();
            i11 = this.f5461w0 + i12;
        } else {
            i11 = getHeight() - getPaddingBottom();
            i12 = i11 - this.f5461w0;
        }
        this.f5463y0 = i10;
        this.f5464z0 = i12;
        this.B0 = i11;
        this.f5426A0 = width;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i5, int i6) {
        int i7;
        int i8;
        int i9 = 0;
        if (this.f5454n0) {
            StaticLayout staticLayout = this.f5430F0;
            TextPaint textPaint = this.f5428D0;
            if (staticLayout == null) {
                CharSequence charSequence = this.f5452k0;
                this.f5430F0 = new StaticLayout(charSequence, textPaint, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
            if (this.f5431G0 == null) {
                CharSequence charSequence2 = this.m0;
                this.f5431G0 = new StaticLayout(charSequence2, textPaint, charSequence2 != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence2, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
        }
        Drawable drawable = this.f5437S;
        Rect rect = this.f5436L0;
        if (drawable != null) {
            drawable.getPadding(rect);
            i7 = (this.f5437S.getIntrinsicWidth() - rect.left) - rect.right;
            i8 = this.f5437S.getIntrinsicHeight();
        } else {
            i7 = 0;
            i8 = 0;
        }
        this.f5462x0 = Math.max(this.f5454n0 ? (this.f5447f0 * 2) + Math.max(this.f5430F0.getWidth(), this.f5431G0.getWidth()) : 0, i7);
        Drawable drawable2 = this.f5442a0;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            i9 = this.f5442a0.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int i10 = rect.left;
        int i11 = rect.right;
        Drawable drawable3 = this.f5437S;
        if (drawable3 != null) {
            Rect b2 = K.b(drawable3);
            i10 = Math.max(i10, b2.left);
            i11 = Math.max(i11, b2.right);
        }
        int max = this.f5427C0 ? Math.max(this.f5448g0, (this.f5462x0 * 2) + i10 + i11) : this.f5448g0;
        int max2 = Math.max(i9, i8);
        this.f5460v0 = max;
        this.f5461w0 = max2;
        super.onMeasure(i5, i6);
        if (getMeasuredHeight() < max2) {
            setMeasuredDimension(getMeasuredWidthAndState(), max2);
        }
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f5451j0 : this.f5453l0;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0015, code lost:
    
        if (r1 != 3) goto L82;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SwitchCompat.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z2) {
        super.setAllCaps(z2);
        ((A2) getEmojiTextViewHelper().f11199b.f2167T).c(z2);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z2) {
        super.setChecked(z2);
        boolean isChecked = isChecked();
        if (isChecked) {
            if (Build.VERSION.SDK_INT >= 30) {
                CharSequence charSequence = this.f5451j0;
                if (charSequence == null) {
                    charSequence = getResources().getString(mx.kelder.R.string.abc_capital_on);
                }
                CharSequence charSequence2 = charSequence;
                Field field = I.f12291a;
                new C1838x(mx.kelder.R.id.tag_state_description, CharSequence.class, 64, 30, 1).f(this, charSequence2);
            }
        } else if (Build.VERSION.SDK_INT >= 30) {
            CharSequence charSequence3 = this.f5453l0;
            if (charSequence3 == null) {
                charSequence3 = getResources().getString(mx.kelder.R.string.abc_capital_off);
            }
            CharSequence charSequence4 = charSequence3;
            Field field2 = I.f12291a;
            new C1838x(mx.kelder.R.id.tag_state_description, CharSequence.class, 64, 30, 1).f(this, charSequence4);
        }
        if (getWindowToken() == null || !isLaidOut()) {
            ObjectAnimator objectAnimator = this.f5433I0;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            setThumbPosition(isChecked ? 1.0f : 0.0f);
            return;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f5424M0, isChecked ? 1.0f : 0.0f);
        this.f5433I0 = ofFloat;
        ofFloat.setDuration(250L);
        this.f5433I0.setAutoCancel(true);
        this.f5433I0.start();
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AbstractC0371a5.f(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z2) {
        ((A2) getEmojiTextViewHelper().f11199b.f2167T).d(z2);
        setTextOnInternal(this.f5451j0);
        setTextOffInternal(this.f5453l0);
        requestLayout();
    }

    public final void setEnforceSwitchWidth(boolean z2) {
        this.f5427C0 = z2;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((A2) getEmojiTextViewHelper().f11199b.f2167T).a(inputFilterArr));
    }

    public void setShowText(boolean z2) {
        if (this.f5454n0 != z2) {
            this.f5454n0 = z2;
            requestLayout();
            if (z2) {
                d();
            }
        }
    }

    public void setSplitTrack(boolean z2) {
        this.f5450i0 = z2;
        invalidate();
    }

    public void setSwitchMinWidth(int i5) {
        this.f5448g0 = i5;
        requestLayout();
    }

    public void setSwitchPadding(int i5) {
        this.f5449h0 = i5;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        TextPaint textPaint = this.f5428D0;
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
        CharSequence charSequence2 = this.f5453l0;
        if (charSequence2 == null) {
            charSequence2 = getResources().getString(mx.kelder.R.string.abc_capital_off);
        }
        Field field = I.f12291a;
        new C1838x(mx.kelder.R.id.tag_state_description, CharSequence.class, 64, 30, 1).f(this, charSequence2);
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (!isChecked() || Build.VERSION.SDK_INT < 30) {
            return;
        }
        CharSequence charSequence2 = this.f5451j0;
        if (charSequence2 == null) {
            charSequence2 = getResources().getString(mx.kelder.R.string.abc_capital_on);
        }
        Field field = I.f12291a;
        new C1838x(mx.kelder.R.id.tag_state_description, CharSequence.class, 64, 30, 1).f(this, charSequence2);
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f5437S;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f5437S = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f6) {
        this.f5459u0 = f6;
        invalidate();
    }

    public void setThumbResource(int i5) {
        setThumbDrawable(AbstractC0322s4.b(getContext(), i5));
    }

    public void setThumbTextPadding(int i5) {
        this.f5447f0 = i5;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f5438T = colorStateList;
        this.f5440V = true;
        a();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f5439U = mode;
        this.f5441W = true;
        a();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f5442a0;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f5442a0 = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i5) {
        setTrackDrawable(AbstractC0322s4.b(getContext(), i5));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f5443b0 = colorStateList;
        this.f5445d0 = true;
        b();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f5444c0 = mode;
        this.f5446e0 = true;
        b();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f5437S || drawable == this.f5442a0;
    }
}
