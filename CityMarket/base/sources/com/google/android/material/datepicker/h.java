package com.google.android.material.datepicker;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;

/* JADX INFO: compiled from: MaterialCalendar.java */
/* JADX INFO: loaded from: classes.dex */
public class h implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f19927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaterialCalendar f19928b;

    public h(MaterialCalendar materialCalendar, w wVar) {
        this.f19928b = materialCalendar;
        this.f19927a = wVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MaterialCalendar materialCalendar = this.f19928b;
        int iJ0 = ((LinearLayoutManager) materialCalendar.f19885j.getLayoutManager()).J0() - 1;
        if (iJ0 >= 0) {
            materialCalendar.f(this.f19927a.f19998d.f19895a.k(iJ0));
        }
    }
}
