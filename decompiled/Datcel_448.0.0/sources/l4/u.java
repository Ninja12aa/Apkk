package l4;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.Filterable;
import android.widget.ListAdapter;
import c4.AbstractC0530k;
import com.google.android.material.textfield.TextInputLayout;
import com.linn.datcel.R;
import java.util.Locale;
import n4.AbstractC1008a;
import org.apache.tika.utils.StringUtils;
import q.C1130p;
import q.F0;

/* loaded from: classes.dex */
public final class u extends C1130p {

    /* renamed from: e, reason: collision with root package name */
    public final F0 f14138e;

    /* renamed from: f, reason: collision with root package name */
    public final AccessibilityManager f14139f;

    /* renamed from: t, reason: collision with root package name */
    public final Rect f14140t;

    /* renamed from: u, reason: collision with root package name */
    public final int f14141u;

    /* renamed from: v, reason: collision with root package name */
    public final float f14142v;

    /* renamed from: w, reason: collision with root package name */
    public ColorStateList f14143w;

    /* renamed from: x, reason: collision with root package name */
    public int f14144x;

    /* renamed from: y, reason: collision with root package name */
    public ColorStateList f14145y;

    public u(Context context, AttributeSet attributeSet) {
        super(AbstractC1008a.a(context, attributeSet, R.attr.autoCompleteTextViewStyle, 0), attributeSet);
        this.f14140t = new Rect();
        Context context2 = getContext();
        TypedArray f9 = AbstractC0530k.f(context2, attributeSet, O3.a.f4995i, R.attr.autoCompleteTextViewStyle, R.style.Widget_AppCompat_AutoCompleteTextView, new int[0]);
        if (f9.hasValue(0) && f9.getInt(0, 0) == 0) {
            setKeyListener(null);
        }
        this.f14141u = f9.getResourceId(3, R.layout.mtrl_auto_complete_simple_item);
        this.f14142v = f9.getDimensionPixelOffset(1, R.dimen.mtrl_exposed_dropdown_menu_popup_elevation);
        if (f9.hasValue(2)) {
            this.f14143w = ColorStateList.valueOf(f9.getColor(2, 0));
        }
        this.f14144x = f9.getColor(4, 0);
        this.f14145y = D3.c.E(context2, f9, 5);
        this.f14139f = (AccessibilityManager) context2.getSystemService("accessibility");
        F0 f02 = new F0(context2, null, R.attr.listPopupWindowStyle);
        this.f14138e = f02;
        f02.f15138L = true;
        f02.f15139M.setFocusable(true);
        f02.f15128B = this;
        f02.f15139M.setInputMethodMode(2);
        f02.p(getAdapter());
        f02.f15129C = new s(this, 0);
        if (f9.hasValue(6)) {
            setSimpleItems(f9.getResourceId(6, 0));
        }
        f9.recycle();
    }

    public static void a(u uVar, Object obj) {
        uVar.setText(uVar.convertSelectionToString(obj), false);
    }

    public final TextInputLayout b() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    @Override // android.widget.AutoCompleteTextView
    public final void dismissDropDown() {
        AccessibilityManager accessibilityManager = this.f14139f;
        if (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled()) {
            super.dismissDropDown();
        } else {
            this.f14138e.dismiss();
        }
    }

    public ColorStateList getDropDownBackgroundTintList() {
        return this.f14143w;
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout b9 = b();
        return (b9 == null || !b9.f10524R) ? super.getHint() : b9.getHint();
    }

    public float getPopupElevation() {
        return this.f14142v;
    }

    public int getSimpleItemSelectedColor() {
        return this.f14144x;
    }

    public ColorStateList getSimpleItemSelectedRippleColor() {
        return this.f14145y;
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout b9 = b();
        if (b9 != null && b9.f10524R && super.getHint() == null) {
            String str = Build.MANUFACTURER;
            if ((str != null ? str.toLowerCase(Locale.ENGLISH) : StringUtils.EMPTY).equals("meizu")) {
                setHint(StringUtils.EMPTY);
            }
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f14138e.dismiss();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
        if (View.MeasureSpec.getMode(i9) == Integer.MIN_VALUE) {
            int measuredWidth = getMeasuredWidth();
            ListAdapter adapter = getAdapter();
            TextInputLayout b9 = b();
            int i11 = 0;
            if (adapter != null && b9 != null) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
                F0 f02 = this.f14138e;
                int min = Math.min(adapter.getCount(), Math.max(0, !f02.f15139M.isShowing() ? -1 : f02.f15142c.getSelectedItemPosition()) + 15);
                View view = null;
                int i12 = 0;
                for (int max = Math.max(0, min - 15); max < min; max++) {
                    int itemViewType = adapter.getItemViewType(max);
                    if (itemViewType != i11) {
                        view = null;
                        i11 = itemViewType;
                    }
                    view = adapter.getView(max, view, b9);
                    if (view.getLayoutParams() == null) {
                        view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
                    }
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i12 = Math.max(i12, view.getMeasuredWidth());
                }
                Drawable background = f02.f15139M.getBackground();
                if (background != null) {
                    Rect rect = this.f14140t;
                    background.getPadding(rect);
                    i12 += rect.left + rect.right;
                }
                i11 = b9.getEndIconView().getMeasuredWidth() + i12;
            }
            setMeasuredDimension(Math.min(Math.max(measuredWidth, i11), View.MeasureSpec.getSize(i9)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onWindowFocusChanged(boolean z8) {
        AccessibilityManager accessibilityManager = this.f14139f;
        if (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled()) {
            super.onWindowFocusChanged(z8);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(T t5) {
        super.setAdapter(t5);
        this.f14138e.p(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundDrawable(Drawable drawable) {
        super.setDropDownBackgroundDrawable(drawable);
        F0 f02 = this.f14138e;
        if (f02 != null) {
            f02.h(drawable);
        }
    }

    public void setDropDownBackgroundTint(int i9) {
        setDropDownBackgroundTintList(ColorStateList.valueOf(i9));
    }

    public void setDropDownBackgroundTintList(ColorStateList colorStateList) {
        this.f14143w = colorStateList;
        Drawable dropDownBackground = getDropDownBackground();
        if (dropDownBackground instanceof i4.g) {
            ((i4.g) dropDownBackground).j(this.f14143w);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        super.setOnItemSelectedListener(onItemSelectedListener);
        this.f14138e.f15130D = getOnItemSelectedListener();
    }

    @Override // android.widget.TextView
    public void setRawInputType(int i9) {
        super.setRawInputType(i9);
        TextInputLayout b9 = b();
        if (b9 != null) {
            b9.s();
        }
    }

    public void setSimpleItemSelectedColor(int i9) {
        this.f14144x = i9;
        if (getAdapter() instanceof t) {
            ((t) getAdapter()).a();
        }
    }

    public void setSimpleItemSelectedRippleColor(ColorStateList colorStateList) {
        this.f14145y = colorStateList;
        if (getAdapter() instanceof t) {
            ((t) getAdapter()).a();
        }
    }

    public void setSimpleItems(int i9) {
        setSimpleItems(getResources().getStringArray(i9));
    }

    @Override // android.widget.AutoCompleteTextView
    public final void showDropDown() {
        AccessibilityManager accessibilityManager = this.f14139f;
        if (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled()) {
            super.showDropDown();
        } else {
            this.f14138e.c();
        }
    }

    public void setSimpleItems(String[] strArr) {
        setAdapter(new t(this, getContext(), this.f14141u, strArr));
    }
}
