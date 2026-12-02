package com.freshchat.consumer.sdk.j;

import android.view.View;
import com.freshchat.consumer.sdk.beans.Message;
import com.freshchat.consumer.sdk.j.cj;

/* loaded from: classes3.dex */
final class ck implements View.OnClickListener {
    final /* synthetic */ Message os;
    final /* synthetic */ cj.a pQ;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ck(cj.a aVar, Message message) {
        this.pQ = aVar;
        this.os = message;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        cj.a aVar = this.pQ;
        if (aVar != null) {
            aVar.p(this.os);
        }
    }
}
