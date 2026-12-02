package com.freshchat.consumer.sdk.service.c;

/* loaded from: classes3.dex */
public class ad extends b<com.freshchat.consumer.sdk.service.e.af, com.freshchat.consumer.sdk.service.e.k> {
    @Override // com.freshchat.consumer.sdk.service.c.j
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.freshchat.consumer.sdk.service.e.k b(com.freshchat.consumer.sdk.service.e.af afVar) {
        com.freshchat.consumer.sdk.b.e i = com.freshchat.consumer.sdk.b.e.i(getContext());
        if (!i.eO()) {
            return new com.freshchat.consumer.sdk.service.e.h(true);
        }
        com.freshchat.consumer.sdk.j.ai.i("FRESHCHAT", "Prefs migration starting now");
        long fP = com.freshchat.consumer.sdk.j.n.fP();
        i.bo(getContext());
        com.freshchat.consumer.sdk.j.ai.i("FRESHCHAT", "Prefs migration ended in " + (com.freshchat.consumer.sdk.j.n.fP() - fP) + "ms");
        return new com.freshchat.consumer.sdk.service.e.h(true);
    }
}
