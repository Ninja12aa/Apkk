package W3;

import K.k;
import T1.d;
import T1.e;
import T1.f;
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
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import c4.AbstractC0530k;
import com.linn.datcel.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import n4.AbstractC1008a;
import o4.C1035e;
import q.r;
import r2.AbstractC1192f;
import w0.AbstractC1404c;

/* loaded from: classes.dex */
public final class c extends r {

    /* renamed from: L, reason: collision with root package name */
    public static final int[] f7271L = {R.attr.state_indeterminate};

    /* renamed from: M, reason: collision with root package name */
    public static final int[] f7272M = {R.attr.state_error};

    /* renamed from: N, reason: collision with root package name */
    public static final int[][] f7273N = {new int[]{android.R.attr.state_enabled, R.attr.state_error}, new int[]{android.R.attr.state_enabled, android.R.attr.state_checked}, new int[]{android.R.attr.state_enabled, -16842912}, new int[]{-16842910, android.R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* renamed from: O, reason: collision with root package name */
    public static final int f7274O = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");

    /* renamed from: A, reason: collision with root package name */
    public boolean f7275A;

    /* renamed from: B, reason: collision with root package name */
    public ColorStateList f7276B;

    /* renamed from: C, reason: collision with root package name */
    public ColorStateList f7277C;

    /* renamed from: D, reason: collision with root package name */
    public PorterDuff.Mode f7278D;

    /* renamed from: E, reason: collision with root package name */
    public int f7279E;

    /* renamed from: F, reason: collision with root package name */
    public int[] f7280F;

    /* renamed from: G, reason: collision with root package name */
    public boolean f7281G;

    /* renamed from: H, reason: collision with root package name */
    public CharSequence f7282H;

    /* renamed from: I, reason: collision with root package name */
    public CompoundButton.OnCheckedChangeListener f7283I;

    /* renamed from: J, reason: collision with root package name */
    public final f f7284J;

    /* renamed from: K, reason: collision with root package name */
    public final a f7285K;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f7286e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedHashSet f7287f;

    /* renamed from: t, reason: collision with root package name */
    public ColorStateList f7288t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f7289u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f7290v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f7291w;

    /* renamed from: x, reason: collision with root package name */
    public CharSequence f7292x;

    /* renamed from: y, reason: collision with root package name */
    public Drawable f7293y;

    /* renamed from: z, reason: collision with root package name */
    public Drawable f7294z;

    public c(Context context, AttributeSet attributeSet) {
        super(AbstractC1008a.a(context, attributeSet, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox), attributeSet, R.attr.checkboxStyle);
        this.f7286e = new LinkedHashSet();
        this.f7287f = new LinkedHashSet();
        Context context2 = getContext();
        f fVar = new f(context2);
        Resources resources = context2.getResources();
        Resources.Theme theme = context2.getTheme();
        ThreadLocal threadLocal = k.f4012a;
        Drawable drawable = resources.getDrawable(R.drawable.mtrl_checkbox_button_checked_unchecked, theme);
        fVar.f6449a = drawable;
        drawable.setCallback(fVar.f6448f);
        new e(fVar.f6449a.getConstantState());
        this.f7284J = fVar;
        this.f7285K = new a(this);
        Context context3 = getContext();
        this.f7293y = getButtonDrawable();
        this.f7276B = getSuperButtonTintList();
        setSupportButtonTintList(null);
        int[] iArr = O3.a.f4998n;
        AbstractC0530k.a(context3, attributeSet, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox);
        AbstractC0530k.b(context3, attributeSet, iArr, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox, new int[0]);
        TypedArray obtainStyledAttributes = context3.obtainStyledAttributes(attributeSet, iArr, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox);
        C1035e c1035e = new C1035e(context3, obtainStyledAttributes);
        this.f7294z = c1035e.u(2);
        if (this.f7293y != null && D2.e.y(context3, R.attr.isMaterial3Theme, false)) {
            int resourceId = obtainStyledAttributes.getResourceId(0, 0);
            int resourceId2 = obtainStyledAttributes.getResourceId(1, 0);
            if (resourceId == f7274O && resourceId2 == 0) {
                super.setButtonDrawable((Drawable) null);
                this.f7293y = AbstractC1404c.l(context3, R.drawable.mtrl_checkbox_button);
                this.f7275A = true;
                if (this.f7294z == null) {
                    this.f7294z = AbstractC1404c.l(context3, R.drawable.mtrl_checkbox_button_icon);
                }
            }
        }
        this.f7277C = D3.c.F(context3, c1035e, 3);
        this.f7278D = AbstractC0530k.g(obtainStyledAttributes.getInt(4, -1), PorterDuff.Mode.SRC_IN);
        this.f7289u = obtainStyledAttributes.getBoolean(10, false);
        this.f7290v = obtainStyledAttributes.getBoolean(6, true);
        this.f7291w = obtainStyledAttributes.getBoolean(9, false);
        this.f7292x = obtainStyledAttributes.getText(8);
        if (obtainStyledAttributes.hasValue(7)) {
            setCheckedState(obtainStyledAttributes.getInt(7, 0));
        }
        c1035e.A();
        a();
    }

    private String getButtonStateDescription() {
        int i9 = this.f7279E;
        return i9 == 1 ? getResources().getString(R.string.mtrl_checkbox_state_description_checked) : i9 == 0 ? getResources().getString(R.string.mtrl_checkbox_state_description_unchecked) : getResources().getString(R.string.mtrl_checkbox_state_description_indeterminate);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f7288t == null) {
            int g2 = AbstractC1192f.g(this, R.attr.colorControlActivated);
            int g9 = AbstractC1192f.g(this, R.attr.colorError);
            int g10 = AbstractC1192f.g(this, R.attr.colorSurface);
            int g11 = AbstractC1192f.g(this, R.attr.colorOnSurface);
            this.f7288t = new ColorStateList(f7273N, new int[]{AbstractC1192f.l(1.0f, g10, g9), AbstractC1192f.l(1.0f, g10, g2), AbstractC1192f.l(0.54f, g10, g11), AbstractC1192f.l(0.38f, g10, g11), AbstractC1192f.l(0.38f, g10, g11)});
        }
        return this.f7288t;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.f7276B;
        return colorStateList != null ? colorStateList : super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    public final void a() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        R3.a aVar;
        Drawable drawable = this.f7293y;
        ColorStateList colorStateList3 = this.f7276B;
        PorterDuff.Mode buttonTintMode = getButtonTintMode();
        if (drawable == null) {
            drawable = null;
        } else if (colorStateList3 != null) {
            drawable = drawable.mutate();
            if (buttonTintMode != null) {
                drawable.setTintMode(buttonTintMode);
            }
        }
        this.f7293y = drawable;
        Drawable drawable2 = this.f7294z;
        ColorStateList colorStateList4 = this.f7277C;
        PorterDuff.Mode mode = this.f7278D;
        if (drawable2 == null) {
            drawable2 = null;
        } else if (colorStateList4 != null) {
            drawable2 = drawable2.mutate();
            if (mode != null) {
                drawable2.setTintMode(mode);
            }
        }
        this.f7294z = drawable2;
        if (this.f7275A) {
            f fVar = this.f7284J;
            if (fVar != null) {
                Drawable drawable3 = fVar.f6449a;
                a aVar2 = this.f7285K;
                if (drawable3 != null) {
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable3;
                    if (aVar2.f7268a == null) {
                        aVar2.f7268a = new T1.b(aVar2);
                    }
                    animatedVectorDrawable.unregisterAnimationCallback(aVar2.f7268a);
                }
                ArrayList arrayList = fVar.f6447e;
                d dVar = fVar.f6444b;
                if (arrayList != null && aVar2 != null) {
                    arrayList.remove(aVar2);
                    if (fVar.f6447e.size() == 0 && (aVar = fVar.f6446d) != null) {
                        dVar.f6440b.removeListener(aVar);
                        fVar.f6446d = null;
                    }
                }
                Drawable drawable4 = fVar.f6449a;
                if (drawable4 != null) {
                    AnimatedVectorDrawable animatedVectorDrawable2 = (AnimatedVectorDrawable) drawable4;
                    if (aVar2.f7268a == null) {
                        aVar2.f7268a = new T1.b(aVar2);
                    }
                    animatedVectorDrawable2.registerAnimationCallback(aVar2.f7268a);
                } else if (aVar2 != null) {
                    if (fVar.f6447e == null) {
                        fVar.f6447e = new ArrayList();
                    }
                    if (!fVar.f6447e.contains(aVar2)) {
                        fVar.f6447e.add(aVar2);
                        if (fVar.f6446d == null) {
                            fVar.f6446d = new R3.a(fVar, 2);
                        }
                        dVar.f6440b.addListener(fVar.f6446d);
                    }
                }
            }
            Drawable drawable5 = this.f7293y;
            if ((drawable5 instanceof AnimatedStateListDrawable) && fVar != null) {
                ((AnimatedStateListDrawable) drawable5).addTransition(R.id.checked, R.id.unchecked, fVar, false);
                ((AnimatedStateListDrawable) this.f7293y).addTransition(R.id.indeterminate, R.id.unchecked, fVar, false);
            }
        }
        Drawable drawable6 = this.f7293y;
        if (drawable6 != null && (colorStateList2 = this.f7276B) != null) {
            drawable6.setTintList(colorStateList2);
        }
        Drawable drawable7 = this.f7294z;
        if (drawable7 != null && (colorStateList = this.f7277C) != null) {
            drawable7.setTintList(colorStateList);
        }
        Drawable drawable8 = this.f7293y;
        Drawable drawable9 = this.f7294z;
        if (drawable8 == null) {
            drawable8 = drawable9;
        } else if (drawable9 != null) {
            int intrinsicWidth = drawable9.getIntrinsicWidth();
            if (intrinsicWidth == -1) {
                intrinsicWidth = drawable8.getIntrinsicWidth();
            }
            int intrinsicHeight = drawable9.getIntrinsicHeight();
            if (intrinsicHeight == -1) {
                intrinsicHeight = drawable8.getIntrinsicHeight();
            }
            if (intrinsicWidth > drawable8.getIntrinsicWidth() || intrinsicHeight > drawable8.getIntrinsicHeight()) {
                float f9 = intrinsicWidth / intrinsicHeight;
                if (f9 >= drawable8.getIntrinsicWidth() / drawable8.getIntrinsicHeight()) {
                    int intrinsicWidth2 = drawable8.getIntrinsicWidth();
                    intrinsicHeight = (int) (intrinsicWidth2 / f9);
                    intrinsicWidth = intrinsicWidth2;
                } else {
                    intrinsicHeight = drawable8.getIntrinsicHeight();
                    intrinsicWidth = (int) (f9 * intrinsicHeight);
                }
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawable8, drawable9});
            layerDrawable.setLayerSize(1, intrinsicWidth, intrinsicHeight);
            layerDrawable.setLayerGravity(1, 17);
            drawable8 = layerDrawable;
        }
        super.setButtonDrawable(drawable8);
        refreshDrawableState();
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.f7293y;
    }

    public Drawable getButtonIconDrawable() {
        return this.f7294z;
    }

    public ColorStateList getButtonIconTintList() {
        return this.f7277C;
    }

    public PorterDuff.Mode getButtonIconTintMode() {
        return this.f7278D;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.f7276B;
    }

    public int getCheckedState() {
        return this.f7279E;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.f7292x;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final boolean isChecked() {
        return this.f7279E == 1;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f7289u && this.f7276B == null && this.f7277C == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i9) {
        int[] copyOf;
        int[] onCreateDrawableState = super.onCreateDrawableState(i9 + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(onCreateDrawableState, f7271L);
        }
        if (this.f7291w) {
            View.mergeDrawableStates(onCreateDrawableState, f7272M);
        }
        int i10 = 0;
        while (true) {
            if (i10 >= onCreateDrawableState.length) {
                copyOf = Arrays.copyOf(onCreateDrawableState, onCreateDrawableState.length + 1);
                copyOf[onCreateDrawableState.length] = 16842912;
                break;
            }
            int i11 = onCreateDrawableState[i10];
            if (i11 == 16842912) {
                copyOf = onCreateDrawableState;
                break;
            }
            if (i11 == 0) {
                copyOf = (int[]) onCreateDrawableState.clone();
                copyOf[i10] = 16842912;
                break;
            }
            i10++;
        }
        this.f7280F = copyOf;
        return onCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable buttonDrawable;
        if (!this.f7290v || !TextUtils.isEmpty(getText()) || (buttonDrawable = getButtonDrawable()) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - buttonDrawable.getIntrinsicWidth()) / 2) * (AbstractC0530k.e(this) ? -1 : 1);
        int save = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(save);
        if (getBackground() != null) {
            Rect bounds = buttonDrawable.getBounds();
            getBackground().setHotspotBounds(bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && this.f7291w) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.f7292x));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        b bVar = (b) parcelable;
        super.onRestoreInstanceState(bVar.getSuperState());
        setCheckedState(bVar.f7270a);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        b bVar = new b(super.onSaveInstanceState());
        bVar.f7270a = getCheckedState();
        return bVar;
    }

    @Override // q.r, android.widget.CompoundButton
    public void setButtonDrawable(int i9) {
        setButtonDrawable(AbstractC1404c.l(getContext(), i9));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.f7294z = drawable;
        a();
    }

    public void setButtonIconDrawableResource(int i9) {
        setButtonIconDrawable(AbstractC1404c.l(getContext(), i9));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.f7277C == colorStateList) {
            return;
        }
        this.f7277C = colorStateList;
        a();
    }

    public void setButtonIconTintMode(PorterDuff.Mode mode) {
        if (this.f7278D == mode) {
            return;
        }
        this.f7278D = mode;
        a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.f7276B == colorStateList) {
            return;
        }
        this.f7276B = colorStateList;
        a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        a();
    }

    public void setCenterIfNoTextEnabled(boolean z8) {
        this.f7290v = z8;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z8) {
        setCheckedState(z8 ? 1 : 0);
    }

    public void setCheckedState(int i9) {
        AutofillManager autofillManager;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.f7279E != i9) {
            this.f7279E = i9;
            super.setChecked(i9 == 1);
            refreshDrawableState();
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30 && this.f7282H == null) {
                super.setStateDescription(getButtonStateDescription());
            }
            if (this.f7281G) {
                return;
            }
            this.f7281G = true;
            LinkedHashSet linkedHashSet = this.f7287f;
            if (linkedHashSet != null) {
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    it.next().getClass();
                    throw new ClassCastException();
                }
            }
            if (this.f7279E != 2 && (onCheckedChangeListener = this.f7283I) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            if (i10 >= 26 && (autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class)) != null) {
                autofillManager.notifyValueChanged(this);
            }
            this.f7281G = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z8) {
        super.setEnabled(z8);
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.f7292x = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i9) {
        setErrorAccessibilityLabel(i9 != 0 ? getResources().getText(i9) : null);
    }

    public void setErrorShown(boolean z8) {
        if (this.f7291w == z8) {
            return;
        }
        this.f7291w = z8;
        refreshDrawableState();
        Iterator it = this.f7286e.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f7283I = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.f7282H = charSequence;
        if (charSequence != null) {
            super.setStateDescription(charSequence);
        } else {
            if (Build.VERSION.SDK_INT < 30 || charSequence != null) {
                return;
            }
            super.setStateDescription(getButtonStateDescription());
        }
    }

    public void setUseMaterialThemeColors(boolean z8) {
        this.f7289u = z8;
        if (z8) {
            setButtonTintList(getMaterialThemeColorsTintList());
        } else {
            setButtonTintList(null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // q.r, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.f7293y = drawable;
        this.f7275A = false;
        a();
    }
}
