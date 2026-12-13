package com.google.android.material.button;

import D2.e;
import E0.x;
import J.d;
import U.L;
import U3.a;
import U3.b;
import U3.c;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import c4.AbstractC0530k;
import g4.AbstractC0755a;
import i4.C0811a;
import i4.j;
import i4.k;
import i4.u;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import n4.AbstractC1008a;
import q.C1132q;
import w0.AbstractC1404c;

/* loaded from: classes.dex */
public class MaterialButton extends C1132q implements Checkable, u {

    /* renamed from: E, reason: collision with root package name */
    public static final int[] f10311E = {R.attr.state_checkable};

    /* renamed from: F, reason: collision with root package name */
    public static final int[] f10312F = {R.attr.state_checked};

    /* renamed from: A, reason: collision with root package name */
    public int f10313A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f10314B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f10315C;

    /* renamed from: D, reason: collision with root package name */
    public int f10316D;

    /* renamed from: d, reason: collision with root package name */
    public final c f10317d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f10318e;

    /* renamed from: f, reason: collision with root package name */
    public a f10319f;

    /* renamed from: t, reason: collision with root package name */
    public PorterDuff.Mode f10320t;

    /* renamed from: u, reason: collision with root package name */
    public ColorStateList f10321u;

    /* renamed from: v, reason: collision with root package name */
    public Drawable f10322v;

    /* renamed from: w, reason: collision with root package name */
    public String f10323w;

    /* renamed from: x, reason: collision with root package name */
    public int f10324x;

    /* renamed from: y, reason: collision with root package name */
    public int f10325y;

    /* renamed from: z, reason: collision with root package name */
    public int f10326z;

    public MaterialButton(Context context, AttributeSet attributeSet) {
        super(AbstractC1008a.a(context, attributeSet, com.linn.datcel.R.attr.materialButtonStyle, com.linn.datcel.R.style.Widget_MaterialComponents_Button), attributeSet, com.linn.datcel.R.attr.materialButtonStyle);
        this.f10318e = new LinkedHashSet();
        this.f10314B = false;
        this.f10315C = false;
        Context context2 = getContext();
        TypedArray f9 = AbstractC0530k.f(context2, attributeSet, O3.a.f4996j, com.linn.datcel.R.attr.materialButtonStyle, com.linn.datcel.R.style.Widget_MaterialComponents_Button, new int[0]);
        this.f10313A = f9.getDimensionPixelSize(12, 0);
        int i9 = f9.getInt(15, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.f10320t = AbstractC0530k.g(i9, mode);
        this.f10321u = D3.c.E(getContext(), f9, 14);
        this.f10322v = D3.c.I(getContext(), f9, 10);
        this.f10316D = f9.getInteger(11, 1);
        this.f10324x = f9.getDimensionPixelSize(13, 0);
        c cVar = new c(this, k.b(context2, attributeSet, com.linn.datcel.R.attr.materialButtonStyle, com.linn.datcel.R.style.Widget_MaterialComponents_Button).a());
        this.f10317d = cVar;
        cVar.f6763c = f9.getDimensionPixelOffset(1, 0);
        cVar.f6764d = f9.getDimensionPixelOffset(2, 0);
        cVar.f6765e = f9.getDimensionPixelOffset(3, 0);
        cVar.f6766f = f9.getDimensionPixelOffset(4, 0);
        if (f9.hasValue(8)) {
            int dimensionPixelSize = f9.getDimensionPixelSize(8, -1);
            cVar.f6767g = dimensionPixelSize;
            float f10 = dimensionPixelSize;
            j e9 = cVar.f6762b.e();
            e9.f12511e = new C0811a(f10);
            e9.f12512f = new C0811a(f10);
            e9.f12513g = new C0811a(f10);
            e9.f12514h = new C0811a(f10);
            cVar.c(e9.a());
            cVar.f6774p = true;
        }
        cVar.f6768h = f9.getDimensionPixelSize(20, 0);
        cVar.f6769i = AbstractC0530k.g(f9.getInt(7, -1), mode);
        cVar.f6770j = D3.c.E(getContext(), f9, 6);
        cVar.f6771k = D3.c.E(getContext(), f9, 19);
        cVar.l = D3.c.E(getContext(), f9, 16);
        cVar.f6775q = f9.getBoolean(5, false);
        cVar.f6778t = f9.getDimensionPixelSize(9, 0);
        cVar.f6776r = f9.getBoolean(21, true);
        WeakHashMap weakHashMap = L.f6624a;
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        int paddingEnd = getPaddingEnd();
        int paddingBottom = getPaddingBottom();
        if (f9.hasValue(0)) {
            cVar.f6773o = true;
            setSupportBackgroundTintList(cVar.f6770j);
            setSupportBackgroundTintMode(cVar.f6769i);
        } else {
            cVar.e();
        }
        setPaddingRelative(paddingStart + cVar.f6763c, paddingTop + cVar.f6765e, paddingEnd + cVar.f6764d, paddingBottom + cVar.f6766f);
        f9.recycle();
        setCompoundDrawablePadding(this.f10313A);
        c(this.f10322v != null);
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        return textAlignment != 1 ? (textAlignment == 6 || textAlignment == 3) ? Layout.Alignment.ALIGN_OPPOSITE : textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER : getGravityTextAlignment();
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        return gravity != 1 ? (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String charSequence = getText().toString();
        if (getTransformationMethod() != null) {
            charSequence = getTransformationMethod().getTransformation(charSequence, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(charSequence, 0, charSequence.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float f9 = 0.0f;
        for (int i9 = 0; i9 < lineCount; i9++) {
            f9 = Math.max(f9, getLayout().getLineWidth(i9));
        }
        return (int) Math.ceil(f9);
    }

    public final boolean a() {
        c cVar = this.f10317d;
        return (cVar == null || cVar.f6773o) ? false : true;
    }

    public final void b() {
        int i9 = this.f10316D;
        boolean z8 = true;
        if (i9 != 1 && i9 != 2) {
            z8 = false;
        }
        if (z8) {
            setCompoundDrawablesRelative(this.f10322v, null, null, null);
            return;
        }
        if (i9 == 3 || i9 == 4) {
            setCompoundDrawablesRelative(null, null, this.f10322v, null);
        } else if (i9 == 16 || i9 == 32) {
            setCompoundDrawablesRelative(null, this.f10322v, null, null);
        }
    }

    public final void c(boolean z8) {
        Drawable drawable = this.f10322v;
        if (drawable != null) {
            Drawable mutate = drawable.mutate();
            this.f10322v = mutate;
            mutate.setTintList(this.f10321u);
            PorterDuff.Mode mode = this.f10320t;
            if (mode != null) {
                this.f10322v.setTintMode(mode);
            }
            int i9 = this.f10324x;
            if (i9 == 0) {
                i9 = this.f10322v.getIntrinsicWidth();
            }
            int i10 = this.f10324x;
            if (i10 == 0) {
                i10 = this.f10322v.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f10322v;
            int i11 = this.f10325y;
            int i12 = this.f10326z;
            drawable2.setBounds(i11, i12, i9 + i11, i10 + i12);
            this.f10322v.setVisible(true, z8);
        }
        if (z8) {
            b();
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        Drawable drawable3 = compoundDrawablesRelative[0];
        Drawable drawable4 = compoundDrawablesRelative[1];
        Drawable drawable5 = compoundDrawablesRelative[2];
        int i13 = this.f10316D;
        if (((i13 == 1 || i13 == 2) && drawable3 != this.f10322v) || (((i13 == 3 || i13 == 4) && drawable5 != this.f10322v) || ((i13 == 16 || i13 == 32) && drawable4 != this.f10322v))) {
            b();
        }
    }

    public final void d(int i9, int i10) {
        if (this.f10322v == null || getLayout() == null) {
            return;
        }
        int i11 = this.f10316D;
        if (!(i11 == 1 || i11 == 2) && i11 != 3 && i11 != 4) {
            if (i11 == 16 || i11 == 32) {
                this.f10325y = 0;
                if (i11 == 16) {
                    this.f10326z = 0;
                    c(false);
                    return;
                }
                int i12 = this.f10324x;
                if (i12 == 0) {
                    i12 = this.f10322v.getIntrinsicHeight();
                }
                int max = Math.max(0, (((((i10 - getTextHeight()) - getPaddingTop()) - i12) - this.f10313A) - getPaddingBottom()) / 2);
                if (this.f10326z != max) {
                    this.f10326z = max;
                    c(false);
                    return;
                }
                return;
            }
            return;
        }
        this.f10326z = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i13 = this.f10316D;
        if (i13 == 1 || i13 == 3 || ((i13 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i13 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.f10325y = 0;
            c(false);
            return;
        }
        int i14 = this.f10324x;
        if (i14 == 0) {
            i14 = this.f10322v.getIntrinsicWidth();
        }
        int textLayoutWidth = i9 - getTextLayoutWidth();
        WeakHashMap weakHashMap = L.f6624a;
        int paddingEnd = (((textLayoutWidth - getPaddingEnd()) - i14) - this.f10313A) - getPaddingStart();
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            paddingEnd /= 2;
        }
        if ((getLayoutDirection() == 1) != (this.f10316D == 4)) {
            paddingEnd = -paddingEnd;
        }
        if (this.f10325y != paddingEnd) {
            this.f10325y = paddingEnd;
            c(false);
        }
    }

    public String getA11yClassName() {
        if (!TextUtils.isEmpty(this.f10323w)) {
            return this.f10323w;
        }
        c cVar = this.f10317d;
        return ((cVar == null || !cVar.f6775q) ? Button.class : CompoundButton.class).getName();
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (a()) {
            return this.f10317d.f6767g;
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f10322v;
    }

    public int getIconGravity() {
        return this.f10316D;
    }

    public int getIconPadding() {
        return this.f10313A;
    }

    public int getIconSize() {
        return this.f10324x;
    }

    public ColorStateList getIconTint() {
        return this.f10321u;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f10320t;
    }

    public int getInsetBottom() {
        return this.f10317d.f6766f;
    }

    public int getInsetTop() {
        return this.f10317d.f6765e;
    }

    public ColorStateList getRippleColor() {
        if (a()) {
            return this.f10317d.l;
        }
        return null;
    }

    public k getShapeAppearanceModel() {
        if (a()) {
            return this.f10317d.f6762b;
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (a()) {
            return this.f10317d.f6771k;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (a()) {
            return this.f10317d.f6768h;
        }
        return 0;
    }

    @Override // q.C1132q
    public ColorStateList getSupportBackgroundTintList() {
        return a() ? this.f10317d.f6770j : super.getSupportBackgroundTintList();
    }

    @Override // q.C1132q
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return a() ? this.f10317d.f6769i : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f10314B;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (a()) {
            e.F(this, this.f10317d.b(false));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i9) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i9 + 2);
        c cVar = this.f10317d;
        if (cVar != null && cVar.f6775q) {
            View.mergeDrawableStates(onCreateDrawableState, f10311E);
        }
        if (this.f10314B) {
            View.mergeDrawableStates(onCreateDrawableState, f10312F);
        }
        return onCreateDrawableState;
    }

    @Override // q.C1132q, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(this.f10314B);
    }

    @Override // q.C1132q, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        c cVar = this.f10317d;
        accessibilityNodeInfo.setCheckable(cVar != null && cVar.f6775q);
        accessibilityNodeInfo.setChecked(this.f10314B);
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // q.C1132q, android.widget.TextView, android.view.View
    public final void onLayout(boolean z8, int i9, int i10, int i11, int i12) {
        super.onLayout(z8, i9, i10, i11, i12);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        b bVar = (b) parcelable;
        super.onRestoreInstanceState(bVar.f8251a);
        setChecked(bVar.f6760c);
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        b bVar = new b(super.onSaveInstanceState());
        bVar.f6760c = this.f10314B;
        return bVar;
    }

    @Override // q.C1132q, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i9, int i10, int i11) {
        super.onTextChanged(charSequence, i9, i10, i11);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (this.f10317d.f6776r) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f10322v != null) {
            if (this.f10322v.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public void setA11yClassName(String str) {
        this.f10323w = str;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i9) {
        if (!a()) {
            super.setBackgroundColor(i9);
            return;
        }
        c cVar = this.f10317d;
        if (cVar.b(false) != null) {
            cVar.b(false).setTint(i9);
        }
    }

    @Override // q.C1132q, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!a()) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        if (drawable == getBackground()) {
            getBackground().setState(drawable.getState());
            return;
        }
        Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
        c cVar = this.f10317d;
        cVar.f6773o = true;
        ColorStateList colorStateList = cVar.f6770j;
        MaterialButton materialButton = cVar.f6761a;
        materialButton.setSupportBackgroundTintList(colorStateList);
        materialButton.setSupportBackgroundTintMode(cVar.f6769i);
        super.setBackgroundDrawable(drawable);
    }

    @Override // q.C1132q, android.view.View
    public void setBackgroundResource(int i9) {
        setBackgroundDrawable(i9 != 0 ? AbstractC1404c.l(getContext(), i9) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z8) {
        if (a()) {
            this.f10317d.f6775q = z8;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z8) {
        c cVar = this.f10317d;
        if (cVar == null || !cVar.f6775q || !isEnabled() || this.f10314B == z8) {
            return;
        }
        this.f10314B = z8;
        refreshDrawableState();
        if (getParent() instanceof MaterialButtonToggleGroup) {
            MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) getParent();
            boolean z9 = this.f10314B;
            if (!materialButtonToggleGroup.f10333f) {
                materialButtonToggleGroup.b(getId(), z9);
            }
        }
        if (this.f10315C) {
            return;
        }
        this.f10315C = true;
        Iterator it = this.f10318e.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
        this.f10315C = false;
    }

    public void setCornerRadius(int i9) {
        if (a()) {
            c cVar = this.f10317d;
            if (cVar.f6774p && cVar.f6767g == i9) {
                return;
            }
            cVar.f6767g = i9;
            cVar.f6774p = true;
            float f9 = i9;
            j e9 = cVar.f6762b.e();
            e9.f12511e = new C0811a(f9);
            e9.f12512f = new C0811a(f9);
            e9.f12513g = new C0811a(f9);
            e9.f12514h = new C0811a(f9);
            cVar.c(e9.a());
        }
    }

    public void setCornerRadiusResource(int i9) {
        if (a()) {
            setCornerRadius(getResources().getDimensionPixelSize(i9));
        }
    }

    @Override // android.view.View
    public void setElevation(float f9) {
        super.setElevation(f9);
        if (a()) {
            this.f10317d.b(false).i(f9);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f10322v != drawable) {
            this.f10322v = drawable;
            c(true);
            d(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i9) {
        if (this.f10316D != i9) {
            this.f10316D = i9;
            d(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i9) {
        if (this.f10313A != i9) {
            this.f10313A = i9;
            setCompoundDrawablePadding(i9);
        }
    }

    public void setIconResource(int i9) {
        setIcon(i9 != 0 ? AbstractC1404c.l(getContext(), i9) : null);
    }

    public void setIconSize(int i9) {
        if (i9 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.f10324x != i9) {
            this.f10324x = i9;
            c(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f10321u != colorStateList) {
            this.f10321u = colorStateList;
            c(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f10320t != mode) {
            this.f10320t = mode;
            c(false);
        }
    }

    public void setIconTintResource(int i9) {
        setIconTint(d.c(getContext(), i9));
    }

    public void setInsetBottom(int i9) {
        c cVar = this.f10317d;
        cVar.d(cVar.f6765e, i9);
    }

    public void setInsetTop(int i9) {
        c cVar = this.f10317d;
        cVar.d(i9, cVar.f6766f);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(a aVar) {
        this.f10319f = aVar;
    }

    @Override // android.view.View
    public void setPressed(boolean z8) {
        a aVar = this.f10319f;
        if (aVar != null) {
            ((MaterialButtonToggleGroup) ((x) aVar).f2012b).invalidate();
        }
        super.setPressed(z8);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (a()) {
            c cVar = this.f10317d;
            if (cVar.l != colorStateList) {
                cVar.l = colorStateList;
                MaterialButton materialButton = cVar.f6761a;
                if (materialButton.getBackground() instanceof RippleDrawable) {
                    ((RippleDrawable) materialButton.getBackground()).setColor(AbstractC0755a.a(colorStateList));
                }
            }
        }
    }

    public void setRippleColorResource(int i9) {
        if (a()) {
            setRippleColor(d.c(getContext(), i9));
        }
    }

    @Override // i4.u
    public void setShapeAppearanceModel(k kVar) {
        if (!a()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.f10317d.c(kVar);
    }

    public void setShouldDrawSurfaceColorStroke(boolean z8) {
        if (a()) {
            c cVar = this.f10317d;
            cVar.f6772n = z8;
            cVar.f();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (a()) {
            c cVar = this.f10317d;
            if (cVar.f6771k != colorStateList) {
                cVar.f6771k = colorStateList;
                cVar.f();
            }
        }
    }

    public void setStrokeColorResource(int i9) {
        if (a()) {
            setStrokeColor(d.c(getContext(), i9));
        }
    }

    public void setStrokeWidth(int i9) {
        if (a()) {
            c cVar = this.f10317d;
            if (cVar.f6768h != i9) {
                cVar.f6768h = i9;
                cVar.f();
            }
        }
    }

    public void setStrokeWidthResource(int i9) {
        if (a()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i9));
        }
    }

    @Override // q.C1132q
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (!a()) {
            super.setSupportBackgroundTintList(colorStateList);
            return;
        }
        c cVar = this.f10317d;
        if (cVar.f6770j != colorStateList) {
            cVar.f6770j = colorStateList;
            if (cVar.b(false) != null) {
                cVar.b(false).setTintList(cVar.f6770j);
            }
        }
    }

    @Override // q.C1132q
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (!a()) {
            super.setSupportBackgroundTintMode(mode);
            return;
        }
        c cVar = this.f10317d;
        if (cVar.f6769i != mode) {
            cVar.f6769i = mode;
            if (cVar.b(false) == null || cVar.f6769i == null) {
                return;
            }
            cVar.b(false).setTintMode(cVar.f6769i);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i9) {
        super.setTextAlignment(i9);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z8) {
        this.f10317d.f6776r = z8;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f10314B);
    }
}
