package com.freshchat.consumer.sdk.j;

import android.content.Context;
import com.freshchat.consumer.sdk.Event;
import com.freshchat.consumer.sdk.beans.Channel;
import com.freshchat.consumer.sdk.beans.Conversation;
import com.freshchat.consumer.sdk.j.bg;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public final class bn implements bg.b {
    final /* synthetic */ long fk;
    final /* synthetic */ Context iI;

    /* JADX INFO: Access modifiers changed from: package-private */
    public bn(Context context, long j) {
        this.iI = context;
        this.fk = j;
    }

    @Override // com.freshchat.consumer.sdk.j.bg.b
    public Event gy() {
        bg.a a;
        Channel j;
        Event gz;
        bg.a a2;
        Conversation c;
        a = bg.a(Event.EventName.FCEventMessageSent);
        j = bg.j(this.iI, this.fk);
        if (j != null) {
            a2 = a.a(Event.Property.FCPropertyChannelID, j.getChannelAlias());
            a2.a(Event.Property.FCPropertyChannelName, j.getName());
            c = bg.c(this.iI, this.fk);
            if (c != null) {
                a.a(Event.Property.FCPropertyConversationID, Long.valueOf(c.getConversationId()));
            }
        }
        gz = a.gz();
        return gz;
    }
}
