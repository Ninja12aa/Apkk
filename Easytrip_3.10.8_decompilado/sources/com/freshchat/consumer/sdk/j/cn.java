package com.freshchat.consumer.sdk.j;

import android.content.Context;
import com.freshchat.consumer.sdk.beans.Message;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public final class cn implements Runnable {
    final /* synthetic */ long fk;
    final /* synthetic */ Context iI;
    final /* synthetic */ Message os;

    /* JADX INFO: Access modifiers changed from: package-private */
    public cn(Message message, Context context, long j) {
        this.os = message;
        this.iI = context;
        this.fk = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.os);
        cm.a(this.iI, arrayList, this.fk);
    }
}
