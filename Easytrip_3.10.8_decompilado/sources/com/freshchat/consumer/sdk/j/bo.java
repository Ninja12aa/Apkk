package com.freshchat.consumer.sdk.j;

import com.freshchat.consumer.sdk.Event;
import com.freshchat.consumer.sdk.beans.fragment.QuickReplyButtonFragment;
import com.freshchat.consumer.sdk.j.ab;
import com.freshchat.consumer.sdk.j.bg;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public final class bo implements bg.b {
    final /* synthetic */ QuickReplyButtonFragment jX;

    /* JADX INFO: Access modifiers changed from: package-private */
    public bo(QuickReplyButtonFragment quickReplyButtonFragment) {
        this.jX = quickReplyButtonFragment;
    }

    @Override // com.freshchat.consumer.sdk.j.bg.b
    public Event gy() {
        bg.a a;
        Event gz;
        String json = new ab(new ab.d()).toJson(this.jX);
        a = bg.a(Event.EventName.FCEventDropDownOptionSelect);
        if (as.a(json)) {
            a.a(Event.Property.FCPropertyOption, json);
        }
        gz = a.gz();
        return gz;
    }
}
