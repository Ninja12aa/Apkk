package com.google.android.material.datepicker;

import N1.I;
import N1.L;
import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import android.icu.util.TimeZone;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class i extends L {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f10384a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaterialButton f10385b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f10386c;

    public i(k kVar, s sVar, MaterialButton materialButton) {
        this.f10386c = kVar;
        this.f10384a = sVar;
        this.f10385b = materialButton;
    }

    @Override // N1.L
    public final void a(RecyclerView recyclerView, int i9) {
        if (i9 == 0) {
            recyclerView.announceForAccessibility(this.f10385b.getText());
        }
    }

    @Override // N1.L
    public final void b(RecyclerView recyclerView, int i9, int i10) {
        int I02;
        k kVar = this.f10386c;
        if (i9 < 0) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) kVar.f10395r0.getLayoutManager();
            View K02 = linearLayoutManager.K0(0, linearLayoutManager.v(), false);
            I02 = K02 == null ? -1 : I.F(K02);
        } else {
            I02 = ((LinearLayoutManager) kVar.f10395r0.getLayoutManager()).I0();
        }
        b bVar = this.f10384a.f10443c;
        Calendar a2 = w.a(bVar.f10364a.f10427a);
        a2.add(2, I02);
        kVar.f10391n0 = new o(a2);
        Calendar a4 = w.a(bVar.f10364a.f10427a);
        a4.add(2, I02);
        a4.set(5, 1);
        Calendar a6 = w.a(a4);
        a6.get(2);
        a6.get(1);
        a6.getMaximum(7);
        a6.getActualMaximum(5);
        a6.getTimeInMillis();
        long timeInMillis = a6.getTimeInMillis();
        Locale locale = Locale.getDefault();
        AtomicReference atomicReference = w.f10447a;
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("yMMMM", locale);
        instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
        instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
        this.f10385b.setText(instanceForSkeleton.format(new Date(timeInMillis)));
    }
}
