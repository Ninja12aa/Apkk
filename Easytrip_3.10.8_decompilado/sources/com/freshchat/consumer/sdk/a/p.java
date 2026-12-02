package com.freshchat.consumer.sdk.a;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import com.freshchat.consumer.sdk.a.d;
import com.freshchat.consumer.sdk.beans.Message;
import com.freshchat.consumer.sdk.j.bg;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class p implements View.OnClickListener {
    final /* synthetic */ Message os;
    final /* synthetic */ d ot;
    final /* synthetic */ View pW;
    final /* synthetic */ d.e pX;
    final /* synthetic */ boolean qA;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(d dVar, d.e eVar, Message message, boolean z, View view) {
        this.ot = dVar;
        this.pX = eVar;
        this.os = message;
        this.qA = z;
        this.pW = view;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Context context;
        Set set;
        d.g gVar;
        Context context2;
        Set set2;
        View ir = this.pX.ir();
        boolean z = ir.getVisibility() == 0;
        if (z) {
            context2 = this.ot.context;
            bg.f(context2, false);
            set2 = this.ot.pU;
            set2.remove(Long.valueOf(this.os.getId()));
            com.freshchat.consumer.sdk.b.i.c(ir);
        } else {
            context = this.ot.context;
            bg.f(context, true);
            set = this.ot.pU;
            set.add(Long.valueOf(this.os.getId()));
            this.ot.b(this.pX, this.os, this.qA);
            LinearLayout ip = this.pX.ip();
            d dVar = this.ot;
            Message message = this.os;
            gVar = dVar.oq;
            ip.setOnLongClickListener(new d.h(message, gVar, false));
        }
        this.ot.a(this.pW, !z);
    }
}
