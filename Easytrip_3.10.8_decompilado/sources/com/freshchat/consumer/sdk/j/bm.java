package com.freshchat.consumer.sdk.j;

import com.freshchat.consumer.sdk.Event;
import com.freshchat.consumer.sdk.j.bg;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public final class bm implements bg.b {
    final /* synthetic */ String jW;

    /* JADX INFO: Access modifiers changed from: package-private */
    public bm(String str) {
        this.jW = str;
    }

    @Override // com.freshchat.consumer.sdk.j.bg.b
    public Event gy() {
        bg.a a;
        bg.a a2;
        Event gz;
        a = bg.a(Event.EventName.FCEventBotFAQVote);
        a2 = a.a(Event.Property.FCPropertyBotFAQFeedback, this.jW);
        gz = a2.gz();
        return gz;
    }
}
