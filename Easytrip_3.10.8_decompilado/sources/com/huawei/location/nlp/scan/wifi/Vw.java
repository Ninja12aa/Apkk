package com.huawei.location.nlp.scan.wifi;

import android.content.Context;
import android.content.Intent;
import com.huawei.secure.android.common.intent.SafeBroadcastReceiver;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class Vw extends SafeBroadcastReceiver {
    final /* synthetic */ FB yn;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Vw(FB fb) {
        this.yn = fb;
    }

    @Override // com.huawei.secure.android.common.intent.SafeBroadcastReceiver
    public void onReceiveMsg(Context context, Intent intent) {
        boolean z;
        z = this.yn.dC;
        if (z) {
            return;
        }
        FB.yn(this.yn, intent);
    }
}
