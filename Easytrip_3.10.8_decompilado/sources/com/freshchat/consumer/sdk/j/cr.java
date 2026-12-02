package com.freshchat.consumer.sdk.j;

import com.freshchat.consumer.sdk.Event;
import com.freshchat.consumer.sdk.j.bg;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public final class cr implements bg.b {
    final /* synthetic */ boolean jZ;

    /* JADX INFO: Access modifiers changed from: package-private */
    public cr(boolean z) {
        this.jZ = z;
    }

    @Override // com.freshchat.consumer.sdk.j.bg.b
    public Event gy() {
        bg.a a;
        Event gz;
        a = bg.a(this.jZ ? Event.EventName.FCEventShowOriginalClick : Event.EventName.FCEventHideOriginalClick);
        gz = a.gz();
        return gz;
    }
}
