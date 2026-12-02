package com.freshchat.consumer.sdk.j;

import com.freshchat.consumer.sdk.Event;
import com.freshchat.consumer.sdk.j.bg;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public final class bs implements bg.b {
    final /* synthetic */ String lU;
    final /* synthetic */ int lV;
    final /* synthetic */ boolean lW;

    /* JADX INFO: Access modifiers changed from: package-private */
    public bs(String str, int i, boolean z) {
        this.lU = str;
        this.lV = i;
        this.lW = z;
    }

    @Override // com.freshchat.consumer.sdk.j.bg.b
    public Event gy() {
        bg.a a;
        bg.a a2;
        bg.a a3;
        bg.a a4;
        Event gz;
        a = bg.a(Event.EventName.FCEventFAQSearch);
        a2 = a.a(Event.Property.FCPropertySearchKey, this.lU);
        a3 = a2.a(Event.Property.FCPropertySearchFAQCount, Integer.valueOf(this.lV));
        a4 = a3.a(Event.Property.FCPropertyIsRelevant, Boolean.valueOf(this.lW));
        gz = a4.gz();
        return gz;
    }
}
