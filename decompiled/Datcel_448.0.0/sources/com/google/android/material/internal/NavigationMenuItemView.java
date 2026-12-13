package com.google.android.material.internal;

import D3.c;
import K.k;
import U.L;
import U3.e;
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
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import c4.AbstractC0523d;
import java.util.WeakHashMap;
import p.n;
import p.y;
import q.C1144w0;

/* loaded from: classes.dex */
public class NavigationMenuItemView extends AbstractC0523d implements y {

    /* renamed from: T, reason: collision with root package name */
    public static final int[] f10455T = {R.attr.state_checked};

    /* renamed from: I, reason: collision with root package name */
    public int f10456I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f10457J;

    /* renamed from: K, reason: collision with root package name */
    public boolean f10458K;

    /* renamed from: L, reason: collision with root package name */
    public final boolean f10459L;

    /* renamed from: M, reason: collision with root package name */
    public final CheckedTextView f10460M;

    /* renamed from: N, reason: collision with root package name */
    public FrameLayout f10461N;

    /* renamed from: O, reason: collision with root package name */
    public n f10462O;
    public ColorStateList P;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f10463Q;

    /* renamed from: R, reason: collision with root package name */
    public Drawable f10464R;

    /* renamed from: S, reason: collision with root package name */
    public final e f10465S;

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10459L = true;
        e eVar = new e(this, 2);
        this.f10465S = eVar;
        setOrientation(0);
        LayoutInflater.from(context).inflate(com.linn.datcel.R.layout.design_navigation_menu_item, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(com.linn.datcel.R.dimen.design_navigation_icon_size));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(com.linn.datcel.R.id.design_menu_item_text);
        this.f10460M = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        L.m(checkedTextView, eVar);
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.f10461N == null) {
                this.f10461N = (FrameLayout) ((ViewStub) findViewById(com.linn.datcel.R.id.design_menu_item_action_area_stub)).inflate();
            }
            this.f10461N.removeAllViews();
            this.f10461N.addView(view);
        }
    }

    @Override // p.y
    public final void b(n nVar) {
        StateListDrawable stateListDrawable;
        this.f10462O = nVar;
        int i9 = nVar.f14856a;
        if (i9 > 0) {
            setId(i9);
        }
        setVisibility(nVar.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            TypedValue typedValue = new TypedValue();
            if (getContext().getTheme().resolveAttribute(com.linn.datcel.R.attr.colorControlHighlight, typedValue, true)) {
                stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(f10455T, new ColorDrawable(typedValue.data));
                stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
            } else {
                stateListDrawable = null;
            }
            WeakHashMap weakHashMap = L.f6624a;
            setBackground(stateListDrawable);
        }
        setCheckable(nVar.isCheckable());
        setChecked(nVar.isChecked());
        setEnabled(nVar.isEnabled());
        setTitle(nVar.f14860e);
        setIcon(nVar.getIcon());
        setActionView(nVar.getActionView());
        setContentDescription(nVar.f14844D);
        c.V(this, nVar.f14845E);
        n nVar2 = this.f10462O;
        CharSequence charSequence = nVar2.f14860e;
        CheckedTextView checkedTextView = this.f10460M;
        if (charSequence == null && nVar2.getIcon() == null && this.f10462O.getActionView() != null) {
            checkedTextView.setVisibility(8);
            FrameLayout frameLayout = this.f10461N;
            if (frameLayout != null) {
                C1144w0 c1144w0 = (C1144w0) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) c1144w0).width = -1;
                this.f10461N.setLayoutParams(c1144w0);
                return;
            }
            return;
        }
        checkedTextView.setVisibility(0);
        FrameLayout frameLayout2 = this.f10461N;
        if (frameLayout2 != null) {
            C1144w0 c1144w02 = (C1144w0) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) c1144w02).width = -2;
            this.f10461N.setLayoutParams(c1144w02);
        }
    }

    @Override // p.y
    public n getItemData() {
        return this.f10462O;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i9) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i9 + 1);
        n nVar = this.f10462O;
        if (nVar != null && nVar.isCheckable() && this.f10462O.isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f10455T);
        }
        return onCreateDrawableState;
    }

    public void setCheckable(boolean z8) {
        refreshDrawableState();
        if (this.f10458K != z8) {
            this.f10458K = z8;
            this.f10465S.h(this.f10460M, 2048);
        }
    }

    public void setChecked(boolean z8) {
        refreshDrawableState();
        CheckedTextView checkedTextView = this.f10460M;
        checkedTextView.setChecked(z8);
        checkedTextView.setTypeface(checkedTextView.getTypeface(), (z8 && this.f10459L) ? 1 : 0);
    }

    public void setHorizontalPadding(int i9) {
        setPadding(i9, getPaddingTop(), i9, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.f10463Q) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = drawable.mutate();
                drawable.setTintList(this.P);
            }
            int i9 = this.f10456I;
            drawable.setBounds(0, 0, i9, i9);
        } else if (this.f10457J) {
            if (this.f10464R == null) {
                Resources resources = getResources();
                Resources.Theme theme = getContext().getTheme();
                ThreadLocal threadLocal = k.f4012a;
                Drawable drawable2 = resources.getDrawable(com.linn.datcel.R.drawable.navigation_empty_icon, theme);
                this.f10464R = drawable2;
                if (drawable2 != null) {
                    int i10 = this.f10456I;
                    drawable2.setBounds(0, 0, i10, i10);
                }
            }
            drawable = this.f10464R;
        }
        this.f10460M.setCompoundDrawablesRelative(drawable, null, null, null);
    }

    public void setIconPadding(int i9) {
        this.f10460M.setCompoundDrawablePadding(i9);
    }

    public void setIconSize(int i9) {
        this.f10456I = i9;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.P = colorStateList;
        this.f10463Q = colorStateList != null;
        n nVar = this.f10462O;
        if (nVar != null) {
            setIcon(nVar.getIcon());
        }
    }

    public void setMaxLines(int i9) {
        this.f10460M.setMaxLines(i9);
    }

    public void setNeedsEmptyIcon(boolean z8) {
        this.f10457J = z8;
    }

    public void setTextAppearance(int i9) {
        this.f10460M.setTextAppearance(i9);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f10460M.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.f10460M.setText(charSequence);
    }
}
