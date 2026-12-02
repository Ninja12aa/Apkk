package com.freshchat.consumer.sdk.service.c;

import com.freshchat.consumer.sdk.beans.Channel;
import com.freshchat.consumer.sdk.beans.Message;
import com.freshchat.consumer.sdk.j.as;
import com.freshchat.consumer.sdk.j.bg;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class n extends b<com.freshchat.consumer.sdk.service.e.o, com.freshchat.consumer.sdk.service.e.k> {
    /* JADX WARN: Removed duplicated region for block: B:12:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003b  */
    @Override // com.freshchat.consumer.sdk.service.c.j
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public com.freshchat.consumer.sdk.service.e.k b(com.freshchat.consumer.sdk.service.e.o oVar) {
        Channel channel;
        com.freshchat.consumer.sdk.c.c cVar = new com.freshchat.consumer.sdk.c.c(getContext());
        if (as.a(oVar.getTag())) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(oVar.getTag());
            List<Channel> a = cVar.a((List<String>) arrayList, true);
            if (com.freshchat.consumer.sdk.j.k.a(a) && a.get(0) != null) {
                channel = a.get(0);
                if (channel != null) {
                    com.freshchat.consumer.sdk.j.ai.w("FRESHCHAT", "Could not send message to channel filtered by tag => " + oVar.getTag());
                    return new com.freshchat.consumer.sdk.service.e.h(false);
                }
                Message a2 = com.freshchat.consumer.sdk.service.d.c.a(dw().bj(), oVar.getText(), 0L, channel.getId());
                new com.freshchat.consumer.sdk.c.g(getContext()).b(a2);
                com.freshchat.consumer.sdk.j.b.a(getContext(), a2, new y(this));
                bg.l(getContext(), channel.getId());
                return new com.freshchat.consumer.sdk.service.e.h(true);
            }
        }
        channel = null;
        if (channel != null) {
        }
    }
}
