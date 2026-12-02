package com.freshchat.consumer.sdk.j;

import android.content.Context;
import com.freshchat.consumer.sdk.Event;
import com.freshchat.consumer.sdk.beans.Channel;
import com.freshchat.consumer.sdk.beans.Conversation;
import com.freshchat.consumer.sdk.j.bg;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public final class bw implements bg.b {
    final /* synthetic */ long fk;
    final /* synthetic */ Context iI;
    final /* synthetic */ boolean kJ;
    final /* synthetic */ int nW;
    final /* synthetic */ String nX;

    /* JADX INFO: Access modifiers changed from: package-private */
    public bw(Context context, long j, boolean z, int i, String str) {
        this.iI = context;
        this.fk = j;
        this.kJ = z;
        this.nW = i;
        this.nX = str;
    }

    @Override // com.freshchat.consumer.sdk.j.bg.b
    public Event gy() {
        bg.a a;
        Channel j;
        Event gz;
        bg.a a2;
        Conversation c;
        bg.a a3;
        a = bg.a(Event.EventName.FCEventCsatSubmit);
        j = bg.j(this.iI, this.fk);
        if (j != null) {
            a2 = a.a(Event.Property.FCPropertyChannelID, j.getChannelAlias());
            a2.a(Event.Property.FCPropertyChannelName, j.getName());
            c = bg.c(this.iI, j.getId());
            if (c != null) {
                a3 = a.a(Event.Property.FCPropertyConversationID, Long.valueOf(c.getConversationId()));
                a3.a(Event.Property.FCPropertyResolutionStatus, Boolean.valueOf(this.kJ));
            }
        }
        if (this.nW > 0) {
            a.a(Event.Property.FCPropertyRating, Integer.valueOf(this.nW));
        }
        if (as.a(this.nX)) {
            a.a(Event.Property.FCPropertyComment, this.nX);
        }
        gz = a.gz();
        return gz;
    }
}
