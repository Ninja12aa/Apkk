package com.freshchat.consumer.sdk.j;

import com.freshchat.consumer.sdk.Event;
import com.freshchat.consumer.sdk.beans.fragment.CarouselCardDefaultFragment;
import com.freshchat.consumer.sdk.j.ab;
import com.freshchat.consumer.sdk.j.bg;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public final class bp implements bg.b {
    final /* synthetic */ CarouselCardDefaultFragment jY;

    /* JADX INFO: Access modifiers changed from: package-private */
    public bp(CarouselCardDefaultFragment carouselCardDefaultFragment) {
        this.jY = carouselCardDefaultFragment;
    }

    @Override // com.freshchat.consumer.sdk.j.bg.b
    public Event gy() {
        bg.a a;
        Event gz;
        String json = new ab(new ab.d()).toJson(this.jY);
        a = bg.a(Event.EventName.FCEventCarouselOptionSelect);
        if (as.a(json)) {
            a.a(Event.Property.FCPropertyOption, json);
        }
        gz = a.gz();
        return gz;
    }
}
