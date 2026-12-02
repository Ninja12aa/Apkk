package com.freshchat.consumer.sdk.service.c;

import com.freshchat.consumer.sdk.beans.reqres.ChannelsResponseTimeResponse;
import com.freshchat.consumer.sdk.exception.DeletedException;

/* loaded from: classes3.dex */
public class e extends a<com.freshchat.consumer.sdk.service.e.c, com.freshchat.consumer.sdk.service.e.k> {
    protected boolean a(com.freshchat.consumer.sdk.service.e.c cVar) {
        if (!com.freshchat.consumer.sdk.j.w.ay(getContext()) || !com.freshchat.consumer.sdk.j.w.aA(getContext())) {
            return false;
        }
        return System.currentTimeMillis() - com.freshchat.consumer.sdk.j.r.ey() > getRefreshIntervals().getResponseTimeExpectationsFetchInterval();
    }

    @Override // com.freshchat.consumer.sdk.service.c.j
    public com.freshchat.consumer.sdk.service.e.k b(com.freshchat.consumer.sdk.service.e.c cVar) {
        ChannelsResponseTimeResponse channelsResponseTimeResponse;
        boolean z = true;
        if (!a(cVar)) {
            return new com.freshchat.consumer.sdk.service.e.h(true);
        }
        try {
            channelsResponseTimeResponse = new com.freshchat.consumer.sdk.e.a(getContext()).cZ();
        } catch (DeletedException | Exception e) {
            com.freshchat.consumer.sdk.j.q.a(e);
            z = false;
            channelsResponseTimeResponse = null;
        }
        if (z && channelsResponseTimeResponse != null) {
            com.freshchat.consumer.sdk.j.r.a(getContext(), channelsResponseTimeResponse);
            com.freshchat.consumer.sdk.b.a.X(getContext());
        }
        return new com.freshchat.consumer.sdk.service.e.h(z);
    }
}
