package androidx.lifecycle;

import B.AbstractC0020i;
import android.os.Looper;
import java.util.Iterator;
import java.util.Map;
import o.C1657a;
import o.C1658b;
import p.C1670b;

/* loaded from: classes.dex */
public abstract class C {
    static final Object NOT_SET = new Object();
    static final int START_VERSION = -1;
    int mActiveCount;
    private boolean mChangingActiveState;
    private volatile Object mData;
    final Object mDataLock;
    private boolean mDispatchInvalidated;
    private boolean mDispatchingValue;
    private p.f mObservers;
    volatile Object mPendingData;
    private final Runnable mPostValueRunnable;
    private int mVersion;

    public C(Object obj) {
        this.mDataLock = new Object();
        this.mObservers = new p.f();
        this.mActiveCount = 0;
        this.mPendingData = NOT_SET;
        this.mPostValueRunnable = new RunnableC0699y(this);
        this.mData = obj;
        this.mVersion = 0;
    }

    public static void assertMainThread(String str) {
        C1657a.a().f11390a.getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(AbstractC0020i.j("Cannot invoke ", str, " on a background thread"));
        }
    }

    public final void a(B b2) {
        if (b2.f6117T) {
            if (!b2.e()) {
                b2.a(false);
                return;
            }
            int i5 = b2.f6118U;
            int i6 = this.mVersion;
            if (i5 >= i6) {
                return;
            }
            b2.f6118U = i6;
            b2.f6116S.a(this.mData);
        }
    }

    public void changeActiveCounter(int i5) {
        int i6 = this.mActiveCount;
        this.mActiveCount = i5 + i6;
        if (this.mChangingActiveState) {
            return;
        }
        this.mChangingActiveState = true;
        while (true) {
            try {
                int i7 = this.mActiveCount;
                if (i6 == i7) {
                    this.mChangingActiveState = false;
                    return;
                }
                boolean z2 = i6 == 0 && i7 > 0;
                boolean z6 = i6 > 0 && i7 == 0;
                if (z2) {
                    onActive();
                } else if (z6) {
                    onInactive();
                }
                i6 = i7;
            } catch (Throwable th) {
                this.mChangingActiveState = false;
                throw th;
            }
        }
    }

    public void dispatchingValue(B b2) {
        if (this.mDispatchingValue) {
            this.mDispatchInvalidated = true;
            return;
        }
        this.mDispatchingValue = true;
        do {
            this.mDispatchInvalidated = false;
            if (b2 != null) {
                a(b2);
                b2 = null;
            } else {
                p.f fVar = this.mObservers;
                fVar.getClass();
                p.d dVar = new p.d(fVar);
                fVar.f11469U.put(dVar, Boolean.FALSE);
                while (dVar.hasNext()) {
                    a((B) ((Map.Entry) dVar.next()).getValue());
                    if (this.mDispatchInvalidated) {
                        break;
                    }
                }
            }
        } while (this.mDispatchInvalidated);
        this.mDispatchingValue = false;
    }

    public Object getValue() {
        Object obj = this.mData;
        if (obj != NOT_SET) {
            return obj;
        }
        return null;
    }

    public int getVersion() {
        return this.mVersion;
    }

    public boolean hasActiveObservers() {
        return this.mActiveCount > 0;
    }

    public boolean hasObservers() {
        return this.mObservers.f11470V > 0;
    }

    public boolean isInitialized() {
        return this.mData != NOT_SET;
    }

    public void observe(InterfaceC0695u interfaceC0695u, F f6) {
        assertMainThread("observe");
        if (((C0697w) interfaceC0695u.getLifecycle()).f6195c == EnumC0690o.f6184S) {
            return;
        }
        A a3 = new A(this, interfaceC0695u, f6);
        B b2 = (B) this.mObservers.b(f6, a3);
        if (b2 != null && !b2.d(interfaceC0695u)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (b2 != null) {
            return;
        }
        interfaceC0695u.getLifecycle().a(a3);
    }

    public void observeForever(F f6) {
        assertMainThread("observeForever");
        C0700z c0700z = new C0700z(this, f6);
        B b2 = (B) this.mObservers.b(f6, c0700z);
        if (b2 instanceof A) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (b2 != null) {
            return;
        }
        c0700z.a(true);
    }

    public void onActive() {
    }

    public void onInactive() {
    }

    public void postValue(Object obj) {
        boolean z2;
        synchronized (this.mDataLock) {
            z2 = this.mPendingData == NOT_SET;
            this.mPendingData = obj;
        }
        if (z2) {
            C1657a a3 = C1657a.a();
            Runnable runnable = this.mPostValueRunnable;
            C1658b c1658b = a3.f11390a;
            if (c1658b.f11393c == null) {
                synchronized (c1658b.f11391a) {
                    try {
                        if (c1658b.f11393c == null) {
                            c1658b.f11393c = C1658b.a(Looper.getMainLooper());
                        }
                    } finally {
                    }
                }
            }
            c1658b.f11393c.post(runnable);
        }
    }

    public void removeObserver(F f6) {
        assertMainThread("removeObserver");
        B b2 = (B) this.mObservers.c(f6);
        if (b2 == null) {
            return;
        }
        b2.b();
        b2.a(false);
    }

    public void removeObservers(InterfaceC0695u interfaceC0695u) {
        assertMainThread("removeObservers");
        Iterator it = this.mObservers.iterator();
        while (true) {
            C1670b c1670b = (C1670b) it;
            if (!c1670b.hasNext()) {
                return;
            }
            Map.Entry entry = (Map.Entry) c1670b.next();
            if (((B) entry.getValue()).d(interfaceC0695u)) {
                removeObserver((F) entry.getKey());
            }
        }
    }

    public void setValue(Object obj) {
        assertMainThread("setValue");
        this.mVersion++;
        this.mData = obj;
        dispatchingValue(null);
    }

    public C() {
        this.mDataLock = new Object();
        this.mObservers = new p.f();
        this.mActiveCount = 0;
        Object obj = NOT_SET;
        this.mPendingData = obj;
        this.mPostValueRunnable = new RunnableC0699y(this);
        this.mData = obj;
        this.mVersion = -1;
    }
}
