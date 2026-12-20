package com.genexus.android.websockets;

import android.content.Intent;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import u3.g0;

/* loaded from: classes.dex */
public class b {

    /* renamed from: d, reason: collision with root package name */
    static b f7803d;

    /* renamed from: b, reason: collision with root package name */
    private String f7805b;

    /* renamed from: a, reason: collision with root package name */
    private ConcurrentLinkedQueue f7804a = new ConcurrentLinkedQueue();

    /* renamed from: c, reason: collision with root package name */
    private ExecutorService f7806c = null;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g0.f34465j.h("ProcessMessagesRunnable", "Start runnable task, queue size" + b.this.f7804a.size());
            while (b.this.f()) {
                while (x2.d.O(b.this.f7805b)) {
                    g0.f34465j.h("ProcessMessagesRunnable", "wait until last message was process ");
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException unused) {
                    }
                }
                g0.f34465j.h("ProcessMessagesRunnable", "process message now!");
                k0.a.b(g0.f34456a.i()).d((Intent) b.this.f7804a.poll());
                try {
                    Thread.sleep(200L);
                } catch (InterruptedException unused2) {
                }
            }
            g0.f34465j.h("ProcessMessagesRunnable", "End runnable Task, queue size" + b.this.f7804a.size());
        }
    }

    private b(String str) {
        this.f7805b = str;
    }

    public static b d(String str) {
        if (f7803d == null) {
            f7803d = new b(str);
        }
        return f7803d;
    }

    private Runnable e() {
        return new a();
    }

    public void c(Intent intent) {
        this.f7804a.add(intent);
    }

    public boolean f() {
        return !this.f7804a.isEmpty();
    }

    public void g() {
        ExecutorService executorService = this.f7806c;
        if (executorService == null) {
            executorService = Executors.newSingleThreadExecutor();
            this.f7806c = executorService;
        }
        executorService.execute(e());
    }
}
