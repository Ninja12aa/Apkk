package androidx.appcompat.widget;

import D2.e;
import J.d;
import S1.c;
import U.C0299y;
import U.L;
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
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import g0.C0736i;
import i0.C0802h;
import j.AbstractC0847a;
import java.util.WeakHashMap;
import n.C1001a;
import o4.C1035e;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import q.AbstractC1125m0;
import q.C1143w;
import q.R0;
import q.V;
import q.j1;
import w0.AbstractC1404c;

/* loaded from: classes.dex */
public class SwitchCompat extends CompoundButton {

    /* renamed from: h0, reason: collision with root package name */
    public static final c f8670h0 = new c(Float.class, "thumbPos", 7);

    /* renamed from: i0, reason: collision with root package name */
    public static final int[] f8671i0 = {R.attr.state_checked};

    /* renamed from: A, reason: collision with root package name */
    public boolean f8672A;

    /* renamed from: B, reason: collision with root package name */
    public CharSequence f8673B;

    /* renamed from: C, reason: collision with root package name */
    public CharSequence f8674C;

    /* renamed from: D, reason: collision with root package name */
    public CharSequence f8675D;

    /* renamed from: E, reason: collision with root package name */
    public CharSequence f8676E;

    /* renamed from: F, reason: collision with root package name */
    public boolean f8677F;

    /* renamed from: G, reason: collision with root package name */
    public int f8678G;

    /* renamed from: H, reason: collision with root package name */
    public final int f8679H;

    /* renamed from: I, reason: collision with root package name */
    public float f8680I;

    /* renamed from: J, reason: collision with root package name */
    public float f8681J;

    /* renamed from: K, reason: collision with root package name */
    public final VelocityTracker f8682K;

    /* renamed from: L, reason: collision with root package name */
    public final int f8683L;

    /* renamed from: M, reason: collision with root package name */
    public float f8684M;

    /* renamed from: N, reason: collision with root package name */
    public int f8685N;

    /* renamed from: O, reason: collision with root package name */
    public int f8686O;
    public int P;

    /* renamed from: Q, reason: collision with root package name */
    public int f8687Q;

    /* renamed from: R, reason: collision with root package name */
    public int f8688R;

    /* renamed from: S, reason: collision with root package name */
    public int f8689S;

    /* renamed from: T, reason: collision with root package name */
    public int f8690T;

    /* renamed from: U, reason: collision with root package name */
    public boolean f8691U;

    /* renamed from: V, reason: collision with root package name */
    public final TextPaint f8692V;

    /* renamed from: W, reason: collision with root package name */
    public final ColorStateList f8693W;

    /* renamed from: a, reason: collision with root package name */
    public Drawable f8694a;

    /* renamed from: a0, reason: collision with root package name */
    public StaticLayout f8695a0;

    /* renamed from: b, reason: collision with root package name */
    public ColorStateList f8696b;

    /* renamed from: b0, reason: collision with root package name */
    public StaticLayout f8697b0;

    /* renamed from: c, reason: collision with root package name */
    public PorterDuff.Mode f8698c;

    /* renamed from: c0, reason: collision with root package name */
    public final C1001a f8699c0;

    /* renamed from: d, reason: collision with root package name */
    public boolean f8700d;
    public ObjectAnimator d0;

    /* renamed from: e, reason: collision with root package name */
    public boolean f8701e;

    /* renamed from: e0, reason: collision with root package name */
    public C1143w f8702e0;

    /* renamed from: f, reason: collision with root package name */
    public Drawable f8703f;

    /* renamed from: f0, reason: collision with root package name */
    public C0802h f8704f0;

    /* renamed from: g0, reason: collision with root package name */
    public final Rect f8705g0;

    /* renamed from: t, reason: collision with root package name */
    public ColorStateList f8706t;

    /* renamed from: u, reason: collision with root package name */
    public PorterDuff.Mode f8707u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f8708v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f8709w;

    /* renamed from: x, reason: collision with root package name */
    public int f8710x;

    /* renamed from: y, reason: collision with root package name */
    public int f8711y;

    /* renamed from: z, reason: collision with root package name */
    public int f8712z;

    public SwitchCompat(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.linn.datcel.R.attr.switchStyle);
        int resourceId;
        this.f8696b = null;
        this.f8698c = null;
        this.f8700d = false;
        this.f8701e = false;
        this.f8706t = null;
        this.f8707u = null;
        this.f8708v = false;
        this.f8709w = false;
        this.f8682K = VelocityTracker.obtain();
        this.f8691U = true;
        this.f8705g0 = new Rect();
        R0.a(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.f8692V = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        int[] iArr = AbstractC0847a.f13295v;
        C1035e z8 = C1035e.z(context, attributeSet, iArr, com.linn.datcel.R.attr.switchStyle);
        L.l(this, context, iArr, attributeSet, (TypedArray) z8.f14638b, com.linn.datcel.R.attr.switchStyle);
        Drawable u6 = z8.u(2);
        this.f8694a = u6;
        if (u6 != null) {
            u6.setCallback(this);
        }
        Drawable u9 = z8.u(11);
        this.f8703f = u9;
        if (u9 != null) {
            u9.setCallback(this);
        }
        TypedArray typedArray = (TypedArray) z8.f14638b;
        setTextOnInternal(typedArray.getText(0));
        setTextOffInternal(typedArray.getText(1));
        this.f8677F = typedArray.getBoolean(3, true);
        this.f8710x = typedArray.getDimensionPixelSize(8, 0);
        this.f8711y = typedArray.getDimensionPixelSize(5, 0);
        this.f8712z = typedArray.getDimensionPixelSize(6, 0);
        this.f8672A = typedArray.getBoolean(4, false);
        ColorStateList t5 = z8.t(9);
        if (t5 != null) {
            this.f8696b = t5;
            this.f8700d = true;
        }
        PorterDuff.Mode c3 = AbstractC1125m0.c(typedArray.getInt(10, -1), null);
        if (this.f8698c != c3) {
            this.f8698c = c3;
            this.f8701e = true;
        }
        if (this.f8700d || this.f8701e) {
            a();
        }
        ColorStateList t6 = z8.t(12);
        if (t6 != null) {
            this.f8706t = t6;
            this.f8708v = true;
        }
        PorterDuff.Mode c9 = AbstractC1125m0.c(typedArray.getInt(13, -1), null);
        if (this.f8707u != c9) {
            this.f8707u = c9;
            this.f8709w = true;
        }
        if (this.f8708v || this.f8709w) {
            b();
        }
        int resourceId2 = typedArray.getResourceId(7, 0);
        if (resourceId2 != 0) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(resourceId2, AbstractC0847a.f13296w);
            ColorStateList colorStateList = (!obtainStyledAttributes.hasValue(3) || (resourceId = obtainStyledAttributes.getResourceId(3, 0)) == 0 || (colorStateList = d.c(context, resourceId)) == null) ? obtainStyledAttributes.getColorStateList(3) : colorStateList;
            if (colorStateList != null) {
                this.f8693W = colorStateList;
            } else {
                this.f8693W = getTextColors();
            }
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(0, 0);
            if (dimensionPixelSize != 0) {
                float f9 = dimensionPixelSize;
                if (f9 != textPaint.getTextSize()) {
                    textPaint.setTextSize(f9);
                    requestLayout();
                }
            }
            int i9 = obtainStyledAttributes.getInt(1, -1);
            int i10 = obtainStyledAttributes.getInt(2, -1);
            Typeface typeface = i9 != 1 ? i9 != 2 ? i9 != 3 ? null : Typeface.MONOSPACE : Typeface.SERIF : Typeface.SANS_SERIF;
            if (i10 > 0) {
                Typeface defaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i10) : Typeface.create(typeface, i10);
                setSwitchTypeface(defaultFromStyle);
                int i11 = (~(defaultFromStyle != null ? defaultFromStyle.getStyle() : 0)) & i10;
                textPaint.setFakeBoldText((i11 & 1) != 0);
                textPaint.setTextSkewX((2 & i11) != 0 ? -0.25f : 0.0f);
            } else {
                textPaint.setFakeBoldText(false);
                textPaint.setTextSkewX(0.0f);
                setSwitchTypeface(typeface);
            }
            if (obtainStyledAttributes.getBoolean(14, false)) {
                Context context2 = getContext();
                C1001a c1001a = new C1001a();
                c1001a.f14327a = context2.getResources().getConfiguration().locale;
                this.f8699c0 = c1001a;
            } else {
                this.f8699c0 = null;
            }
            setTextOnInternal(this.f8673B);
            setTextOffInternal(this.f8675D);
            obtainStyledAttributes.recycle();
        }
        new V(this).f(attributeSet, com.linn.datcel.R.attr.switchStyle);
        z8.A();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f8679H = viewConfiguration.getScaledTouchSlop();
        this.f8683L = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().b(attributeSet, com.linn.datcel.R.attr.switchStyle);
        refreshDrawableState();
        setChecked(isChecked());
    }

    private C1143w getEmojiTextViewHelper() {
        if (this.f8702e0 == null) {
            this.f8702e0 = new C1143w(this);
        }
        return this.f8702e0;
    }

    private boolean getTargetCheckedState() {
        return this.f8684M > 0.5f;
    }

    private int getThumbOffset() {
        boolean z8 = j1.f15300a;
        return (int) (((getLayoutDirection() == 1 ? 1.0f - this.f8684M : this.f8684M) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f8703f;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.f8705g0;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f8694a;
        Rect b9 = drawable2 != null ? AbstractC1125m0.b(drawable2) : AbstractC1125m0.f15334c;
        return ((((this.f8685N - this.P) - rect.left) - rect.right) - b9.left) - b9.right;
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.f8675D = charSequence;
        C1143w emojiTextViewHelper = getEmojiTextViewHelper();
        TransformationMethod x8 = ((AbstractC1404c) emojiTextViewHelper.f15397b.f8065b).x(this.f8699c0);
        if (x8 != null) {
            charSequence = x8.getTransformation(charSequence, this);
        }
        this.f8676E = charSequence;
        this.f8697b0 = null;
        if (this.f8677F) {
            d();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.f8673B = charSequence;
        C1143w emojiTextViewHelper = getEmojiTextViewHelper();
        TransformationMethod x8 = ((AbstractC1404c) emojiTextViewHelper.f15397b.f8065b).x(this.f8699c0);
        if (x8 != null) {
            charSequence = x8.getTransformation(charSequence, this);
        }
        this.f8674C = charSequence;
        this.f8695a0 = null;
        if (this.f8677F) {
            d();
        }
    }

    public final void a() {
        Drawable drawable = this.f8694a;
        if (drawable != null) {
            if (this.f8700d || this.f8701e) {
                Drawable mutate = drawable.mutate();
                this.f8694a = mutate;
                if (this.f8700d) {
                    mutate.setTintList(this.f8696b);
                }
                if (this.f8701e) {
                    this.f8694a.setTintMode(this.f8698c);
                }
                if (this.f8694a.isStateful()) {
                    this.f8694a.setState(getDrawableState());
                }
            }
        }
    }

    public final void b() {
        Drawable drawable = this.f8703f;
        if (drawable != null) {
            if (this.f8708v || this.f8709w) {
                Drawable mutate = drawable.mutate();
                this.f8703f = mutate;
                if (this.f8708v) {
                    mutate.setTintList(this.f8706t);
                }
                if (this.f8709w) {
                    this.f8703f.setTintMode(this.f8707u);
                }
                if (this.f8703f.isStateful()) {
                    this.f8703f.setState(getDrawableState());
                }
            }
        }
    }

    public final void c() {
        setTextOnInternal(this.f8673B);
        setTextOffInternal(this.f8675D);
        requestLayout();
    }

    public final void d() {
        if (this.f8704f0 == null && ((AbstractC1404c) this.f8702e0.f15397b.f8065b).p() && C0736i.f12053k != null) {
            C0736i a2 = C0736i.a();
            int b9 = a2.b();
            if (b9 == 3 || b9 == 0) {
                C0802h c0802h = new C0802h(this);
                this.f8704f0 = c0802h;
                a2.f(c0802h);
            }
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i9;
        int i10;
        int i11 = this.f8687Q;
        int i12 = this.f8688R;
        int i13 = this.f8689S;
        int i14 = this.f8690T;
        int thumbOffset = getThumbOffset() + i11;
        Drawable drawable = this.f8694a;
        Rect b9 = drawable != null ? AbstractC1125m0.b(drawable) : AbstractC1125m0.f15334c;
        Drawable drawable2 = this.f8703f;
        Rect rect = this.f8705g0;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i15 = rect.left;
            thumbOffset += i15;
            if (b9 != null) {
                int i16 = b9.left;
                if (i16 > i15) {
                    i11 += i16 - i15;
                }
                int i17 = b9.top;
                int i18 = rect.top;
                i9 = i17 > i18 ? (i17 - i18) + i12 : i12;
                int i19 = b9.right;
                int i20 = rect.right;
                if (i19 > i20) {
                    i13 -= i19 - i20;
                }
                int i21 = b9.bottom;
                int i22 = rect.bottom;
                if (i21 > i22) {
                    i10 = i14 - (i21 - i22);
                    this.f8703f.setBounds(i11, i9, i13, i10);
                }
            } else {
                i9 = i12;
            }
            i10 = i14;
            this.f8703f.setBounds(i11, i9, i13, i10);
        }
        Drawable drawable3 = this.f8694a;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i23 = thumbOffset - rect.left;
            int i24 = thumbOffset + this.P + rect.right;
            this.f8694a.setBounds(i23, i12, i24, i14);
            Drawable background = getBackground();
            if (background != null) {
                background.setHotspotBounds(i23, i12, i24, i14);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableHotspotChanged(float f9, float f10) {
        super.drawableHotspotChanged(f9, f10);
        Drawable drawable = this.f8694a;
        if (drawable != null) {
            drawable.setHotspot(f9, f10);
        }
        Drawable drawable2 = this.f8703f;
        if (drawable2 != null) {
            drawable2.setHotspot(f9, f10);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f8694a;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f8703f;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        boolean z8 = j1.f15300a;
        if (getLayoutDirection() != 1) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.f8685N;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f8712z : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        boolean z8 = j1.f15300a;
        if (getLayoutDirection() == 1) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f8685N;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f8712z : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return e.I(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.f8677F;
    }

    public boolean getSplitTrack() {
        return this.f8672A;
    }

    public int getSwitchMinWidth() {
        return this.f8711y;
    }

    public int getSwitchPadding() {
        return this.f8712z;
    }

    public CharSequence getTextOff() {
        return this.f8675D;
    }

    public CharSequence getTextOn() {
        return this.f8673B;
    }

    public Drawable getThumbDrawable() {
        return this.f8694a;
    }

    public final float getThumbPosition() {
        return this.f8684M;
    }

    public int getThumbTextPadding() {
        return this.f8710x;
    }

    public ColorStateList getThumbTintList() {
        return this.f8696b;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f8698c;
    }

    public Drawable getTrackDrawable() {
        return this.f8703f;
    }

    public ColorStateList getTrackTintList() {
        return this.f8706t;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f8707u;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f8694a;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f8703f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.d0;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.d0.end();
        this.d0 = null;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i9) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i9 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f8671i0);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Drawable drawable = this.f8703f;
        Rect rect = this.f8705g0;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i9 = this.f8688R;
        int i10 = this.f8690T;
        int i11 = i9 + rect.top;
        int i12 = i10 - rect.bottom;
        Drawable drawable2 = this.f8694a;
        if (drawable != null) {
            if (!this.f8672A || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect b9 = AbstractC1125m0.b(drawable2);
                drawable2.copyBounds(rect);
                rect.left += b9.left;
                rect.right -= b9.right;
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
        StaticLayout staticLayout = getTargetCheckedState() ? this.f8695a0 : this.f8697b0;
        if (staticLayout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.f8693W;
            TextPaint textPaint = this.f8692V;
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
            canvas.translate((width / 2) - (staticLayout.getWidth() / 2), ((i11 + i12) / 2) - (staticLayout.getHeight() / 2));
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
            CharSequence charSequence = isChecked() ? this.f8673B : this.f8675D;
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
    public final void onLayout(boolean z8, int i9, int i10, int i11, int i12) {
        int i13;
        int width;
        int i14;
        int i15;
        int i16;
        super.onLayout(z8, i9, i10, i11, i12);
        int i17 = 0;
        if (this.f8694a != null) {
            Drawable drawable = this.f8703f;
            Rect rect = this.f8705g0;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect b9 = AbstractC1125m0.b(this.f8694a);
            i13 = Math.max(0, b9.left - rect.left);
            i17 = Math.max(0, b9.right - rect.right);
        } else {
            i13 = 0;
        }
        boolean z9 = j1.f15300a;
        if (getLayoutDirection() == 1) {
            i14 = getPaddingLeft() + i13;
            width = ((this.f8685N + i14) - i13) - i17;
        } else {
            width = (getWidth() - getPaddingRight()) - i17;
            i14 = (width - this.f8685N) + i13 + i17;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int height = ((getHeight() + getPaddingTop()) - getPaddingBottom()) / 2;
            int i18 = this.f8686O;
            int i19 = height - (i18 / 2);
            i15 = i18 + i19;
            i16 = i19;
        } else if (gravity != 80) {
            i16 = getPaddingTop();
            i15 = this.f8686O + i16;
        } else {
            i15 = getHeight() - getPaddingBottom();
            i16 = i15 - this.f8686O;
        }
        this.f8687Q = i14;
        this.f8688R = i16;
        this.f8690T = i15;
        this.f8689S = width;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i9, int i10) {
        int i11;
        int i12;
        int i13 = 0;
        if (this.f8677F) {
            StaticLayout staticLayout = this.f8695a0;
            TextPaint textPaint = this.f8692V;
            if (staticLayout == null) {
                CharSequence charSequence = this.f8674C;
                this.f8695a0 = new StaticLayout(charSequence, textPaint, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
            if (this.f8697b0 == null) {
                CharSequence charSequence2 = this.f8676E;
                this.f8697b0 = new StaticLayout(charSequence2, textPaint, charSequence2 != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence2, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
        }
        Drawable drawable = this.f8694a;
        Rect rect = this.f8705g0;
        if (drawable != null) {
            drawable.getPadding(rect);
            i11 = (this.f8694a.getIntrinsicWidth() - rect.left) - rect.right;
            i12 = this.f8694a.getIntrinsicHeight();
        } else {
            i11 = 0;
            i12 = 0;
        }
        this.P = Math.max(this.f8677F ? (this.f8710x * 2) + Math.max(this.f8695a0.getWidth(), this.f8697b0.getWidth()) : 0, i11);
        Drawable drawable2 = this.f8703f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            i13 = this.f8703f.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int i14 = rect.left;
        int i15 = rect.right;
        Drawable drawable3 = this.f8694a;
        if (drawable3 != null) {
            Rect b9 = AbstractC1125m0.b(drawable3);
            i14 = Math.max(i14, b9.left);
            i15 = Math.max(i15, b9.right);
        }
        int max = this.f8691U ? Math.max(this.f8711y, (this.P * 2) + i14 + i15) : this.f8711y;
        int max2 = Math.max(i13, i12);
        this.f8685N = max;
        this.f8686O = max2;
        super.onMeasure(i9, i10);
        if (getMeasuredHeight() < max2) {
            setMeasuredDimension(getMeasuredWidthAndState(), max2);
        }
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f8673B : this.f8675D;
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
        boolean z8;
        VelocityTracker velocityTracker = this.f8682K;
        velocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int i9 = this.f8679H;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int i10 = this.f8678G;
                    if (i10 == 1) {
                        float x8 = motionEvent.getX();
                        float y8 = motionEvent.getY();
                        float f9 = i9;
                        if (Math.abs(x8 - this.f8680I) > f9 || Math.abs(y8 - this.f8681J) > f9) {
                            this.f8678G = 2;
                            getParent().requestDisallowInterceptTouchEvent(true);
                            this.f8680I = x8;
                            this.f8681J = y8;
                            return true;
                        }
                    } else if (i10 == 2) {
                        float x9 = motionEvent.getX();
                        int thumbScrollRange = getThumbScrollRange();
                        float f10 = x9 - this.f8680I;
                        float f11 = thumbScrollRange != 0 ? f10 / thumbScrollRange : f10 > 0.0f ? 1.0f : -1.0f;
                        boolean z9 = j1.f15300a;
                        if (getLayoutDirection() == 1) {
                            f11 = -f11;
                        }
                        float f12 = this.f8684M;
                        float f13 = f11 + f12;
                        float f14 = f13 >= 0.0f ? f13 > 1.0f ? 1.0f : f13 : 0.0f;
                        if (f14 != f12) {
                            this.f8680I = x9;
                            setThumbPosition(f14);
                        }
                        return true;
                    }
                }
            }
            if (this.f8678G == 2) {
                this.f8678G = 0;
                boolean z10 = motionEvent.getAction() == 1 && isEnabled();
                boolean isChecked = isChecked();
                if (z10) {
                    velocityTracker.computeCurrentVelocity(PipesIterator.DEFAULT_QUEUE_SIZE);
                    float xVelocity = velocityTracker.getXVelocity();
                    if (Math.abs(xVelocity) > this.f8683L) {
                        boolean z11 = j1.f15300a;
                        z8 = getLayoutDirection() != 1 ? xVelocity > 0.0f : xVelocity < 0.0f;
                    } else {
                        z8 = getTargetCheckedState();
                    }
                } else {
                    z8 = isChecked;
                }
                if (z8 != isChecked) {
                    playSoundEffect(0);
                }
                setChecked(z8);
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setAction(3);
                super.onTouchEvent(obtain);
                obtain.recycle();
                super.onTouchEvent(motionEvent);
                return true;
            }
            this.f8678G = 0;
            velocityTracker.clear();
        } else {
            float x10 = motionEvent.getX();
            float y9 = motionEvent.getY();
            if (isEnabled() && this.f8694a != null) {
                int thumbOffset = getThumbOffset();
                Drawable drawable = this.f8694a;
                Rect rect = this.f8705g0;
                drawable.getPadding(rect);
                int i11 = this.f8688R - i9;
                int i12 = (this.f8687Q + thumbOffset) - i9;
                int i13 = this.P + i12 + rect.left + rect.right + i9;
                int i14 = this.f8690T + i9;
                if (x10 > i12 && x10 < i13 && y9 > i11 && y9 < i14) {
                    this.f8678G = 1;
                    this.f8680I = x10;
                    this.f8681J = y9;
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z8) {
        super.setAllCaps(z8);
        getEmojiTextViewHelper().c(z8);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z8) {
        super.setChecked(z8);
        boolean isChecked = isChecked();
        if (isChecked) {
            if (Build.VERSION.SDK_INT >= 30) {
                Object obj = this.f8673B;
                if (obj == null) {
                    obj = getResources().getString(com.linn.datcel.R.string.abc_capital_on);
                }
                Object obj2 = obj;
                WeakHashMap weakHashMap = L.f6624a;
                new C0299y(com.linn.datcel.R.id.tag_state_description, CharSequence.class, 64, 30, 2).d(this, obj2);
            }
        } else if (Build.VERSION.SDK_INT >= 30) {
            Object obj3 = this.f8675D;
            if (obj3 == null) {
                obj3 = getResources().getString(com.linn.datcel.R.string.abc_capital_off);
            }
            Object obj4 = obj3;
            WeakHashMap weakHashMap2 = L.f6624a;
            new C0299y(com.linn.datcel.R.id.tag_state_description, CharSequence.class, 64, 30, 2).d(this, obj4);
        }
        if (getWindowToken() == null || !isLaidOut()) {
            ObjectAnimator objectAnimator = this.d0;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            setThumbPosition(isChecked ? 1.0f : 0.0f);
            return;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f8670h0, isChecked ? 1.0f : 0.0f);
        this.d0 = ofFloat;
        ofFloat.setDuration(250L);
        this.d0.setAutoCancel(true);
        this.d0.start();
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(e.K(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z8) {
        getEmojiTextViewHelper().d(z8);
        setTextOnInternal(this.f8673B);
        setTextOffInternal(this.f8675D);
        requestLayout();
    }

    public final void setEnforceSwitchWidth(boolean z8) {
        this.f8691U = z8;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setShowText(boolean z8) {
        if (this.f8677F != z8) {
            this.f8677F = z8;
            requestLayout();
            if (z8) {
                d();
            }
        }
    }

    public void setSplitTrack(boolean z8) {
        this.f8672A = z8;
        invalidate();
    }

    public void setSwitchMinWidth(int i9) {
        this.f8711y = i9;
        requestLayout();
    }

    public void setSwitchPadding(int i9) {
        this.f8712z = i9;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        TextPaint textPaint = this.f8692V;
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
        Object obj = this.f8675D;
        if (obj == null) {
            obj = getResources().getString(com.linn.datcel.R.string.abc_capital_off);
        }
        WeakHashMap weakHashMap = L.f6624a;
        new C0299y(com.linn.datcel.R.id.tag_state_description, CharSequence.class, 64, 30, 2).d(this, obj);
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (!isChecked() || Build.VERSION.SDK_INT < 30) {
            return;
        }
        Object obj = this.f8673B;
        if (obj == null) {
            obj = getResources().getString(com.linn.datcel.R.string.abc_capital_on);
        }
        WeakHashMap weakHashMap = L.f6624a;
        new C0299y(com.linn.datcel.R.id.tag_state_description, CharSequence.class, 64, 30, 2).d(this, obj);
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f8694a;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f8694a = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f9) {
        this.f8684M = f9;
        invalidate();
    }

    public void setThumbResource(int i9) {
        setThumbDrawable(AbstractC1404c.l(getContext(), i9));
    }

    public void setThumbTextPadding(int i9) {
        this.f8710x = i9;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f8696b = colorStateList;
        this.f8700d = true;
        a();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f8698c = mode;
        this.f8701e = true;
        a();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f8703f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f8703f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i9) {
        setTrackDrawable(AbstractC1404c.l(getContext(), i9));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f8706t = colorStateList;
        this.f8708v = true;
        b();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f8707u = mode;
        this.f8709w = true;
        b();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f8694a || drawable == this.f8703f;
    }
}
