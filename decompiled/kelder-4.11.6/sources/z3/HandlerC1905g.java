package z3;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import e3.C1306a;
import java.util.LinkedList;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: z3.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class HandlerC1905g extends Handler implements MessageQueue.IdleHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12723a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final ReentrantLock f12724b;

    /* renamed from: c, reason: collision with root package name */
    public final Condition f12725c;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f12726d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f12727e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f12728f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f12729g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f12730h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f12731i;
    public final /* synthetic */ InterfaceC1899a j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC1905g(r rVar) {
        super(Looper.getMainLooper());
        this.j = rVar;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f12724b = reentrantLock;
        this.f12725c = reentrantLock.newCondition();
        this.f12726d = new LinkedList();
        this.f12727e = new LinkedList();
        this.f12728f = new LinkedList();
        this.f12729g = new LinkedList();
        this.f12730h = new LinkedList();
    }

    public void a(boolean z2, C1903e c1903e) {
        ReentrantLock reentrantLock = this.f12724b;
        reentrantLock.lock();
        sendEmptyMessage(0);
        if (z2) {
            this.f12727e.add(c1903e);
        } else {
            this.f12726d.add(c1903e);
        }
        reentrantLock.unlock();
    }

    public void b(boolean z2, n nVar) {
        ReentrantLock reentrantLock = this.f12724b;
        reentrantLock.lock();
        sendEmptyMessage(0);
        if (z2) {
            this.f12727e.add(nVar);
        } else {
            this.f12726d.add(nVar);
        }
        reentrantLock.unlock();
    }

    public final boolean c() {
        boolean z2;
        boolean z6;
        switch (this.f12723a) {
            case 0:
                try {
                    this.f12724b.lock();
                    if (this.f12726d.isEmpty() && this.f12727e.isEmpty() && this.f12729g.isEmpty() && this.f12728f.isEmpty()) {
                        if (this.f12730h.isEmpty()) {
                            z2 = false;
                            return z2;
                        }
                    }
                    z2 = true;
                    return z2;
                } finally {
                }
            default:
                try {
                    this.f12724b.lock();
                    if (this.f12726d.isEmpty() && this.f12727e.isEmpty() && this.f12729g.isEmpty() && this.f12728f.isEmpty()) {
                        if (this.f12730h.isEmpty()) {
                            z6 = false;
                            return z6;
                        }
                    }
                    z6 = true;
                    return z6;
                } finally {
                }
        }
    }

    public final void d() {
        C1904f c1904f;
        C1904f c1904f2;
        x3.j jVar;
        TimeInterpolator timeInterpolator;
        long j;
        C1904f c1904f3;
        C1904f c1904f4;
        x3.j jVar2;
        o oVar;
        o oVar2;
        x3.j jVar3;
        TimeInterpolator timeInterpolator2;
        long j6;
        o oVar3;
        o oVar4;
        x3.j jVar4;
        LinkedList linkedList = this.f12728f;
        LinkedList linkedList2 = this.f12726d;
        LinkedList linkedList3 = this.f12727e;
        LinkedList linkedList4 = this.f12730h;
        InterfaceC1899a interfaceC1899a = this.j;
        LinkedList linkedList5 = this.f12729g;
        switch (this.f12723a) {
            case 0:
                k kVar = (k) interfaceC1899a;
                if (!linkedList5.isEmpty()) {
                    e3.o oVar5 = (e3.o) linkedList5.poll();
                    c1904f3 = kVar.mMarkerCache;
                    c1904f3.a(oVar5);
                    c1904f4 = kVar.mClusterMarkerCache;
                    c1904f4.a(oVar5);
                    jVar2 = kVar.mClusterManager;
                    jVar2.f12598S.b(oVar5);
                    break;
                } else if (!linkedList4.isEmpty()) {
                    C1902d c1902d = (C1902d) linkedList4.poll();
                    c1902d.getClass();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    timeInterpolator = k.ANIMATION_INTERP;
                    ofFloat.setInterpolator(timeInterpolator);
                    j = c1902d.f12716g.mAnimationDurationMs;
                    ofFloat.setDuration(j);
                    ofFloat.addUpdateListener(c1902d);
                    ofFloat.addListener(c1902d);
                    ofFloat.start();
                    break;
                } else if (!linkedList3.isEmpty()) {
                    C1903e.a((C1903e) linkedList3.poll(), this);
                    break;
                } else if (!linkedList2.isEmpty()) {
                    C1903e.a((C1903e) linkedList2.poll(), this);
                    break;
                } else if (!linkedList.isEmpty()) {
                    e3.o oVar6 = (e3.o) linkedList.poll();
                    c1904f = kVar.mMarkerCache;
                    c1904f.a(oVar6);
                    c1904f2 = kVar.mClusterMarkerCache;
                    c1904f2.a(oVar6);
                    jVar = kVar.mClusterManager;
                    jVar.f12598S.b(oVar6);
                    break;
                }
                break;
            default:
                r rVar = (r) interfaceC1899a;
                if (!linkedList5.isEmpty()) {
                    e3.o oVar7 = (e3.o) linkedList5.poll();
                    oVar3 = rVar.mMarkerCache;
                    oVar3.a(oVar7);
                    oVar4 = rVar.mClusterMarkerCache;
                    oVar4.a(oVar7);
                    jVar4 = rVar.mClusterManager;
                    jVar4.f12598S.b(oVar7);
                    break;
                } else if (!linkedList4.isEmpty()) {
                    m mVar = (m) linkedList4.poll();
                    mVar.getClass();
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    timeInterpolator2 = r.ANIMATION_INTERP;
                    ofFloat2.setInterpolator(timeInterpolator2);
                    j6 = mVar.f12752g.mAnimationDurationMs;
                    ofFloat2.setDuration(j6);
                    ofFloat2.addUpdateListener(mVar);
                    ofFloat2.addListener(mVar);
                    ofFloat2.start();
                    break;
                } else if (!linkedList3.isEmpty()) {
                    n.a((n) linkedList3.poll(), this);
                    break;
                } else if (!linkedList2.isEmpty()) {
                    n.a((n) linkedList2.poll(), this);
                    break;
                } else if (!linkedList.isEmpty()) {
                    e3.o oVar8 = (e3.o) linkedList.poll();
                    oVar = rVar.mMarkerCache;
                    oVar.a(oVar8);
                    oVar2 = rVar.mClusterMarkerCache;
                    oVar2.a(oVar8);
                    jVar3 = rVar.mClusterManager;
                    jVar3.f12598S.b(oVar8);
                    break;
                }
                break;
        }
    }

    public void e(e3.o oVar, boolean z2) {
        ReentrantLock reentrantLock = this.f12724b;
        reentrantLock.lock();
        sendEmptyMessage(0);
        if (z2) {
            this.f12729g.add(oVar);
        } else {
            this.f12728f.add(oVar);
        }
        reentrantLock.unlock();
    }

    public void f(boolean z2, C1306a c1306a) {
        ReentrantLock reentrantLock = this.f12724b;
        reentrantLock.lock();
        sendEmptyMessage(0);
        if (z2) {
            this.f12729g.add(c1306a);
        } else {
            this.f12728f.add(c1306a);
        }
        reentrantLock.unlock();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void g() {
        switch (this.f12723a) {
            case 0:
                while (c()) {
                    sendEmptyMessage(0);
                    this.f12724b.lock();
                    try {
                        try {
                            if (c()) {
                                this.f12725c.await();
                            }
                        } catch (InterruptedException e6) {
                            throw new RuntimeException(e6);
                        }
                    } finally {
                    }
                }
                return;
            default:
                while (c()) {
                    sendEmptyMessage(0);
                    this.f12724b.lock();
                    try {
                        try {
                            if (c()) {
                                this.f12725c.await();
                            }
                        } catch (InterruptedException e7) {
                            throw new RuntimeException(e7);
                        }
                    } finally {
                    }
                }
                return;
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        ReentrantLock reentrantLock;
        switch (this.f12723a) {
            case 0:
                if (!this.f12731i) {
                    Looper.myQueue().addIdleHandler(this);
                    this.f12731i = true;
                }
                removeMessages(0);
                reentrantLock = this.f12724b;
                reentrantLock.lock();
                for (int i5 = 0; i5 < 10; i5++) {
                    try {
                        d();
                    } finally {
                        reentrantLock.unlock();
                    }
                }
                if (c()) {
                    sendEmptyMessageDelayed(0, 10L);
                } else {
                    this.f12731i = false;
                    Looper.myQueue().removeIdleHandler(this);
                    this.f12725c.signalAll();
                }
                return;
            default:
                if (!this.f12731i) {
                    Looper.myQueue().addIdleHandler(this);
                    this.f12731i = true;
                }
                removeMessages(0);
                reentrantLock = this.f12724b;
                reentrantLock.lock();
                for (int i6 = 0; i6 < 10; i6++) {
                    try {
                        d();
                    } finally {
                        reentrantLock.unlock();
                    }
                }
                if (c()) {
                    sendEmptyMessageDelayed(0, 10L);
                } else {
                    this.f12731i = false;
                    Looper.myQueue().removeIdleHandler(this);
                    this.f12725c.signalAll();
                }
                return;
        }
    }

    @Override // android.os.MessageQueue.IdleHandler
    public final boolean queueIdle() {
        switch (this.f12723a) {
            case 0:
                sendEmptyMessage(0);
                break;
            default:
                sendEmptyMessage(0);
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC1905g(k kVar) {
        super(Looper.getMainLooper());
        this.j = kVar;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f12724b = reentrantLock;
        this.f12725c = reentrantLock.newCondition();
        this.f12726d = new LinkedList();
        this.f12727e = new LinkedList();
        this.f12728f = new LinkedList();
        this.f12729g = new LinkedList();
        this.f12730h = new LinkedList();
    }
}
