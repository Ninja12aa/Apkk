package p149j6;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p253q.C3161f;
import p253q.d0;
import p308t6.s;
import p308t6.v;
import p398z1.e;

/* JADX INFO: compiled from: MaterialCheckBox.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends C3161f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinkedHashSet<c> f30552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final LinkedHashSet<b> f30553f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f30554g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f30555h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f30556i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f30557j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f30558k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f30559l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Drawable f30560m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f30561n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ColorStateList f30562o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ColorStateList f30563p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public PorterDuff.Mode f30564q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f30565r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int[] f30566s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f30567t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public CharSequence f30568u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public CompoundButton.OnCheckedChangeListener f30569v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final p398z1.d f30570w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final C0372a f30571x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f30550y = {R.attr.state_indeterminate};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f30551z = {R.attr.state_error};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final int[][] f30548A = {new int[]{android.R.attr.state_enabled, R.attr.state_error}, new int[]{android.R.attr.state_enabled, android.R.attr.state_checked}, new int[]{android.R.attr.state_enabled, -16842912}, new int[]{-16842910, android.R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    @SuppressLint({"DiscouragedApi"})
    public static final int f30549B = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");

    /* JADX INFO: renamed from: j6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MaterialCheckBox.java */
    public class C0372a extends p398z1.c {
        public C0372a() {
        }

        @Override // p398z1.c
        public final void a(Drawable drawable) {
            ColorStateList colorStateList = a.this.f30562o;
            if (colorStateList != null) {
                p334v0.a.C0478a.h(drawable, colorStateList);
            }
        }

        @Override // p398z1.c
        public final void b(Drawable drawable) {
            a aVar = a.this;
            ColorStateList colorStateList = aVar.f30562o;
            if (colorStateList != null) {
                p334v0.a.C0478a.g(drawable, colorStateList.getColorForState(aVar.f30566s, colorStateList.getDefaultColor()));
            }
        }
    }

    /* JADX INFO: compiled from: MaterialCheckBox.java */
    public interface b {
        void a();
    }

    /* JADX INFO: compiled from: MaterialCheckBox.java */
    public interface c {
        void a();
    }

    /* JADX INFO: compiled from: MaterialCheckBox.java */
    public static class d extends View.BaseSavedState {

        @NonNull
        public static final Parcelable.Creator<d> CREATOR = new C0373a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f30573a;

        /* JADX INFO: renamed from: j6.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MaterialCheckBox.java */
        public class C0373a implements Parcelable.Creator<d> {
            @Override // android.os.Parcelable.Creator
            public final d createFromParcel(Parcel parcel) {
                return new d(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public final d[] newArray(int i10) {
                return new d[i10];
            }
        }

        private d(Parcel parcel) {
            super(parcel);
            this.f30573a = ((Integer) parcel.readValue(getClass().getClassLoader())).intValue();
        }

        public /* synthetic */ d(Parcel parcel, C0372a c0372a) {
            this(parcel);
        }

        public d(Parcelable parcelable) {
            super(parcelable);
        }

        @NonNull
        public final String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder("MaterialCheckBox.SavedState{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" CheckedState=");
            int i10 = this.f30573a;
            if (i10 != 1) {
                str = i10 != 2 ? "unchecked" : "indeterminate";
            } else {
                str = "checked";
            }
            return p246p8.a.h(str, "}", sb2);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeValue(Integer.valueOf(this.f30573a));
        }
    }

    public a(Context context) {
        this(context, null);
    }

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.checkboxStyle);
    }

    public a(Context context, AttributeSet attributeSet, int i10) {
        super(H6.a.a(context, attributeSet, i10, R.style.Widget_MaterialComponents_CompoundButton_CheckBox), attributeSet, i10);
        this.f30552e = new LinkedHashSet<>();
        this.f30553f = new LinkedHashSet<>();
        this.f30570w = p398z1.d.a(getContext());
        this.f30571x = new C0372a();
        Context context2 = getContext();
        this.f30559l = K0.c.a(this);
        this.f30562o = getSuperButtonTintList();
        setSupportButtonTintList(null);
        int[] iArr = p006a6.a.f10574x;
        s.a(context2, attributeSet, i10, R.style.Widget_MaterialComponents_CompoundButton_CheckBox);
        s.b(context2, attributeSet, iArr, i10, R.style.Widget_MaterialComponents_CompoundButton_CheckBox, new int[0]);
        d0 d0VarG = d0.g(context2, attributeSet, iArr, i10, R.style.Widget_MaterialComponents_CompoundButton_CheckBox);
        this.f30560m = d0VarG.b(2);
        Drawable drawable = this.f30559l;
        TypedArray typedArray = d0VarG.f34760b;
        if (drawable != null && p371x6.b.b(context2, R.attr.isMaterial3Theme, false)) {
            int resourceId = typedArray.getResourceId(0, 0);
            int resourceId2 = typedArray.getResourceId(1, 0);
            if (resourceId == f30549B && resourceId2 == 0) {
                super.setButtonDrawable((Drawable) null);
                this.f30559l = p175l.a.a(context2, R.drawable.mtrl_checkbox_button);
                this.f30561n = true;
                if (this.f30560m == null) {
                    this.f30560m = p175l.a.a(context2, R.drawable.mtrl_checkbox_button_icon);
                }
            }
        }
        this.f30563p = p371x6.c.b(context2, d0VarG, 3);
        this.f30564q = v.d(typedArray.getInt(4, -1), PorterDuff.Mode.SRC_IN);
        this.f30555h = typedArray.getBoolean(10, false);
        this.f30556i = typedArray.getBoolean(6, true);
        this.f30557j = typedArray.getBoolean(9, false);
        this.f30558k = typedArray.getText(8);
        if (typedArray.hasValue(7)) {
            setCheckedState(typedArray.getInt(7, 0));
        }
        d0VarG.h();
        b();
    }

    @NonNull
    private String getButtonStateDescription() {
        int i10 = this.f30565r;
        if (i10 == 1) {
            return getResources().getString(R.string.mtrl_checkbox_state_description_checked);
        }
        return i10 == 0 ? getResources().getString(R.string.mtrl_checkbox_state_description_unchecked) : getResources().getString(R.string.mtrl_checkbox_state_description_indeterminate);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f30554g == null) {
            int iA = p212n6.a.a(R.attr.colorControlActivated, this);
            int iA2 = p212n6.a.a(R.attr.colorError, this);
            int iA3 = p212n6.a.a(R.attr.colorSurface, this);
            int iA4 = p212n6.a.a(R.attr.colorOnSurface, this);
            this.f30554g = new ColorStateList(f30548A, new int[]{p212n6.a.d(iA3, iA2, 1.0f), p212n6.a.d(iA3, iA, 1.0f), p212n6.a.d(iA3, iA4, 0.54f), p212n6.a.d(iA3, iA4, 0.38f), p212n6.a.d(iA3, iA4, 0.38f)});
        }
        return this.f30554g;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.f30562o;
        if (colorStateList != null) {
            return colorStateList;
        }
        return super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    public final void b() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        e eVar;
        Drawable drawableMutate = this.f30559l;
        ColorStateList colorStateList3 = this.f30562o;
        PorterDuff.Mode modeB = K0.b.b(this);
        if (drawableMutate == null) {
            drawableMutate = null;
        } else if (colorStateList3 != null) {
            drawableMutate = drawableMutate.mutate();
            if (modeB != null) {
                p334v0.a.C0478a.i(drawableMutate, modeB);
            }
        }
        this.f30559l = drawableMutate;
        Drawable drawableMutate2 = this.f30560m;
        ColorStateList colorStateList4 = this.f30563p;
        PorterDuff.Mode mode = this.f30564q;
        if (drawableMutate2 == null) {
            drawableMutate2 = null;
        } else if (colorStateList4 != null) {
            drawableMutate2 = drawableMutate2.mutate();
            if (mode != null) {
                p334v0.a.C0478a.i(drawableMutate2, mode);
            }
        }
        this.f30560m = drawableMutate2;
        if (this.f30561n) {
            p398z1.d dVar = this.f30570w;
            if (dVar != null) {
                Drawable drawable = dVar.f38152a;
                C0372a c0372a = this.f30571x;
                if (drawable != null) {
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
                    if (c0372a.f38139a == null) {
                        c0372a.f38139a = new p398z1.b(c0372a);
                    }
                    animatedVectorDrawable.unregisterAnimationCallback(c0372a.f38139a);
                }
                ArrayList<p398z1.c> arrayList = dVar.f38143e;
                z1.d.b bVar = dVar.f38140b;
                if (arrayList != null && c0372a != null) {
                    arrayList.remove(c0372a);
                    if (dVar.f38143e.size() == 0 && (eVar = dVar.f38142d) != null) {
                        bVar.f38147b.removeListener(eVar);
                        dVar.f38142d = null;
                    }
                }
                Drawable drawable2 = dVar.f38152a;
                if (drawable2 != null) {
                    AnimatedVectorDrawable animatedVectorDrawable2 = (AnimatedVectorDrawable) drawable2;
                    if (c0372a.f38139a == null) {
                        c0372a.f38139a = new p398z1.b(c0372a);
                    }
                    animatedVectorDrawable2.registerAnimationCallback(c0372a.f38139a);
                } else if (c0372a != null) {
                    if (dVar.f38143e == null) {
                        dVar.f38143e = new ArrayList<>();
                    }
                    if (!dVar.f38143e.contains(c0372a)) {
                        dVar.f38143e.add(c0372a);
                        if (dVar.f38142d == null) {
                            dVar.f38142d = new e(dVar);
                        }
                        bVar.f38147b.addListener(dVar.f38142d);
                    }
                }
            }
            Drawable drawable3 = this.f30559l;
            if ((drawable3 instanceof AnimatedStateListDrawable) && dVar != null) {
                ((AnimatedStateListDrawable) drawable3).addTransition(R.id.checked, R.id.unchecked, dVar, false);
                ((AnimatedStateListDrawable) this.f30559l).addTransition(R.id.indeterminate, R.id.unchecked, dVar, false);
            }
        }
        Drawable drawable4 = this.f30559l;
        if (drawable4 != null && (colorStateList2 = this.f30562o) != null) {
            p334v0.a.C0478a.h(drawable4, colorStateList2);
        }
        Drawable drawable5 = this.f30560m;
        if (drawable5 != null && (colorStateList = this.f30563p) != null) {
            p334v0.a.C0478a.h(drawable5, colorStateList);
        }
        Drawable drawable6 = this.f30559l;
        Drawable drawable7 = this.f30560m;
        if (drawable6 == null) {
            drawable6 = drawable7;
        } else if (drawable7 != null) {
            int intrinsicWidth = drawable7.getIntrinsicWidth();
            if (intrinsicWidth == -1) {
                intrinsicWidth = drawable6.getIntrinsicWidth();
            }
            int intrinsicHeight = drawable7.getIntrinsicHeight();
            if (intrinsicHeight == -1) {
                intrinsicHeight = drawable6.getIntrinsicHeight();
            }
            if (intrinsicWidth > drawable6.getIntrinsicWidth() || intrinsicHeight > drawable6.getIntrinsicHeight()) {
                float f10 = intrinsicWidth / intrinsicHeight;
                if (f10 >= drawable6.getIntrinsicWidth() / drawable6.getIntrinsicHeight()) {
                    int intrinsicWidth2 = drawable6.getIntrinsicWidth();
                    intrinsicHeight = (int) (intrinsicWidth2 / f10);
                    intrinsicWidth = intrinsicWidth2;
                } else {
                    intrinsicHeight = drawable6.getIntrinsicHeight();
                    intrinsicWidth = (int) (f10 * intrinsicHeight);
                }
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawable6, drawable7});
            layerDrawable.setLayerSize(1, intrinsicWidth, intrinsicHeight);
            layerDrawable.setLayerGravity(1, 17);
            drawable6 = layerDrawable;
        }
        super.setButtonDrawable(drawable6);
        refreshDrawableState();
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.f30559l;
    }

    public Drawable getButtonIconDrawable() {
        return this.f30560m;
    }

    public ColorStateList getButtonIconTintList() {
        return this.f30563p;
    }

    @NonNull
    public PorterDuff.Mode getButtonIconTintMode() {
        return this.f30564q;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.f30562o;
    }

    public int getCheckedState() {
        return this.f30565r;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.f30558k;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final boolean isChecked() {
        return this.f30565r == 1;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f30555h && this.f30562o == null && this.f30563p == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        int[] iArrCopyOf;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f30550y);
        }
        if (this.f30557j) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f30551z);
        }
        for (int i11 = 0; i11 < iArrOnCreateDrawableState.length; i11++) {
            int i12 = iArrOnCreateDrawableState[i11];
            if (i12 == 16842912) {
                iArrCopyOf = iArrOnCreateDrawableState;
            } else if (i12 == 0) {
                iArrCopyOf = (int[]) iArrOnCreateDrawableState.clone();
                iArrCopyOf[i11] = 16842912;
            }
            this.f30566s = iArrCopyOf;
            return iArrOnCreateDrawableState;
        }
        iArrCopyOf = Arrays.copyOf(iArrOnCreateDrawableState, iArrOnCreateDrawableState.length + 1);
        iArrCopyOf[iArrOnCreateDrawableState.length] = 16842912;
        this.f30566s = iArrCopyOf;
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable drawableA;
        if (!this.f30556i || !TextUtils.isEmpty(getText()) || (drawableA = K0.c.a(this)) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - drawableA.getIntrinsicWidth()) / 2) * (v.c(this) ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = drawableA.getBounds();
            p334v0.a.C0478a.f(getBackground(), bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && this.f30557j) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.f30558k));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof d)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        d dVar = (d) parcelable;
        super.onRestoreInstanceState(dVar.getSuperState());
        setCheckedState(dVar.f30573a);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        d dVar = new d(super.onSaveInstanceState());
        dVar.f30573a = getCheckedState();
        return dVar;
    }

    @Override // p253q.C3161f, android.widget.CompoundButton
    public void setButtonDrawable(int i10) {
        setButtonDrawable(p175l.a.a(getContext(), i10));
    }

    @Override // p253q.C3161f, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.f30559l = drawable;
        this.f30561n = false;
        b();
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.f30560m = drawable;
        b();
    }

    public void setButtonIconDrawableResource(int i10) {
        setButtonIconDrawable(p175l.a.a(getContext(), i10));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.f30563p == colorStateList) {
            return;
        }
        this.f30563p = colorStateList;
        b();
    }

    public void setButtonIconTintMode(@NonNull PorterDuff.Mode mode) {
        if (this.f30564q == mode) {
            return;
        }
        this.f30564q = mode;
        b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.f30562o == colorStateList) {
            return;
        }
        this.f30562o = colorStateList;
        b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        b();
    }

    public void setCenterIfNoTextEnabled(boolean z10) {
        this.f30556i = z10;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        setCheckedState(z10 ? 1 : 0);
    }

    public void setCheckedState(int i10) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.f30565r != i10) {
            this.f30565r = i10;
            super.setChecked(i10 == 1);
            refreshDrawableState();
            if (Build.VERSION.SDK_INT >= 30 && this.f30568u == null) {
                super.setStateDescription(getButtonStateDescription());
            }
            if (this.f30567t) {
                return;
            }
            this.f30567t = true;
            LinkedHashSet<b> linkedHashSet = this.f30553f;
            if (linkedHashSet != null) {
                Iterator<b> it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    it.next().a();
                }
            }
            if (this.f30565r != 2 && (onCheckedChangeListener = this.f30569v) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            AutofillManager autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class);
            if (autofillManager != null) {
                autofillManager.notifyValueChanged(this);
            }
            this.f30567t = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.f30558k = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i10) {
        setErrorAccessibilityLabel(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setErrorShown(boolean z10) {
        if (this.f30557j == z10) {
            return;
        }
        this.f30557j = z10;
        refreshDrawableState();
        Iterator<c> it = this.f30552e.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f30569v = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.f30568u = charSequence;
        if (charSequence != null) {
            super.setStateDescription(charSequence);
        } else {
            if (Build.VERSION.SDK_INT < 30 || charSequence != null) {
                return;
            }
            super.setStateDescription(getButtonStateDescription());
        }
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.f30555h = z10;
        if (z10) {
            K0.b.c(this, getMaterialThemeColorsTintList());
        } else {
            K0.b.c(this, null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }
}
