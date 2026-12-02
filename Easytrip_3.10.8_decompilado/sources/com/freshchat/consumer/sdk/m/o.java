package com.freshchat.consumer.sdk.m;

import android.os.Bundle;
import android.view.View;
import com.freshchat.consumer.sdk.a.l;
import com.freshchat.consumer.sdk.m.a;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class o implements View.OnClickListener {
    final /* synthetic */ n pl;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(n nVar) {
        this.pl = nVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        com.freshchat.consumer.sdk.k.r rVar;
        rVar = this.pl.qZ;
        ArrayList<l.b> jp = rVar.jp();
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("EXTRA_CALENDAR_ALL_TIMESLOTS", jp);
        bundle.putInt("EXTRA_CALENDAR_TYPE", this.pl.getCalendarType());
        this.pl.a(a.EnumC0060a.CALENDAR_ALL_TIMESLOTS_VIEW_FRAGMENT, bundle);
    }
}
