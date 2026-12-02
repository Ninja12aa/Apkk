package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.AnimatorRes;
import androidx.annotation.BoolRes;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.appcompat.widget.f;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.p;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipDrawable;
import com.google.android.material.internal.MaterialCheckable;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.internal.m;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.Shapeable;
import e3.e;
import java.util.List;
import t2.i;
import t2.j;
import t2.k;
import u2.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class Chip extends f implements ChipDrawable.Delegate, Shapeable, MaterialCheckable<Chip> {
    private static final int A = j.f14873m;
    private static final Rect B = new Rect();
    private static final int[] C = {R.attr.state_selected};
    private static final int[] D = {R.attr.state_checkable};

    /* renamed from: h, reason: collision with root package name */
    private ChipDrawable f9287h;

    /* renamed from: i, reason: collision with root package name */
    private InsetDrawable f9288i;

    /* renamed from: j, reason: collision with root package name */
    private RippleDrawable f9289j;

    /* renamed from: k, reason: collision with root package name */
    private View.OnClickListener f9290k;

    /* renamed from: l, reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f9291l;

    /* renamed from: m, reason: collision with root package name */
    private MaterialCheckable.OnCheckedChangeListener f9292m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f9293n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f9294o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f9295p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f9296q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f9297r;

    /* renamed from: s, reason: collision with root package name */
    private int f9298s;

    /* renamed from: t, reason: collision with root package name */
    private int f9299t;

    /* renamed from: u, reason: collision with root package name */
    private CharSequence f9300u;

    /* renamed from: v, reason: collision with root package name */
    private final c f9301v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f9302w;

    /* renamed from: x, reason: collision with root package name */
    private final Rect f9303x;

    /* renamed from: y, reason: collision with root package name */
    private final RectF f9304y;

    /* renamed from: z, reason: collision with root package name */
    private final e f9305z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b extends ViewOutlineProvider {
        b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (Chip.this.f9287h != null) {
                Chip.this.f9287h.getOutline(outline);
            } else {
                outline.setAlpha(0.0f);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class c extends androidx.customview.widget.a {
        c(Chip chip) {
            super(chip);
        }

        @Override // androidx.customview.widget.a
        protected int B(float f6, float f7) {
            if (Chip.this.n() && Chip.this.getCloseIconTouchBounds().contains(f6, f7)) {
                return 1;
            }
            return 0;
        }

        @Override // androidx.customview.widget.a
        protected void C(List list) {
            list.add(0);
            if (Chip.this.n() && Chip.this.s() && Chip.this.f9290k != null) {
                list.add(1);
            }
        }

        @Override // androidx.customview.widget.a
        protected boolean J(int i6, int i7, Bundle bundle) {
            if (i7 == 16) {
                if (i6 == 0) {
                    return Chip.this.performClick();
                }
                if (i6 == 1) {
                    return Chip.this.t();
                }
                return false;
            }
            return false;
        }

        @Override // androidx.customview.widget.a
        protected void M(p pVar) {
            pVar.Z(Chip.this.r());
            pVar.c0(Chip.this.isClickable());
            pVar.b0(Chip.this.getAccessibilityClassName());
            pVar.z0(Chip.this.getText());
        }

        @Override // androidx.customview.widget.a
        protected void N(int i6, p pVar) {
            CharSequence charSequence = "";
            if (i6 == 1) {
                CharSequence closeIconContentDescription = Chip.this.getCloseIconContentDescription();
                if (closeIconContentDescription != null) {
                    pVar.f0(closeIconContentDescription);
                } else {
                    CharSequence text = Chip.this.getText();
                    Context context = Chip.this.getContext();
                    int i7 = i.f14845k;
                    if (!TextUtils.isEmpty(text)) {
                        charSequence = text;
                    }
                    pVar.f0(context.getString(i7, charSequence).trim());
                }
                pVar.X(Chip.this.getCloseIconTouchBoundsInt());
                pVar.b(p.a.f2994i);
                pVar.g0(Chip.this.isEnabled());
                return;
            }
            pVar.f0("");
            pVar.X(Chip.B);
        }

        @Override // androidx.customview.widget.a
        protected void O(int i6, boolean z6) {
            if (i6 == 1) {
                Chip.this.f9296q = z6;
                Chip.this.refreshDrawableState();
            }
        }
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, t2.b.f14713e);
    }

    private void A() {
        ChipDrawable chipDrawable;
        if (!TextUtils.isEmpty(getText()) && (chipDrawable = this.f9287h) != null) {
            int D0 = (int) (chipDrawable.D0() + this.f9287h.d1() + this.f9287h.k0());
            int I0 = (int) (this.f9287h.I0() + this.f9287h.e1() + this.f9287h.g0());
            if (this.f9288i != null) {
                Rect rect = new Rect();
                this.f9288i.getPadding(rect);
                I0 += rect.left;
                D0 += rect.right;
            }
            ViewCompat.D0(this, I0, getPaddingTop(), D0, getPaddingBottom());
        }
    }

    private void B() {
        TextPaint paint = getPaint();
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            paint.drawableState = chipDrawable.getState();
        }
        e3.c textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.n(getContext(), paint, this.f9305z);
        }
    }

    private void C(AttributeSet attributeSet) {
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
                Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") == null) {
                if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") == null) {
                    if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") == null) {
                        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") == null) {
                            if (attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) && attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) == 1 && attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) == 1 && attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) == 1) {
                                if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
                                    Log.w("Chip", "Chip text must be vertically center and start aligned");
                                    return;
                                }
                                return;
                            }
                            throw new UnsupportedOperationException("Chip does not support multi-line text");
                        }
                        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
                    }
                    throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
                }
                throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
            }
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
    }

    public static /* synthetic */ void b(Chip chip, CompoundButton compoundButton, boolean z6) {
        MaterialCheckable.OnCheckedChangeListener onCheckedChangeListener = chip.f9292m;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.a(chip, z6);
        }
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener2 = chip.f9291l;
        if (onCheckedChangeListener2 != null) {
            onCheckedChangeListener2.onCheckedChanged(compoundButton, z6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public RectF getCloseIconTouchBounds() {
        this.f9304y.setEmpty();
        if (n() && this.f9290k != null) {
            this.f9287h.S0(this.f9304y);
        }
        return this.f9304y;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        this.f9303x.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return this.f9303x;
    }

    @Nullable
    private e3.c getTextAppearance() {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            return chipDrawable.c1();
        }
        return null;
    }

    private void j(ChipDrawable chipDrawable) {
        chipDrawable.j2(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [int, boolean] */
    private int[] k() {
        ?? isEnabled = isEnabled();
        int i6 = isEnabled;
        if (this.f9296q) {
            i6 = isEnabled + 1;
        }
        int i7 = i6;
        if (this.f9295p) {
            i7 = i6 + 1;
        }
        int i8 = i7;
        if (this.f9294o) {
            i8 = i7 + 1;
        }
        int i9 = i8;
        if (isChecked()) {
            i9 = i8 + 1;
        }
        int[] iArr = new int[i9];
        int i10 = 0;
        if (isEnabled()) {
            iArr[0] = 16842910;
            i10 = 1;
        }
        if (this.f9296q) {
            iArr[i10] = 16842908;
            i10++;
        }
        if (this.f9295p) {
            iArr[i10] = 16843623;
            i10++;
        }
        if (this.f9294o) {
            iArr[i10] = 16842919;
            i10++;
        }
        if (isChecked()) {
            iArr[i10] = 16842913;
        }
        return iArr;
    }

    private void m() {
        if (getBackgroundDrawable() == this.f9288i && this.f9287h.getCallback() == null) {
            this.f9287h.setCallback(this.f9288i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean n() {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null && chipDrawable.L0() != null) {
            return true;
        }
        return false;
    }

    private void o(Context context, AttributeSet attributeSet, int i6) {
        TypedArray i7 = m.i(context, attributeSet, k.f14962l0, i6, A, new int[0]);
        this.f9297r = i7.getBoolean(k.R0, false);
        this.f9299t = (int) Math.ceil(i7.getDimension(k.F0, (float) Math.ceil(ViewUtils.b(getContext(), 48))));
        i7.recycle();
    }

    private void p() {
        setOutlineProvider(new b());
    }

    private void q(int i6, int i7, int i8, int i9) {
        this.f9288i = new InsetDrawable((Drawable) this.f9287h, i6, i7, i8, i9);
    }

    private void setCloseIconHovered(boolean z6) {
        if (this.f9295p != z6) {
            this.f9295p = z6;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z6) {
        if (this.f9294o != z6) {
            this.f9294o = z6;
            refreshDrawableState();
        }
    }

    private void u() {
        if (this.f9288i != null) {
            this.f9288i = null;
            setMinWidth(0);
            setMinHeight((int) getChipMinHeight());
            y();
        }
    }

    private void w(ChipDrawable chipDrawable) {
        if (chipDrawable != null) {
            chipDrawable.j2(null);
        }
    }

    private void x() {
        if (n() && s() && this.f9290k != null) {
            ViewCompat.p0(this, this.f9301v);
            this.f9302w = true;
        } else {
            ViewCompat.p0(this, null);
            this.f9302w = false;
        }
    }

    private void y() {
        if (f3.b.f11776a) {
            z();
            return;
        }
        this.f9287h.F2(true);
        ViewCompat.t0(this, getBackgroundDrawable());
        A();
        m();
    }

    private void z() {
        this.f9289j = new RippleDrawable(f3.b.a(this.f9287h.Z0()), getBackgroundDrawable(), null);
        this.f9287h.F2(false);
        ViewCompat.t0(this, this.f9289j);
        A();
    }

    @Override // com.google.android.material.chip.ChipDrawable.Delegate
    public void a() {
        l(this.f9299t);
        requestLayout();
        invalidateOutline();
    }

    @Override // android.view.View
    protected boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (!this.f9302w) {
            return super.dispatchHoverEvent(motionEvent);
        }
        if (!this.f9301v.v(motionEvent) && !super.dispatchHoverEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f9302w) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (this.f9301v.w(keyEvent) && this.f9301v.A() != Integer.MIN_VALUE) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.f, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        boolean z6;
        super.drawableStateChanged();
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null && chipDrawable.j1()) {
            z6 = this.f9287h.f2(k());
        } else {
            z6 = false;
        }
        if (z6) {
            invalidate();
        }
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    @NonNull
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.f9300u)) {
            return this.f9300u;
        }
        if (r()) {
            getParent();
            return "android.widget.Button";
        }
        if (isClickable()) {
            return "android.widget.Button";
        }
        return "android.view.View";
    }

    @Nullable
    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f9288i;
        if (insetDrawable == null) {
            return this.f9287h;
        }
        return insetDrawable;
    }

    @Nullable
    public Drawable getCheckedIcon() {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            return chipDrawable.z0();
        }
        return null;
    }

    @Nullable
    public ColorStateList getCheckedIconTint() {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            return chipDrawable.A0();
        }
        return null;
    }

    @Nullable
    public ColorStateList getChipBackgroundColor() {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            return chipDrawable.B0();
        }
        return null;
    }

    public float getChipCornerRadius() {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable == null) {
            return 0.0f;
        }
        return Math.max(0.0f, chipDrawable.C0());
    }

    public Drawable getChipDrawable() {
        return this.f9287h;
    }

    public float getChipEndPadding() {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            return chipDrawable.D0();
        }
        return 0.0f;
    }

    @Nullable
    public Drawable getChipIcon() {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            return chipDrawable.E0();
        }
        return null;
    }

    public float getChipIconSize() {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            return chipDrawable.F0();
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getChipIconTint() {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            return chipDrawable.G0();
        }
        return null;
    }

    public float getChipMinHeight() {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            return chipDrawable.H0();
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            return chipDrawable.I0();
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getChipStrokeColor() {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            return chipDrawable.J0();
        }
        return null;
    }

    public float getChipStrokeWidth() {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            return chipDrawable.K0();
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    @Nullable
    public Drawable getCloseIcon() {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            return chipDrawable.L0();
        }
        return null;
    }

    @Nullable
    public CharSequence getCloseIconContentDescription() {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            return chipDrawable.M0();
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            return chipDrawable.N0();
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            return chipDrawable.O0();
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            return chipDrawable.P0();
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getCloseIconTint() {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            return chipDrawable.R0();
        }
        return null;
    }

    @Override // android.widget.TextView
    @Nullable
    public TextUtils.TruncateAt getEllipsize() {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            return chipDrawable.V0();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(Rect rect) {
        if (this.f9302w && (this.f9301v.A() == 1 || this.f9301v.x() == 1)) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super.getFocusedRect(rect);
        }
    }

    @Nullable
    public h getHideMotionSpec() {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            return chipDrawable.W0();
        }
        return null;
    }

    public float getIconEndPadding() {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            return chipDrawable.X0();
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            return chipDrawable.Y0();
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getRippleColor() {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            return chipDrawable.Z0();
        }
        return null;
    }

    @NonNull
    public ShapeAppearanceModel getShapeAppearanceModel() {
        return this.f9287h.B();
    }

    @Nullable
    public h getShowMotionSpec() {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            return chipDrawable.a1();
        }
        return null;
    }

    public float getTextEndPadding() {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            return chipDrawable.d1();
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            return chipDrawable.e1();
        }
        return 0.0f;
    }

    public boolean l(int i6) {
        int i7;
        this.f9299t = i6;
        int i8 = 0;
        if (!v()) {
            if (this.f9288i != null) {
                u();
            } else {
                y();
            }
            return false;
        }
        int max = Math.max(0, i6 - this.f9287h.getIntrinsicHeight());
        int max2 = Math.max(0, i6 - this.f9287h.getIntrinsicWidth());
        if (max2 <= 0 && max <= 0) {
            if (this.f9288i != null) {
                u();
            } else {
                y();
            }
            return false;
        }
        if (max2 > 0) {
            i7 = max2 / 2;
        } else {
            i7 = 0;
        }
        if (max > 0) {
            i8 = max / 2;
        }
        if (this.f9288i != null) {
            Rect rect = new Rect();
            this.f9288i.getPadding(rect);
            if (rect.top == i8 && rect.bottom == i8 && rect.left == i7 && rect.right == i7) {
                y();
                return true;
            }
        }
        if (getMinHeight() != i6) {
            setMinHeight(i6);
        }
        if (getMinWidth() != i6) {
            setMinWidth(i6);
        }
        q(i7, i8, i7, i8);
        y();
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.google.android.material.shape.c.f(this, this.f9287h);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i6) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i6 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, C);
        }
        if (r()) {
            View.mergeDrawableStates(onCreateDrawableState, D);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onFocusChanged(boolean z6, int i6, Rect rect) {
        super.onFocusChanged(z6, i6, rect);
        if (this.f9302w) {
            this.f9301v.I(z6, i6, rect);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 7) {
            if (actionMasked == 10) {
                setCloseIconHovered(false);
            }
        } else {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        accessibilityNodeInfo.setCheckable(r());
        accessibilityNodeInfo.setClickable(isClickable());
        getParent();
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i6) {
        if (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) {
            return PointerIcon.getSystemIcon(getContext(), 1002);
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void onRtlPropertiesChanged(int i6) {
        super.onRtlPropertiesChanged(i6);
        if (this.f9298s != i6) {
            this.f9298s = i6;
            A();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001e, code lost:
    
        if (r0 != 3) goto L22;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z6;
        int actionMasked = motionEvent.getActionMasked();
        boolean contains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (this.f9294o) {
                        if (!contains) {
                            setCloseIconPressed(false);
                        }
                        z6 = true;
                    }
                }
                z6 = false;
            } else if (this.f9294o) {
                t();
                z6 = true;
                setCloseIconPressed(false);
            }
            z6 = false;
            setCloseIconPressed(false);
        } else {
            if (contains) {
                setCloseIconPressed(true);
                z6 = true;
            }
            z6 = false;
        }
        if (z6 || super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public boolean r() {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null && chipDrawable.i1()) {
            return true;
        }
        return false;
    }

    public boolean s() {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null && chipDrawable.k1()) {
            return true;
        }
        return false;
    }

    public void setAccessibilityClassName(@Nullable CharSequence charSequence) {
        this.f9300u = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable != getBackgroundDrawable() && drawable != this.f9289j) {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        } else {
            super.setBackground(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i6) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // androidx.appcompat.widget.f, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable != getBackgroundDrawable() && drawable != this.f9289j) {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        } else {
            super.setBackgroundDrawable(drawable);
        }
    }

    @Override // androidx.appcompat.widget.f, android.view.View
    public void setBackgroundResource(int i6) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.r1(z6);
        }
    }

    public void setCheckableResource(@BoolRes int i6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.s1(i6);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable == null) {
            this.f9293n = z6;
        } else if (chipDrawable.i1()) {
            super.setChecked(z6);
        }
    }

    public void setCheckedIcon(@Nullable Drawable drawable) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.t1(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z6) {
        setCheckedIconVisible(z6);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(@BoolRes int i6) {
        setCheckedIconVisible(i6);
    }

    public void setCheckedIconResource(@DrawableRes int i6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.u1(i6);
        }
    }

    public void setCheckedIconTint(@Nullable ColorStateList colorStateList) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.v1(colorStateList);
        }
    }

    public void setCheckedIconTintResource(@ColorRes int i6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.w1(i6);
        }
    }

    public void setCheckedIconVisible(@BoolRes int i6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.x1(i6);
        }
    }

    public void setChipBackgroundColor(@Nullable ColorStateList colorStateList) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.z1(colorStateList);
        }
    }

    public void setChipBackgroundColorResource(@ColorRes int i6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.A1(i6);
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.B1(f6);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(@DimenRes int i6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.C1(i6);
        }
    }

    public void setChipDrawable(@NonNull ChipDrawable chipDrawable) {
        ChipDrawable chipDrawable2 = this.f9287h;
        if (chipDrawable2 != chipDrawable) {
            w(chipDrawable2);
            this.f9287h = chipDrawable;
            chipDrawable.u2(false);
            j(this.f9287h);
            l(this.f9299t);
        }
    }

    public void setChipEndPadding(float f6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.D1(f6);
        }
    }

    public void setChipEndPaddingResource(@DimenRes int i6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.E1(i6);
        }
    }

    public void setChipIcon(@Nullable Drawable drawable) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.F1(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z6) {
        setChipIconVisible(z6);
    }

    @Deprecated
    public void setChipIconEnabledResource(@BoolRes int i6) {
        setChipIconVisible(i6);
    }

    public void setChipIconResource(@DrawableRes int i6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.G1(i6);
        }
    }

    public void setChipIconSize(float f6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.H1(f6);
        }
    }

    public void setChipIconSizeResource(@DimenRes int i6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.I1(i6);
        }
    }

    public void setChipIconTint(@Nullable ColorStateList colorStateList) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.J1(colorStateList);
        }
    }

    public void setChipIconTintResource(@ColorRes int i6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.K1(i6);
        }
    }

    public void setChipIconVisible(@BoolRes int i6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.L1(i6);
        }
    }

    public void setChipMinHeight(float f6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.N1(f6);
        }
    }

    public void setChipMinHeightResource(@DimenRes int i6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.O1(i6);
        }
    }

    public void setChipStartPadding(float f6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.P1(f6);
        }
    }

    public void setChipStartPaddingResource(@DimenRes int i6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.Q1(i6);
        }
    }

    public void setChipStrokeColor(@Nullable ColorStateList colorStateList) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.R1(colorStateList);
        }
    }

    public void setChipStrokeColorResource(@ColorRes int i6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.S1(i6);
        }
    }

    public void setChipStrokeWidth(float f6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.T1(f6);
        }
    }

    public void setChipStrokeWidthResource(@DimenRes int i6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.U1(i6);
        }
    }

    @Deprecated
    public void setChipText(@Nullable CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(@StringRes int i6) {
        setText(getResources().getString(i6));
    }

    public void setCloseIcon(@Nullable Drawable drawable) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.W1(drawable);
        }
        x();
    }

    public void setCloseIconContentDescription(@Nullable CharSequence charSequence) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.X1(charSequence);
        }
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z6) {
        setCloseIconVisible(z6);
    }

    @Deprecated
    public void setCloseIconEnabledResource(@BoolRes int i6) {
        setCloseIconVisible(i6);
    }

    public void setCloseIconEndPadding(float f6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.Y1(f6);
        }
    }

    public void setCloseIconEndPaddingResource(@DimenRes int i6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.Z1(i6);
        }
    }

    public void setCloseIconResource(@DrawableRes int i6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.a2(i6);
        }
        x();
    }

    public void setCloseIconSize(float f6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.b2(f6);
        }
    }

    public void setCloseIconSizeResource(@DimenRes int i6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.c2(i6);
        }
    }

    public void setCloseIconStartPadding(float f6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.d2(f6);
        }
    }

    public void setCloseIconStartPaddingResource(@DimenRes int i6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.e2(i6);
        }
    }

    public void setCloseIconTint(@Nullable ColorStateList colorStateList) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.g2(colorStateList);
        }
    }

    public void setCloseIconTintResource(@ColorRes int i6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.h2(i6);
        }
    }

    public void setCloseIconVisible(@BoolRes int i6) {
        setCloseIconVisible(getResources().getBoolean(i6));
    }

    @Override // androidx.appcompat.widget.f, android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable == null) {
            if (drawable3 == null) {
                super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
                return;
            }
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
    }

    @Override // androidx.appcompat.widget.f, android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable == null) {
            if (drawable3 == null) {
                super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
                return;
            }
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i6, int i7, int i8, int i9) {
        if (i6 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i8 == 0) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(i6, i7, i8, i9);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i6, int i7, int i8, int i9) {
        if (i6 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i8 == 0) {
            super.setCompoundDrawablesWithIntrinsicBounds(i6, i7, i8, i9);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.view.View
    @RequiresApi
    public void setElevation(float f6) {
        super.setElevation(f6);
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.S(f6);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f9287h != null) {
            if (truncateAt != TextUtils.TruncateAt.MARQUEE) {
                super.setEllipsize(truncateAt);
                ChipDrawable chipDrawable = this.f9287h;
                if (chipDrawable != null) {
                    chipDrawable.k2(truncateAt);
                    return;
                }
                return;
            }
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z6) {
        this.f9297r = z6;
        l(this.f9299t);
    }

    @Override // android.widget.TextView
    public void setGravity(int i6) {
        if (i6 != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i6);
        }
    }

    public void setHideMotionSpec(@Nullable h hVar) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.l2(hVar);
        }
    }

    public void setHideMotionSpecResource(@AnimatorRes int i6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.m2(i6);
        }
    }

    public void setIconEndPadding(float f6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.n2(f6);
        }
    }

    public void setIconEndPaddingResource(@DimenRes int i6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.o2(i6);
        }
    }

    public void setIconStartPadding(float f6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.p2(f6);
        }
    }

    public void setIconStartPaddingResource(@DimenRes int i6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.q2(i6);
        }
    }

    @RestrictTo
    public void setInternalOnCheckedChangeListener(@Nullable MaterialCheckable.OnCheckedChangeListener<Chip> onCheckedChangeListener) {
        this.f9292m = onCheckedChangeListener;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i6) {
        if (this.f9287h == null) {
            return;
        }
        super.setLayoutDirection(i6);
    }

    @Override // android.widget.TextView
    public void setLines(int i6) {
        if (i6 <= 1) {
            super.setLines(i6);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i6) {
        if (i6 <= 1) {
            super.setMaxLines(i6);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    @Override // android.widget.TextView
    public void setMaxWidth(@Px int i6) {
        super.setMaxWidth(i6);
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.r2(i6);
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i6) {
        if (i6 <= 1) {
            super.setMinLines(i6);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(@Nullable CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f9291l = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f9290k = onClickListener;
        x();
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.s2(colorStateList);
        }
        if (!this.f9287h.g1()) {
            z();
        }
    }

    public void setRippleColorResource(@ColorRes int i6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.t2(i6);
            if (!this.f9287h.g1()) {
                z();
            }
        }
    }

    @Override // com.google.android.material.shape.Shapeable
    public void setShapeAppearanceModel(@NonNull ShapeAppearanceModel shapeAppearanceModel) {
        this.f9287h.setShapeAppearanceModel(shapeAppearanceModel);
    }

    public void setShowMotionSpec(@Nullable h hVar) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.v2(hVar);
        }
    }

    public void setShowMotionSpecResource(@AnimatorRes int i6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.w2(i6);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z6) {
        if (z6) {
            super.setSingleLine(z6);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        CharSequence charSequence2;
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            if (charSequence == null) {
                charSequence = "";
            }
            if (chipDrawable.G2()) {
                charSequence2 = null;
            } else {
                charSequence2 = charSequence;
            }
            super.setText(charSequence2, bufferType);
            ChipDrawable chipDrawable2 = this.f9287h;
            if (chipDrawable2 != null) {
                chipDrawable2.x2(charSequence);
            }
        }
    }

    public void setTextAppearance(@Nullable e3.c cVar) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.y2(cVar);
        }
        B();
    }

    public void setTextAppearanceResource(@StyleRes int i6) {
        setTextAppearance(getContext(), i6);
    }

    public void setTextEndPadding(float f6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.A2(f6);
        }
    }

    public void setTextEndPaddingResource(@DimenRes int i6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.B2(i6);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i6, float f6) {
        super.setTextSize(i6, f6);
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.C2(TypedValue.applyDimension(i6, f6, getResources().getDisplayMetrics()));
        }
        B();
    }

    public void setTextStartPadding(float f6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.D2(f6);
        }
    }

    public void setTextStartPaddingResource(@DimenRes int i6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.E2(i6);
        }
    }

    public boolean t() {
        boolean z6 = false;
        playSoundEffect(0);
        View.OnClickListener onClickListener = this.f9290k;
        if (onClickListener != null) {
            onClickListener.onClick(this);
            z6 = true;
        }
        if (this.f9302w) {
            this.f9301v.U(1, 1);
        }
        return z6;
    }

    public boolean v() {
        return this.f9297r;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Chip(Context context, AttributeSet attributeSet, int i6) {
        super(j3.a.c(context, attributeSet, i6, r4), attributeSet, i6);
        int i7 = A;
        this.f9303x = new Rect();
        this.f9304y = new RectF();
        this.f9305z = new a();
        Context context2 = getContext();
        C(attributeSet);
        ChipDrawable p02 = ChipDrawable.p0(context2, attributeSet, i6, i7);
        o(context2, attributeSet, i6);
        setChipDrawable(p02);
        p02.S(ViewCompat.w(this));
        TypedArray i8 = m.i(context2, attributeSet, k.f14962l0, i6, i7, new int[0]);
        boolean hasValue = i8.hasValue(k.W0);
        i8.recycle();
        this.f9301v = new c(this);
        x();
        if (!hasValue) {
            p();
        }
        setChecked(this.f9293n);
        setText(p02.b1());
        setEllipsize(p02.V0());
        B();
        if (!this.f9287h.G2()) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        A();
        if (v()) {
            setMinHeight(this.f9299t);
        }
        this.f9298s = ViewCompat.B(this);
        super.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: w2.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z6) {
                Chip.b(Chip.this, compoundButton, z6);
            }
        });
    }

    public void setCloseIconVisible(boolean z6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.i2(z6);
        }
        x();
    }

    public void setCheckedIconVisible(boolean z6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.y1(z6);
        }
    }

    public void setChipIconVisible(boolean z6) {
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.M1(z6);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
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
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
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
    public void setTextAppearance(Context context, int i6) {
        super.setTextAppearance(context, i6);
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.z2(i6);
        }
        B();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i6) {
        super.setTextAppearance(i6);
        ChipDrawable chipDrawable = this.f9287h;
        if (chipDrawable != null) {
            chipDrawable.z2(i6);
        }
        B();
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends e {
        a() {
        }

        @Override // e3.e
        public void b(Typeface typeface, boolean z6) {
            CharSequence text;
            Chip chip = Chip.this;
            if (chip.f9287h.G2()) {
                text = Chip.this.f9287h.b1();
            } else {
                text = Chip.this.getText();
            }
            chip.setText(text);
            Chip.this.requestLayout();
            Chip.this.invalidate();
        }

        @Override // e3.e
        public void a(int i6) {
        }
    }
}
