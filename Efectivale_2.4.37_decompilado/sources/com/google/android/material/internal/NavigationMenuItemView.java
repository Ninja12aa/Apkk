package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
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
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.u0;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.p;
import androidx.core.widget.TextViewCompat;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@RestrictTo
/* loaded from: classes.dex */
public class NavigationMenuItemView extends e implements MenuView.ItemView {
    private static final int[] I = {R.attr.state_checked};
    boolean A;
    private final CheckedTextView B;
    private FrameLayout C;
    private androidx.appcompat.view.menu.g D;
    private ColorStateList E;
    private boolean F;
    private Drawable G;
    private final androidx.core.view.a H;

    /* renamed from: y, reason: collision with root package name */
    private int f9615y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f9616z;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends androidx.core.view.a {
        a() {
        }

        @Override // androidx.core.view.a
        public void g(View view, p pVar) {
            super.g(view, pVar);
            pVar.Z(NavigationMenuItemView.this.A);
        }
    }

    public NavigationMenuItemView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private StateListDrawable A() {
        TypedValue typedValue = new TypedValue();
        if (getContext().getTheme().resolveAttribute(c.a.f5443t, typedValue, true)) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(I, new ColorDrawable(typedValue.data));
            stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
            return stateListDrawable;
        }
        return null;
    }

    private boolean C() {
        if (this.D.getTitle() == null && this.D.getIcon() == null && this.D.getActionView() != null) {
            return true;
        }
        return false;
    }

    private void setActionView(@Nullable View view) {
        if (view != null) {
            if (this.C == null) {
                this.C = (FrameLayout) ((ViewStub) findViewById(t2.f.f14785e)).inflate();
            }
            this.C.removeAllViews();
            this.C.addView(view);
        }
    }

    private void z() {
        if (C()) {
            this.B.setVisibility(8);
            FrameLayout frameLayout = this.C;
            if (frameLayout != null) {
                LinearLayoutCompat.a aVar = (LinearLayoutCompat.a) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) aVar).width = -1;
                this.C.setLayoutParams(aVar);
                return;
            }
            return;
        }
        this.B.setVisibility(0);
        FrameLayout frameLayout2 = this.C;
        if (frameLayout2 != null) {
            LinearLayoutCompat.a aVar2 = (LinearLayoutCompat.a) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) aVar2).width = -2;
            this.C.setLayoutParams(aVar2);
        }
    }

    public void B() {
        FrameLayout frameLayout = this.C;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        this.B.setCompoundDrawables(null, null, null, null);
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public boolean c() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public void d(androidx.appcompat.view.menu.g gVar, int i6) {
        int i7;
        this.D = gVar;
        if (gVar.getItemId() > 0) {
            setId(gVar.getItemId());
        }
        if (gVar.isVisible()) {
            i7 = 0;
        } else {
            i7 = 8;
        }
        setVisibility(i7);
        if (getBackground() == null) {
            ViewCompat.t0(this, A());
        }
        setCheckable(gVar.isCheckable());
        setChecked(gVar.isChecked());
        setEnabled(gVar.isEnabled());
        setTitle(gVar.getTitle());
        setIcon(gVar.getIcon());
        setActionView(gVar.getActionView());
        setContentDescription(gVar.getContentDescription());
        u0.a(this, gVar.getTooltipText());
        z();
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public androidx.appcompat.view.menu.g getItemData() {
        return this.D;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i6) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i6 + 1);
        androidx.appcompat.view.menu.g gVar = this.D;
        if (gVar != null && gVar.isCheckable() && this.D.isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, I);
        }
        return onCreateDrawableState;
    }

    public void setCheckable(boolean z6) {
        refreshDrawableState();
        if (this.A != z6) {
            this.A = z6;
            this.H.l(this.B, 2048);
        }
    }

    public void setChecked(boolean z6) {
        refreshDrawableState();
        this.B.setChecked(z6);
        CheckedTextView checkedTextView = this.B;
        checkedTextView.setTypeface(checkedTextView.getTypeface(), z6 ? 1 : 0);
    }

    public void setHorizontalPadding(int i6) {
        setPadding(i6, getPaddingTop(), i6, getPaddingBottom());
    }

    public void setIcon(@Nullable Drawable drawable) {
        if (drawable != null) {
            if (this.F) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = androidx.core.graphics.drawable.a.r(drawable).mutate();
                androidx.core.graphics.drawable.a.o(drawable, this.E);
            }
            int i6 = this.f9615y;
            drawable.setBounds(0, 0, i6, i6);
        } else if (this.f9616z) {
            if (this.G == null) {
                Drawable e6 = androidx.core.content.res.g.e(getResources(), t2.e.f14780j, getContext().getTheme());
                this.G = e6;
                if (e6 != null) {
                    int i7 = this.f9615y;
                    e6.setBounds(0, 0, i7, i7);
                }
            }
            drawable = this.G;
        }
        TextViewCompat.i(this.B, drawable, null, null, null);
    }

    public void setIconPadding(int i6) {
        this.B.setCompoundDrawablePadding(i6);
    }

    public void setIconSize(@Dimension int i6) {
        this.f9615y = i6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setIconTintList(ColorStateList colorStateList) {
        boolean z6;
        this.E = colorStateList;
        if (colorStateList != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.F = z6;
        androidx.appcompat.view.menu.g gVar = this.D;
        if (gVar != null) {
            setIcon(gVar.getIcon());
        }
    }

    public void setMaxLines(int i6) {
        this.B.setMaxLines(i6);
    }

    public void setNeedsEmptyIcon(boolean z6) {
        this.f9616z = z6;
    }

    public void setTextAppearance(int i6) {
        TextViewCompat.n(this.B, i6);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.B.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.B.setText(charSequence);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        a aVar = new a();
        this.H = aVar;
        setOrientation(0);
        LayoutInflater.from(context).inflate(t2.h.f14815f, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(t2.d.f14749e));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(t2.f.f14786f);
        this.B = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        ViewCompat.p0(checkedTextView, aVar);
    }
}
