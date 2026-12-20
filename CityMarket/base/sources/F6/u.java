package F6;

import E0.L;
import E0.V;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Filterable;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Locale;
import java.util.WeakHashMap;
import p253q.C3158c;
import p253q.P;

/* JADX INFO: compiled from: MaterialAutoCompleteTextView.java */
/* JADX INFO: loaded from: classes.dex */
public class u extends C3158c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final P f2084e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AccessibilityManager f2085f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final Rect f2086g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2087h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f2088i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f2089j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2090k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f2091l;

    /* JADX INFO: compiled from: MaterialAutoCompleteTextView.java */
    public class a implements AdapterView.OnItemClickListener {
        public a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            Object item;
            u uVar = u.this;
            if (i10 < 0) {
                P p10 = uVar.f2084e;
                item = !p10.f34673z.isShowing() ? null : p10.f34650c.getSelectedItem();
            } else {
                item = uVar.getAdapter().getItem(i10);
            }
            u.a(uVar, item);
            AdapterView.OnItemClickListener onItemClickListener = uVar.getOnItemClickListener();
            P p11 = uVar.f2084e;
            if (onItemClickListener != null) {
                if (view == null || i10 < 0) {
                    view = p11.f34673z.isShowing() ? p11.f34650c.getSelectedView() : null;
                    i10 = !p11.f34673z.isShowing() ? -1 : p11.f34650c.getSelectedItemPosition();
                    j10 = !p11.f34673z.isShowing() ? Long.MIN_VALUE : p11.f34650c.getSelectedItemId();
                }
                onItemClickListener.onItemClick(p11.f34650c, view, i10, j10);
            }
            p11.dismiss();
        }
    }

    /* JADX INFO: compiled from: MaterialAutoCompleteTextView.java */
    public class b<T> extends ArrayAdapter<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ColorStateList f2093a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ColorStateList f2094b;

        public b(Context context, @NonNull int i10, String[] strArr) {
            super(context, i10, strArr);
            a();
        }

        public final void a() {
            ColorStateList colorStateList;
            u uVar = u.this;
            ColorStateList colorStateList2 = uVar.f2091l;
            ColorStateList colorStateList3 = null;
            if (colorStateList2 != null) {
                int[] iArr = {R.attr.state_pressed};
                colorStateList = new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{colorStateList2.getColorForState(iArr, 0), 0});
            } else {
                colorStateList = null;
            }
            this.f2094b = colorStateList;
            if (uVar.f2090k != 0 && uVar.f2091l != null) {
                int[] iArr2 = {R.attr.state_hovered, -16842919};
                int[] iArr3 = {R.attr.state_selected, -16842919};
                colorStateList3 = new ColorStateList(new int[][]{iArr3, iArr2, new int[0]}, new int[]{p318u0.a.b(uVar.f2091l.getColorForState(iArr3, 0), uVar.f2090k), p318u0.a.b(uVar.f2091l.getColorForState(iArr2, 0), uVar.f2090k), uVar.f2090k});
            }
            this.f2093a = colorStateList3;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public final View getView(int i10, View view, ViewGroup viewGroup) {
            View view2 = super.getView(i10, view, viewGroup);
            if (view2 instanceof TextView) {
                TextView textView = (TextView) view2;
                u uVar = u.this;
                Drawable rippleDrawable = null;
                if (uVar.getText().toString().contentEquals(textView.getText()) && uVar.f2090k != 0) {
                    ColorDrawable colorDrawable = new ColorDrawable(uVar.f2090k);
                    if (this.f2094b != null) {
                        p334v0.a.C0478a.h(colorDrawable, this.f2093a);
                        rippleDrawable = new RippleDrawable(this.f2094b, colorDrawable, null);
                    } else {
                        rippleDrawable = colorDrawable;
                    }
                }
                WeakHashMap<View, V> weakHashMap = L.f1469a;
                textView.setBackground(rippleDrawable);
            }
            return view2;
        }
    }

    public u(@NonNull Context context) {
        this(context, null);
    }

    public u(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.citymarket.nuevaapp.R.attr.autoCompleteTextViewStyle);
    }

    public u(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(H6.a.a(context, attributeSet, i10, 0), attributeSet, i10);
        this.f2086g = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayD = p308t6.s.d(context2, attributeSet, p006a6.a.f10568r, i10, com.citymarket.nuevaapp.R.style.Widget_AppCompat_AutoCompleteTextView, new int[0]);
        if (typedArrayD.hasValue(0) && typedArrayD.getInt(0, 0) == 0) {
            setKeyListener(null);
        }
        this.f2087h = typedArrayD.getResourceId(3, com.citymarket.nuevaapp.R.layout.mtrl_auto_complete_simple_item);
        this.f2088i = typedArrayD.getDimensionPixelOffset(1, com.citymarket.nuevaapp.R.dimen.mtrl_exposed_dropdown_menu_popup_elevation);
        if (typedArrayD.hasValue(2)) {
            this.f2089j = ColorStateList.valueOf(typedArrayD.getColor(2, 0));
        }
        this.f2090k = typedArrayD.getColor(4, 0);
        this.f2091l = p371x6.c.a(context2, typedArrayD, 5);
        this.f2085f = (AccessibilityManager) context2.getSystemService("accessibility");
        P p10 = new P(context2);
        this.f2084e = p10;
        p10.f34672y = true;
        p10.f34673z.setFocusable(true);
        p10.f34662o = this;
        p10.f34673z.setInputMethodMode(2);
        p10.o(getAdapter());
        p10.f34663p = new a();
        if (typedArrayD.hasValue(6)) {
            setSimpleItems(typedArrayD.getResourceId(6, 0));
        }
        typedArrayD.recycle();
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
        AccessibilityManager accessibilityManager = this.f2085f;
        if (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled()) {
            super.dismissDropDown();
        } else {
            this.f2084e.dismiss();
        }
    }

    public ColorStateList getDropDownBackgroundTintList() {
        return this.f2089j;
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout textInputLayoutB = b();
        return (textInputLayoutB == null || !textInputLayoutB.f20318E) ? super.getHint() : textInputLayoutB.getHint();
    }

    public float getPopupElevation() {
        return this.f2088i;
    }

    public int getSimpleItemSelectedColor() {
        return this.f2090k;
    }

    public ColorStateList getSimpleItemSelectedRippleColor() {
        return this.f2091l;
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout textInputLayoutB = b();
        if (textInputLayoutB != null && textInputLayoutB.f20318E && super.getHint() == null) {
            String str = Build.MANUFACTURER;
            if ((str != null ? str.toLowerCase(Locale.ENGLISH) : "").equals("meizu")) {
                setHint("");
            }
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f2084e.dismiss();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (View.MeasureSpec.getMode(i10) == Integer.MIN_VALUE) {
            int measuredWidth = getMeasuredWidth();
            ListAdapter adapter = getAdapter();
            TextInputLayout textInputLayoutB = b();
            int measuredWidth2 = 0;
            if (adapter != null && textInputLayoutB != null) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
                P p10 = this.f2084e;
                int iMin = Math.min(adapter.getCount(), Math.max(0, !p10.f34673z.isShowing() ? -1 : p10.f34650c.getSelectedItemPosition()) + 15);
                View view = null;
                int iMax = 0;
                for (int iMax2 = Math.max(0, iMin - 15); iMax2 < iMin; iMax2++) {
                    int itemViewType = adapter.getItemViewType(iMax2);
                    if (itemViewType != measuredWidth2) {
                        view = null;
                        measuredWidth2 = itemViewType;
                    }
                    view = adapter.getView(iMax2, view, textInputLayoutB);
                    if (view.getLayoutParams() == null) {
                        view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    iMax = Math.max(iMax, view.getMeasuredWidth());
                }
                Drawable background = p10.f34673z.getBackground();
                if (background != null) {
                    Rect rect = this.f2086g;
                    background.getPadding(rect);
                    iMax += rect.left + rect.right;
                }
                measuredWidth2 = textInputLayoutB.getEndIconView().getMeasuredWidth() + iMax;
            }
            setMeasuredDimension(Math.min(Math.max(measuredWidth, measuredWidth2), View.MeasureSpec.getSize(i10)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onWindowFocusChanged(boolean z10) {
        AccessibilityManager accessibilityManager = this.f2085f;
        if (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled()) {
            super.onWindowFocusChanged(z10);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(T t10) {
        super.setAdapter(t10);
        this.f2084e.o(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundDrawable(Drawable drawable) {
        super.setDropDownBackgroundDrawable(drawable);
        P p10 = this.f2084e;
        if (p10 != null) {
            p10.i(drawable);
        }
    }

    public void setDropDownBackgroundTint(int i10) {
        setDropDownBackgroundTintList(ColorStateList.valueOf(i10));
    }

    public void setDropDownBackgroundTintList(ColorStateList colorStateList) {
        this.f2089j = colorStateList;
        Drawable dropDownBackground = getDropDownBackground();
        if (dropDownBackground instanceof B6.g) {
            ((B6.g) dropDownBackground).n(this.f2089j);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        super.setOnItemSelectedListener(onItemSelectedListener);
        this.f2084e.f34664q = getOnItemSelectedListener();
    }

    @Override // android.widget.TextView
    public void setRawInputType(int i10) {
        super.setRawInputType(i10);
        TextInputLayout textInputLayoutB = b();
        if (textInputLayoutB != null) {
            textInputLayoutB.s();
        }
    }

    public void setSimpleItemSelectedColor(int i10) {
        this.f2090k = i10;
        if (getAdapter() instanceof b) {
            ((b) getAdapter()).a();
        }
    }

    public void setSimpleItemSelectedRippleColor(ColorStateList colorStateList) {
        this.f2091l = colorStateList;
        if (getAdapter() instanceof b) {
            ((b) getAdapter()).a();
        }
    }

    public void setSimpleItems(int i10) {
        setSimpleItems(getResources().getStringArray(i10));
    }

    public void setSimpleItems(@NonNull String[] strArr) {
        setAdapter(new b(getContext(), this.f2087h, strArr));
    }

    @Override // android.widget.AutoCompleteTextView
    public final void showDropDown() {
        AccessibilityManager accessibilityManager = this.f2085f;
        if (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled()) {
            super.showDropDown();
        } else {
            this.f2084e.show();
        }
    }
}
