package com.freshchat.consumer.sdk.activity;

import android.view.View;
import com.freshchat.consumer.sdk.beans.fragment.CallbackButtonFragment;

/* loaded from: classes3.dex */
class bh implements View.OnClickListener {
    final /* synthetic */ BotFaqDetailsActivity jk;
    final /* synthetic */ CallbackButtonFragment jl;

    /* JADX INFO: Access modifiers changed from: package-private */
    public bh(BotFaqDetailsActivity botFaqDetailsActivity, CallbackButtonFragment callbackButtonFragment) {
        this.jk = botFaqDetailsActivity;
        this.jl = callbackButtonFragment;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.jk.a(this.jl);
    }
}
