package com.freshchat.consumer.sdk.service.b;

import com.freshchat.consumer.sdk.service.e.j;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public class c {
    private final j fI;
    private final WeakReference<com.freshchat.consumer.sdk.service.a> fJ;

    public c(j jVar, com.freshchat.consumer.sdk.service.a aVar) {
        this.fI = jVar;
        this.fJ = new WeakReference<>(aVar);
    }

    public com.freshchat.consumer.sdk.service.a du() {
        WeakReference<com.freshchat.consumer.sdk.service.a> weakReference = this.fJ;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public j dv() {
        return this.fI;
    }
}
