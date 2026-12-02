package com.freshchat.consumer.sdk.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.freshchat.consumer.sdk.j.aa;
import com.freshchat.consumer.sdk.j.ag;
import com.freshchat.consumer.sdk.j.ai;
import com.freshchat.consumer.sdk.j.al;
import com.freshchat.consumer.sdk.j.q;

/* loaded from: classes3.dex */
public class FreshchatNetworkChangeReceiver extends BroadcastReceiver {
    private boolean e(Intent intent) {
        return intent != null && "android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction());
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        ai.d("FRESHCHAT", "NetworkChangeReceiver::onReceive() called");
        ag.a("FRESHCHAT", intent);
        try {
            if (e(intent)) {
                aa.c(context, al.aS(context.getApplicationContext()));
            }
        } catch (Exception e) {
            q.a(e);
        }
    }
}
