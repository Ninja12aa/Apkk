package com.google.android.material.datepicker;

import android.view.View;
import android.widget.AdapterView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;

/* JADX INFO: compiled from: MonthsPagerAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public class v implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MaterialCalendarGridView f19996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f19997b;

    public v(w wVar, MaterialCalendarGridView materialCalendarGridView) {
        this.f19997b = wVar;
        this.f19996a = materialCalendarGridView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        MaterialCalendarGridView materialCalendarGridView = this.f19996a;
        u uVarA = materialCalendarGridView.a();
        if (i10 < uVarA.a() || i10 > uVarA.d()) {
            return;
        }
        MaterialCalendar.d dVar = this.f19997b.f20001g;
        long jLongValue = materialCalendarGridView.a().getItem(i10).longValue();
        MaterialCalendar materialCalendar = MaterialCalendar.this;
        if (materialCalendar.f19879d.f19897c.s0(jLongValue)) {
            materialCalendar.f19878c.w();
            Iterator it = materialCalendar.f20005a.iterator();
            while (it.hasNext()) {
                ((x) it.next()).a(materialCalendar.f19878c.c());
            }
            materialCalendar.f19885j.getAdapter().f15604a.b();
            RecyclerView recyclerView = materialCalendar.f19884i;
            if (recyclerView != null) {
                recyclerView.getAdapter().f15604a.b();
            }
        }
    }
}
