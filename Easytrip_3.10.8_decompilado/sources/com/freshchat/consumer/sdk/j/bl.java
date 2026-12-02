package com.freshchat.consumer.sdk.j;

import com.freshchat.consumer.sdk.Event;
import com.freshchat.consumer.sdk.j.bg;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public final class bl implements bg.b {
    final /* synthetic */ String jU;
    final /* synthetic */ String jV;
    final /* synthetic */ String lN;

    /* JADX INFO: Access modifiers changed from: package-private */
    public bl(String str, String str2, String str3) {
        this.lN = str;
        this.jU = str2;
        this.jV = str3;
    }

    @Override // com.freshchat.consumer.sdk.j.bg.b
    public Event gy() {
        bg.a a;
        bg.a a2;
        bg.a a3;
        bg.a a4;
        Event gz;
        a = bg.a(Event.EventName.FCEventBotFAQOpen);
        a2 = a.a(Event.Property.FCPropertyBotFAQTitle, this.lN);
        a3 = a2.a(Event.Property.FCPropertyBotFAQReferenceId, this.jU);
        a4 = a3.a(Event.Property.FCPropertyBotFAQPlaceholderReferenceId, this.jV);
        gz = a4.gz();
        return gz;
    }
}
