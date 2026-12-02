package com.freshchat.consumer.sdk.j;

import android.content.Context;
import com.freshchat.consumer.sdk.Event;
import com.freshchat.consumer.sdk.beans.Channel;
import com.freshchat.consumer.sdk.beans.Conversation;
import com.freshchat.consumer.sdk.j.bg;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public final class bu implements bg.b {
    final /* synthetic */ long fk;
    final /* synthetic */ Context iI;
    final /* synthetic */ String[] lS;

    /* JADX INFO: Access modifiers changed from: package-private */
    public bu(Context context, long j, String[] strArr) {
        this.iI = context;
        this.fk = j;
        this.lS = strArr;
    }

    @Override // com.freshchat.consumer.sdk.j.bg.b
    public Event gy() {
        bg.a a;
        Channel j;
        Event gz;
        bg.a a2;
        Conversation c;
        a = bg.a(Event.EventName.FCEventConversationOpen);
        j = bg.j(this.iI, this.fk);
        if (j != null) {
            a2 = a.a(Event.Property.FCPropertyChannelID, j.getChannelAlias());
            a2.a(Event.Property.FCPropertyChannelName, j.getName());
            c = bg.c(this.iI, j.getId());
            if (c != null) {
                a.a(Event.Property.FCPropertyConversationID, Long.valueOf(c.getConversationId()));
            }
        }
        if (as.f(this.lS)) {
            a.a(Event.Property.FCPropertyInputTags, Arrays.toString(this.lS));
        }
        gz = a.gz();
        return gz;
    }
}
