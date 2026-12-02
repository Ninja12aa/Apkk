package com.freshchat.consumer.sdk.service;

import android.app.IntentService;
import android.content.Context;
import android.content.Intent;
import com.freshchat.consumer.sdk.j.ai;
import com.freshchat.consumer.sdk.j.q;
import com.freshchat.consumer.sdk.service.e.i;
import com.freshchat.consumer.sdk.service.e.j;
import java.util.LinkedList;
import java.util.Queue;

/* loaded from: classes3.dex */
public class FreshchatService extends IntentService {
    private static Queue<com.freshchat.consumer.sdk.service.b.c> fn = new LinkedList();
    private static Queue<com.freshchat.consumer.sdk.service.b.c> fo = new LinkedList();
    private int fp;
    com.freshchat.consumer.sdk.service.b.b fq;

    public FreshchatService() {
        super("FreshchatService");
        this.fp = 0;
        this.fq = new com.freshchat.consumer.sdk.service.b.b();
    }

    public static void a(Context context, j jVar, a aVar) {
        fn.add(new com.freshchat.consumer.sdk.service.b.c(jVar, aVar));
        r(context);
    }

    private static void a(Queue<com.freshchat.consumer.sdk.service.b.c> queue, com.freshchat.consumer.sdk.service.b.c cVar) {
        if (queue.contains(cVar)) {
            queue.remove(cVar);
        }
    }

    public static void bk(Context context) {
        try {
            fn.clear();
            fo.clear();
        } catch (Exception e) {
            q.a(e);
        }
    }

    private static void r(Context context) {
        try {
            context.startService(new Intent(context, (Class<?>) FreshchatService.class));
        } catch (Exception e) {
            ai.w("FRESHCHAT", e.getMessage());
        }
    }

    @Override // android.app.IntentService, android.app.Service
    public void onCreate() {
        super.onCreate();
    }

    @Override // android.app.IntentService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        ai.d("FRESHCHAT", "Service processed " + this.fp + " messages");
    }

    @Override // android.app.IntentService
    protected void onHandleIntent(Intent intent) {
        Queue<com.freshchat.consumer.sdk.service.b.c> queue;
        while (true) {
            try {
                if (fn.peek() == null && fo.peek() == null) {
                    return;
                }
                com.freshchat.consumer.sdk.service.b.c peek = fn.peek();
                if (peek == null) {
                    peek = fo.peek();
                    if (peek != null) {
                        this.fq.b(getApplicationContext(), peek.dv(), peek.du());
                        this.fp++;
                        queue = fo;
                        a(queue, peek);
                    }
                } else if (peek.dv() instanceof i) {
                    fo.add(fn.remove());
                } else {
                    ai.d("Service", "Processing message " + peek.dv().getClass());
                    this.fq.b(getApplicationContext(), peek.dv(), peek.du());
                    this.fp = this.fp + 1;
                    queue = fn;
                    a(queue, peek);
                }
            } catch (Exception e) {
                q.a(e);
                return;
            }
        }
    }
}
