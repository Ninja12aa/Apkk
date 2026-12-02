package com.freshchat.consumer.sdk.a;

import android.view.View;
import com.freshchat.consumer.sdk.a.e;
import com.freshchat.consumer.sdk.beans.fragment.MessageFragment;
import com.freshchat.consumer.sdk.beans.fragment.QuickReplyButtonFragment;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class f implements View.OnClickListener {
    final /* synthetic */ MessageFragment mZ;
    final /* synthetic */ e na;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(e eVar, MessageFragment messageFragment) {
        this.na = eVar;
        this.mZ = messageFragment;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        e.a aVar;
        long j;
        aVar = this.na.mY;
        QuickReplyButtonFragment quickReplyButtonFragment = (QuickReplyButtonFragment) this.mZ;
        j = this.na.originalMessageId;
        aVar.a(quickReplyButtonFragment, j);
    }
}
