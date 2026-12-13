package com.google.android.material.datepicker;

import N1.C0163y;
import N1.a0;
import U.L;
import a7.C0363a;
import android.R;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.Scroller;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class k<S> extends t {

    /* renamed from: l0, reason: collision with root package name */
    public int f10389l0;

    /* renamed from: m0, reason: collision with root package name */
    public b f10390m0;

    /* renamed from: n0, reason: collision with root package name */
    public o f10391n0;

    /* renamed from: o0, reason: collision with root package name */
    public int f10392o0;

    /* renamed from: p0, reason: collision with root package name */
    public c f10393p0;

    /* renamed from: q0, reason: collision with root package name */
    public RecyclerView f10394q0;

    /* renamed from: r0, reason: collision with root package name */
    public RecyclerView f10395r0;

    /* renamed from: s0, reason: collision with root package name */
    public View f10396s0;

    /* renamed from: t0, reason: collision with root package name */
    public View f10397t0;

    /* renamed from: u0, reason: collision with root package name */
    public View f10398u0;

    /* renamed from: v0, reason: collision with root package name */
    public View f10399v0;

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void D(Bundle bundle) {
        super.D(bundle);
        if (bundle == null) {
            bundle = this.f13999f;
        }
        this.f10389l0 = bundle.getInt("THEME_RES_ID_KEY");
        if (bundle.getParcelable("GRID_SELECTOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.f10390m0 = (b) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        if (bundle.getParcelable("DAY_VIEW_DECORATOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.f10391n0 = (o) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final View E(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i9;
        int i10;
        C0163y c0163y;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(q(), this.f10389l0);
        this.f10393p0 = new c(contextThemeWrapper);
        LayoutInflater cloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        o oVar = this.f10390m0.f10364a;
        if (l.f0(contextThemeWrapper, R.attr.windowFullscreen)) {
            i9 = com.linn.datcel.R.layout.mtrl_calendar_vertical;
            i10 = 1;
        } else {
            i9 = com.linn.datcel.R.layout.mtrl_calendar_horizontal;
            i10 = 0;
        }
        View inflate = cloneInContext.inflate(i9, viewGroup, false);
        Resources resources = U().getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(com.linn.datcel.R.dimen.mtrl_calendar_navigation_bottom_padding) + resources.getDimensionPixelOffset(com.linn.datcel.R.dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelSize(com.linn.datcel.R.dimen.mtrl_calendar_navigation_height);
        int dimensionPixelSize = resources.getDimensionPixelSize(com.linn.datcel.R.dimen.mtrl_calendar_days_of_week_height);
        int i11 = p.f10434d;
        inflate.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(com.linn.datcel.R.dimen.mtrl_calendar_month_vertical_padding) * (i11 - 1)) + (resources.getDimensionPixelSize(com.linn.datcel.R.dimen.mtrl_calendar_day_height) * i11) + resources.getDimensionPixelOffset(com.linn.datcel.R.dimen.mtrl_calendar_bottom_padding));
        GridView gridView = (GridView) inflate.findViewById(com.linn.datcel.R.id.mtrl_calendar_days_of_week);
        L.m(gridView, new X.e(1));
        int i12 = this.f10390m0.f10368e;
        gridView.setAdapter((ListAdapter) (i12 > 0 ? new e(i12) : new e()));
        gridView.setNumColumns(oVar.f10430d);
        gridView.setEnabled(false);
        this.f10395r0 = (RecyclerView) inflate.findViewById(com.linn.datcel.R.id.mtrl_calendar_months);
        this.f10395r0.setLayoutManager(new g(this, i10, i10));
        this.f10395r0.setTag("MONTHS_VIEW_GROUP_TAG");
        s sVar = new s(contextThemeWrapper, this.f10390m0, new C0363a(this, 4));
        this.f10395r0.setAdapter(sVar);
        int integer = contextThemeWrapper.getResources().getInteger(com.linn.datcel.R.integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView3 = (RecyclerView) inflate.findViewById(com.linn.datcel.R.id.mtrl_calendar_year_selector_frame);
        this.f10394q0 = recyclerView3;
        if (recyclerView3 != null) {
            recyclerView3.setHasFixedSize(true);
            this.f10394q0.setLayoutManager(new GridLayoutManager(integer));
            this.f10394q0.setAdapter(new y(this));
            this.f10394q0.g(new h(this));
        }
        if (inflate.findViewById(com.linn.datcel.R.id.month_navigation_fragment_toggle) != null) {
            MaterialButton materialButton = (MaterialButton) inflate.findViewById(com.linn.datcel.R.id.month_navigation_fragment_toggle);
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            L.m(materialButton, new U3.e(this, 3));
            View findViewById = inflate.findViewById(com.linn.datcel.R.id.month_navigation_previous);
            this.f10396s0 = findViewById;
            findViewById.setTag("NAVIGATION_PREV_TAG");
            View findViewById2 = inflate.findViewById(com.linn.datcel.R.id.month_navigation_next);
            this.f10397t0 = findViewById2;
            findViewById2.setTag("NAVIGATION_NEXT_TAG");
            this.f10398u0 = inflate.findViewById(com.linn.datcel.R.id.mtrl_calendar_year_selector_frame);
            this.f10399v0 = inflate.findViewById(com.linn.datcel.R.id.mtrl_calendar_day_selector_frame);
            a0(1);
            materialButton.setText(this.f10391n0.c());
            this.f10395r0.h(new i(this, sVar, materialButton));
            materialButton.setOnClickListener(new j(this, 0));
            this.f10397t0.setOnClickListener(new f(this, sVar, 1));
            this.f10396s0.setOnClickListener(new f(this, sVar, 0));
        }
        if (!l.f0(contextThemeWrapper, R.attr.windowFullscreen) && (recyclerView2 = (c0163y = new C0163y()).f4694a) != (recyclerView = this.f10395r0)) {
            a0 a0Var = c0163y.f4695b;
            if (recyclerView2 != null) {
                ArrayList arrayList = recyclerView2.f9252r0;
                if (arrayList != null) {
                    arrayList.remove(a0Var);
                }
                c0163y.f4694a.setOnFlingListener(null);
            }
            c0163y.f4694a = recyclerView;
            if (recyclerView != null) {
                if (recyclerView.getOnFlingListener() != null) {
                    throw new IllegalStateException("An instance of OnFlingListener already set.");
                }
                c0163y.f4694a.h(a0Var);
                c0163y.f4694a.setOnFlingListener(c0163y);
                new Scroller(c0163y.f4694a.getContext(), new DecelerateInterpolator());
                c0163y.f();
            }
        }
        this.f10395r0.Y(sVar.f10443c.f10364a.d(this.f10391n0));
        L.m(this.f10395r0, new X.e(2));
        return inflate;
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void M(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.f10389l0);
        bundle.putParcelable("GRID_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f10390m0);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f10391n0);
    }

    public final void Z(o oVar) {
        s sVar = (s) this.f10395r0.getAdapter();
        int d4 = sVar.f10443c.f10364a.d(oVar);
        int d7 = d4 - sVar.f10443c.f10364a.d(this.f10391n0);
        boolean z8 = Math.abs(d7) > 3;
        boolean z9 = d7 > 0;
        this.f10391n0 = oVar;
        if (z8 && z9) {
            this.f10395r0.Y(d4 - 3);
            this.f10395r0.post(new R.a(this, d4, 3));
        } else if (!z8) {
            this.f10395r0.post(new R.a(this, d4, 3));
        } else {
            this.f10395r0.Y(d4 + 3);
            this.f10395r0.post(new R.a(this, d4, 3));
        }
    }

    public final void a0(int i9) {
        this.f10392o0 = i9;
        if (i9 == 2) {
            this.f10394q0.getLayoutManager().l0(this.f10391n0.f10429c - ((y) this.f10394q0.getAdapter()).f10449c.f10390m0.f10364a.f10429c);
            this.f10398u0.setVisibility(0);
            this.f10399v0.setVisibility(8);
            this.f10396s0.setVisibility(8);
            this.f10397t0.setVisibility(8);
            return;
        }
        if (i9 == 1) {
            this.f10398u0.setVisibility(8);
            this.f10399v0.setVisibility(0);
            this.f10396s0.setVisibility(0);
            this.f10397t0.setVisibility(0);
            Z(this.f10391n0);
        }
    }
}
