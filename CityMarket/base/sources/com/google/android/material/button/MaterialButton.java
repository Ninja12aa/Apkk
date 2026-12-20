package com.google.android.material.button;

import B6.i;
import B6.l;
import B6.q;
import E0.L;
import E0.V;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcel;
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
import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import p253q.C3160e;
import p308t6.s;
import p308t6.v;

/* JADX INFO: loaded from: classes.dex */
public class MaterialButton extends C3160e implements Checkable, q {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int[] f19699o = {R.attr.state_checkable};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f19700p = {R.attr.state_checked};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final p101g6.a f19701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LinkedHashSet<a> f19702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f19703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public PorterDuff.Mode f19704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f19705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f19706f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f19707g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f19708h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f19709i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f19710j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f19711k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f19712l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f19713m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f19714n;

    public interface a {
        void a();
    }

    public interface b {
    }

    public static class c extends M0.a {
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f19715c;

        public class a implements Parcelable.ClassLoaderCreator<c> {
            @Override // android.os.Parcelable.Creator
            @NonNull
            public final Object createFromParcel(@NonNull Parcel parcel) {
                return new c(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            @NonNull
            public final c createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                return new c(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            public final Object[] newArray(int i10) {
                return new c[i10];
            }
        }

        public c(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                getClass().getClassLoader();
            }
            this.f19715c = parcel.readInt() == 1;
        }

        public c(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // M0.a, android.os.Parcelable
        public final void writeToParcel(@NonNull Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f19715c ? 1 : 0);
        }
    }

    public MaterialButton(@NonNull Context context) {
        this(context, null);
    }

    public MaterialButton(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.citymarket.nuevaapp.R.attr.materialButtonStyle);
    }

    public MaterialButton(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(H6.a.a(context, attributeSet, i10, com.citymarket.nuevaapp.R.style.Widget_MaterialComponents_Button), attributeSet, i10);
        this.f19702b = new LinkedHashSet<>();
        this.f19712l = false;
        this.f19713m = false;
        Context context2 = getContext();
        TypedArray typedArrayD = s.d(context2, attributeSet, p006a6.a.f10569s, i10, com.citymarket.nuevaapp.R.style.Widget_MaterialComponents_Button, new int[0]);
        this.f19711k = typedArrayD.getDimensionPixelSize(12, 0);
        int i11 = typedArrayD.getInt(15, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.f19704d = v.d(i11, mode);
        this.f19705e = p371x6.c.a(getContext(), typedArrayD, 14);
        this.f19706f = p371x6.c.c(getContext(), typedArrayD, 10);
        this.f19714n = typedArrayD.getInteger(11, 1);
        this.f19708h = typedArrayD.getDimensionPixelSize(13, 0);
        p101g6.a aVar = new p101g6.a(this, l.b(context2, attributeSet, i10, com.citymarket.nuevaapp.R.style.Widget_MaterialComponents_Button).a());
        this.f19701a = aVar;
        aVar.f27511c = typedArrayD.getDimensionPixelOffset(1, 0);
        aVar.f27512d = typedArrayD.getDimensionPixelOffset(2, 0);
        aVar.f27513e = typedArrayD.getDimensionPixelOffset(3, 0);
        aVar.f27514f = typedArrayD.getDimensionPixelOffset(4, 0);
        if (typedArrayD.hasValue(8)) {
            int dimensionPixelSize = typedArrayD.getDimensionPixelSize(8, -1);
            aVar.f27515g = dimensionPixelSize;
            l lVar = aVar.f27510b;
            float f10 = dimensionPixelSize;
            lVar.getClass();
            l.b bVar = new l.b(lVar);
            bVar.e(f10);
            bVar.f(f10);
            bVar.d(f10);
            bVar.c(f10);
            aVar.c(bVar.a());
            aVar.f27524p = true;
        }
        aVar.f27516h = typedArrayD.getDimensionPixelSize(20, 0);
        aVar.f27517i = v.d(typedArrayD.getInt(7, -1), mode);
        MaterialButton materialButton = aVar.f27509a;
        aVar.f27518j = p371x6.c.a(materialButton.getContext(), typedArrayD, 6);
        aVar.f27519k = p371x6.c.a(materialButton.getContext(), typedArrayD, 19);
        aVar.f27520l = p371x6.c.a(materialButton.getContext(), typedArrayD, 16);
        aVar.f27525q = typedArrayD.getBoolean(5, false);
        aVar.f27528t = typedArrayD.getDimensionPixelSize(9, 0);
        aVar.f27526r = typedArrayD.getBoolean(21, true);
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        int paddingStart = materialButton.getPaddingStart();
        int paddingTop = materialButton.getPaddingTop();
        int paddingEnd = materialButton.getPaddingEnd();
        int paddingBottom = materialButton.getPaddingBottom();
        if (typedArrayD.hasValue(0)) {
            aVar.f27523o = true;
            materialButton.setSupportBackgroundTintList(aVar.f27518j);
            materialButton.setSupportBackgroundTintMode(aVar.f27517i);
        } else {
            aVar.e();
        }
        materialButton.setPaddingRelative(paddingStart + aVar.f27511c, paddingTop + aVar.f27513e, paddingEnd + aVar.f27512d, paddingBottom + aVar.f27514f);
        typedArrayD.recycle();
        setCompoundDrawablePadding(this.f19711k);
        d(this.f19706f != null);
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        if (textAlignment == 1) {
            return getGravityTextAlignment();
        }
        if (textAlignment == 6 || textAlignment == 3) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        if (gravity != 1) {
            return (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float fMax = 0.0f;
        for (int i10 = 0; i10 < lineCount; i10++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i10));
        }
        return (int) Math.ceil(fMax);
    }

    public final boolean a() {
        p101g6.a aVar = this.f19701a;
        return aVar != null && aVar.f27525q;
    }

    public final boolean b() {
        p101g6.a aVar = this.f19701a;
        return (aVar == null || aVar.f27523o) ? false : true;
    }

    public final void c() {
        int i10 = this.f19714n;
        boolean z10 = true;
        if (i10 != 1 && i10 != 2) {
            z10 = false;
        }
        if (z10) {
            setCompoundDrawablesRelative(this.f19706f, null, null, null);
            return;
        }
        if (i10 == 3 || i10 == 4) {
            setCompoundDrawablesRelative(null, null, this.f19706f, null);
        } else if (i10 == 16 || i10 == 32) {
            setCompoundDrawablesRelative(null, this.f19706f, null, null);
        }
    }

    public final void d(boolean z10) {
        Drawable drawable = this.f19706f;
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.f19706f = drawableMutate;
            p334v0.a.C0478a.h(drawableMutate, this.f19705e);
            PorterDuff.Mode mode = this.f19704d;
            if (mode != null) {
                p334v0.a.C0478a.i(this.f19706f, mode);
            }
            int intrinsicWidth = this.f19708h;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.f19706f.getIntrinsicWidth();
            }
            int intrinsicHeight = this.f19708h;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f19706f.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f19706f;
            int i10 = this.f19709i;
            int i11 = this.f19710j;
            drawable2.setBounds(i10, i11, intrinsicWidth + i10, intrinsicHeight + i11);
            this.f19706f.setVisible(true, z10);
        }
        if (z10) {
            c();
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        Drawable drawable3 = compoundDrawablesRelative[0];
        Drawable drawable4 = compoundDrawablesRelative[1];
        Drawable drawable5 = compoundDrawablesRelative[2];
        int i12 = this.f19714n;
        if (((i12 == 1 || i12 == 2) && drawable3 != this.f19706f) || (((i12 == 3 || i12 == 4) && drawable5 != this.f19706f) || ((i12 == 16 || i12 == 32) && drawable4 != this.f19706f))) {
            c();
        }
    }

    public final void e(int i10, int i11) {
        if (this.f19706f == null || getLayout() == null) {
            return;
        }
        int i12 = this.f19714n;
        if (!(i12 == 1 || i12 == 2) && i12 != 3 && i12 != 4) {
            if (i12 == 16 || i12 == 32) {
                this.f19709i = 0;
                if (i12 == 16) {
                    this.f19710j = 0;
                    d(false);
                    return;
                }
                int intrinsicHeight = this.f19708h;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.f19706f.getIntrinsicHeight();
                }
                int iMax = Math.max(0, (((((i11 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.f19711k) - getPaddingBottom()) / 2);
                if (this.f19710j != iMax) {
                    this.f19710j = iMax;
                    d(false);
                    return;
                }
                return;
            }
            return;
        }
        this.f19710j = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i13 = this.f19714n;
        if (i13 == 1 || i13 == 3 || ((i13 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i13 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.f19709i = 0;
            d(false);
            return;
        }
        int intrinsicWidth = this.f19708h;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.f19706f.getIntrinsicWidth();
        }
        int textLayoutWidth = i10 - getTextLayoutWidth();
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        int paddingEnd = (((textLayoutWidth - getPaddingEnd()) - intrinsicWidth) - this.f19711k) - getPaddingStart();
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            paddingEnd /= 2;
        }
        if ((getLayoutDirection() == 1) != (this.f19714n == 4)) {
            paddingEnd = -paddingEnd;
        }
        if (this.f19709i != paddingEnd) {
            this.f19709i = paddingEnd;
            d(false);
        }
    }

    @NonNull
    public String getA11yClassName() {
        if (TextUtils.isEmpty(this.f19707g)) {
            return (a() ? CompoundButton.class : Button.class).getName();
        }
        return this.f19707g;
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
        if (b()) {
            return this.f19701a.f27515g;
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f19706f;
    }

    public int getIconGravity() {
        return this.f19714n;
    }

    public int getIconPadding() {
        return this.f19711k;
    }

    public int getIconSize() {
        return this.f19708h;
    }

    public ColorStateList getIconTint() {
        return this.f19705e;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f19704d;
    }

    public int getInsetBottom() {
        return this.f19701a.f27514f;
    }

    public int getInsetTop() {
        return this.f19701a.f27513e;
    }

    public ColorStateList getRippleColor() {
        if (b()) {
            return this.f19701a.f27520l;
        }
        return null;
    }

    @NonNull
    public l getShapeAppearanceModel() {
        if (b()) {
            return this.f19701a.f27510b;
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (b()) {
            return this.f19701a.f27519k;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (b()) {
            return this.f19701a.f27516h;
        }
        return 0;
    }

    @Override // p253q.C3160e
    public ColorStateList getSupportBackgroundTintList() {
        return b() ? this.f19701a.f27518j : super.getSupportBackgroundTintList();
    }

    @Override // p253q.C3160e
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return b() ? this.f19701a.f27517i : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f19712l;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (b()) {
            i.b(this, this.f19701a.b(false));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (a()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f19699o);
        }
        if (this.f19712l) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f19700p);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // p253q.C3160e, android.view.View
    public final void onInitializeAccessibilityEvent(@NonNull AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(this.f19712l);
    }

    @Override // p253q.C3160e, android.view.View
    public final void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(a());
        accessibilityNodeInfo.setChecked(this.f19712l);
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // p253q.C3160e, android.widget.TextView, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        e(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        c cVar = (c) parcelable;
        super.onRestoreInstanceState(cVar.f4648a);
        setChecked(cVar.f19715c);
    }

    @Override // android.widget.TextView, android.view.View
    @NonNull
    public final Parcelable onSaveInstanceState() {
        c cVar = new c(super.onSaveInstanceState());
        cVar.f19715c = this.f19712l;
        return cVar;
    }

    @Override // p253q.C3160e, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        e(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (this.f19701a.f27526r) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f19706f != null) {
            if (this.f19706f.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public void setA11yClassName(String str) {
        this.f19707g = str;
    }

    @Override // android.view.View
    public void setBackground(@NonNull Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        if (!b()) {
            super.setBackgroundColor(i10);
            return;
        }
        p101g6.a aVar = this.f19701a;
        if (aVar.b(false) != null) {
            aVar.b(false).setTint(i10);
        }
    }

    @Override // p253q.C3160e, android.view.View
    public void setBackgroundDrawable(@NonNull Drawable drawable) {
        if (!b()) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        if (drawable == getBackground()) {
            getBackground().setState(drawable.getState());
            return;
        }
        Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
        p101g6.a aVar = this.f19701a;
        aVar.f27523o = true;
        ColorStateList colorStateList = aVar.f27518j;
        MaterialButton materialButton = aVar.f27509a;
        materialButton.setSupportBackgroundTintList(colorStateList);
        materialButton.setSupportBackgroundTintMode(aVar.f27517i);
        super.setBackgroundDrawable(drawable);
    }

    @Override // p253q.C3160e, android.view.View
    public void setBackgroundResource(int i10) {
        setBackgroundDrawable(i10 != 0 ? p175l.a.a(getContext(), i10) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z10) {
        if (b()) {
            this.f19701a.f27525q = z10;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        if (a() && isEnabled() && this.f19712l != z10) {
            this.f19712l = z10;
            refreshDrawableState();
            if (getParent() instanceof MaterialButtonToggleGroup) {
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) getParent();
                boolean z11 = this.f19712l;
                if (!materialButtonToggleGroup.f19722f) {
                    materialButtonToggleGroup.b(getId(), z11);
                }
            }
            if (this.f19713m) {
                return;
            }
            this.f19713m = true;
            Iterator<a> it = this.f19702b.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
            this.f19713m = false;
        }
    }

    public void setCornerRadius(int i10) {
        if (b()) {
            p101g6.a aVar = this.f19701a;
            if (aVar.f27524p && aVar.f27515g == i10) {
                return;
            }
            aVar.f27515g = i10;
            aVar.f27524p = true;
            l lVar = aVar.f27510b;
            float f10 = i10;
            lVar.getClass();
            l.b bVar = new l.b(lVar);
            bVar.e(f10);
            bVar.f(f10);
            bVar.d(f10);
            bVar.c(f10);
            aVar.c(bVar.a());
        }
    }

    public void setCornerRadiusResource(int i10) {
        if (b()) {
            setCornerRadius(getResources().getDimensionPixelSize(i10));
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        if (b()) {
            this.f19701a.b(false).m(f10);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f19706f != drawable) {
            this.f19706f = drawable;
            d(true);
            e(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i10) {
        if (this.f19714n != i10) {
            this.f19714n = i10;
            e(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i10) {
        if (this.f19711k != i10) {
            this.f19711k = i10;
            setCompoundDrawablePadding(i10);
        }
    }

    public void setIconResource(int i10) {
        setIcon(i10 != 0 ? p175l.a.a(getContext(), i10) : null);
    }

    public void setIconSize(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.f19708h != i10) {
            this.f19708h = i10;
            d(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f19705e != colorStateList) {
            this.f19705e = colorStateList;
            d(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f19704d != mode) {
            this.f19704d = mode;
            d(false);
        }
    }

    public void setIconTintResource(int i10) {
        setIconTint(p270r0.a.b(getContext(), i10));
    }

    public void setInsetBottom(int i10) {
        p101g6.a aVar = this.f19701a;
        aVar.d(aVar.f27513e, i10);
    }

    public void setInsetTop(int i10) {
        p101g6.a aVar = this.f19701a;
        aVar.d(i10, aVar.f27514f);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(b bVar) {
        this.f19703c = bVar;
    }

    @Override // android.view.View
    public void setPressed(boolean z10) {
        b bVar = this.f19703c;
        if (bVar != null) {
            MaterialButtonToggleGroup.this.invalidate();
        }
        super.setPressed(z10);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (b()) {
            p101g6.a aVar = this.f19701a;
            if (aVar.f27520l != colorStateList) {
                aVar.f27520l = colorStateList;
                MaterialButton materialButton = aVar.f27509a;
                if (materialButton.getBackground() instanceof RippleDrawable) {
                    ((RippleDrawable) materialButton.getBackground()).setColor(p387y6.b.a(colorStateList));
                }
            }
        }
    }

    public void setRippleColorResource(int i10) {
        if (b()) {
            setRippleColor(p270r0.a.b(getContext(), i10));
        }
    }

    @Override // B6.q
    public void setShapeAppearanceModel(@NonNull l lVar) {
        if (!b()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.f19701a.c(lVar);
    }

    public void setShouldDrawSurfaceColorStroke(boolean z10) {
        if (b()) {
            p101g6.a aVar = this.f19701a;
            aVar.f27522n = z10;
            aVar.f();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (b()) {
            p101g6.a aVar = this.f19701a;
            if (aVar.f27519k != colorStateList) {
                aVar.f27519k = colorStateList;
                aVar.f();
            }
        }
    }

    public void setStrokeColorResource(int i10) {
        if (b()) {
            setStrokeColor(p270r0.a.b(getContext(), i10));
        }
    }

    public void setStrokeWidth(int i10) {
        if (b()) {
            p101g6.a aVar = this.f19701a;
            if (aVar.f27516h != i10) {
                aVar.f27516h = i10;
                aVar.f();
            }
        }
    }

    public void setStrokeWidthResource(int i10) {
        if (b()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i10));
        }
    }

    @Override // p253q.C3160e
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (!b()) {
            super.setSupportBackgroundTintList(colorStateList);
            return;
        }
        p101g6.a aVar = this.f19701a;
        if (aVar.f27518j != colorStateList) {
            aVar.f27518j = colorStateList;
            if (aVar.b(false) != null) {
                p334v0.a.C0478a.h(aVar.b(false), aVar.f27518j);
            }
        }
    }

    @Override // p253q.C3160e
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (!b()) {
            super.setSupportBackgroundTintMode(mode);
            return;
        }
        p101g6.a aVar = this.f19701a;
        if (aVar.f27517i != mode) {
            aVar.f27517i = mode;
            if (aVar.b(false) == null || aVar.f27517i == null) {
                return;
            }
            p334v0.a.C0478a.i(aVar.b(false), aVar.f27517i);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i10) {
        super.setTextAlignment(i10);
        e(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z10) {
        this.f19701a.f27526r = z10;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f19712l);
    }
}
