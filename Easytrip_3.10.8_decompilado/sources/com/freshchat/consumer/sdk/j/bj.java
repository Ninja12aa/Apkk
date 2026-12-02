package com.freshchat.consumer.sdk.j;

import android.net.Uri;
import com.freshchat.consumer.sdk.Event;
import com.freshchat.consumer.sdk.j.bg;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public final class bj implements bg.b {
    final /* synthetic */ Uri iD;

    /* JADX INFO: Access modifiers changed from: package-private */
    public bj(Uri uri) {
        this.iD = uri;
    }

    @Override // com.freshchat.consumer.sdk.j.bg.b
    public Event gy() {
        bg.a a;
        bg.a a2;
        Event gz;
        a = bg.a(Event.EventName.FCEventLinkTap);
        a2 = a.a(Event.Property.FCPropertyURL, this.iD.toString());
        gz = a2.gz();
        return gz;
    }
}
