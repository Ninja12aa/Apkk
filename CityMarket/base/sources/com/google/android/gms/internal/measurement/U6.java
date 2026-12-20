package com.google.android.gms.internal.measurement;

import android.os.Process;
import java.util.Objects;
import java.util.concurrent.BlockingQueue;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class U6 extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f17737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BlockingQueue f17738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f17739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ V6 f17740d;

    public U6(V6 v10, String str, BlockingQueue blockingQueue) {
        Objects.requireNonNull(v10);
        this.f17740d = v10;
        this.f17739c = false;
        C3247p.h(str);
        C3247p.h(blockingQueue);
        this.f17737a = new Object();
        this.f17738b = blockingQueue;
        setName(str);
    }

    public final void a() {
        V6 v10 = this.f17740d;
        synchronized (v10.f17764i) {
            try {
                if (!this.f17739c) {
                    v10.f17765j.release();
                    v10.f17764i.notifyAll();
                    if (this == v10.f17758c) {
                        v10.f17758c = null;
                    } else if (this == v10.f17759d) {
                        v10.f17759d = null;
                    } else {
                        v10.c().f6995f.a("Current scheduler thread is neither worker nor network");
                    }
                    this.f17739c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z10 = false;
        while (!z10) {
            try {
                this.f17740d.f17765j.acquire();
                z10 = true;
            } catch (InterruptedException e10) {
                this.f17740d.c().f6998i.b(e10, String.valueOf(getName()).concat(" was interrupted"));
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                BlockingQueue blockingQueue = this.f17738b;
                T6 t10 = (T6) blockingQueue.poll();
                if (t10 != null) {
                    Process.setThreadPriority(true != t10.f17714b ? 10 : threadPriority);
                    t10.run();
                } else {
                    Object obj = this.f17737a;
                    synchronized (obj) {
                        if (blockingQueue.peek() == null) {
                            this.f17740d.getClass();
                            try {
                                obj.wait(30000L);
                            } catch (InterruptedException e11) {
                                this.f17740d.c().f6998i.b(e11, String.valueOf(getName()).concat(" was interrupted"));
                            }
                        }
                    }
                    synchronized (this.f17740d.f17764i) {
                        if (this.f17738b.peek() == null) {
                            a();
                            a();
                            return;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            a();
            throw th;
        }
    }
}
