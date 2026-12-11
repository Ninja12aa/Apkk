package g3;

import android.os.Process;
import java.util.AbstractQueue;
import java.util.Objects;
import java.util.concurrent.BlockingQueue;

/* renamed from: g3.n0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1387n0 extends Thread {

    /* renamed from: S, reason: collision with root package name */
    public final Object f9662S;

    /* renamed from: T, reason: collision with root package name */
    public final AbstractQueue f9663T;

    /* renamed from: U, reason: collision with root package name */
    public boolean f9664U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ C1390o0 f9665V;

    /* JADX WARN: Multi-variable type inference failed */
    public C1387n0(C1390o0 c1390o0, String str, BlockingQueue blockingQueue) {
        Objects.requireNonNull(c1390o0);
        this.f9665V = c1390o0;
        this.f9664U = false;
        F2.C.h(blockingQueue);
        this.f9662S = new Object();
        this.f9663T = (AbstractQueue) blockingQueue;
        setName(str);
    }

    public final void a() {
        C1390o0 c1390o0 = this.f9665V;
        synchronized (c1390o0.f9682a0) {
            try {
                if (!this.f9664U) {
                    c1390o0.f9683b0.release();
                    c1390o0.f9682a0.notifyAll();
                    if (this == c1390o0.f9676U) {
                        c1390o0.f9676U = null;
                    } else if (this == c1390o0.f9677V) {
                        c1390o0.f9677V = null;
                    } else {
                        X x6 = ((C1396q0) c1390o0.f2277S).f9713X;
                        C1396q0.i(x6);
                        x6.f9395X.a("Current scheduler thread is neither worker nor network");
                    }
                    this.f9664U = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z2 = false;
        while (!z2) {
            try {
                this.f9665V.f9683b0.acquire();
                z2 = true;
            } catch (InterruptedException e6) {
                X x6 = ((C1396q0) this.f9665V.f2277S).f9713X;
                C1396q0.i(x6);
                x6.f9398a0.b(e6, String.valueOf(getName()).concat(" was interrupted"));
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                AbstractQueue abstractQueue = this.f9663T;
                C1384m0 c1384m0 = (C1384m0) abstractQueue.poll();
                if (c1384m0 != null) {
                    Process.setThreadPriority(true != c1384m0.f9653T ? 10 : threadPriority);
                    c1384m0.run();
                } else {
                    Object obj = this.f9662S;
                    synchronized (obj) {
                        if (abstractQueue.peek() == null) {
                            this.f9665V.getClass();
                            try {
                                obj.wait(30000L);
                            } catch (InterruptedException e7) {
                                X x7 = ((C1396q0) this.f9665V.f2277S).f9713X;
                                C1396q0.i(x7);
                                x7.f9398a0.b(e7, String.valueOf(getName()).concat(" was interrupted"));
                            }
                        }
                    }
                    synchronized (this.f9665V.f9682a0) {
                        if (this.f9663T.peek() == null) {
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
