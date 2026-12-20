package com.google.android.material.datepicker;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: MaterialCalendar.java */
/* JADX INFO: loaded from: classes.dex */
public class o implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f19939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaterialCalendar f19940b;

    public o(MaterialCalendar materialCalendar, w wVar) {
        this.f19940b = materialCalendar;
        this.f19939a = wVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MaterialCalendar materialCalendar = this.f19940b;
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) materialCalendar.f19885j.getLayoutManager();
        View viewL0 = linearLayoutManager.L0(0, linearLayoutManager.v(), false);
        int iF = (viewL0 == null ? -1 : RecyclerView.m.F(viewL0)) + 1;
        if (iF < materialCalendar.f19885j.getAdapter().a()) {
            materialCalendar.f(this.f19939a.f19998d.f19895a.k(iF));
        }
    }
}
