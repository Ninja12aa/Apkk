package com.google.android.material.datepicker;

import N1.B;
import N1.J;
import N1.X;
import a7.C0363a;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.linn.datcel.R;
import java.util.Calendar;

/* loaded from: classes.dex */
public final class s extends B {

    /* renamed from: c, reason: collision with root package name */
    public final b f10443c;

    /* renamed from: d, reason: collision with root package name */
    public final C0363a f10444d;

    /* renamed from: e, reason: collision with root package name */
    public final int f10445e;

    public s(ContextThemeWrapper contextThemeWrapper, b bVar, C0363a c0363a) {
        o oVar = bVar.f10364a;
        o oVar2 = bVar.f10367d;
        if (oVar.f10427a.compareTo(oVar2.f10427a) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (oVar2.f10427a.compareTo(bVar.f10365b.f10427a) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.f10445e = (contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) * p.f10434d) + (l.f0(contextThemeWrapper, android.R.attr.windowFullscreen) ? contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) : 0);
        this.f10443c = bVar;
        this.f10444d = c0363a;
        if (this.f4421a.a()) {
            throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }
        this.f4422b = true;
    }

    @Override // N1.B
    public final int a() {
        return this.f10443c.f10370t;
    }

    @Override // N1.B
    public final long b(int i9) {
        Calendar a2 = w.a(this.f10443c.f10364a.f10427a);
        a2.add(2, i9);
        a2.set(5, 1);
        Calendar a4 = w.a(a2);
        a4.get(2);
        a4.get(1);
        a4.getMaximum(7);
        a4.getActualMaximum(5);
        a4.getTimeInMillis();
        return a4.getTimeInMillis();
    }

    @Override // N1.B
    public final void c(X x8, int i9) {
        r rVar = (r) x8;
        b bVar = this.f10443c;
        Calendar a2 = w.a(bVar.f10364a.f10427a);
        a2.add(2, i9);
        o oVar = new o(a2);
        rVar.f10441t.setText(oVar.c());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) rVar.f10442u.findViewById(R.id.month_grid);
        if (materialCalendarGridView.a() == null || !oVar.equals(materialCalendarGridView.a().f10436a)) {
            new p(oVar, bVar);
            throw null;
        }
        materialCalendarGridView.invalidate();
        materialCalendarGridView.a().getClass();
        throw null;
    }

    @Override // N1.B
    public final X d(ViewGroup viewGroup) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_month_labeled, viewGroup, false);
        if (!l.f0(viewGroup.getContext(), android.R.attr.windowFullscreen)) {
            return new r(linearLayout, false);
        }
        linearLayout.setLayoutParams(new J(-1, this.f10445e));
        return new r(linearLayout, true);
    }
}
