package d4;

import W2.n;
import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import e4.C0925a;
import e4.C0926b;
import java.util.LinkedList;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e extends Handler implements MessageQueue.IdleHandler {

    /* renamed from: a, reason: collision with root package name */
    public final ReentrantLock f7148a;

    /* renamed from: b, reason: collision with root package name */
    public final Condition f7149b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedList f7150c;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f7151d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f7152e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f7153f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f7154g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f7155h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ i f7156i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(i iVar) {
        super(Looper.getMainLooper());
        this.f7156i = iVar;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f7148a = reentrantLock;
        this.f7149b = reentrantLock.newCondition();
        this.f7150c = new LinkedList();
        this.f7151d = new LinkedList();
        this.f7152e = new LinkedList();
        this.f7153f = new LinkedList();
        this.f7154g = new LinkedList();
    }

    public final void a(boolean z3, c cVar) {
        ReentrantLock reentrantLock = this.f7148a;
        reentrantLock.lock();
        sendEmptyMessage(0);
        if (z3) {
            this.f7151d.add(cVar);
        } else {
            this.f7150c.add(cVar);
        }
        reentrantLock.unlock();
    }

    public final boolean b() {
        boolean z3;
        ReentrantLock reentrantLock = this.f7148a;
        try {
            reentrantLock.lock();
            if (this.f7150c.isEmpty() && this.f7151d.isEmpty() && this.f7153f.isEmpty() && this.f7152e.isEmpty()) {
                if (this.f7154g.isEmpty()) {
                    z3 = false;
                    return z3;
                }
            }
            z3 = true;
            return z3;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void c() {
        LinkedList linkedList = this.f7153f;
        boolean isEmpty = linkedList.isEmpty();
        i iVar = this.f7156i;
        if (!isEmpty) {
            n nVar = (n) linkedList.poll();
            iVar.j.c(nVar);
            iVar.f7181m.c(nVar);
            C0925a c0925a = (C0925a) iVar.f7172c.f6251H.f7361H.get(nVar);
            if (c0925a != null) {
                C0926b c0926b = c0925a.f7355b;
                if (c0925a.f7354a.remove(nVar)) {
                    c0926b.f7361H.remove(nVar);
                    C0926b.c(nVar);
                    return;
                }
                return;
            }
            return;
        }
        LinkedList linkedList2 = this.f7154g;
        if (!linkedList2.isEmpty()) {
            b bVar = (b) linkedList2.poll();
            bVar.getClass();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.setInterpolator(i.f7169s);
            ofFloat.setDuration(bVar.f7141g.f7174e);
            ofFloat.addUpdateListener(bVar);
            ofFloat.addListener(bVar);
            ofFloat.start();
            return;
        }
        LinkedList linkedList3 = this.f7151d;
        if (!linkedList3.isEmpty()) {
            c.a((c) linkedList3.poll(), this);
            return;
        }
        LinkedList linkedList4 = this.f7150c;
        if (!linkedList4.isEmpty()) {
            c.a((c) linkedList4.poll(), this);
            return;
        }
        LinkedList linkedList5 = this.f7152e;
        if (!linkedList5.isEmpty()) {
            n nVar2 = (n) linkedList5.poll();
            iVar.j.c(nVar2);
            iVar.f7181m.c(nVar2);
            C0925a c0925a2 = (C0925a) iVar.f7172c.f6251H.f7361H.get(nVar2);
            if (c0925a2 != null) {
                C0926b c0926b2 = c0925a2.f7355b;
                if (c0925a2.f7354a.remove(nVar2)) {
                    c0926b2.f7361H.remove(nVar2);
                    C0926b.c(nVar2);
                }
            }
        }
    }

    public final void d(n nVar, boolean z3) {
        ReentrantLock reentrantLock = this.f7148a;
        reentrantLock.lock();
        sendEmptyMessage(0);
        if (z3) {
            this.f7153f.add(nVar);
        } else {
            this.f7152e.add(nVar);
        }
        reentrantLock.unlock();
    }

    public final void e() {
        while (b()) {
            sendEmptyMessage(0);
            ReentrantLock reentrantLock = this.f7148a;
            reentrantLock.lock();
            try {
                try {
                    if (b()) {
                        this.f7149b.await();
                    }
                } catch (InterruptedException e5) {
                    throw new RuntimeException(e5);
                }
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (!this.f7155h) {
            Looper.myQueue().addIdleHandler(this);
            this.f7155h = true;
        }
        removeMessages(0);
        ReentrantLock reentrantLock = this.f7148a;
        reentrantLock.lock();
        for (int i6 = 0; i6 < 10; i6++) {
            try {
                c();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        if (!b()) {
            this.f7155h = false;
            Looper.myQueue().removeIdleHandler(this);
            this.f7149b.signalAll();
        } else {
            sendEmptyMessageDelayed(0, 10L);
        }
        reentrantLock.unlock();
    }

    @Override // android.os.MessageQueue.IdleHandler
    public final boolean queueIdle() {
        sendEmptyMessage(0);
        return true;
    }
}
