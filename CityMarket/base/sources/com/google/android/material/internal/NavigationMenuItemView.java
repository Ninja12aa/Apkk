package com.google.android.material.internal;

import E0.C0580a;
import E0.L;
import E0.V;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.b;
import java.util.WeakHashMap;
import p253q.f0;
import p302t0.g;
import p308t6.j;

/* JADX INFO: loaded from: classes.dex */
public class NavigationMenuItemView extends j implements k.a {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final int[] f20137G = {R.attr.state_checked};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public FrameLayout f20138A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public h f20139B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public ColorStateList f20140C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f20141D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public Drawable f20142E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final a f20143F;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f20144v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f20145w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f20146x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f20147y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final CheckedTextView f20148z;

    public class a extends C0580a {
        public a() {
        }

        @Override // E0.C0580a
        public final void d(View view, @NonNull F0.h hVar) {
            View.AccessibilityDelegate accessibilityDelegate = this.f1524a;
            AccessibilityNodeInfo accessibilityNodeInfo = hVar.f1943a;
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.setCheckable(NavigationMenuItemView.this.f20146x);
        }
    }

    public NavigationMenuItemView(@NonNull Context context) {
        this(context, null);
    }

    public NavigationMenuItemView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NavigationMenuItemView(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f20147y = true;
        a aVar = new a();
        this.f20143F = aVar;
        setOrientation(0);
        LayoutInflater.from(context).inflate(com.citymarket.nuevaapp.R.layout.design_navigation_menu_item, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(com.citymarket.nuevaapp.R.dimen.design_navigation_icon_size));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(com.citymarket.nuevaapp.R.id.design_menu_item_text);
        this.f20148z = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        L.n(checkedTextView, aVar);
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.f20138A == null) {
                this.f20138A = (FrameLayout) ((ViewStub) findViewById(com.citymarket.nuevaapp.R.id.design_menu_item_action_area_stub)).inflate();
            }
            this.f20138A.removeAllViews();
            this.f20138A.addView(view);
        }
    }

    @Override // androidx.appcompat.view.menu.k.a
    public final void d(@NonNull h hVar) {
        StateListDrawable stateListDrawable;
        this.f20139B = hVar;
        int i10 = hVar.f11139a;
        if (i10 > 0) {
            setId(i10);
        }
        setVisibility(hVar.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            TypedValue typedValue = new TypedValue();
            if (getContext().getTheme().resolveAttribute(com.citymarket.nuevaapp.R.attr.colorControlHighlight, typedValue, true)) {
                stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(f20137G, new ColorDrawable(typedValue.data));
                stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
            } else {
                stateListDrawable = null;
            }
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            setBackground(stateListDrawable);
        }
        setCheckable(hVar.isCheckable());
        setChecked(hVar.isChecked());
        setEnabled(hVar.isEnabled());
        setTitle(hVar.f11143e);
        setIcon(hVar.getIcon());
        setActionView(hVar.getActionView());
        setContentDescription(hVar.f11155q);
        f0.a(this, hVar.f11156r);
        h hVar2 = this.f20139B;
        CharSequence charSequence = hVar2.f11143e;
        CheckedTextView checkedTextView = this.f20148z;
        if (charSequence == null && hVar2.getIcon() == null && this.f20139B.getActionView() != null) {
            checkedTextView.setVisibility(8);
            FrameLayout frameLayout = this.f20138A;
            if (frameLayout != null) {
                b.a aVar = (b.a) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) aVar).width = -1;
                this.f20138A.setLayoutParams(aVar);
                return;
            }
            return;
        }
        checkedTextView.setVisibility(0);
        FrameLayout frameLayout2 = this.f20138A;
        if (frameLayout2 != null) {
            b.a aVar2 = (b.a) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) aVar2).width = -2;
            this.f20138A.setLayoutParams(aVar2);
        }
    }

    @Override // androidx.appcompat.view.menu.k.a
    public h getItemData() {
        return this.f20139B;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        h hVar = this.f20139B;
        if (hVar != null && hVar.isCheckable() && this.f20139B.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f20137G);
        }
        return iArrOnCreateDrawableState;
    }

    public void setCheckable(boolean z10) {
        refreshDrawableState();
        if (this.f20146x != z10) {
            this.f20146x = z10;
            this.f20143F.h(this.f20148z, 2048);
        }
    }

    public void setChecked(boolean z10) {
        refreshDrawableState();
        CheckedTextView checkedTextView = this.f20148z;
        checkedTextView.setChecked(z10);
        checkedTextView.setTypeface(checkedTextView.getTypeface(), (z10 && this.f20147y) ? 1 : 0);
    }

    public void setHorizontalPadding(int i10) {
        setPadding(i10, getPaddingTop(), i10, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.f20141D) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = drawable.mutate();
                p334v0.a.C0478a.h(drawable, this.f20140C);
            }
            int i10 = this.f20144v;
            drawable.setBounds(0, 0, i10, i10);
        } else if (this.f20145w) {
            if (this.f20142E == null) {
                Resources resources = getResources();
                Resources.Theme theme = getContext().getTheme();
                ThreadLocal<TypedValue> threadLocal = g.f36002a;
                Drawable drawableA = g.a.a(resources, com.citymarket.nuevaapp.R.drawable.navigation_empty_icon, theme);
                this.f20142E = drawableA;
                if (drawableA != null) {
                    int i11 = this.f20144v;
                    drawableA.setBounds(0, 0, i11, i11);
                }
            }
            drawable = this.f20142E;
        }
        this.f20148z.setCompoundDrawablesRelative(drawable, null, null, null);
    }

    public void setIconPadding(int i10) {
        this.f20148z.setCompoundDrawablePadding(i10);
    }

    public void setIconSize(int i10) {
        this.f20144v = i10;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f20140C = colorStateList;
        this.f20141D = colorStateList != null;
        h hVar = this.f20139B;
        if (hVar != null) {
            setIcon(hVar.getIcon());
        }
    }

    public void setMaxLines(int i10) {
        this.f20148z.setMaxLines(i10);
    }

    public void setNeedsEmptyIcon(boolean z10) {
        this.f20145w = z10;
    }

    public void setTextAppearance(int i10) {
        this.f20148z.setTextAppearance(i10);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f20148z.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.f20148z.setText(charSequence);
    }
}
