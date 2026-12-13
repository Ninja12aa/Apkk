package com.google.android.material.datepicker;

import android.view.View;
import android.widget.AdapterView;

/* loaded from: classes.dex */
public final class q implements AdapterView.OnItemClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MaterialCalendarGridView f10439a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f10440b;

    public q(s sVar, MaterialCalendarGridView materialCalendarGridView) {
        this.f10440b = sVar;
        this.f10439a = materialCalendarGridView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i9, long j9) {
        MaterialCalendarGridView materialCalendarGridView = this.f10439a;
        p a2 = materialCalendarGridView.a();
        if (i9 < a2.a() || i9 > a2.c()) {
            return;
        }
        if (materialCalendarGridView.a().getItem(i9).longValue() >= ((k) this.f10440b.f10444d.f8461b).f10390m0.f10366c.f10373a) {
            throw null;
        }
    }
}
