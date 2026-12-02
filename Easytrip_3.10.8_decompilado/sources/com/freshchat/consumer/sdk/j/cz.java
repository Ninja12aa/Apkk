package com.freshchat.consumer.sdk.j;

import com.freshchat.consumer.sdk.Event;
import com.freshchat.consumer.sdk.j.bg;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public final class cz implements bg.b {
    final /* synthetic */ Event.EventName lY;

    /* JADX INFO: Access modifiers changed from: package-private */
    public cz(Event.EventName eventName) {
        this.lY = eventName;
    }

    @Override // com.freshchat.consumer.sdk.j.bg.b
    public Event gy() {
        bg.a a;
        Event gz;
        a = bg.a(this.lY);
        gz = a.gz();
        return gz;
    }
}
