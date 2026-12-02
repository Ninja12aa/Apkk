package com.freshchat.consumer.sdk.k;

import java.util.List;

/* loaded from: classes3.dex */
class d implements Runnable {
    final /* synthetic */ c lC;
    final /* synthetic */ List nr;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(c cVar, List list) {
        this.lC = cVar;
        this.nr = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.lC.C(this.nr) == com.freshchat.consumer.sdk.b.k.DROP_DOWN) {
            this.lC.x(this.lC.E(this.nr));
        }
    }
}
