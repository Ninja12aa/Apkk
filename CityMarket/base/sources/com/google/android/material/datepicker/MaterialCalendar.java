package com.google.android.material.datepicker;

import E0.C0580a;
import E0.L;
import android.R;
import android.content.Context;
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
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class MaterialCalendar<S> extends y<S> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InterfaceC2362d<S> f19878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C2359a f19879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f f19880e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public t f19881f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CalendarSelector f19882g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C2361c f19883h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public RecyclerView f19884i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public RecyclerView f19885j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f19886k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f19887l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public View f19888m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public View f19889n;

    public enum CalendarSelector {
        DAY,
        YEAR
    }

    public class a extends C0580a {
        public a(MaterialCalendar materialCalendar) {
        }

        @Override // E0.C0580a
        public final void d(View view, @NonNull F0.h hVar) {
            this.f1524a.onInitializeAccessibilityNodeInfo(view, hVar.f1943a);
            hVar.k(null);
        }
    }

    public class b extends A {

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public final /* synthetic */ int f19890E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, int i10, boolean z10, int i11) {
            super(context, i10, z10);
            this.f19890E = i11;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public final void z0(@NonNull RecyclerView.x xVar, @NonNull int[] iArr) {
            int i10 = this.f19890E;
            MaterialCalendar materialCalendar = MaterialCalendar.this;
            if (i10 == 0) {
                iArr[0] = materialCalendar.f19885j.getWidth();
                iArr[1] = materialCalendar.f19885j.getWidth();
            } else {
                iArr[0] = materialCalendar.f19885j.getHeight();
                iArr[1] = materialCalendar.f19885j.getHeight();
            }
        }
    }

    public class c implements d {
        public c() {
        }
    }

    public interface d {
    }

    @Override // com.google.android.material.datepicker.y
    public final void e(@NonNull p.c cVar) {
        this.f20005a.add(cVar);
    }

    public final void f(t tVar) {
        w wVar = (w) this.f19885j.getAdapter();
        int iL = wVar.f19998d.f19895a.l(tVar);
        int iL2 = iL - wVar.f19998d.f19895a.l(this.f19881f);
        boolean z10 = Math.abs(iL2) > 3;
        boolean z11 = iL2 > 0;
        this.f19881f = tVar;
        if (z10 && z11) {
            this.f19885j.Z(iL - 3);
            this.f19885j.post(new i(this, iL));
        } else if (!z10) {
            this.f19885j.post(new i(this, iL));
        } else {
            this.f19885j.Z(iL + 3);
            this.f19885j.post(new i(this, iL));
        }
    }

    public final void g(CalendarSelector calendarSelector) {
        this.f19882g = calendarSelector;
        if (calendarSelector == CalendarSelector.YEAR) {
            this.f19884i.getLayoutManager().m0(this.f19881f.f19983c - ((E) this.f19884i.getAdapter()).f19875d.f19879d.f19895a.f19983c);
            this.f19888m.setVisibility(0);
            this.f19889n.setVisibility(8);
            this.f19886k.setVisibility(8);
            this.f19887l.setVisibility(8);
            return;
        }
        if (calendarSelector == CalendarSelector.DAY) {
            this.f19888m.setVisibility(8);
            this.f19889n.setVisibility(0);
            this.f19886k.setVisibility(0);
            this.f19887l.setVisibility(0);
            f(this.f19881f);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f19877b = bundle.getInt("THEME_RES_ID_KEY");
        this.f19878c = (InterfaceC2362d) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.f19879d = (C2359a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f19880e = (f) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.f19881f = (t) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    @NonNull
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10;
        int i11;
        androidx.recyclerview.widget.q qVar;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.f19877b);
        this.f19883h = new C2361c(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        t tVar = this.f19879d.f19895a;
        if (p.j(contextThemeWrapper, R.attr.windowFullscreen)) {
            i10 = com.citymarket.nuevaapp.R.layout.mtrl_calendar_vertical;
            i11 = 1;
        } else {
            i10 = com.citymarket.nuevaapp.R.layout.mtrl_calendar_horizontal;
            i11 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i10, viewGroup, false);
        Resources resources = requireContext().getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(com.citymarket.nuevaapp.R.dimen.mtrl_calendar_navigation_bottom_padding) + resources.getDimensionPixelOffset(com.citymarket.nuevaapp.R.dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelSize(com.citymarket.nuevaapp.R.dimen.mtrl_calendar_navigation_height);
        int dimensionPixelSize = resources.getDimensionPixelSize(com.citymarket.nuevaapp.R.dimen.mtrl_calendar_days_of_week_height);
        int i12 = u.f19988g;
        viewInflate.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(com.citymarket.nuevaapp.R.dimen.mtrl_calendar_month_vertical_padding) * (i12 - 1)) + (resources.getDimensionPixelSize(com.citymarket.nuevaapp.R.dimen.mtrl_calendar_day_height) * i12) + resources.getDimensionPixelOffset(com.citymarket.nuevaapp.R.dimen.mtrl_calendar_bottom_padding));
        GridView gridView = (GridView) viewInflate.findViewById(com.citymarket.nuevaapp.R.id.mtrl_calendar_days_of_week);
        L.n(gridView, new a(this));
        int i13 = this.f19879d.f19899e;
        gridView.setAdapter((ListAdapter) (i13 > 0 ? new g(i13) : new g()));
        gridView.setNumColumns(tVar.f19984d);
        gridView.setEnabled(false);
        this.f19885j = (RecyclerView) viewInflate.findViewById(com.citymarket.nuevaapp.R.id.mtrl_calendar_months);
        this.f19885j.setLayoutManager(new b(getContext(), i11, false, i11));
        this.f19885j.setTag("MONTHS_VIEW_GROUP_TAG");
        w wVar = new w(contextThemeWrapper, this.f19878c, this.f19879d, this.f19880e, new c());
        this.f19885j.setAdapter(wVar);
        int integer = contextThemeWrapper.getResources().getInteger(com.citymarket.nuevaapp.R.integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView3 = (RecyclerView) viewInflate.findViewById(com.citymarket.nuevaapp.R.id.mtrl_calendar_year_selector_frame);
        this.f19884i = recyclerView3;
        if (recyclerView3 != null) {
            recyclerView3.setHasFixedSize(true);
            this.f19884i.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.f19884i.setAdapter(new E(this));
            this.f19884i.g(new k(this));
        }
        if (viewInflate.findViewById(com.citymarket.nuevaapp.R.id.month_navigation_fragment_toggle) != null) {
            MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(com.citymarket.nuevaapp.R.id.month_navigation_fragment_toggle);
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            L.n(materialButton, new l(this));
            View viewFindViewById = viewInflate.findViewById(com.citymarket.nuevaapp.R.id.month_navigation_previous);
            this.f19886k = viewFindViewById;
            viewFindViewById.setTag("NAVIGATION_PREV_TAG");
            View viewFindViewById2 = viewInflate.findViewById(com.citymarket.nuevaapp.R.id.month_navigation_next);
            this.f19887l = viewFindViewById2;
            viewFindViewById2.setTag("NAVIGATION_NEXT_TAG");
            this.f19888m = viewInflate.findViewById(com.citymarket.nuevaapp.R.id.mtrl_calendar_year_selector_frame);
            this.f19889n = viewInflate.findViewById(com.citymarket.nuevaapp.R.id.mtrl_calendar_day_selector_frame);
            g(CalendarSelector.DAY);
            materialButton.setText(this.f19881f.j());
            this.f19885j.h(new m(this, wVar, materialButton));
            materialButton.setOnClickListener(new n(this));
            this.f19887l.setOnClickListener(new o(this, wVar));
            this.f19886k.setOnClickListener(new h(this, wVar));
        }
        if (!p.j(contextThemeWrapper, R.attr.windowFullscreen) && (recyclerView2 = (qVar = new androidx.recyclerview.widget.q()).f15898a) != (recyclerView = this.f19885j)) {
            androidx.recyclerview.widget.w.a aVar = qVar.f15899b;
            if (recyclerView2 != null) {
                ArrayList arrayList = recyclerView2.f15548g0;
                if (arrayList != null) {
                    arrayList.remove(aVar);
                }
                qVar.f15898a.setOnFlingListener(null);
            }
            qVar.f15898a = recyclerView;
            if (recyclerView != null) {
                if (recyclerView.getOnFlingListener() != null) {
                    throw new IllegalStateException("An instance of OnFlingListener already set.");
                }
                qVar.f15898a.h(aVar);
                qVar.f15898a.setOnFlingListener(qVar);
                new Scroller(qVar.f15898a.getContext(), new DecelerateInterpolator());
                qVar.f();
            }
        }
        this.f19885j.Z(wVar.f19998d.f19895a.l(this.f19881f));
        L.n(this.f19885j, new j(this));
        return viewInflate;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    public final void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f19877b);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.f19878c);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f19879d);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.f19880e);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f19881f);
    }
}
