package com.google.android.material.datepicker;

import N1.I;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Calendar;

/* loaded from: classes.dex */
public final class f implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10378a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f10379b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f10380c;

    public /* synthetic */ f(k kVar, s sVar, int i9) {
        this.f10378a = i9;
        this.f10380c = kVar;
        this.f10379b = sVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f10378a) {
            case 0:
                k kVar = this.f10380c;
                int I02 = ((LinearLayoutManager) kVar.f10395r0.getLayoutManager()).I0() - 1;
                if (I02 >= 0) {
                    Calendar a2 = w.a(this.f10379b.f10443c.f10364a.f10427a);
                    a2.add(2, I02);
                    kVar.Z(new o(a2));
                    break;
                }
                break;
            default:
                k kVar2 = this.f10380c;
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) kVar2.f10395r0.getLayoutManager();
                View K02 = linearLayoutManager.K0(0, linearLayoutManager.v(), false);
                int F5 = (K02 == null ? -1 : I.F(K02)) + 1;
                if (F5 < kVar2.f10395r0.getAdapter().a()) {
                    Calendar a4 = w.a(this.f10379b.f10443c.f10364a.f10427a);
                    a4.add(2, F5);
                    kVar2.Z(new o(a4));
                    break;
                }
                break;
        }
    }
}
