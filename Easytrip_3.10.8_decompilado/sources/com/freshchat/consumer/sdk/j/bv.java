package com.freshchat.consumer.sdk.j;

import android.content.Context;
import com.freshchat.consumer.sdk.Event;
import com.freshchat.consumer.sdk.beans.Channel;
import com.freshchat.consumer.sdk.j.bg;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public final class bv implements bg.b {
    final /* synthetic */ long fk;
    final /* synthetic */ Context iI;
    final /* synthetic */ long nV;

    /* JADX INFO: Access modifiers changed from: package-private */
    public bv(long j, Context context, long j2) {
        this.nV = j;
        this.iI = context;
        this.fk = j2;
    }

    @Override // com.freshchat.consumer.sdk.j.bg.b
    public Event gy() {
        bg.a a;
        bg.a a2;
        Channel j;
        Event gz;
        bg.a a3;
        a = bg.a(Event.EventName.FCEventCsatExpiry);
        a2 = a.a(Event.Property.FCPropertyConversationID, Long.valueOf(this.nV));
        j = bg.j(this.iI, this.fk);
        if (j != null) {
            a3 = a2.a(Event.Property.FCPropertyChannelID, j.getChannelAlias());
            a3.a(Event.Property.FCPropertyChannelName, j.getName());
        }
        gz = a2.gz();
        return gz;
    }
}
