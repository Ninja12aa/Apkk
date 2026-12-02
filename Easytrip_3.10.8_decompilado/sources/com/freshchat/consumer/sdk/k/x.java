package com.freshchat.consumer.sdk.k;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class x extends com.freshchat.consumer.sdk.i.d {
    final /* synthetic */ w rD;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(w wVar, long j) {
        super(j);
        this.rD = wVar;
    }

    @Override // com.freshchat.consumer.sdk.i.d
    public void execute() {
        String str;
        w wVar = this.rD;
        str = wVar.rj;
        if (wVar.bz(str)) {
            this.rD.jd();
        }
    }
}
