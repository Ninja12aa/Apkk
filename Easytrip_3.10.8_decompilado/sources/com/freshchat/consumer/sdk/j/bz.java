package com.freshchat.consumer.sdk.j;

import android.content.Context;
import com.freshchat.consumer.sdk.beans.UserEvent;
import com.freshchat.consumer.sdk.j.by;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class bz implements Runnable {
    final /* synthetic */ Context iI;
    final /* synthetic */ String mM;
    final /* synthetic */ Map mN;
    final /* synthetic */ by mO;

    /* JADX INFO: Access modifiers changed from: package-private */
    public bz(by byVar, Context context, String str, Map map) {
        this.mO = byVar;
        this.iI = context;
        this.mM = str;
        this.mN = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        Map b;
        by.a aVar;
        try {
            this.mO.E(this.iI, this.mM);
            b = this.mO.b(this.iI, this.mN);
            UserEvent userEvent = new UserEvent(this.mM, b, n.fP());
            aVar = this.mO.mI;
            aVar.a(this.iI, userEvent);
            this.mO.bQ(this.iI);
            this.mO.e(this.iI, false);
        } catch (Exception e) {
            q.a(e);
        }
    }
}
