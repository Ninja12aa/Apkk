package com.google.android.material.datepicker;

import android.view.View;
import java.util.Calendar;

/* JADX INFO: compiled from: YearGridAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public class D implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ E f19874b;

    public D(E e10, int i10) {
        this.f19874b = e10;
        this.f19873a = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        E e10 = this.f19874b;
        t tVarA = t.a(this.f19873a, e10.f19875d.f19881f.f19982b);
        MaterialCalendar<?> materialCalendar = e10.f19875d;
        C2359a c2359a = materialCalendar.f19879d;
        t tVar = c2359a.f19895a;
        Calendar calendar = tVar.f19981a;
        Calendar calendar2 = tVarA.f19981a;
        if (calendar2.compareTo(calendar) < 0) {
            tVarA = tVar;
        } else {
            t tVar2 = c2359a.f19896b;
            if (calendar2.compareTo(tVar2.f19981a) > 0) {
                tVarA = tVar2;
            }
        }
        materialCalendar.f(tVarA);
        materialCalendar.g(MaterialCalendar.CalendarSelector.DAY);
    }
}
