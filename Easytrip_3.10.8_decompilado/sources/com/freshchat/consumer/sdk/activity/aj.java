package com.freshchat.consumer.sdk.activity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes3.dex */
class aj extends BroadcastReceiver {
    final /* synthetic */ ah ph;

    /* JADX INFO: Access modifiers changed from: package-private */
    public aj(ah ahVar) {
        this.ph = ahVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        this.ph.a(context, intent);
    }
}
