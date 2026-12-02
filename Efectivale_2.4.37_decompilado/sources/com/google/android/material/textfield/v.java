package com.google.android.material.textfield;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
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
import androidx.annotation.ArrayRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.f0;
import androidx.core.view.ViewCompat;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class v extends androidx.appcompat.widget.c {

    /* renamed from: h, reason: collision with root package name */
    private final f0 f10145h;

    /* renamed from: i, reason: collision with root package name */
    private final AccessibilityManager f10146i;

    /* renamed from: j, reason: collision with root package name */
    private final Rect f10147j;

    /* renamed from: k, reason: collision with root package name */
    private final int f10148k;

    /* renamed from: l, reason: collision with root package name */
    private final float f10149l;

    /* renamed from: m, reason: collision with root package name */
    private int f10150m;

    /* renamed from: n, reason: collision with root package name */
    private ColorStateList f10151n;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements AdapterView.OnItemClickListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i6, long j6) {
            Object item;
            v vVar = v.this;
            if (i6 < 0) {
                item = vVar.f10145h.v();
            } else {
                item = vVar.getAdapter().getItem(i6);
            }
            v.this.j(item);
            AdapterView.OnItemClickListener onItemClickListener = v.this.getOnItemClickListener();
            if (onItemClickListener != null) {
                if (view == null || i6 < 0) {
                    view = v.this.f10145h.y();
                    i6 = v.this.f10145h.x();
                    j6 = v.this.f10145h.w();
                }
                onItemClickListener.onItemClick(v.this.f10145h.k(), view, i6, j6);
            }
            v.this.f10145h.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b extends ArrayAdapter {

        /* renamed from: b, reason: collision with root package name */
        private ColorStateList f10153b;

        /* renamed from: e, reason: collision with root package name */
        private ColorStateList f10154e;

        b(Context context, int i6, String[] strArr) {
            super(context, i6, strArr);
            f();
        }

        private ColorStateList a() {
            if (c() && d()) {
                int[] iArr = {R.attr.state_hovered, -16842919};
                int[] iArr2 = {R.attr.state_selected, -16842919};
                return new ColorStateList(new int[][]{iArr2, iArr, new int[0]}, new int[]{com.google.android.material.color.a.h(v.this.f10150m, v.this.f10151n.getColorForState(iArr2, 0)), com.google.android.material.color.a.h(v.this.f10150m, v.this.f10151n.getColorForState(iArr, 0)), v.this.f10150m});
            }
            return null;
        }

        private Drawable b() {
            if (!c()) {
                return null;
            }
            ColorDrawable colorDrawable = new ColorDrawable(v.this.f10150m);
            if (this.f10154e != null) {
                androidx.core.graphics.drawable.a.o(colorDrawable, this.f10153b);
                return new RippleDrawable(this.f10154e, colorDrawable, null);
            }
            return colorDrawable;
        }

        private boolean c() {
            if (v.this.f10150m != 0) {
                return true;
            }
            return false;
        }

        private boolean d() {
            if (v.this.f10151n != null) {
                return true;
            }
            return false;
        }

        private ColorStateList e() {
            if (!d()) {
                return null;
            }
            int[] iArr = {R.attr.state_pressed};
            return new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{v.this.f10151n.getColorForState(iArr, 0), 0});
        }

        void f() {
            this.f10154e = e();
            this.f10153b = a();
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i6, View view, ViewGroup viewGroup) {
            Drawable drawable;
            View view2 = super.getView(i6, view, viewGroup);
            if (view2 instanceof TextView) {
                TextView textView = (TextView) view2;
                if (v.this.getText().toString().contentEquals(textView.getText())) {
                    drawable = b();
                } else {
                    drawable = null;
                }
                ViewCompat.t0(textView, drawable);
            }
            return view2;
        }
    }

    public v(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, t2.b.f14710b);
    }

    private TextInputLayout f() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    private boolean g() {
        AccessibilityManager accessibilityManager = this.f10146i;
        if (accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled()) {
            return true;
        }
        return false;
    }

    private int h() {
        ListAdapter adapter = getAdapter();
        TextInputLayout f6 = f();
        int i6 = 0;
        if (adapter == null || f6 == null) {
            return 0;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int min = Math.min(adapter.getCount(), Math.max(0, this.f10145h.x()) + 15);
        View view = null;
        int i7 = 0;
        for (int max = Math.max(0, min - 15); max < min; max++) {
            int itemViewType = adapter.getItemViewType(max);
            if (itemViewType != i6) {
                view = null;
                i6 = itemViewType;
            }
            view = adapter.getView(max, view, f6);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            i7 = Math.max(i7, view.getMeasuredWidth());
        }
        Drawable i8 = this.f10145h.i();
        if (i8 != null) {
            i8.getPadding(this.f10147j);
            Rect rect = this.f10147j;
            i7 += rect.left + rect.right;
        }
        return i7 + f6.getEndIconView().getMeasuredWidth();
    }

    private void i() {
        TextInputLayout f6 = f();
        if (f6 != null) {
            f6.m0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(Object obj) {
        setText(convertSelectionToString(obj), false);
    }

    @Override // android.widget.AutoCompleteTextView
    public void dismissDropDown() {
        if (g()) {
            this.f10145h.dismiss();
        } else {
            super.dismissDropDown();
        }
    }

    @Override // android.widget.TextView
    @Nullable
    public CharSequence getHint() {
        TextInputLayout f6 = f();
        if (f6 != null && f6.P()) {
            return f6.getHint();
        }
        return super.getHint();
    }

    public float getPopupElevation() {
        return this.f10149l;
    }

    public int getSimpleItemSelectedColor() {
        return this.f10150m;
    }

    @Nullable
    public ColorStateList getSimpleItemSelectedRippleColor() {
        return this.f10151n;
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout f6 = f();
        if (f6 != null && f6.P() && super.getHint() == null && com.google.android.material.internal.f.c()) {
            setHint("");
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f10145h.dismiss();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        if (View.MeasureSpec.getMode(i6) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), h()), View.MeasureSpec.getSize(i6)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z6) {
        if (g()) {
            return;
        }
        super.onWindowFocusChanged(z6);
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(@Nullable T t6) {
        super.setAdapter(t6);
        this.f10145h.p(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundDrawable(Drawable drawable) {
        super.setDropDownBackgroundDrawable(drawable);
        f0 f0Var = this.f10145h;
        if (f0Var != null) {
            f0Var.b(drawable);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setOnItemSelectedListener(@Nullable AdapterView.OnItemSelectedListener onItemSelectedListener) {
        super.setOnItemSelectedListener(onItemSelectedListener);
        this.f10145h.M(getOnItemSelectedListener());
    }

    @Override // android.widget.TextView
    public void setRawInputType(int i6) {
        super.setRawInputType(i6);
        i();
    }

    public void setSimpleItemSelectedColor(int i6) {
        this.f10150m = i6;
        if (getAdapter() instanceof b) {
            ((b) getAdapter()).f();
        }
    }

    public void setSimpleItemSelectedRippleColor(@Nullable ColorStateList colorStateList) {
        this.f10151n = colorStateList;
        if (getAdapter() instanceof b) {
            ((b) getAdapter()).f();
        }
    }

    public void setSimpleItems(@ArrayRes int i6) {
        setSimpleItems(getResources().getStringArray(i6));
    }

    @Override // android.widget.AutoCompleteTextView
    public void showDropDown() {
        if (g()) {
            this.f10145h.h();
        } else {
            super.showDropDown();
        }
    }

    public v(Context context, AttributeSet attributeSet, int i6) {
        super(j3.a.c(context, attributeSet, i6, 0), attributeSet, i6);
        this.f10147j = new Rect();
        Context context2 = getContext();
        TypedArray i7 = com.google.android.material.internal.m.i(context2, attributeSet, t2.k.f15006r2, i6, t2.j.f14862b, new int[0]);
        int i8 = t2.k.f15013s2;
        if (i7.hasValue(i8) && i7.getInt(i8, 0) == 0) {
            setKeyListener(null);
        }
        this.f10148k = i7.getResourceId(t2.k.f15027u2, t2.h.f14824o);
        this.f10149l = i7.getDimensionPixelOffset(t2.k.f15020t2, t2.d.M);
        this.f10150m = i7.getColor(t2.k.f15034v2, 0);
        this.f10151n = e3.b.a(context2, i7, t2.k.f15041w2);
        this.f10146i = (AccessibilityManager) context2.getSystemService("accessibility");
        f0 f0Var = new f0(context2);
        this.f10145h = f0Var;
        f0Var.J(true);
        f0Var.D(this);
        f0Var.I(2);
        f0Var.p(getAdapter());
        f0Var.L(new a());
        int i9 = t2.k.f15048x2;
        if (i7.hasValue(i9)) {
            setSimpleItems(i7.getResourceId(i9, 0));
        }
        i7.recycle();
    }

    public void setSimpleItems(@NonNull String[] strArr) {
        setAdapter(new b(getContext(), this.f10148k, strArr));
    }
}
