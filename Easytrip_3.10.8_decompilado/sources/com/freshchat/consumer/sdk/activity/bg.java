package com.freshchat.consumer.sdk.activity;

import android.view.View;
import com.freshchat.consumer.sdk.beans.fragment.CallbackButtonFragment;

/* loaded from: classes3.dex */
class bg implements View.OnClickListener {
    final /* synthetic */ CallbackButtonFragment jj;
    final /* synthetic */ BotFaqDetailsActivity jk;

    /* JADX INFO: Access modifiers changed from: package-private */
    public bg(BotFaqDetailsActivity botFaqDetailsActivity, CallbackButtonFragment callbackButtonFragment) {
        this.jk = botFaqDetailsActivity;
        this.jj = callbackButtonFragment;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.jk.a(this.jj);
    }
}
