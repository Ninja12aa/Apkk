package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.e;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.internal.m;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.Shapeable;
import com.google.android.material.shape.c;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.LinkedHashSet;
import t2.b;
import t2.j;
import t2.k;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class MaterialButton extends e implements Checkable, Shapeable {

    /* renamed from: t, reason: collision with root package name */
    private static final int[] f9208t = {R.attr.state_checkable};

    /* renamed from: u, reason: collision with root package name */
    private static final int[] f9209u = {R.attr.state_checked};

    /* renamed from: v, reason: collision with root package name */
    private static final int f9210v = j.f14872l;

    /* renamed from: g, reason: collision with root package name */
    private final a f9211g;

    /* renamed from: h, reason: collision with root package name */
    private final LinkedHashSet f9212h;

    /* renamed from: i, reason: collision with root package name */
    private OnPressedChangeListener f9213i;

    /* renamed from: j, reason: collision with root package name */
    private PorterDuff.Mode f9214j;

    /* renamed from: k, reason: collision with root package name */
    private ColorStateList f9215k;

    /* renamed from: l, reason: collision with root package name */
    private Drawable f9216l;

    /* renamed from: m, reason: collision with root package name */
    private int f9217m;

    /* renamed from: n, reason: collision with root package name */
    private int f9218n;

    /* renamed from: o, reason: collision with root package name */
    private int f9219o;

    /* renamed from: p, reason: collision with root package name */
    private int f9220p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f9221q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f9222r;

    /* renamed from: s, reason: collision with root package name */
    private int f9223s;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface IconGravity {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface OnCheckedChangeListener {
        void a(MaterialButton materialButton, boolean z6);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    interface OnPressedChangeListener {
        void a(MaterialButton materialButton, boolean z6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: f, reason: collision with root package name */
        boolean f9224f;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i6) {
                return new SavedState[i6];
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private void d(Parcel parcel) {
            boolean z6 = true;
            if (parcel.readInt() != 1) {
                z6 = false;
            }
            this.f9224f = z6;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeInt(this.f9224f ? 1 : 0);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                getClass().getClassLoader();
            }
            d(parcel);
        }
    }

    public MaterialButton(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, b.f14728t);
    }

    private boolean b() {
        int i6 = this.f9223s;
        if (i6 != 3 && i6 != 4) {
            return false;
        }
        return true;
    }

    private boolean c() {
        int i6 = this.f9223s;
        if (i6 == 1 || i6 == 2) {
            return true;
        }
        return false;
    }

    private boolean d() {
        int i6 = this.f9223s;
        if (i6 != 16 && i6 != 32) {
            return false;
        }
        return true;
    }

    private boolean e() {
        if (ViewCompat.B(this) == 1) {
            return true;
        }
        return false;
    }

    private boolean f() {
        a aVar = this.f9211g;
        if (aVar != null && !aVar.o()) {
            return true;
        }
        return false;
    }

    private void g() {
        if (c()) {
            TextViewCompat.i(this, this.f9216l, null, null, null);
        } else if (b()) {
            TextViewCompat.i(this, null, null, this.f9216l, null);
        } else if (d()) {
            TextViewCompat.i(this, null, this.f9216l, null, null);
        }
    }

    @NonNull
    private String getA11yClassName() {
        Class cls;
        if (a()) {
            cls = CompoundButton.class;
        } else {
            cls = Button.class;
        }
        return cls.getName();
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        if (textAlignment != 1) {
            if (textAlignment != 6 && textAlignment != 3) {
                if (textAlignment != 4) {
                    return Layout.Alignment.ALIGN_NORMAL;
                }
                return Layout.Alignment.ALIGN_CENTER;
            }
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return getGravityTextAlignment();
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        if (gravity != 1) {
            if (gravity != 5 && gravity != 8388613) {
                return Layout.Alignment.ALIGN_NORMAL;
            }
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return Layout.Alignment.ALIGN_CENTER;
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
        float f6 = 0.0f;
        for (int i6 = 0; i6 < lineCount; i6++) {
            f6 = Math.max(f6, getLayout().getLineWidth(i6));
        }
        return (int) Math.ceil(f6);
    }

    private void h(boolean z6) {
        Drawable drawable = this.f9216l;
        if (drawable != null) {
            Drawable mutate = androidx.core.graphics.drawable.a.r(drawable).mutate();
            this.f9216l = mutate;
            androidx.core.graphics.drawable.a.o(mutate, this.f9215k);
            PorterDuff.Mode mode = this.f9214j;
            if (mode != null) {
                androidx.core.graphics.drawable.a.p(this.f9216l, mode);
            }
            int i6 = this.f9217m;
            if (i6 == 0) {
                i6 = this.f9216l.getIntrinsicWidth();
            }
            int i7 = this.f9217m;
            if (i7 == 0) {
                i7 = this.f9216l.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f9216l;
            int i8 = this.f9218n;
            int i9 = this.f9219o;
            drawable2.setBounds(i8, i9, i6 + i8, i7 + i9);
            this.f9216l.setVisible(true, z6);
        }
        if (z6) {
            g();
            return;
        }
        Drawable[] a7 = TextViewCompat.a(this);
        Drawable drawable3 = a7[0];
        Drawable drawable4 = a7[1];
        Drawable drawable5 = a7[2];
        if ((c() && drawable3 != this.f9216l) || ((b() && drawable5 != this.f9216l) || (d() && drawable4 != this.f9216l))) {
            g();
        }
    }

    private void i(int i6, int i7) {
        if (this.f9216l != null && getLayout() != null) {
            if (!c() && !b()) {
                if (d()) {
                    this.f9218n = 0;
                    if (this.f9223s == 16) {
                        this.f9219o = 0;
                        h(false);
                        return;
                    }
                    int i8 = this.f9217m;
                    if (i8 == 0) {
                        i8 = this.f9216l.getIntrinsicHeight();
                    }
                    int max = Math.max(0, (((((i7 - getTextHeight()) - getPaddingTop()) - i8) - this.f9220p) - getPaddingBottom()) / 2);
                    if (this.f9219o != max) {
                        this.f9219o = max;
                        h(false);
                        return;
                    }
                    return;
                }
                return;
            }
            this.f9219o = 0;
            Layout.Alignment actualTextAlignment = getActualTextAlignment();
            int i9 = this.f9223s;
            boolean z6 = true;
            if (i9 != 1 && i9 != 3 && ((i9 != 2 || actualTextAlignment != Layout.Alignment.ALIGN_NORMAL) && (i9 != 4 || actualTextAlignment != Layout.Alignment.ALIGN_OPPOSITE))) {
                int i10 = this.f9217m;
                if (i10 == 0) {
                    i10 = this.f9216l.getIntrinsicWidth();
                }
                int textLayoutWidth = ((((i6 - getTextLayoutWidth()) - ViewCompat.F(this)) - i10) - this.f9220p) - ViewCompat.G(this);
                if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
                    textLayoutWidth /= 2;
                }
                boolean e6 = e();
                if (this.f9223s != 4) {
                    z6 = false;
                }
                if (e6 != z6) {
                    textLayoutWidth = -textLayoutWidth;
                }
                if (this.f9218n != textLayoutWidth) {
                    this.f9218n = textLayoutWidth;
                    h(false);
                    return;
                }
                return;
            }
            this.f9218n = 0;
            h(false);
        }
    }

    public boolean a() {
        a aVar = this.f9211g;
        if (aVar != null && aVar.p()) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    @Nullable
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    @Nullable
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    @Px
    public int getCornerRadius() {
        if (f()) {
            return this.f9211g.b();
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f9216l;
    }

    public int getIconGravity() {
        return this.f9223s;
    }

    @Px
    public int getIconPadding() {
        return this.f9220p;
    }

    @Px
    public int getIconSize() {
        return this.f9217m;
    }

    public ColorStateList getIconTint() {
        return this.f9215k;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f9214j;
    }

    @Dimension
    public int getInsetBottom() {
        return this.f9211g.c();
    }

    @Dimension
    public int getInsetTop() {
        return this.f9211g.d();
    }

    @Nullable
    public ColorStateList getRippleColor() {
        if (f()) {
            return this.f9211g.h();
        }
        return null;
    }

    @NonNull
    public ShapeAppearanceModel getShapeAppearanceModel() {
        if (f()) {
            return this.f9211g.i();
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (f()) {
            return this.f9211g.j();
        }
        return null;
    }

    @Px
    public int getStrokeWidth() {
        if (f()) {
            return this.f9211g.k();
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.e
    @Nullable
    @RestrictTo
    public ColorStateList getSupportBackgroundTintList() {
        if (f()) {
            return this.f9211g.l();
        }
        return super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.e
    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        if (f()) {
            return this.f9211g.m();
        }
        return super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f9221q;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (f()) {
            c.f(this, this.f9211g.f());
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i6) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i6 + 2);
        if (a()) {
            View.mergeDrawableStates(onCreateDrawableState, f9208t);
        }
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f9209u);
        }
        return onCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.e, android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // androidx.appcompat.widget.e, android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(a());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.e, android.widget.TextView, android.view.View
    public void onLayout(boolean z6, int i6, int i7, int i8, int i9) {
        super.onLayout(z6, i6, i7, i8, i9);
        i(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        setChecked(savedState.f9224f);
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f9224f = this.f9221q;
        return savedState;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.e, android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        super.onTextChanged(charSequence, i6, i7, i8);
        i(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public boolean performClick() {
        if (this.f9211g.q()) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f9216l != null) {
            if (this.f9216l.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    @Override // android.view.View
    public void setBackground(@NonNull Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(@ColorInt int i6) {
        if (f()) {
            this.f9211g.s(i6);
        } else {
            super.setBackgroundColor(i6);
        }
    }

    @Override // androidx.appcompat.widget.e, android.view.View
    public void setBackgroundDrawable(@NonNull Drawable drawable) {
        if (f()) {
            if (drawable != getBackground()) {
                Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
                this.f9211g.t();
                super.setBackgroundDrawable(drawable);
                return;
            }
            getBackground().setState(drawable.getState());
            return;
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.e, android.view.View
    public void setBackgroundResource(@DrawableRes int i6) {
        Drawable drawable;
        if (i6 != 0) {
            drawable = d.a.b(getContext(), i6);
        } else {
            drawable = null;
        }
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z6) {
        if (f()) {
            this.f9211g.u(z6);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z6) {
        if (a() && isEnabled() && this.f9221q != z6) {
            this.f9221q = z6;
            refreshDrawableState();
            if (getParent() instanceof MaterialButtonToggleGroup) {
                ((MaterialButtonToggleGroup) getParent()).m(this, this.f9221q);
            }
            if (!this.f9222r) {
                this.f9222r = true;
                Iterator it = this.f9212h.iterator();
                while (it.hasNext()) {
                    ((OnCheckedChangeListener) it.next()).a(this, this.f9221q);
                }
                this.f9222r = false;
            }
        }
    }

    public void setCornerRadius(@Px int i6) {
        if (f()) {
            this.f9211g.v(i6);
        }
    }

    public void setCornerRadiusResource(@DimenRes int i6) {
        if (f()) {
            setCornerRadius(getResources().getDimensionPixelSize(i6));
        }
    }

    @Override // android.view.View
    @RequiresApi
    public void setElevation(float f6) {
        super.setElevation(f6);
        if (f()) {
            this.f9211g.f().S(f6);
        }
    }

    public void setIcon(@Nullable Drawable drawable) {
        if (this.f9216l != drawable) {
            this.f9216l = drawable;
            h(true);
            i(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i6) {
        if (this.f9223s != i6) {
            this.f9223s = i6;
            i(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(@Px int i6) {
        if (this.f9220p != i6) {
            this.f9220p = i6;
            setCompoundDrawablePadding(i6);
        }
    }

    public void setIconResource(@DrawableRes int i6) {
        Drawable drawable;
        if (i6 != 0) {
            drawable = d.a.b(getContext(), i6);
        } else {
            drawable = null;
        }
        setIcon(drawable);
    }

    public void setIconSize(@Px int i6) {
        if (i6 >= 0) {
            if (this.f9217m != i6) {
                this.f9217m = i6;
                h(true);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("iconSize cannot be less than 0");
    }

    public void setIconTint(@Nullable ColorStateList colorStateList) {
        if (this.f9215k != colorStateList) {
            this.f9215k = colorStateList;
            h(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f9214j != mode) {
            this.f9214j = mode;
            h(false);
        }
    }

    public void setIconTintResource(@ColorRes int i6) {
        setIconTint(d.a.a(getContext(), i6));
    }

    public void setInsetBottom(@Dimension int i6) {
        this.f9211g.w(i6);
    }

    public void setInsetTop(@Dimension int i6) {
        this.f9211g.x(i6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setOnPressedChangeListenerInternal(@Nullable OnPressedChangeListener onPressedChangeListener) {
        this.f9213i = onPressedChangeListener;
    }

    @Override // android.view.View
    public void setPressed(boolean z6) {
        OnPressedChangeListener onPressedChangeListener = this.f9213i;
        if (onPressedChangeListener != null) {
            onPressedChangeListener.a(this, z6);
        }
        super.setPressed(z6);
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        if (f()) {
            this.f9211g.y(colorStateList);
        }
    }

    public void setRippleColorResource(@ColorRes int i6) {
        if (f()) {
            setRippleColor(d.a.a(getContext(), i6));
        }
    }

    @Override // com.google.android.material.shape.Shapeable
    public void setShapeAppearanceModel(@NonNull ShapeAppearanceModel shapeAppearanceModel) {
        if (f()) {
            this.f9211g.z(shapeAppearanceModel);
            return;
        }
        throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setShouldDrawSurfaceColorStroke(boolean z6) {
        if (f()) {
            this.f9211g.A(z6);
        }
    }

    public void setStrokeColor(@Nullable ColorStateList colorStateList) {
        if (f()) {
            this.f9211g.B(colorStateList);
        }
    }

    public void setStrokeColorResource(@ColorRes int i6) {
        if (f()) {
            setStrokeColor(d.a.a(getContext(), i6));
        }
    }

    public void setStrokeWidth(@Px int i6) {
        if (f()) {
            this.f9211g.C(i6);
        }
    }

    public void setStrokeWidthResource(@DimenRes int i6) {
        if (f()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i6));
        }
    }

    @Override // androidx.appcompat.widget.e
    @RestrictTo
    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        if (f()) {
            this.f9211g.D(colorStateList);
        } else {
            super.setSupportBackgroundTintList(colorStateList);
        }
    }

    @Override // androidx.appcompat.widget.e
    @RestrictTo
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        if (f()) {
            this.f9211g.E(mode);
        } else {
            super.setSupportBackgroundTintMode(mode);
        }
    }

    @Override // android.view.View
    @RequiresApi
    public void setTextAlignment(int i6) {
        super.setTextAlignment(i6);
        i(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z6) {
        this.f9211g.F(z6);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f9221q);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MaterialButton(Context context, AttributeSet attributeSet, int i6) {
        super(j3.a.c(context, attributeSet, i6, r4), attributeSet, i6);
        int i7 = f9210v;
        this.f9212h = new LinkedHashSet();
        this.f9221q = false;
        this.f9222r = false;
        Context context2 = getContext();
        TypedArray i8 = m.i(context2, attributeSet, k.f15055y2, i6, i7, new int[0]);
        this.f9220p = i8.getDimensionPixelSize(k.L2, 0);
        this.f9214j = ViewUtils.i(i8.getInt(k.O2, -1), PorterDuff.Mode.SRC_IN);
        this.f9215k = e3.b.a(getContext(), i8, k.N2);
        this.f9216l = e3.b.d(getContext(), i8, k.J2);
        this.f9223s = i8.getInteger(k.K2, 1);
        this.f9217m = i8.getDimensionPixelSize(k.M2, 0);
        a aVar = new a(this, ShapeAppearanceModel.e(context2, attributeSet, i6, i7).m());
        this.f9211g = aVar;
        aVar.r(i8);
        i8.recycle();
        setCompoundDrawablePadding(this.f9220p);
        h(this.f9216l != null);
    }
}
