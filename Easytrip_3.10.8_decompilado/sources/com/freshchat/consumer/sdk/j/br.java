package com.freshchat.consumer.sdk.j;

import com.freshchat.consumer.sdk.Event;
import com.freshchat.consumer.sdk.j.bg;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public final class br implements bg.b {
    final /* synthetic */ String[] lS;

    /* JADX INFO: Access modifiers changed from: package-private */
    public br(String[] strArr) {
        this.lS = strArr;
    }

    @Override // com.freshchat.consumer.sdk.j.bg.b
    public Event gy() {
        bg.a a;
        Event gz;
        a = bg.a(Event.EventName.FCEventFAQCategoryListOpen);
        if (as.f(this.lS)) {
            a.a(Event.Property.FCPropertyInputTags, Arrays.toString(this.lS));
        }
        gz = a.gz();
        return gz;
    }
}
