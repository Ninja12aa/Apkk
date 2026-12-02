package com.freshchat.consumer.sdk.j;

import com.freshchat.consumer.sdk.Event;
import com.freshchat.consumer.sdk.j.bg;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public final class cu implements bg.b {
    final /* synthetic */ Event.EventName lv;
    final /* synthetic */ String lw;

    /* JADX INFO: Access modifiers changed from: package-private */
    public cu(Event.EventName eventName, String str) {
        this.lv = eventName;
        this.lw = str;
    }

    @Override // com.freshchat.consumer.sdk.j.bg.b
    public Event gy() {
        bg.a a;
        bg.a a2;
        Event gz;
        a = bg.a(this.lv);
        a2 = a.a(Event.Property.FCPropertyInviteId, this.lw);
        gz = a2.gz();
        return gz;
    }
}
