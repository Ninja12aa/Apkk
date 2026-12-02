package com.google.android.gms.measurement.internal;

import android.os.Process;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Semaphore;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class r4 extends Thread {

    /* renamed from: b, reason: collision with root package name */
    private final Object f8601b;

    /* renamed from: e, reason: collision with root package name */
    private final BlockingQueue f8602e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f8603f = false;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ s4 f8604g;

    public r4(s4 s4Var, String str, BlockingQueue blockingQueue) {
        this.f8604g = s4Var;
        t1.e.m(str);
        t1.e.m(blockingQueue);
        this.f8601b = new Object();
        this.f8602e = blockingQueue;
        setName(str);
    }

    private final void b() {
        Object obj;
        Semaphore semaphore;
        Object obj2;
        r4 r4Var;
        r4 r4Var2;
        obj = this.f8604g.f8633i;
        synchronized (obj) {
            try {
                if (!this.f8603f) {
                    semaphore = this.f8604g.f8634j;
                    semaphore.release();
                    obj2 = this.f8604g.f8633i;
                    obj2.notifyAll();
                    s4 s4Var = this.f8604g;
                    r4Var = s4Var.f8627c;
                    if (this != r4Var) {
                        r4Var2 = s4Var.f8628d;
                        if (this == r4Var2) {
                            s4Var.f8628d = null;
                        } else {
                            s4Var.f8546a.b().r().a("Current scheduler thread is neither worker nor network");
                        }
                    } else {
                        s4Var.f8627c = null;
                    }
                    this.f8603f = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void c(InterruptedException interruptedException) {
        this.f8604g.f8546a.b().w().b(String.valueOf(getName()).concat(" was interrupted"), interruptedException);
    }

    public final void a() {
        synchronized (this.f8601b) {
            this.f8601b.notifyAll();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Semaphore semaphore;
        int i6;
        Object obj;
        boolean z6 = false;
        while (!z6) {
            try {
                semaphore = this.f8604g.f8634j;
                semaphore.acquire();
                z6 = true;
            } catch (InterruptedException e6) {
                c(e6);
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                q4 q4Var = (q4) this.f8602e.poll();
                if (q4Var != null) {
                    if (true != q4Var.f8576e) {
                        i6 = 10;
                    } else {
                        i6 = threadPriority;
                    }
                    Process.setThreadPriority(i6);
                    q4Var.run();
                } else {
                    synchronized (this.f8601b) {
                        if (this.f8602e.peek() == null) {
                            s4.B(this.f8604g);
                            try {
                                this.f8601b.wait(30000L);
                            } catch (InterruptedException e7) {
                                c(e7);
                            }
                        }
                    }
                    obj = this.f8604g.f8633i;
                    synchronized (obj) {
                        if (this.f8602e.peek() == null) {
                            b();
                            b();
                            return;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            b();
            throw th;
        }
    }
}
