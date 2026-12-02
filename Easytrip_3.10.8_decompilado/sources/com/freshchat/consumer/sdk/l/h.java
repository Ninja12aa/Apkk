package com.freshchat.consumer.sdk.l;

import com.freshchat.consumer.sdk.beans.Message;

/* loaded from: classes3.dex */
class h implements Runnable {
    final /* synthetic */ Message pE;
    final /* synthetic */ g pF;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(g gVar, Message message) {
        this.pF = gVar;
        this.pE = message;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.pF.pD.o(this.pE);
    }
}
