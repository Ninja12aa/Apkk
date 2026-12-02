package com.freshchat.consumer.sdk.j.b;

import com.freshchat.consumer.sdk.j.q;

/* loaded from: classes3.dex */
public class b implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        try {
            a aVar = new a();
            if (aVar.c("pool.ntp.org", 10000)) {
                c.a(aVar);
            }
        } catch (Exception e) {
            q.a(e);
        }
    }
}
