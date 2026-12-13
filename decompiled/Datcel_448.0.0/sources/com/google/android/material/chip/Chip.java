package com.google.android.material.chip;

import D2.p;
import D3.c;
import O3.a;
import S.g;
import U.D;
import U.L;
import X3.b;
import X3.d;
import X3.e;
import X3.f;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.TextView;
import c4.AbstractC0530k;
import c4.C0528i;
import c4.InterfaceC0524e;
import com.google.android.material.chip.Chip;
import g4.AbstractC0755a;
import i4.k;
import i4.u;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.WeakHashMap;
import n4.AbstractC1008a;
import org.apache.tika.utils.StringUtils;
import org.apache.tika.utils.XMLReaderUtils;
import q.r;
import w0.AbstractC1404c;

/* loaded from: classes.dex */
public class Chip extends r implements e, u, Checkable {

    /* renamed from: J, reason: collision with root package name */
    public static final Rect f10340J = new Rect();

    /* renamed from: K, reason: collision with root package name */
    public static final int[] f10341K = {R.attr.state_selected};

    /* renamed from: L, reason: collision with root package name */
    public static final int[] f10342L = {R.attr.state_checkable};

    /* renamed from: A, reason: collision with root package name */
    public boolean f10343A;

    /* renamed from: B, reason: collision with root package name */
    public int f10344B;

    /* renamed from: C, reason: collision with root package name */
    public int f10345C;

    /* renamed from: D, reason: collision with root package name */
    public CharSequence f10346D;

    /* renamed from: E, reason: collision with root package name */
    public final d f10347E;

    /* renamed from: F, reason: collision with root package name */
    public boolean f10348F;

    /* renamed from: G, reason: collision with root package name */
    public final Rect f10349G;

    /* renamed from: H, reason: collision with root package name */
    public final RectF f10350H;

    /* renamed from: I, reason: collision with root package name */
    public final b f10351I;

    /* renamed from: e, reason: collision with root package name */
    public f f10352e;

    /* renamed from: f, reason: collision with root package name */
    public InsetDrawable f10353f;

    /* renamed from: t, reason: collision with root package name */
    public RippleDrawable f10354t;

    /* renamed from: u, reason: collision with root package name */
    public View.OnClickListener f10355u;

    /* renamed from: v, reason: collision with root package name */
    public CompoundButton.OnCheckedChangeListener f10356v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f10357w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f10358x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f10359y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f10360z;

    public Chip(Context context, AttributeSet attributeSet) {
        super(AbstractC1008a.a(context, attributeSet, com.linn.datcel.R.attr.chipStyle, com.linn.datcel.R.style.Widget_MaterialComponents_Chip_Action), attributeSet, com.linn.datcel.R.attr.chipStyle);
        int resourceId;
        int resourceId2;
        int resourceId3;
        this.f10349G = new Rect();
        this.f10350H = new RectF();
        this.f10351I = new b(this, 0);
        Context context2 = getContext();
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
                Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
                throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
                throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
                throw new UnsupportedOperationException("Chip does not support multi-line text");
            }
            if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
                Log.w("Chip", "Chip text must be vertically center and start aligned");
            }
        }
        f fVar = new f(context2, attributeSet);
        int[] iArr = a.f4989c;
        TypedArray f9 = AbstractC0530k.f(fVar.f7468r0, attributeSet, iArr, com.linn.datcel.R.attr.chipStyle, com.linn.datcel.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        fVar.f7443R0 = f9.hasValue(37);
        Context context3 = fVar.f7468r0;
        ColorStateList E8 = c.E(context3, f9, 24);
        if (fVar.f7429K != E8) {
            fVar.f7429K = E8;
            fVar.onStateChange(fVar.getState());
        }
        ColorStateList E9 = c.E(context3, f9, 11);
        if (fVar.f7431L != E9) {
            fVar.f7431L = E9;
            fVar.onStateChange(fVar.getState());
        }
        float dimension = f9.getDimension(19, 0.0f);
        if (fVar.f7433M != dimension) {
            fVar.f7433M = dimension;
            fVar.invalidateSelf();
            fVar.u();
        }
        if (f9.hasValue(12)) {
            fVar.A(f9.getDimension(12, 0.0f));
        }
        fVar.F(c.E(context3, f9, 22));
        fVar.G(f9.getDimension(23, 0.0f));
        fVar.P(c.E(context3, f9, 36));
        CharSequence text = f9.getText(5);
        text = text == null ? StringUtils.EMPTY : text;
        if (!TextUtils.equals(fVar.f7442R, text)) {
            fVar.f7442R = text;
            fVar.f7474x0.f9825d = true;
            fVar.invalidateSelf();
            fVar.u();
        }
        f4.d dVar = (!f9.hasValue(0) || (resourceId3 = f9.getResourceId(0, 0)) == 0) ? null : new f4.d(context3, resourceId3);
        dVar.f11987k = f9.getDimension(1, dVar.f11987k);
        fVar.Q(dVar);
        int i9 = f9.getInt(3, 0);
        if (i9 == 1) {
            fVar.f7438O0 = TextUtils.TruncateAt.START;
        } else if (i9 == 2) {
            fVar.f7438O0 = TextUtils.TruncateAt.MIDDLE;
        } else if (i9 == 3) {
            fVar.f7438O0 = TextUtils.TruncateAt.END;
        }
        fVar.E(f9.getBoolean(18, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            fVar.E(f9.getBoolean(15, false));
        }
        fVar.B(c.I(context3, f9, 14));
        if (f9.hasValue(17)) {
            fVar.D(c.E(context3, f9, 17));
        }
        fVar.C(f9.getDimension(16, -1.0f));
        fVar.M(f9.getBoolean(31, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            fVar.M(f9.getBoolean(26, false));
        }
        fVar.H(c.I(context3, f9, 25));
        fVar.L(c.E(context3, f9, 30));
        fVar.J(f9.getDimension(28, 0.0f));
        fVar.w(f9.getBoolean(6, false));
        fVar.z(f9.getBoolean(10, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            fVar.z(f9.getBoolean(8, false));
        }
        fVar.x(c.I(context3, f9, 7));
        if (f9.hasValue(9)) {
            fVar.y(c.E(context3, f9, 9));
        }
        fVar.f7458h0 = (!f9.hasValue(39) || (resourceId2 = f9.getResourceId(39, 0)) == 0) ? null : P3.b.a(context3, resourceId2);
        fVar.f7459i0 = (!f9.hasValue(33) || (resourceId = f9.getResourceId(33, 0)) == 0) ? null : P3.b.a(context3, resourceId);
        float dimension2 = f9.getDimension(21, 0.0f);
        if (fVar.f7460j0 != dimension2) {
            fVar.f7460j0 = dimension2;
            fVar.invalidateSelf();
            fVar.u();
        }
        fVar.O(f9.getDimension(35, 0.0f));
        fVar.N(f9.getDimension(34, 0.0f));
        float dimension3 = f9.getDimension(41, 0.0f);
        if (fVar.f7463m0 != dimension3) {
            fVar.f7463m0 = dimension3;
            fVar.invalidateSelf();
            fVar.u();
        }
        float dimension4 = f9.getDimension(40, 0.0f);
        if (fVar.f7464n0 != dimension4) {
            fVar.f7464n0 = dimension4;
            fVar.invalidateSelf();
            fVar.u();
        }
        fVar.K(f9.getDimension(29, 0.0f));
        fVar.I(f9.getDimension(27, 0.0f));
        float dimension5 = f9.getDimension(13, 0.0f);
        if (fVar.f7467q0 != dimension5) {
            fVar.f7467q0 = dimension5;
            fVar.invalidateSelf();
            fVar.u();
        }
        fVar.f7441Q0 = f9.getDimensionPixelSize(4, com.google.android.gms.common.api.f.API_PRIORITY_OTHER);
        f9.recycle();
        AbstractC0530k.a(context2, attributeSet, com.linn.datcel.R.attr.chipStyle, com.linn.datcel.R.style.Widget_MaterialComponents_Chip_Action);
        AbstractC0530k.b(context2, attributeSet, iArr, com.linn.datcel.R.attr.chipStyle, com.linn.datcel.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, com.linn.datcel.R.attr.chipStyle, com.linn.datcel.R.style.Widget_MaterialComponents_Chip_Action);
        this.f10343A = obtainStyledAttributes.getBoolean(32, false);
        this.f10345C = (int) Math.ceil(obtainStyledAttributes.getDimension(20, (float) Math.ceil(TypedValue.applyDimension(1, 48, getContext().getResources().getDisplayMetrics()))));
        obtainStyledAttributes.recycle();
        setChipDrawable(fVar);
        fVar.i(D.e(this));
        AbstractC0530k.a(context2, attributeSet, com.linn.datcel.R.attr.chipStyle, com.linn.datcel.R.style.Widget_MaterialComponents_Chip_Action);
        AbstractC0530k.b(context2, attributeSet, iArr, com.linn.datcel.R.attr.chipStyle, com.linn.datcel.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray obtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, iArr, com.linn.datcel.R.attr.chipStyle, com.linn.datcel.R.style.Widget_MaterialComponents_Chip_Action);
        boolean hasValue = obtainStyledAttributes2.hasValue(37);
        obtainStyledAttributes2.recycle();
        this.f10347E = new d(this, this);
        d();
        if (!hasValue) {
            setOutlineProvider(new X3.c(this));
        }
        setChecked(this.f10357w);
        setText(fVar.f7442R);
        setEllipsize(fVar.f7438O0);
        g();
        if (!this.f10352e.f7439P0) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        f();
        if (this.f10343A) {
            setMinHeight(this.f10345C);
        }
        this.f10344B = getLayoutDirection();
        super.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: X3.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z8) {
                CompoundButton.OnCheckedChangeListener onCheckedChangeListener = Chip.this.f10356v;
                if (onCheckedChangeListener != null) {
                    onCheckedChangeListener.onCheckedChanged(compoundButton, z8);
                }
            }
        });
    }

    private RectF getCloseIconTouchBounds() {
        RectF rectF = this.f10350H;
        rectF.setEmpty();
        if (c() && this.f10355u != null) {
            f fVar = this.f10352e;
            Rect bounds = fVar.getBounds();
            rectF.setEmpty();
            if (fVar.T()) {
                float f9 = fVar.f7467q0 + fVar.f7466p0 + fVar.f7453b0 + fVar.f7465o0 + fVar.f7464n0;
                if (fVar.getLayoutDirection() == 0) {
                    float f10 = bounds.right;
                    rectF.right = f10;
                    rectF.left = f10 - f9;
                } else {
                    float f11 = bounds.left;
                    rectF.left = f11;
                    rectF.right = f11 + f9;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
        }
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        int i9 = (int) closeIconTouchBounds.left;
        int i10 = (int) closeIconTouchBounds.top;
        int i11 = (int) closeIconTouchBounds.right;
        int i12 = (int) closeIconTouchBounds.bottom;
        Rect rect = this.f10349G;
        rect.set(i9, i10, i11, i12);
        return rect;
    }

    private f4.d getTextAppearance() {
        f fVar = this.f10352e;
        if (fVar != null) {
            return fVar.f7474x0.f9827f;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z8) {
        if (this.f10359y != z8) {
            this.f10359y = z8;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z8) {
        if (this.f10358x != z8) {
            this.f10358x = z8;
            refreshDrawableState();
        }
    }

    public final void b(int i9) {
        this.f10345C = i9;
        if (!this.f10343A) {
            InsetDrawable insetDrawable = this.f10353f;
            if (insetDrawable == null) {
                int[] iArr = AbstractC0755a.f12125a;
                e();
                return;
            } else {
                if (insetDrawable != null) {
                    this.f10353f = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    int[] iArr2 = AbstractC0755a.f12125a;
                    e();
                    return;
                }
                return;
            }
        }
        int max = Math.max(0, i9 - ((int) this.f10352e.f7433M));
        int max2 = Math.max(0, i9 - this.f10352e.getIntrinsicWidth());
        if (max2 <= 0 && max <= 0) {
            InsetDrawable insetDrawable2 = this.f10353f;
            if (insetDrawable2 == null) {
                int[] iArr3 = AbstractC0755a.f12125a;
                e();
                return;
            } else {
                if (insetDrawable2 != null) {
                    this.f10353f = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    int[] iArr4 = AbstractC0755a.f12125a;
                    e();
                    return;
                }
                return;
            }
        }
        int i10 = max2 > 0 ? max2 / 2 : 0;
        int i11 = max > 0 ? max / 2 : 0;
        if (this.f10353f != null) {
            Rect rect = new Rect();
            this.f10353f.getPadding(rect);
            if (rect.top == i11 && rect.bottom == i11 && rect.left == i10 && rect.right == i10) {
                int[] iArr5 = AbstractC0755a.f12125a;
                e();
                return;
            }
        }
        if (getMinHeight() != i9) {
            setMinHeight(i9);
        }
        if (getMinWidth() != i9) {
            setMinWidth(i9);
        }
        this.f10353f = new InsetDrawable((Drawable) this.f10352e, i10, i11, i10, i11);
        int[] iArr6 = AbstractC0755a.f12125a;
        e();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0011 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c() {
        f fVar = this.f10352e;
        if (fVar == null) {
            return false;
        }
        Object obj = fVar.f7450Y;
        if (obj != null) {
            if (obj instanceof M.d) {
            }
            return obj == null;
        }
        obj = null;
        if (obj == null) {
        }
    }

    public final void d() {
        f fVar;
        if (!c() || (fVar = this.f10352e) == null || !fVar.f7449X || this.f10355u == null) {
            L.m(this, null);
            this.f10348F = false;
        } else {
            L.m(this, this.f10347E);
            this.f10348F = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0069, code lost:
    
        if (r1 != Integer.MIN_VALUE) goto L38;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int i9;
        if (!this.f10348F) {
            return super.dispatchHoverEvent(motionEvent);
        }
        d dVar = this.f10347E;
        AccessibilityManager accessibilityManager = dVar.f9311h;
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action == 7 || action == 9) {
                float x8 = motionEvent.getX();
                float y8 = motionEvent.getY();
                Chip chip = dVar.f7416q;
                int i10 = (chip.c() && chip.getCloseIconTouchBounds().contains(x8, y8)) ? 1 : 0;
                int i11 = dVar.m;
                if (i11 != i10) {
                    dVar.m = i10;
                    dVar.q(i10, 128);
                    dVar.q(i11, 256);
                }
            } else if (action == 10 && (i9 = dVar.m) != Integer.MIN_VALUE) {
                if (i9 != Integer.MIN_VALUE) {
                    dVar.m = Integer.MIN_VALUE;
                    dVar.q(i9, 256);
                    return true;
                }
            }
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f10348F) {
            return super.dispatchKeyEvent(keyEvent);
        }
        d dVar = this.f10347E;
        dVar.getClass();
        boolean z8 = false;
        int i9 = 0;
        z8 = false;
        z8 = false;
        z8 = false;
        z8 = false;
        z8 = false;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                int i10 = 66;
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                if (keyCode == 19) {
                                    i10 = 33;
                                } else if (keyCode == 21) {
                                    i10 = 17;
                                } else if (keyCode != 22) {
                                    i10 = 130;
                                }
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z9 = false;
                                while (i9 < repeatCount && dVar.m(i10, null)) {
                                    i9++;
                                    z9 = true;
                                }
                                z8 = z9;
                                break;
                            }
                            break;
                    }
                }
                if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                    int i11 = dVar.l;
                    if (i11 != Integer.MIN_VALUE) {
                        Chip chip = dVar.f7416q;
                        if (i11 == 0) {
                            chip.performClick();
                        } else if (i11 == 1) {
                            chip.playSoundEffect(0);
                            View.OnClickListener onClickListener = chip.f10355u;
                            if (onClickListener != null) {
                                onClickListener.onClick(chip);
                            }
                            if (chip.f10348F) {
                                chip.f10347E.q(1, 1);
                            }
                        }
                    }
                    z8 = true;
                }
            } else if (keyEvent.hasNoModifiers()) {
                z8 = dVar.m(2, null);
            } else if (keyEvent.hasModifiers(1)) {
                z8 = dVar.m(1, null);
            }
        }
        if (!z8 || dVar.l == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // q.r, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        int i9;
        super.drawableStateChanged();
        f fVar = this.f10352e;
        boolean z8 = false;
        if (fVar != null && f.t(fVar.f7450Y)) {
            f fVar2 = this.f10352e;
            ?? isEnabled = isEnabled();
            int i10 = isEnabled;
            if (this.f10360z) {
                i10 = isEnabled + 1;
            }
            int i11 = i10;
            if (this.f10359y) {
                i11 = i10 + 1;
            }
            int i12 = i11;
            if (this.f10358x) {
                i12 = i11 + 1;
            }
            int i13 = i12;
            if (isChecked()) {
                i13 = i12 + 1;
            }
            int[] iArr = new int[i13];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i9 = 1;
            } else {
                i9 = 0;
            }
            if (this.f10360z) {
                iArr[i9] = 16842908;
                i9++;
            }
            if (this.f10359y) {
                iArr[i9] = 16843623;
                i9++;
            }
            if (this.f10358x) {
                iArr[i9] = 16842919;
                i9++;
            }
            if (isChecked()) {
                iArr[i9] = 16842913;
            }
            if (!Arrays.equals(fVar2.f7432L0, iArr)) {
                fVar2.f7432L0 = iArr;
                if (fVar2.T()) {
                    z8 = fVar2.v(fVar2.getState(), iArr);
                }
            }
        }
        if (z8) {
            invalidate();
        }
    }

    public final void e() {
        this.f10354t = new RippleDrawable(AbstractC0755a.a(this.f10352e.f7440Q), getBackgroundDrawable(), null);
        this.f10352e.getClass();
        RippleDrawable rippleDrawable = this.f10354t;
        WeakHashMap weakHashMap = L.f6624a;
        setBackground(rippleDrawable);
        f();
    }

    public final void f() {
        f fVar;
        if (TextUtils.isEmpty(getText()) || (fVar = this.f10352e) == null) {
            return;
        }
        int q4 = (int) (fVar.q() + fVar.f7467q0 + fVar.f7464n0);
        f fVar2 = this.f10352e;
        int p9 = (int) (fVar2.p() + fVar2.f7460j0 + fVar2.f7463m0);
        if (this.f10353f != null) {
            Rect rect = new Rect();
            this.f10353f.getPadding(rect);
            p9 += rect.left;
            q4 += rect.right;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        WeakHashMap weakHashMap = L.f6624a;
        setPaddingRelative(p9, paddingTop, q4, paddingBottom);
    }

    public final void g() {
        TextPaint paint = getPaint();
        f fVar = this.f10352e;
        if (fVar != null) {
            paint.drawableState = fVar.getState();
        }
        f4.d textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.e(getContext(), paint, this.f10351I);
        }
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.f10346D)) {
            return this.f10346D;
        }
        f fVar = this.f10352e;
        if (!(fVar != null && fVar.d0)) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        getParent();
        return "android.widget.Button";
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f10353f;
        return insetDrawable == null ? this.f10352e : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        f fVar = this.f10352e;
        if (fVar != null) {
            return fVar.f7456f0;
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        f fVar = this.f10352e;
        if (fVar != null) {
            return fVar.f7457g0;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        f fVar = this.f10352e;
        if (fVar != null) {
            return fVar.f7431L;
        }
        return null;
    }

    public float getChipCornerRadius() {
        f fVar = this.f10352e;
        if (fVar != null) {
            return Math.max(0.0f, fVar.r());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f10352e;
    }

    public float getChipEndPadding() {
        f fVar = this.f10352e;
        if (fVar != null) {
            return fVar.f7467q0;
        }
        return 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable getChipIcon() {
        Drawable drawable;
        f fVar = this.f10352e;
        if (fVar == null || (drawable = fVar.f7445T) == 0) {
            return null;
        }
        if (!(drawable instanceof M.d)) {
            return drawable;
        }
        return null;
    }

    public float getChipIconSize() {
        f fVar = this.f10352e;
        if (fVar != null) {
            return fVar.f7447V;
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        f fVar = this.f10352e;
        if (fVar != null) {
            return fVar.f7446U;
        }
        return null;
    }

    public float getChipMinHeight() {
        f fVar = this.f10352e;
        if (fVar != null) {
            return fVar.f7433M;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        f fVar = this.f10352e;
        if (fVar != null) {
            return fVar.f7460j0;
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        f fVar = this.f10352e;
        if (fVar != null) {
            return fVar.f7437O;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        f fVar = this.f10352e;
        if (fVar != null) {
            return fVar.P;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable getCloseIcon() {
        Drawable drawable;
        f fVar = this.f10352e;
        if (fVar == null || (drawable = fVar.f7450Y) == 0) {
            return null;
        }
        if (!(drawable instanceof M.d)) {
            return drawable;
        }
        return null;
    }

    public CharSequence getCloseIconContentDescription() {
        f fVar = this.f10352e;
        if (fVar != null) {
            return fVar.f7454c0;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        f fVar = this.f10352e;
        if (fVar != null) {
            return fVar.f7466p0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        f fVar = this.f10352e;
        if (fVar != null) {
            return fVar.f7453b0;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        f fVar = this.f10352e;
        if (fVar != null) {
            return fVar.f7465o0;
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        f fVar = this.f10352e;
        if (fVar != null) {
            return fVar.f7452a0;
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        f fVar = this.f10352e;
        if (fVar != null) {
            return fVar.f7438O0;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void getFocusedRect(Rect rect) {
        if (this.f10348F) {
            d dVar = this.f10347E;
            if (dVar.l == 1 || dVar.f9314k == 1) {
                rect.set(getCloseIconTouchBoundsInt());
                return;
            }
        }
        super.getFocusedRect(rect);
    }

    public P3.b getHideMotionSpec() {
        f fVar = this.f10352e;
        if (fVar != null) {
            return fVar.f7459i0;
        }
        return null;
    }

    public float getIconEndPadding() {
        f fVar = this.f10352e;
        if (fVar != null) {
            return fVar.f7462l0;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        f fVar = this.f10352e;
        if (fVar != null) {
            return fVar.f7461k0;
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        f fVar = this.f10352e;
        if (fVar != null) {
            return fVar.f7440Q;
        }
        return null;
    }

    public k getShapeAppearanceModel() {
        return this.f10352e.f12493a.f12469a;
    }

    public P3.b getShowMotionSpec() {
        f fVar = this.f10352e;
        if (fVar != null) {
            return fVar.f7458h0;
        }
        return null;
    }

    public float getTextEndPadding() {
        f fVar = this.f10352e;
        if (fVar != null) {
            return fVar.f7464n0;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        f fVar = this.f10352e;
        if (fVar != null) {
            return fVar.f7463m0;
        }
        return 0.0f;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        D2.e.F(this, this.f10352e);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i9) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i9 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f10341K);
        }
        f fVar = this.f10352e;
        if (fVar != null && fVar.d0) {
            View.mergeDrawableStates(onCreateDrawableState, f10342L);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z8, int i9, Rect rect) {
        super.onFocusChanged(z8, i9, rect);
        if (this.f10348F) {
            d dVar = this.f10347E;
            int i10 = dVar.l;
            if (i10 != Integer.MIN_VALUE) {
                dVar.j(i10);
            }
            if (z8) {
                dVar.m(i9, rect);
            }
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        f fVar = this.f10352e;
        accessibilityNodeInfo.setCheckable(fVar != null && fVar.d0);
        accessibilityNodeInfo.setClickable(isClickable());
        getParent();
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i9) {
        return (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) ? PointerIcon.getSystemIcon(getContext(), 1002) : super.onResolvePointerIcon(motionEvent, i9);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRtlPropertiesChanged(int i9) {
        super.onRtlPropertiesChanged(i9);
        if (this.f10344B != i9) {
            this.f10344B = i9;
            f();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001e, code lost:
    
        if (r0 != 3) goto L28;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z8;
        int actionMasked = motionEvent.getActionMasked();
        boolean contains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (this.f10358x) {
                        if (!contains) {
                            setCloseIconPressed(false);
                        }
                        z8 = true;
                    }
                }
                z8 = false;
            } else if (this.f10358x) {
                playSoundEffect(0);
                View.OnClickListener onClickListener = this.f10355u;
                if (onClickListener != null) {
                    onClickListener.onClick(this);
                }
                if (this.f10348F) {
                    this.f10347E.q(1, 1);
                }
                z8 = true;
                setCloseIconPressed(false);
            }
            z8 = false;
            setCloseIconPressed(false);
        } else {
            if (contains) {
                setCloseIconPressed(true);
                z8 = true;
            }
            z8 = false;
        }
        return z8 || super.onTouchEvent(motionEvent);
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.f10346D = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f10354t) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i9) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // q.r, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f10354t) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // q.r, android.view.View
    public void setBackgroundResource(int i9) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z8) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.w(z8);
        }
    }

    public void setCheckableResource(int i9) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.w(fVar.f7468r0.getResources().getBoolean(i9));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z8) {
        f fVar = this.f10352e;
        if (fVar == null) {
            this.f10357w = z8;
        } else if (fVar.d0) {
            super.setChecked(z8);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.x(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z8) {
        setCheckedIconVisible(z8);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i9) {
        setCheckedIconVisible(i9);
    }

    public void setCheckedIconResource(int i9) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.x(AbstractC1404c.l(fVar.f7468r0, i9));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.y(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i9) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.y(J.d.c(fVar.f7468r0, i9));
        }
    }

    public void setCheckedIconVisible(int i9) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.z(fVar.f7468r0.getResources().getBoolean(i9));
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        f fVar = this.f10352e;
        if (fVar == null || fVar.f7431L == colorStateList) {
            return;
        }
        fVar.f7431L = colorStateList;
        fVar.onStateChange(fVar.getState());
    }

    public void setChipBackgroundColorResource(int i9) {
        ColorStateList c3;
        f fVar = this.f10352e;
        if (fVar == null || fVar.f7431L == (c3 = J.d.c(fVar.f7468r0, i9))) {
            return;
        }
        fVar.f7431L = c3;
        fVar.onStateChange(fVar.getState());
    }

    @Deprecated
    public void setChipCornerRadius(float f9) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.A(f9);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i9) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.A(fVar.f7468r0.getResources().getDimension(i9));
        }
    }

    public void setChipDrawable(f fVar) {
        f fVar2 = this.f10352e;
        if (fVar2 != fVar) {
            if (fVar2 != null) {
                fVar2.f7436N0 = new WeakReference(null);
            }
            this.f10352e = fVar;
            fVar.f7439P0 = false;
            fVar.f7436N0 = new WeakReference(this);
            b(this.f10345C);
        }
    }

    public void setChipEndPadding(float f9) {
        f fVar = this.f10352e;
        if (fVar == null || fVar.f7467q0 == f9) {
            return;
        }
        fVar.f7467q0 = f9;
        fVar.invalidateSelf();
        fVar.u();
    }

    public void setChipEndPaddingResource(int i9) {
        f fVar = this.f10352e;
        if (fVar != null) {
            float dimension = fVar.f7468r0.getResources().getDimension(i9);
            if (fVar.f7467q0 != dimension) {
                fVar.f7467q0 = dimension;
                fVar.invalidateSelf();
                fVar.u();
            }
        }
    }

    public void setChipIcon(Drawable drawable) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.B(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z8) {
        setChipIconVisible(z8);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i9) {
        setChipIconVisible(i9);
    }

    public void setChipIconResource(int i9) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.B(AbstractC1404c.l(fVar.f7468r0, i9));
        }
    }

    public void setChipIconSize(float f9) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.C(f9);
        }
    }

    public void setChipIconSizeResource(int i9) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.C(fVar.f7468r0.getResources().getDimension(i9));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.D(colorStateList);
        }
    }

    public void setChipIconTintResource(int i9) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.D(J.d.c(fVar.f7468r0, i9));
        }
    }

    public void setChipIconVisible(int i9) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.E(fVar.f7468r0.getResources().getBoolean(i9));
        }
    }

    public void setChipMinHeight(float f9) {
        f fVar = this.f10352e;
        if (fVar == null || fVar.f7433M == f9) {
            return;
        }
        fVar.f7433M = f9;
        fVar.invalidateSelf();
        fVar.u();
    }

    public void setChipMinHeightResource(int i9) {
        f fVar = this.f10352e;
        if (fVar != null) {
            float dimension = fVar.f7468r0.getResources().getDimension(i9);
            if (fVar.f7433M != dimension) {
                fVar.f7433M = dimension;
                fVar.invalidateSelf();
                fVar.u();
            }
        }
    }

    public void setChipStartPadding(float f9) {
        f fVar = this.f10352e;
        if (fVar == null || fVar.f7460j0 == f9) {
            return;
        }
        fVar.f7460j0 = f9;
        fVar.invalidateSelf();
        fVar.u();
    }

    public void setChipStartPaddingResource(int i9) {
        f fVar = this.f10352e;
        if (fVar != null) {
            float dimension = fVar.f7468r0.getResources().getDimension(i9);
            if (fVar.f7460j0 != dimension) {
                fVar.f7460j0 = dimension;
                fVar.invalidateSelf();
                fVar.u();
            }
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.F(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i9) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.F(J.d.c(fVar.f7468r0, i9));
        }
    }

    public void setChipStrokeWidth(float f9) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.G(f9);
        }
    }

    public void setChipStrokeWidthResource(int i9) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.G(fVar.f7468r0.getResources().getDimension(i9));
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i9) {
        setText(getResources().getString(i9));
    }

    public void setCloseIcon(Drawable drawable) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.H(drawable);
        }
        d();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        f fVar = this.f10352e;
        if (fVar == null || fVar.f7454c0 == charSequence) {
            return;
        }
        S.b c3 = S.b.c();
        c3.getClass();
        p pVar = g.f5868a;
        fVar.f7454c0 = c3.d(charSequence);
        fVar.invalidateSelf();
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z8) {
        setCloseIconVisible(z8);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i9) {
        setCloseIconVisible(i9);
    }

    public void setCloseIconEndPadding(float f9) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.I(f9);
        }
    }

    public void setCloseIconEndPaddingResource(int i9) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.I(fVar.f7468r0.getResources().getDimension(i9));
        }
    }

    public void setCloseIconResource(int i9) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.H(AbstractC1404c.l(fVar.f7468r0, i9));
        }
        d();
    }

    public void setCloseIconSize(float f9) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.J(f9);
        }
    }

    public void setCloseIconSizeResource(int i9) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.J(fVar.f7468r0.getResources().getDimension(i9));
        }
    }

    public void setCloseIconStartPadding(float f9) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.K(f9);
        }
    }

    public void setCloseIconStartPaddingResource(int i9) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.K(fVar.f7468r0.getResources().getDimension(i9));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.L(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i9) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.L(J.d.c(fVar.f7468r0, i9));
        }
    }

    public void setCloseIconVisible(int i9) {
        setCloseIconVisible(getResources().getBoolean(i9));
    }

    @Override // q.r, android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // q.r, android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i9, int i10, int i11, int i12) {
        if (i9 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i11 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i9, i10, i11, i12);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i9, int i10, int i11, int i12) {
        if (i9 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i11 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i9, i10, i11, i12);
    }

    @Override // android.view.View
    public void setElevation(float f9) {
        super.setElevation(f9);
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.i(f9);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f10352e == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.f7438O0 = truncateAt;
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z8) {
        this.f10343A = z8;
        b(this.f10345C);
    }

    @Override // android.widget.TextView
    public void setGravity(int i9) {
        if (i9 != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i9);
        }
    }

    public void setHideMotionSpec(P3.b bVar) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.f7459i0 = bVar;
        }
    }

    public void setHideMotionSpecResource(int i9) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.f7459i0 = P3.b.a(fVar.f7468r0, i9);
        }
    }

    public void setIconEndPadding(float f9) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.N(f9);
        }
    }

    public void setIconEndPaddingResource(int i9) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.N(fVar.f7468r0.getResources().getDimension(i9));
        }
    }

    public void setIconStartPadding(float f9) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.O(f9);
        }
    }

    public void setIconStartPaddingResource(int i9) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.O(fVar.f7468r0.getResources().getDimension(i9));
        }
    }

    @Override // android.view.View
    public void setLayoutDirection(int i9) {
        if (this.f10352e == null) {
            return;
        }
        super.setLayoutDirection(i9);
    }

    @Override // android.widget.TextView
    public void setLines(int i9) {
        if (i9 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i9);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i9) {
        if (i9 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i9);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i9) {
        super.setMaxWidth(i9);
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.f7441Q0 = i9;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i9) {
        if (i9 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i9);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f10356v = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f10355u = onClickListener;
        d();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.P(colorStateList);
        }
        this.f10352e.getClass();
        e();
    }

    public void setRippleColorResource(int i9) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.P(J.d.c(fVar.f7468r0, i9));
            this.f10352e.getClass();
            e();
        }
    }

    @Override // i4.u
    public void setShapeAppearanceModel(k kVar) {
        this.f10352e.setShapeAppearanceModel(kVar);
    }

    public void setShowMotionSpec(P3.b bVar) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.f7458h0 = bVar;
        }
    }

    public void setShowMotionSpecResource(int i9) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.f7458h0 = P3.b.a(fVar.f7468r0, i9);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z8) {
        if (!z8) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z8);
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        f fVar = this.f10352e;
        if (fVar == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = StringUtils.EMPTY;
        }
        super.setText(fVar.f7439P0 ? null : charSequence, bufferType);
        f fVar2 = this.f10352e;
        if (fVar2 == null || TextUtils.equals(fVar2.f7442R, charSequence)) {
            return;
        }
        fVar2.f7442R = charSequence;
        fVar2.f7474x0.f9825d = true;
        fVar2.invalidateSelf();
        fVar2.u();
    }

    public void setTextAppearance(f4.d dVar) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.Q(dVar);
        }
        g();
    }

    public void setTextAppearanceResource(int i9) {
        setTextAppearance(getContext(), i9);
    }

    public void setTextEndPadding(float f9) {
        f fVar = this.f10352e;
        if (fVar == null || fVar.f7464n0 == f9) {
            return;
        }
        fVar.f7464n0 = f9;
        fVar.invalidateSelf();
        fVar.u();
    }

    public void setTextEndPaddingResource(int i9) {
        f fVar = this.f10352e;
        if (fVar != null) {
            float dimension = fVar.f7468r0.getResources().getDimension(i9);
            if (fVar.f7464n0 != dimension) {
                fVar.f7464n0 = dimension;
                fVar.invalidateSelf();
                fVar.u();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i9, float f9) {
        super.setTextSize(i9, f9);
        f fVar = this.f10352e;
        if (fVar != null) {
            float applyDimension = TypedValue.applyDimension(i9, f9, getResources().getDisplayMetrics());
            C0528i c0528i = fVar.f7474x0;
            f4.d dVar = c0528i.f9827f;
            if (dVar != null) {
                dVar.f11987k = applyDimension;
                c0528i.f9822a.setTextSize(applyDimension);
                fVar.u();
                fVar.invalidateSelf();
            }
        }
        g();
    }

    public void setTextStartPadding(float f9) {
        f fVar = this.f10352e;
        if (fVar == null || fVar.f7463m0 == f9) {
            return;
        }
        fVar.f7463m0 = f9;
        fVar.invalidateSelf();
        fVar.u();
    }

    public void setTextStartPaddingResource(int i9) {
        f fVar = this.f10352e;
        if (fVar != null) {
            float dimension = fVar.f7468r0.getResources().getDimension(i9);
            if (fVar.f7463m0 != dimension) {
                fVar.f7463m0 = dimension;
                fVar.invalidateSelf();
                fVar.u();
            }
        }
    }

    public void setCloseIconVisible(boolean z8) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.M(z8);
        }
        d();
    }

    public void setCheckedIconVisible(boolean z8) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.z(z8);
        }
    }

    public void setChipIconVisible(boolean z8) {
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.E(z8);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i9) {
        super.setTextAppearance(context, i9);
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.Q(new f4.d(fVar.f7468r0, i9));
        }
        g();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i9) {
        super.setTextAppearance(i9);
        f fVar = this.f10352e;
        if (fVar != null) {
            fVar.Q(new f4.d(fVar.f7468r0, i9));
        }
        g();
    }

    public void setInternalOnCheckedChangeListener(InterfaceC0524e interfaceC0524e) {
    }
}
