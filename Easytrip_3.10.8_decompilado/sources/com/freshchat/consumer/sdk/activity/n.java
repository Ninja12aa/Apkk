package com.freshchat.consumer.sdk.activity;

import android.content.DialogInterface;
import com.freshchat.consumer.sdk.beans.Csat;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class n implements DialogInterface.OnCancelListener {
    final /* synthetic */ ConversationDetailActivity be;
    final /* synthetic */ Csat hF;
    final /* synthetic */ boolean kJ;

    /* JADX INFO: Access modifiers changed from: package-private */
    public n(ConversationDetailActivity conversationDetailActivity, Csat csat, boolean z) {
        this.be = conversationDetailActivity;
        this.hF = csat;
        this.kJ = z;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.be.a(this.hF, this.kJ);
        com.freshchat.consumer.sdk.j.bg.a(this.be.getContext(), this.be.channelId, this.kJ, 0, null);
        this.be.aY();
    }
}
