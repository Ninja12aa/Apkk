package com.freshchat.consumer.sdk.m;

import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import com.freshchat.consumer.sdk.j.as;
import com.freshchat.consumer.sdk.m.a;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class m implements View.OnClickListener {
    final /* synthetic */ j pf;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(j jVar) {
        this.pf = jVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        AppCompatEditText appCompatEditText;
        AppCompatEditText appCompatEditText2;
        com.freshchat.consumer.sdk.k.k kVar;
        appCompatEditText = this.pf.dS;
        if (as.a(appCompatEditText.getText())) {
            appCompatEditText2 = this.pf.dS;
            String obj = appCompatEditText2.getText().toString();
            kVar = this.pf.pc;
            kVar.bq(obj);
            this.pf.a(a.EnumC0060a.CALENDAR_LIMITED_TIMESLOTS_VIEW_FRAGMENT);
        }
    }
}
