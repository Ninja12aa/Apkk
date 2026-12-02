package com.freshchat.consumer.sdk.service.c;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import androidx.core.app.NotificationCompat;
import java.util.Random;
import lib.android.paypal.com.magnessdk.c;

/* loaded from: classes3.dex */
public class q extends b<com.freshchat.consumer.sdk.service.e.s, com.freshchat.consumer.sdk.service.e.k> {
    private long dx() {
        return (new Random().nextInt(9) + 1) * c.b.q;
    }

    @Override // com.freshchat.consumer.sdk.service.c.j
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.freshchat.consumer.sdk.service.e.k b(com.freshchat.consumer.sdk.service.e.s sVar) {
        com.freshchat.consumer.sdk.j.ai.d("FRESHCHAT", "StartBackgroundAlarmRequestHandler::handleRequest() called");
        Context context = getContext();
        if (!com.freshchat.consumer.sdk.service.a.c.s(context)) {
            return new com.freshchat.consumer.sdk.service.e.h(false);
        }
        PendingIntent Z = com.freshchat.consumer.sdk.j.e.Z(context);
        long currentTimeMillis = System.currentTimeMillis() + dx();
        ((AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM)).setRepeating(0, currentTimeMillis, 3600000L, Z);
        com.freshchat.consumer.sdk.j.ai.d("FRESHCHAT", "StartBackgroundAlarmRequestHandler::Starting alarm from " + com.freshchat.consumer.sdk.j.n.i(context, currentTimeMillis) + ", with an interval of 3600000 ms");
        return new com.freshchat.consumer.sdk.service.e.h(true);
    }
}
