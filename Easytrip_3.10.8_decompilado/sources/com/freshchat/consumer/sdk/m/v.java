package com.freshchat.consumer.sdk.m;

import android.view.View;
import com.freshchat.consumer.sdk.beans.CalendarDay;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class v implements View.OnClickListener {
    final /* synthetic */ t pp;

    /* JADX INFO: Access modifiers changed from: package-private */
    public v(t tVar) {
        this.pp = tVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        com.freshchat.consumer.sdk.k.p pVar;
        com.freshchat.consumer.sdk.k.p pVar2;
        f hB = this.pp.hB();
        if (hB != null) {
            pVar = this.pp.pn;
            CalendarDay.TimeSlot ih = pVar.ih();
            pVar2 = this.pp.pn;
            int calendarType = pVar2.getCalendarType();
            if (ih != null) {
                hB.a(ih, calendarType);
            }
        }
    }
}
