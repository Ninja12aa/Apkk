package com.google.android.material.datepicker;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: compiled from: MaterialCalendar.java */
/* JADX INFO: loaded from: classes.dex */
public class m extends RecyclerView.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f19935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaterialButton f19936b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MaterialCalendar f19937c;

    public m(MaterialCalendar materialCalendar, w wVar, MaterialButton materialButton) {
        this.f19937c = materialCalendar;
        this.f19935a = wVar;
        this.f19936b = materialButton;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public final void a(@NonNull RecyclerView recyclerView, int i10) {
        if (i10 == 0) {
            recyclerView.announceForAccessibility(this.f19936b.getText());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public final void b(@NonNull RecyclerView recyclerView, int i10, int i11) {
        int iJ0;
        MaterialCalendar materialCalendar = this.f19937c;
        if (i10 < 0) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) materialCalendar.f19885j.getLayoutManager();
            View viewL0 = linearLayoutManager.L0(0, linearLayoutManager.v(), false);
            iJ0 = viewL0 == null ? -1 : RecyclerView.m.F(viewL0);
        } else {
            iJ0 = ((LinearLayoutManager) materialCalendar.f19885j.getLayoutManager()).J0();
        }
        w wVar = this.f19935a;
        materialCalendar.f19881f = wVar.f19998d.f19895a.k(iJ0);
        this.f19936b.setText(wVar.f19998d.f19895a.k(iJ0).j());
    }
}
