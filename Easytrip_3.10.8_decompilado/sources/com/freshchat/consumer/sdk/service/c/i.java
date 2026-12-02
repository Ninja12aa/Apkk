package com.freshchat.consumer.sdk.service.c;

import com.freshchat.consumer.sdk.FreshchatCallbackStatus;
import com.freshchat.consumer.sdk.beans.Channel;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class i extends b<com.freshchat.consumer.sdk.service.e.g, com.freshchat.consumer.sdk.service.e.w> {
    @Override // com.freshchat.consumer.sdk.service.c.j
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.freshchat.consumer.sdk.service.e.w b(com.freshchat.consumer.sdk.service.e.g gVar) {
        FreshchatCallbackStatus freshchatCallbackStatus;
        com.freshchat.consumer.sdk.c.g gVar2;
        List<Channel> d;
        int i;
        com.freshchat.consumer.sdk.service.e.w wVar = new com.freshchat.consumer.sdk.service.e.w();
        int i2 = 0;
        try {
            gVar2 = new com.freshchat.consumer.sdk.c.g(getContext());
            d = new com.freshchat.consumer.sdk.c.c(getContext()).d(gVar.dG());
        } catch (Exception e) {
            FreshchatCallbackStatus freshchatCallbackStatus2 = FreshchatCallbackStatus.STATUS_ERROR;
            com.freshchat.consumer.sdk.j.q.a(e);
            freshchatCallbackStatus = freshchatCallbackStatus2;
        }
        if (com.freshchat.consumer.sdk.j.k.a(d)) {
            Map<Long, Integer> cF = gVar2.cF();
            if (com.freshchat.consumer.sdk.j.k.d(cF)) {
                i = 0;
                for (Channel channel : d) {
                    if (cF.containsKey(Long.valueOf(channel.getId()))) {
                        i += cF.get(Long.valueOf(channel.getId())).intValue();
                    }
                }
                freshchatCallbackStatus = FreshchatCallbackStatus.STATUS_SUCCESS;
                wVar.setSuccess(true);
                i2 = i;
                wVar.setCount(i2);
                wVar.a(freshchatCallbackStatus);
                return wVar;
            }
        }
        i = 0;
        freshchatCallbackStatus = FreshchatCallbackStatus.STATUS_SUCCESS;
        wVar.setSuccess(true);
        i2 = i;
        wVar.setCount(i2);
        wVar.a(freshchatCallbackStatus);
        return wVar;
    }
}
