package com.freshchat.consumer.sdk.service.c;

import android.content.Context;
import com.freshchat.consumer.sdk.beans.ConversationReadStatus;
import com.freshchat.consumer.sdk.beans.Message;
import com.freshchat.consumer.sdk.exception.DeletedException;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class u extends a<com.freshchat.consumer.sdk.service.e.x, com.freshchat.consumer.sdk.service.e.k> {
    private void b(com.freshchat.consumer.sdk.service.e.x xVar) {
        String json = new com.freshchat.consumer.sdk.j.ab().toJson(xVar);
        HashMap hashMap = new HashMap();
        hashMap.put("fc_conv_read_status", json);
        com.freshchat.consumer.sdk.j.aa.c(getContext(), new com.freshchat.consumer.sdk.service.a.a(7, "7_" + xVar.getChannelId()).b(hashMap));
    }

    @Override // com.freshchat.consumer.sdk.service.c.j
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.freshchat.consumer.sdk.service.e.k b(com.freshchat.consumer.sdk.service.e.x xVar) {
        boolean z;
        Context applicationContext = getContext().getApplicationContext();
        boolean z2 = false;
        try {
            ConversationReadStatus conversationReadStatus = new ConversationReadStatus(xVar.getChannelId(), xVar.getConversationId(), xVar.getReadUpto());
            z = true;
            if (conversationReadStatus.getReadUpto() <= 0) {
                Message l = new com.freshchat.consumer.sdk.c.g(applicationContext).l(xVar.getChannelId());
                if (l != null) {
                    conversationReadStatus.setReadUpto(l.getCreatedMillis());
                }
                if (conversationReadStatus.getReadUpto() <= 0) {
                    return new com.freshchat.consumer.sdk.service.e.h(true);
                }
            }
            new com.freshchat.consumer.sdk.e.a(applicationContext).a(conversationReadStatus);
        } catch (DeletedException e) {
            e = e;
        } catch (Exception e2) {
            e = e2;
        }
        try {
            com.freshchat.consumer.sdk.b.a.f(applicationContext);
            com.freshchat.consumer.sdk.b.a.aJ(applicationContext);
        } catch (DeletedException e3) {
            e = e3;
            z2 = true;
            com.freshchat.consumer.sdk.j.q.a(e);
            z = z2;
            return new com.freshchat.consumer.sdk.service.e.h(z);
        } catch (Exception e4) {
            e = e4;
            z2 = true;
            b(xVar);
            com.freshchat.consumer.sdk.j.q.a(e);
            z = z2;
            return new com.freshchat.consumer.sdk.service.e.h(z);
        }
        return new com.freshchat.consumer.sdk.service.e.h(z);
    }
}
