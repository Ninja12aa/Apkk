package com.google.android.material.checkbox;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.appcompat.widget.f;
import androidx.appcompat.widget.p0;
import androidx.core.widget.c;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.internal.m;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.LinkedHashSet;
import t2.e;
import t2.i;
import t2.j;
import t2.k;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class MaterialCheckBox extends f {
    private static final int B = j.f14874n;
    private static final int[] C = {t2.b.T};
    private static final int[] D;
    private static final int[][] E;
    private static final int F;
    private final Animatable2Compat.a A;

    /* renamed from: h, reason: collision with root package name */
    private final LinkedHashSet f9266h;

    /* renamed from: i, reason: collision with root package name */
    private final LinkedHashSet f9267i;

    /* renamed from: j, reason: collision with root package name */
    private ColorStateList f9268j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f9269k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f9270l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f9271m;

    /* renamed from: n, reason: collision with root package name */
    private CharSequence f9272n;

    /* renamed from: o, reason: collision with root package name */
    private Drawable f9273o;

    /* renamed from: p, reason: collision with root package name */
    private Drawable f9274p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f9275q;

    /* renamed from: r, reason: collision with root package name */
    ColorStateList f9276r;

    /* renamed from: s, reason: collision with root package name */
    ColorStateList f9277s;

    /* renamed from: t, reason: collision with root package name */
    private PorterDuff.Mode f9278t;

    /* renamed from: u, reason: collision with root package name */
    private int f9279u;

    /* renamed from: v, reason: collision with root package name */
    private int[] f9280v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f9281w;

    /* renamed from: x, reason: collision with root package name */
    private CharSequence f9282x;

    /* renamed from: y, reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f9283y;

    /* renamed from: z, reason: collision with root package name */
    private final androidx.vectordrawable.graphics.drawable.b f9284z;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface CheckedState {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface OnCheckedStateChangedListener {
        void a(MaterialCheckBox materialCheckBox, int i6);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface OnErrorChangedListener {
        void a(MaterialCheckBox materialCheckBox, boolean z6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class SavedState extends View.BaseSavedState {

        @NonNull
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: b, reason: collision with root package name */
        int f9285b;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i6) {
                return new SavedState[i6];
            }
        }

        /* synthetic */ SavedState(Parcel parcel, a aVar) {
            this(parcel);
        }

        private String a() {
            int i6 = this.f9285b;
            if (i6 != 1) {
                if (i6 != 2) {
                    return "unchecked";
                }
                return "indeterminate";
            }
            return "checked";
        }

        public String toString() {
            return "MaterialCheckBox.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " CheckedState=" + a() + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeValue(Integer.valueOf(this.f9285b));
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.f9285b = ((Integer) parcel.readValue(getClass().getClassLoader())).intValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a extends Animatable2Compat.a {
        a() {
        }

        @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat.a
        public void b(Drawable drawable) {
            super.b(drawable);
            ColorStateList colorStateList = MaterialCheckBox.this.f9276r;
            if (colorStateList != null) {
                androidx.core.graphics.drawable.a.o(drawable, colorStateList);
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat.a
        public void c(Drawable drawable) {
            super.c(drawable);
            MaterialCheckBox materialCheckBox = MaterialCheckBox.this;
            ColorStateList colorStateList = materialCheckBox.f9276r;
            if (colorStateList != null) {
                androidx.core.graphics.drawable.a.n(drawable, colorStateList.getColorForState(materialCheckBox.f9280v, MaterialCheckBox.this.f9276r.getDefaultColor()));
            }
        }
    }

    static {
        int i6 = t2.b.S;
        D = new int[]{i6};
        E = new int[][]{new int[]{R.attr.state_enabled, i6}, new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
        F = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");
    }

    public MaterialCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, t2.b.f14712d);
    }

    private boolean c(p0 p0Var) {
        int n6 = p0Var.n(k.f15028u3, 0);
        int n7 = p0Var.n(k.f15035v3, 0);
        if (n6 != F || n7 != 0) {
            return false;
        }
        return true;
    }

    private void e() {
        this.f9273o = y2.a.b(this.f9273o, this.f9276r, c.c(this));
        this.f9274p = y2.a.b(this.f9274p, this.f9277s, this.f9278t);
        g();
        h();
        super.setButtonDrawable(y2.a.a(this.f9273o, this.f9274p));
        refreshDrawableState();
    }

    private void f() {
        if (Build.VERSION.SDK_INT >= 30 && this.f9282x == null) {
            super.setStateDescription(getButtonStateDescription());
        }
    }

    private void g() {
        androidx.vectordrawable.graphics.drawable.b bVar;
        if (this.f9275q) {
            androidx.vectordrawable.graphics.drawable.b bVar2 = this.f9284z;
            if (bVar2 != null) {
                bVar2.g(this.A);
                this.f9284z.c(this.A);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                Drawable drawable = this.f9273o;
                if ((drawable instanceof AnimatedStateListDrawable) && (bVar = this.f9284z) != null) {
                    int i6 = t2.f.f14782b;
                    int i7 = t2.f.V;
                    ((AnimatedStateListDrawable) drawable).addTransition(i6, i7, bVar, false);
                    ((AnimatedStateListDrawable) this.f9273o).addTransition(t2.f.f14788h, i7, this.f9284z, false);
                }
            }
        }
    }

    @NonNull
    private String getButtonStateDescription() {
        int i6 = this.f9279u;
        if (i6 == 1) {
            return getResources().getString(i.f14842h);
        }
        if (i6 == 0) {
            return getResources().getString(i.f14844j);
        }
        return getResources().getString(i.f14843i);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f9268j == null) {
            int[][] iArr = E;
            int[] iArr2 = new int[iArr.length];
            int d6 = com.google.android.material.color.a.d(this, t2.b.f14714f);
            int d7 = com.google.android.material.color.a.d(this, t2.b.f14716h);
            int d8 = com.google.android.material.color.a.d(this, t2.b.f14720l);
            int d9 = com.google.android.material.color.a.d(this, t2.b.f14717i);
            iArr2[0] = com.google.android.material.color.a.i(d8, d7, 1.0f);
            iArr2[1] = com.google.android.material.color.a.i(d8, d6, 1.0f);
            iArr2[2] = com.google.android.material.color.a.i(d8, d9, 0.54f);
            iArr2[3] = com.google.android.material.color.a.i(d8, d9, 0.38f);
            iArr2[4] = com.google.android.material.color.a.i(d8, d9, 0.38f);
            this.f9268j = new ColorStateList(iArr, iArr2);
        }
        return this.f9268j;
    }

    @Nullable
    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.f9276r;
        if (colorStateList != null) {
            return colorStateList;
        }
        if (super.getButtonTintList() != null) {
            return super.getButtonTintList();
        }
        return getSupportButtonTintList();
    }

    private void h() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        Drawable drawable = this.f9273o;
        if (drawable != null && (colorStateList2 = this.f9276r) != null) {
            androidx.core.graphics.drawable.a.o(drawable, colorStateList2);
        }
        Drawable drawable2 = this.f9274p;
        if (drawable2 != null && (colorStateList = this.f9277s) != null) {
            androidx.core.graphics.drawable.a.o(drawable2, colorStateList);
        }
    }

    public boolean d() {
        return this.f9271m;
    }

    @Override // android.widget.CompoundButton
    @Nullable
    public Drawable getButtonDrawable() {
        return this.f9273o;
    }

    @Nullable
    public Drawable getButtonIconDrawable() {
        return this.f9274p;
    }

    @Nullable
    public ColorStateList getButtonIconTintList() {
        return this.f9277s;
    }

    @NonNull
    public PorterDuff.Mode getButtonIconTintMode() {
        return this.f9278t;
    }

    @Override // android.widget.CompoundButton
    @Nullable
    public ColorStateList getButtonTintList() {
        return this.f9276r;
    }

    public int getCheckedState() {
        return this.f9279u;
    }

    @Nullable
    public CharSequence getErrorAccessibilityLabel() {
        return this.f9272n;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public boolean isChecked() {
        if (this.f9279u == 1) {
            return true;
        }
        return false;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f9269k && this.f9276r == null && this.f9277s == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i6) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i6 + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(onCreateDrawableState, C);
        }
        if (d()) {
            View.mergeDrawableStates(onCreateDrawableState, D);
        }
        this.f9280v = y2.a.d(onCreateDrawableState);
        i();
        return onCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        Drawable a7;
        int i6;
        if (this.f9270l && TextUtils.isEmpty(getText()) && (a7 = c.a(this)) != null) {
            if (ViewUtils.h(this)) {
                i6 = -1;
            } else {
                i6 = 1;
            }
            int width = ((getWidth() - a7.getIntrinsicWidth()) / 2) * i6;
            int save = canvas.save();
            canvas.translate(width, 0.0f);
            super.onDraw(canvas);
            canvas.restoreToCount(save);
            if (getBackground() != null) {
                Rect bounds = a7.getBounds();
                androidx.core.graphics.drawable.a.l(getBackground(), bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
                return;
            }
            return;
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && d()) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.f9272n));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setCheckedState(savedState.f9285b);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f9285b = getCheckedState();
        return savedState;
    }

    @Override // androidx.appcompat.widget.f, android.widget.CompoundButton
    public void setButtonDrawable(@DrawableRes int i6) {
        setButtonDrawable(d.a.b(getContext(), i6));
    }

    public void setButtonIconDrawable(@Nullable Drawable drawable) {
        this.f9274p = drawable;
        e();
    }

    public void setButtonIconDrawableResource(@DrawableRes int i6) {
        setButtonIconDrawable(d.a.b(getContext(), i6));
    }

    public void setButtonIconTintList(@Nullable ColorStateList colorStateList) {
        if (this.f9277s == colorStateList) {
            return;
        }
        this.f9277s = colorStateList;
        e();
    }

    public void setButtonIconTintMode(@NonNull PorterDuff.Mode mode) {
        if (this.f9278t == mode) {
            return;
        }
        this.f9278t = mode;
        e();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(@Nullable ColorStateList colorStateList) {
        if (this.f9276r == colorStateList) {
            return;
        }
        this.f9276r = colorStateList;
        e();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(@Nullable PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        e();
    }

    public void setCenterIfNoTextEnabled(boolean z6) {
        this.f9270l = z6;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z6) {
        setCheckedState(z6 ? 1 : 0);
    }

    public void setCheckedState(int i6) {
        boolean z6;
        AutofillManager a7;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.f9279u != i6) {
            this.f9279u = i6;
            if (i6 == 1) {
                z6 = true;
            } else {
                z6 = false;
            }
            super.setChecked(z6);
            refreshDrawableState();
            f();
            if (!this.f9281w) {
                this.f9281w = true;
                LinkedHashSet linkedHashSet = this.f9267i;
                if (linkedHashSet != null) {
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        ((OnCheckedStateChangedListener) it.next()).a(this, this.f9279u);
                    }
                }
                if (this.f9279u != 2 && (onCheckedChangeListener = this.f9283y) != null) {
                    onCheckedChangeListener.onCheckedChanged(this, isChecked());
                }
                if (Build.VERSION.SDK_INT >= 26 && (a7 = b.a(getContext().getSystemService(com.google.android.material.checkbox.a.a()))) != null) {
                    a7.notifyValueChanged(this);
                }
                this.f9281w = false;
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z6) {
        super.setEnabled(z6);
        i();
    }

    public void setErrorAccessibilityLabel(@Nullable CharSequence charSequence) {
        this.f9272n = charSequence;
    }

    public void setErrorAccessibilityLabelResource(@StringRes int i6) {
        CharSequence charSequence;
        if (i6 != 0) {
            charSequence = getResources().getText(i6);
        } else {
            charSequence = null;
        }
        setErrorAccessibilityLabel(charSequence);
    }

    public void setErrorShown(boolean z6) {
        if (this.f9271m != z6) {
            this.f9271m = z6;
            refreshDrawableState();
            Iterator it = this.f9266h.iterator();
            while (it.hasNext()) {
                ((OnErrorChangedListener) it.next()).a(this, this.f9271m);
            }
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(@Nullable CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f9283y = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    @RequiresApi
    public void setStateDescription(@Nullable CharSequence charSequence) {
        this.f9282x = charSequence;
        if (charSequence == null) {
            f();
        } else {
            super.setStateDescription(charSequence);
        }
    }

    public void setUseMaterialThemeColors(boolean z6) {
        this.f9269k = z6;
        if (z6) {
            c.d(this, getMaterialThemeColorsTintList());
        } else {
            c.d(this, null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MaterialCheckBox(Context context, AttributeSet attributeSet, int i6) {
        super(j3.a.c(context, attributeSet, i6, r4), attributeSet, i6);
        int i7 = B;
        this.f9266h = new LinkedHashSet();
        this.f9267i = new LinkedHashSet();
        this.f9284z = androidx.vectordrawable.graphics.drawable.b.a(getContext(), e.f14775e);
        this.A = new a();
        Context context2 = getContext();
        this.f9273o = c.a(this);
        this.f9276r = getSuperButtonTintList();
        setSupportButtonTintList(null);
        p0 j6 = m.j(context2, attributeSet, k.f15021t3, i6, i7, new int[0]);
        this.f9274p = j6.g(k.f15042w3);
        if (this.f9273o != null && m.g(context2) && c(j6)) {
            super.setButtonDrawable((Drawable) null);
            this.f9273o = d.a.b(context2, e.f14774d);
            this.f9275q = true;
            if (this.f9274p == null) {
                this.f9274p = d.a.b(context2, e.f14776f);
            }
        }
        this.f9277s = e3.b.b(context2, j6, k.f15049x3);
        this.f9278t = ViewUtils.i(j6.k(k.f15056y3, -1), PorterDuff.Mode.SRC_IN);
        this.f9269k = j6.a(k.D3, false);
        this.f9270l = j6.a(k.f15063z3, true);
        this.f9271m = j6.a(k.C3, false);
        this.f9272n = j6.p(k.B3);
        int i8 = k.A3;
        if (j6.s(i8)) {
            setCheckedState(j6.k(i8, 0));
        }
        j6.w();
        e();
    }

    @Override // androidx.appcompat.widget.f, android.widget.CompoundButton
    public void setButtonDrawable(@Nullable Drawable drawable) {
        this.f9273o = drawable;
        this.f9275q = false;
        e();
    }

    private void i() {
    }
}
