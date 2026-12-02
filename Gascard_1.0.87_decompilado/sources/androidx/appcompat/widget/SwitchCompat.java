package androidx.appcompat.widget;

import O2.AbstractC0192d7;
import O2.AbstractC0371v7;
import P2.AbstractC0510o;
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
import e3.m;
import i.AbstractC1040a;
import java.lang.reflect.Field;
import k.C1367a;
import n.C1435p;
import n.C1441w;
import n.K;
import n.K0;
import n.p0;
import n.q0;
import n.r0;
import n0.C1468o;
import n0.z;
import w0.C1863i;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class SwitchCompat extends CompoundButton {

    /* renamed from: N0, reason: collision with root package name */
    public static final p0 f5656N0 = new Property(Float.class, "thumbPos");

    /* renamed from: O0, reason: collision with root package name */
    public static final int[] f5657O0 = {R.attr.state_checked};

    /* renamed from: A0, reason: collision with root package name */
    public int f5658A0;

    /* renamed from: B0, reason: collision with root package name */
    public int f5659B0;

    /* renamed from: C0, reason: collision with root package name */
    public int f5660C0;

    /* renamed from: D0, reason: collision with root package name */
    public boolean f5661D0;

    /* renamed from: E0, reason: collision with root package name */
    public final TextPaint f5662E0;

    /* renamed from: F0, reason: collision with root package name */
    public final ColorStateList f5663F0;

    /* renamed from: G0, reason: collision with root package name */
    public StaticLayout f5664G0;

    /* renamed from: H, reason: collision with root package name */
    public Drawable f5665H;

    /* renamed from: H0, reason: collision with root package name */
    public StaticLayout f5666H0;

    /* renamed from: I0, reason: collision with root package name */
    public final C1367a f5667I0;

    /* renamed from: J0, reason: collision with root package name */
    public ObjectAnimator f5668J0;

    /* renamed from: K0, reason: collision with root package name */
    public C1435p f5669K0;

    /* renamed from: L, reason: collision with root package name */
    public ColorStateList f5670L;

    /* renamed from: L0, reason: collision with root package name */
    public q0 f5671L0;

    /* renamed from: M, reason: collision with root package name */
    public PorterDuff.Mode f5672M;

    /* renamed from: M0, reason: collision with root package name */
    public final Rect f5673M0;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f5674Q;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f5675a0;

    /* renamed from: b0, reason: collision with root package name */
    public Drawable f5676b0;

    /* renamed from: c0, reason: collision with root package name */
    public ColorStateList f5677c0;

    /* renamed from: d0, reason: collision with root package name */
    public PorterDuff.Mode f5678d0;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f5679e0;

    /* renamed from: f0, reason: collision with root package name */
    public boolean f5680f0;

    /* renamed from: g0, reason: collision with root package name */
    public int f5681g0;
    public int h0;

    /* renamed from: i0, reason: collision with root package name */
    public int f5682i0;

    /* renamed from: j0, reason: collision with root package name */
    public boolean f5683j0;

    /* renamed from: k0, reason: collision with root package name */
    public CharSequence f5684k0;

    /* renamed from: l0, reason: collision with root package name */
    public CharSequence f5685l0;

    /* renamed from: m0, reason: collision with root package name */
    public CharSequence f5686m0;

    /* renamed from: n0, reason: collision with root package name */
    public CharSequence f5687n0;

    /* renamed from: o0, reason: collision with root package name */
    public boolean f5688o0;

    /* renamed from: p0, reason: collision with root package name */
    public int f5689p0;

    /* renamed from: q0, reason: collision with root package name */
    public final int f5690q0;

    /* renamed from: r0, reason: collision with root package name */
    public float f5691r0;

    /* renamed from: s0, reason: collision with root package name */
    public float f5692s0;
    public final VelocityTracker t0;

    /* renamed from: u0, reason: collision with root package name */
    public final int f5693u0;

    /* renamed from: v0, reason: collision with root package name */
    public float f5694v0;

    /* renamed from: w0, reason: collision with root package name */
    public int f5695w0;

    /* renamed from: x0, reason: collision with root package name */
    public int f5696x0;

    /* renamed from: y0, reason: collision with root package name */
    public int f5697y0;

    /* renamed from: z0, reason: collision with root package name */
    public int f5698z0;

    /* JADX WARN: Type inference failed for: r14v11, types: [java.lang.Object, k.a] */
    public SwitchCompat(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.github.dart_lang.jni.R.attr.switchStyle);
        Typeface typeface;
        Typeface create;
        int i6;
        int resourceId;
        this.f5670L = null;
        this.f5672M = null;
        this.f5674Q = false;
        this.f5675a0 = false;
        this.f5677c0 = null;
        this.f5678d0 = null;
        this.f5679e0 = false;
        this.f5680f0 = false;
        this.t0 = VelocityTracker.obtain();
        this.f5661D0 = true;
        this.f5673M0 = new Rect();
        r0.a(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.f5662E0 = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        int[] iArr = AbstractC1040a.f7697q;
        m O6 = m.O(context, attributeSet, iArr, com.github.dart_lang.jni.R.attr.switchStyle);
        TypedArray typedArray = (TypedArray) O6.f7338Q;
        z.d(this, context, iArr, attributeSet, typedArray, com.github.dart_lang.jni.R.attr.switchStyle);
        Drawable J6 = O6.J(2);
        this.f5665H = J6;
        if (J6 != null) {
            J6.setCallback(this);
        }
        Drawable J7 = O6.J(11);
        this.f5676b0 = J7;
        if (J7 != null) {
            J7.setCallback(this);
        }
        setTextOnInternal(typedArray.getText(0));
        setTextOffInternal(typedArray.getText(1));
        this.f5688o0 = typedArray.getBoolean(3, true);
        this.f5681g0 = typedArray.getDimensionPixelSize(8, 0);
        this.h0 = typedArray.getDimensionPixelSize(5, 0);
        this.f5682i0 = typedArray.getDimensionPixelSize(6, 0);
        this.f5683j0 = typedArray.getBoolean(4, false);
        ColorStateList I4 = O6.I(9);
        if (I4 != null) {
            this.f5670L = I4;
            this.f5674Q = true;
        }
        PorterDuff.Mode c6 = K.c(typedArray.getInt(10, -1), null);
        if (this.f5672M != c6) {
            this.f5672M = c6;
            this.f5675a0 = true;
        }
        if (this.f5674Q || this.f5675a0) {
            a();
        }
        ColorStateList I5 = O6.I(12);
        if (I5 != null) {
            this.f5677c0 = I5;
            this.f5679e0 = true;
        }
        PorterDuff.Mode c7 = K.c(typedArray.getInt(13, -1), null);
        if (this.f5678d0 != c7) {
            this.f5678d0 = c7;
            this.f5680f0 = true;
        }
        if (this.f5679e0 || this.f5680f0) {
            b();
        }
        int resourceId2 = typedArray.getResourceId(7, 0);
        if (resourceId2 != 0) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(resourceId2, AbstractC1040a.f7698r);
            ColorStateList colorStateList = (!obtainStyledAttributes.hasValue(3) || (resourceId = obtainStyledAttributes.getResourceId(3, 0)) == 0 || (colorStateList = AbstractC0192d7.a(context, resourceId)) == null) ? obtainStyledAttributes.getColorStateList(3) : colorStateList;
            if (colorStateList != null) {
                this.f5663F0 = colorStateList;
            } else {
                this.f5663F0 = getTextColors();
            }
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(0, 0);
            if (dimensionPixelSize != 0) {
                float f2 = dimensionPixelSize;
                if (f2 != textPaint.getTextSize()) {
                    textPaint.setTextSize(f2);
                    requestLayout();
                }
            }
            int i7 = obtainStyledAttributes.getInt(1, -1);
            int i8 = obtainStyledAttributes.getInt(2, -1);
            if (i7 != 1) {
                if (i7 != 2) {
                    if (i7 != 3) {
                        typeface = null;
                    } else {
                        typeface = Typeface.MONOSPACE;
                    }
                } else {
                    typeface = Typeface.SERIF;
                }
            } else {
                typeface = Typeface.SANS_SERIF;
            }
            if (i8 > 0) {
                if (typeface == null) {
                    create = Typeface.defaultFromStyle(i8);
                } else {
                    create = Typeface.create(typeface, i8);
                }
                setSwitchTypeface(create);
                if (create != null) {
                    i6 = create.getStyle();
                } else {
                    i6 = 0;
                }
                int i9 = (~i6) & i8;
                textPaint.setFakeBoldText((i9 & 1) != 0);
                textPaint.setTextSkewX((2 & i9) != 0 ? -0.25f : 0.0f);
            } else {
                textPaint.setFakeBoldText(false);
                textPaint.setTextSkewX(0.0f);
                setSwitchTypeface(typeface);
            }
            if (obtainStyledAttributes.getBoolean(14, false)) {
                Context context2 = getContext();
                ?? obj = new Object();
                obj.f11384H = context2.getResources().getConfiguration().locale;
                this.f5667I0 = obj;
            } else {
                this.f5667I0 = null;
            }
            setTextOnInternal(this.f5684k0);
            setTextOffInternal(this.f5686m0);
            obtainStyledAttributes.recycle();
        }
        new C1441w(this).d(attributeSet, com.github.dart_lang.jni.R.attr.switchStyle);
        O6.R();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f5690q0 = viewConfiguration.getScaledTouchSlop();
        this.f5693u0 = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().a(attributeSet, com.github.dart_lang.jni.R.attr.switchStyle);
        refreshDrawableState();
        setChecked(isChecked());
    }

    private C1435p getEmojiTextViewHelper() {
        if (this.f5669K0 == null) {
            this.f5669K0 = new C1435p(this);
        }
        return this.f5669K0;
    }

    private boolean getTargetCheckedState() {
        if (this.f5694v0 > 0.5f) {
            return true;
        }
        return false;
    }

    private int getThumbOffset() {
        float f2;
        boolean z3 = K0.f11864a;
        if (getLayoutDirection() == 1) {
            f2 = 1.0f - this.f5694v0;
        } else {
            f2 = this.f5694v0;
        }
        return (int) ((f2 * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Rect rect;
        Drawable drawable = this.f5676b0;
        if (drawable != null) {
            Rect rect2 = this.f5673M0;
            drawable.getPadding(rect2);
            Drawable drawable2 = this.f5665H;
            if (drawable2 != null) {
                rect = K.b(drawable2);
            } else {
                rect = K.f11863c;
            }
            return ((((this.f5695w0 - this.f5697y0) - rect2.left) - rect2.right) - rect.left) - rect.right;
        }
        return 0;
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.f5686m0 = charSequence;
        TransformationMethod e5 = ((AbstractC0510o) getEmojiTextViewHelper().f11993b.f10241H).e(this.f5667I0);
        if (e5 != null) {
            charSequence = e5.getTransformation(charSequence, this);
        }
        this.f5687n0 = charSequence;
        this.f5666H0 = null;
        if (this.f5688o0) {
            d();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.f5684k0 = charSequence;
        TransformationMethod e5 = ((AbstractC0510o) getEmojiTextViewHelper().f11993b.f10241H).e(this.f5667I0);
        if (e5 != null) {
            charSequence = e5.getTransformation(charSequence, this);
        }
        this.f5685l0 = charSequence;
        this.f5664G0 = null;
        if (this.f5688o0) {
            d();
        }
    }

    public final void a() {
        Drawable drawable = this.f5665H;
        if (drawable != null) {
            if (this.f5674Q || this.f5675a0) {
                Drawable mutate = drawable.mutate();
                this.f5665H = mutate;
                if (this.f5674Q) {
                    mutate.setTintList(this.f5670L);
                }
                if (this.f5675a0) {
                    this.f5665H.setTintMode(this.f5672M);
                }
                if (this.f5665H.isStateful()) {
                    this.f5665H.setState(getDrawableState());
                }
            }
        }
    }

    public final void b() {
        Drawable drawable = this.f5676b0;
        if (drawable != null) {
            if (this.f5679e0 || this.f5680f0) {
                Drawable mutate = drawable.mutate();
                this.f5676b0 = mutate;
                if (this.f5679e0) {
                    mutate.setTintList(this.f5677c0);
                }
                if (this.f5680f0) {
                    this.f5676b0.setTintMode(this.f5678d0);
                }
                if (this.f5676b0.isStateful()) {
                    this.f5676b0.setState(getDrawableState());
                }
            }
        }
    }

    public final void c() {
        setTextOnInternal(this.f5684k0);
        setTextOffInternal(this.f5686m0);
        requestLayout();
    }

    public final void d() {
        if (this.f5671L0 == null && ((AbstractC0510o) this.f5669K0.f11993b.f10241H).b() && C1863i.f13881k != null) {
            C1863i a6 = C1863i.a();
            int b6 = a6.b();
            if (b6 == 3 || b6 == 0) {
                q0 q0Var = new q0(this);
                this.f5671L0 = q0Var;
                a6.f(q0Var);
            }
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Rect rect;
        int i6;
        int i7;
        int i8 = this.f5698z0;
        int i9 = this.f5658A0;
        int i10 = this.f5659B0;
        int i11 = this.f5660C0;
        int thumbOffset = getThumbOffset() + i8;
        Drawable drawable = this.f5665H;
        if (drawable != null) {
            rect = K.b(drawable);
        } else {
            rect = K.f11863c;
        }
        Drawable drawable2 = this.f5676b0;
        Rect rect2 = this.f5673M0;
        if (drawable2 != null) {
            drawable2.getPadding(rect2);
            int i12 = rect2.left;
            thumbOffset += i12;
            if (rect != null) {
                int i13 = rect.left;
                if (i13 > i12) {
                    i8 += i13 - i12;
                }
                int i14 = rect.top;
                int i15 = rect2.top;
                if (i14 > i15) {
                    i6 = (i14 - i15) + i9;
                } else {
                    i6 = i9;
                }
                int i16 = rect.right;
                int i17 = rect2.right;
                if (i16 > i17) {
                    i10 -= i16 - i17;
                }
                int i18 = rect.bottom;
                int i19 = rect2.bottom;
                if (i18 > i19) {
                    i7 = i11 - (i18 - i19);
                    this.f5676b0.setBounds(i8, i6, i10, i7);
                }
            } else {
                i6 = i9;
            }
            i7 = i11;
            this.f5676b0.setBounds(i8, i6, i10, i7);
        }
        Drawable drawable3 = this.f5665H;
        if (drawable3 != null) {
            drawable3.getPadding(rect2);
            int i20 = thumbOffset - rect2.left;
            int i21 = thumbOffset + this.f5697y0 + rect2.right;
            this.f5665H.setBounds(i20, i9, i21, i11);
            Drawable background = getBackground();
            if (background != null) {
                background.setHotspotBounds(i20, i9, i21, i11);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableHotspotChanged(float f2, float f6) {
        super.drawableHotspotChanged(f2, f6);
        Drawable drawable = this.f5665H;
        if (drawable != null) {
            drawable.setHotspot(f2, f6);
        }
        Drawable drawable2 = this.f5676b0;
        if (drawable2 != null) {
            drawable2.setHotspot(f2, f6);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        boolean z3;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f5665H;
        if (drawable != null && drawable.isStateful()) {
            z3 = drawable.setState(drawableState);
        } else {
            z3 = false;
        }
        Drawable drawable2 = this.f5676b0;
        if (drawable2 != null && drawable2.isStateful()) {
            z3 |= drawable2.setState(drawableState);
        }
        if (z3) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        boolean z3 = K0.f11864a;
        if (getLayoutDirection() == 1) {
            int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.f5695w0;
            if (!TextUtils.isEmpty(getText())) {
                return compoundPaddingLeft + this.f5682i0;
            }
            return compoundPaddingLeft;
        }
        return super.getCompoundPaddingLeft();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        boolean z3 = K0.f11864a;
        if (getLayoutDirection() == 1) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f5695w0;
        if (!TextUtils.isEmpty(getText())) {
            return compoundPaddingRight + this.f5682i0;
        }
        return compoundPaddingRight;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return AbstractC0371v7.e(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.f5688o0;
    }

    public boolean getSplitTrack() {
        return this.f5683j0;
    }

    public int getSwitchMinWidth() {
        return this.h0;
    }

    public int getSwitchPadding() {
        return this.f5682i0;
    }

    public CharSequence getTextOff() {
        return this.f5686m0;
    }

    public CharSequence getTextOn() {
        return this.f5684k0;
    }

    public Drawable getThumbDrawable() {
        return this.f5665H;
    }

    public final float getThumbPosition() {
        return this.f5694v0;
    }

    public int getThumbTextPadding() {
        return this.f5681g0;
    }

    public ColorStateList getThumbTintList() {
        return this.f5670L;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f5672M;
    }

    public Drawable getTrackDrawable() {
        return this.f5676b0;
    }

    public ColorStateList getTrackTintList() {
        return this.f5677c0;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f5678d0;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f5665H;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f5676b0;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.f5668J0;
        if (objectAnimator != null && objectAnimator.isStarted()) {
            this.f5668J0.end();
            this.f5668J0 = null;
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i6) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i6 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f5657O0);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        StaticLayout staticLayout;
        int width;
        super.onDraw(canvas);
        Drawable drawable = this.f5676b0;
        Rect rect = this.f5673M0;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i6 = this.f5658A0;
        int i7 = this.f5660C0;
        int i8 = i6 + rect.top;
        int i9 = i7 - rect.bottom;
        Drawable drawable2 = this.f5665H;
        if (drawable != null) {
            if (this.f5683j0 && drawable2 != null) {
                Rect b6 = K.b(drawable2);
                drawable2.copyBounds(rect);
                rect.left += b6.left;
                rect.right -= b6.right;
                int save = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(save);
            } else {
                drawable.draw(canvas);
            }
        }
        int save2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        if (getTargetCheckedState()) {
            staticLayout = this.f5664G0;
        } else {
            staticLayout = this.f5666H0;
        }
        if (staticLayout != null) {
            int[] drawableState = getDrawableState();
            TextPaint textPaint = this.f5662E0;
            ColorStateList colorStateList = this.f5663F0;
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
            canvas.translate((width / 2) - (staticLayout.getWidth() / 2), ((i8 + i9) / 2) - (staticLayout.getHeight() / 2));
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
        CharSequence charSequence;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (Build.VERSION.SDK_INT < 30) {
            if (isChecked()) {
                charSequence = this.f5684k0;
            } else {
                charSequence = this.f5686m0;
            }
            if (!TextUtils.isEmpty(charSequence)) {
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
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z3, int i6, int i7, int i8, int i9) {
        int i10;
        int width;
        int i11;
        int i12;
        int i13;
        super.onLayout(z3, i6, i7, i8, i9);
        int i14 = 0;
        if (this.f5665H != null) {
            Drawable drawable = this.f5676b0;
            Rect rect = this.f5673M0;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect b6 = K.b(this.f5665H);
            i10 = Math.max(0, b6.left - rect.left);
            i14 = Math.max(0, b6.right - rect.right);
        } else {
            i10 = 0;
        }
        boolean z4 = K0.f11864a;
        if (getLayoutDirection() == 1) {
            i11 = getPaddingLeft() + i10;
            width = ((this.f5695w0 + i11) - i10) - i14;
        } else {
            width = (getWidth() - getPaddingRight()) - i14;
            i11 = (width - this.f5695w0) + i10 + i14;
        }
        int gravity = getGravity() & 112;
        if (gravity != 16) {
            if (gravity != 80) {
                i13 = getPaddingTop();
                i12 = this.f5696x0 + i13;
            } else {
                i12 = getHeight() - getPaddingBottom();
                i13 = i12 - this.f5696x0;
            }
        } else {
            int height = ((getHeight() + getPaddingTop()) - getPaddingBottom()) / 2;
            int i15 = this.f5696x0;
            int i16 = height - (i15 / 2);
            i12 = i15 + i16;
            i13 = i16;
        }
        this.f5698z0 = i11;
        this.f5658A0 = i13;
        this.f5660C0 = i12;
        this.f5659B0 = width;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i6, int i7) {
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14 = 0;
        if (this.f5688o0) {
            StaticLayout staticLayout = this.f5664G0;
            TextPaint textPaint = this.f5662E0;
            if (staticLayout == null) {
                CharSequence charSequence = this.f5685l0;
                if (charSequence != null) {
                    i13 = (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint));
                } else {
                    i13 = 0;
                }
                this.f5664G0 = new StaticLayout(charSequence, textPaint, i13, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
            if (this.f5666H0 == null) {
                CharSequence charSequence2 = this.f5687n0;
                if (charSequence2 != null) {
                    i12 = (int) Math.ceil(Layout.getDesiredWidth(charSequence2, textPaint));
                } else {
                    i12 = 0;
                }
                this.f5666H0 = new StaticLayout(charSequence2, textPaint, i12, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
        }
        Drawable drawable = this.f5665H;
        Rect rect = this.f5673M0;
        if (drawable != null) {
            drawable.getPadding(rect);
            i8 = (this.f5665H.getIntrinsicWidth() - rect.left) - rect.right;
            i9 = this.f5665H.getIntrinsicHeight();
        } else {
            i8 = 0;
            i9 = 0;
        }
        if (this.f5688o0) {
            i10 = (this.f5681g0 * 2) + Math.max(this.f5664G0.getWidth(), this.f5666H0.getWidth());
        } else {
            i10 = 0;
        }
        this.f5697y0 = Math.max(i10, i8);
        Drawable drawable2 = this.f5676b0;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            i14 = this.f5676b0.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int i15 = rect.left;
        int i16 = rect.right;
        Drawable drawable3 = this.f5665H;
        if (drawable3 != null) {
            Rect b6 = K.b(drawable3);
            i15 = Math.max(i15, b6.left);
            i16 = Math.max(i16, b6.right);
        }
        if (this.f5661D0) {
            i11 = Math.max(this.h0, (this.f5697y0 * 2) + i15 + i16);
        } else {
            i11 = this.h0;
        }
        int max = Math.max(i14, i9);
        this.f5695w0 = i11;
        this.f5696x0 = max;
        super.onMeasure(i6, i7);
        if (getMeasuredHeight() < max) {
            setMeasuredDimension(getMeasuredWidthAndState(), max);
        }
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        CharSequence charSequence;
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        if (isChecked()) {
            charSequence = this.f5684k0;
        } else {
            charSequence = this.f5686m0;
        }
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
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z3;
        boolean z4;
        float f2;
        VelocityTracker velocityTracker = this.t0;
        velocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int i6 = this.f5690q0;
        if (actionMasked != 0) {
            float f6 = 0.0f;
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int i7 = this.f5689p0;
                    if (i7 != 1) {
                        if (i7 == 2) {
                            float x6 = motionEvent.getX();
                            int thumbScrollRange = getThumbScrollRange();
                            float f7 = x6 - this.f5691r0;
                            if (thumbScrollRange != 0) {
                                f2 = f7 / thumbScrollRange;
                            } else if (f7 > 0.0f) {
                                f2 = 1.0f;
                            } else {
                                f2 = -1.0f;
                            }
                            boolean z6 = K0.f11864a;
                            if (getLayoutDirection() == 1) {
                                f2 = -f2;
                            }
                            float f8 = this.f5694v0;
                            float f9 = f2 + f8;
                            if (f9 >= 0.0f) {
                                if (f9 > 1.0f) {
                                    f6 = 1.0f;
                                } else {
                                    f6 = f9;
                                }
                            }
                            if (f6 != f8) {
                                this.f5691r0 = x6;
                                setThumbPosition(f6);
                            }
                            return true;
                        }
                    } else {
                        float x7 = motionEvent.getX();
                        float y2 = motionEvent.getY();
                        float f10 = i6;
                        if (Math.abs(x7 - this.f5691r0) > f10 || Math.abs(y2 - this.f5692s0) > f10) {
                            this.f5689p0 = 2;
                            getParent().requestDisallowInterceptTouchEvent(true);
                            this.f5691r0 = x7;
                            this.f5692s0 = y2;
                            return true;
                        }
                    }
                }
            }
            if (this.f5689p0 == 2) {
                this.f5689p0 = 0;
                if (motionEvent.getAction() == 1 && isEnabled()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean isChecked = isChecked();
                if (z3) {
                    velocityTracker.computeCurrentVelocity(1000);
                    float xVelocity = velocityTracker.getXVelocity();
                    if (Math.abs(xVelocity) > this.f5693u0) {
                        boolean z7 = K0.f11864a;
                        if (getLayoutDirection() != 1 ? xVelocity > 0.0f : xVelocity < 0.0f) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    } else {
                        z4 = getTargetCheckedState();
                    }
                } else {
                    z4 = isChecked;
                }
                if (z4 != isChecked) {
                    playSoundEffect(0);
                }
                setChecked(z4);
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setAction(3);
                super.onTouchEvent(obtain);
                obtain.recycle();
                super.onTouchEvent(motionEvent);
                return true;
            }
            this.f5689p0 = 0;
            velocityTracker.clear();
        } else {
            float x8 = motionEvent.getX();
            float y6 = motionEvent.getY();
            if (isEnabled() && this.f5665H != null) {
                int thumbOffset = getThumbOffset();
                Drawable drawable = this.f5665H;
                Rect rect = this.f5673M0;
                drawable.getPadding(rect);
                int i8 = this.f5658A0 - i6;
                int i9 = (this.f5698z0 + thumbOffset) - i6;
                int i10 = this.f5697y0 + i9 + rect.left + rect.right + i6;
                int i11 = this.f5660C0 + i6;
                if (x8 > i9 && x8 < i10 && y6 > i8 && y6 < i11) {
                    this.f5689p0 = 1;
                    this.f5691r0 = x8;
                    this.f5692s0 = y6;
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z3) {
        super.setAllCaps(z3);
        ((AbstractC0510o) getEmojiTextViewHelper().f11993b.f10241H).c(z3);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z3) {
        super.setChecked(z3);
        boolean isChecked = isChecked();
        if (isChecked) {
            if (Build.VERSION.SDK_INT >= 30) {
                CharSequence charSequence = this.f5684k0;
                if (charSequence == null) {
                    charSequence = getResources().getString(com.github.dart_lang.jni.R.string.abc_capital_on);
                }
                CharSequence charSequence2 = charSequence;
                Field field = z.f12105a;
                new C1468o(com.github.dart_lang.jni.R.id.tag_state_description, CharSequence.class, 64, 30, 1).f(this, charSequence2);
            }
        } else if (Build.VERSION.SDK_INT >= 30) {
            CharSequence charSequence3 = this.f5686m0;
            if (charSequence3 == null) {
                charSequence3 = getResources().getString(com.github.dart_lang.jni.R.string.abc_capital_off);
            }
            CharSequence charSequence4 = charSequence3;
            Field field2 = z.f12105a;
            new C1468o(com.github.dart_lang.jni.R.id.tag_state_description, CharSequence.class, 64, 30, 1).f(this, charSequence4);
        }
        float f2 = 0.0f;
        if (getWindowToken() != null && isLaidOut()) {
            if (isChecked) {
                f2 = 1.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f5656N0, f2);
            this.f5668J0 = ofFloat;
            ofFloat.setDuration(250L);
            this.f5668J0.setAutoCancel(true);
            this.f5668J0.start();
            return;
        }
        ObjectAnimator objectAnimator = this.f5668J0;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        if (isChecked) {
            f2 = 1.0f;
        }
        setThumbPosition(f2);
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AbstractC0371v7.f(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z3) {
        ((AbstractC0510o) getEmojiTextViewHelper().f11993b.f10241H).d(z3);
        setTextOnInternal(this.f5684k0);
        setTextOffInternal(this.f5686m0);
        requestLayout();
    }

    public final void setEnforceSwitchWidth(boolean z3) {
        this.f5661D0 = z3;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((AbstractC0510o) getEmojiTextViewHelper().f11993b.f10241H).a(inputFilterArr));
    }

    public void setShowText(boolean z3) {
        if (this.f5688o0 != z3) {
            this.f5688o0 = z3;
            requestLayout();
            if (z3) {
                d();
            }
        }
    }

    public void setSplitTrack(boolean z3) {
        this.f5683j0 = z3;
        invalidate();
    }

    public void setSwitchMinWidth(int i6) {
        this.h0 = i6;
        requestLayout();
    }

    public void setSwitchPadding(int i6) {
        this.f5682i0 = i6;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        TextPaint textPaint = this.f5662E0;
        if ((textPaint.getTypeface() != null && !textPaint.getTypeface().equals(typeface)) || (textPaint.getTypeface() == null && typeface != null)) {
            textPaint.setTypeface(typeface);
            requestLayout();
            invalidate();
        }
    }

    public void setTextOff(CharSequence charSequence) {
        setTextOffInternal(charSequence);
        requestLayout();
        if (!isChecked() && Build.VERSION.SDK_INT >= 30) {
            CharSequence charSequence2 = this.f5686m0;
            if (charSequence2 == null) {
                charSequence2 = getResources().getString(com.github.dart_lang.jni.R.string.abc_capital_off);
            }
            Field field = z.f12105a;
            new C1468o(com.github.dart_lang.jni.R.id.tag_state_description, CharSequence.class, 64, 30, 1).f(this, charSequence2);
        }
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (isChecked() && Build.VERSION.SDK_INT >= 30) {
            CharSequence charSequence2 = this.f5684k0;
            if (charSequence2 == null) {
                charSequence2 = getResources().getString(com.github.dart_lang.jni.R.string.abc_capital_on);
            }
            Field field = z.f12105a;
            new C1468o(com.github.dart_lang.jni.R.id.tag_state_description, CharSequence.class, 64, 30, 1).f(this, charSequence2);
        }
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f5665H;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f5665H = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f2) {
        this.f5694v0 = f2;
        invalidate();
    }

    public void setThumbResource(int i6) {
        setThumbDrawable(AbstractC0192d7.b(getContext(), i6));
    }

    public void setThumbTextPadding(int i6) {
        this.f5681g0 = i6;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f5670L = colorStateList;
        this.f5674Q = true;
        a();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f5672M = mode;
        this.f5675a0 = true;
        a();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f5676b0;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f5676b0 = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i6) {
        setTrackDrawable(AbstractC0192d7.b(getContext(), i6));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f5677c0 = colorStateList;
        this.f5679e0 = true;
        b();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f5678d0 = mode;
        this.f5680f0 = true;
        b();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.f5665H && drawable != this.f5676b0) {
            return false;
        }
        return true;
    }
}
