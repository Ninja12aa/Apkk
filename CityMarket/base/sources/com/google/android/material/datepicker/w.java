package com.google.android.material.datepicker;

import E0.K;
import E0.L;
import E0.V;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.citymarket.nuevaapp.R;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: MonthsPagerAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public class w extends RecyclerView.Adapter<a> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final C2359a f19998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InterfaceC2362d<?> f19999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f20000f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MaterialCalendar.d f20001g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f20002h;

    /* JADX INFO: compiled from: MonthsPagerAdapter.java */
    public static class a extends RecyclerView.A {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final TextView f20003u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final MaterialCalendarGridView f20004v;

        public a(@NonNull LinearLayout linearLayout, boolean z10) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(R.id.month_title);
            this.f20003u = textView;
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            new K(R.id.tag_accessibility_heading, Boolean.class, 28).d(textView, Boolean.TRUE);
            this.f20004v = (MaterialCalendarGridView) linearLayout.findViewById(R.id.month_grid);
            if (z10) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    public w(@NonNull Context context, InterfaceC2362d<?> interfaceC2362d, @NonNull C2359a c2359a, f fVar, MaterialCalendar.d dVar) {
        t tVar = c2359a.f19895a;
        t tVar2 = c2359a.f19898d;
        if (tVar.f19981a.compareTo(tVar2.f19981a) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (tVar2.f19981a.compareTo(c2359a.f19896b.f19981a) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.f20002h = (context.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) * u.f19988g) + (p.j(context, android.R.attr.windowFullscreen) ? context.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) : 0);
        this.f19998d = c2359a;
        this.f19999e = interfaceC2362d;
        this.f20000f = fVar;
        this.f20001g = dVar;
        if (this.f15604a.a()) {
            throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }
        this.f15605b = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int a() {
        return this.f19998d.f19901g;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long b(int i10) {
        return this.f19998d.f19895a.k(i10).f19981a.getTimeInMillis();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void c(@NonNull RecyclerView.A a10, int i10) {
        a aVar = (a) a10;
        C2359a c2359a = this.f19998d;
        t tVarK = c2359a.f19895a.k(i10);
        aVar.f20003u.setText(tVarK.j());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) aVar.f20004v.findViewById(R.id.month_grid);
        if (materialCalendarGridView.a() == null || !tVarK.equals(materialCalendarGridView.a().f19990a)) {
            u uVar = new u(tVarK, this.f19999e, c2359a, this.f20000f);
            materialCalendarGridView.setNumColumns(tVarK.f19984d);
            materialCalendarGridView.setAdapter((ListAdapter) uVar);
        } else {
            materialCalendarGridView.invalidate();
            u uVarA = materialCalendarGridView.a();
            Iterator<Long> it = uVarA.f19992c.iterator();
            while (it.hasNext()) {
                uVarA.f(materialCalendarGridView, it.next().longValue());
            }
            InterfaceC2362d<?> interfaceC2362d = uVarA.f19991b;
            if (interfaceC2362d != null) {
                Iterator<Long> it2 = interfaceC2362d.L0().iterator();
                while (it2.hasNext()) {
                    uVarA.f(materialCalendarGridView, it2.next().longValue());
                }
                uVarA.f19992c = interfaceC2362d.L0();
            }
        }
        materialCalendarGridView.setOnItemClickListener(new v(this, materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.A d(@NonNull ViewGroup viewGroup) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_month_labeled, viewGroup, false);
        if (!p.j(viewGroup.getContext(), android.R.attr.windowFullscreen)) {
            return new a(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.n(-1, this.f20002h));
        return new a(linearLayout, true);
    }
}
