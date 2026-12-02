package io.sentry.android.core;

import android.view.View;
import io.sentry.android.replay.RootViewsSpy;
import io.sentry.util.AutoClosableReentrantLock;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class H extends CopyOnWriteArrayList {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f8921H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f8922L;

    public /* synthetic */ H(int i6, Object obj) {
        this.f8921H = i6;
        this.f8922L = obj;
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.f8921H) {
            case 0:
                G g6 = (G) obj;
                boolean add = super.add(g6);
                if (Boolean.FALSE.equals(((I) this.f8922L).f8926L.f8936Q)) {
                    g6.b();
                } else if (Boolean.TRUE.equals(((I) this.f8922L).f8926L.f8936Q)) {
                    g6.o();
                }
                return add;
            default:
                io.sentry.android.replay.g gVar = (io.sentry.android.replay.g) obj;
                RootViewsSpy rootViewsSpy = (RootViewsSpy) this.f8922L;
                AutoClosableReentrantLock autoClosableReentrantLock = rootViewsSpy.f9508L;
                autoClosableReentrantLock.a();
                try {
                    Iterator it = rootViewsSpy.f9510Q.iterator();
                    while (it.hasNext()) {
                        View view = (View) it.next();
                        if (gVar != null) {
                            gVar.a(view, true);
                        }
                    }
                    N2.s.a(autoClosableReentrantLock, null);
                    return super.add(gVar);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        N2.s.a(autoClosableReentrantLock, th);
                        throw th2;
                    }
                }
        }
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
    public /* bridge */ boolean contains(Object obj) {
        boolean z3;
        switch (this.f8921H) {
            case 1:
                if (obj == null) {
                    z3 = true;
                } else {
                    z3 = obj instanceof io.sentry.android.replay.g;
                }
                if (!z3) {
                    return false;
                }
                return super.contains((io.sentry.android.replay.g) obj);
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
    public /* bridge */ int indexOf(Object obj) {
        boolean z3;
        switch (this.f8921H) {
            case 1:
                if (obj == null) {
                    z3 = true;
                } else {
                    z3 = obj instanceof io.sentry.android.replay.g;
                }
                if (!z3) {
                    return -1;
                }
                return super.indexOf((io.sentry.android.replay.g) obj);
            default:
                return super.indexOf(obj);
        }
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
    public /* bridge */ int lastIndexOf(Object obj) {
        boolean z3;
        switch (this.f8921H) {
            case 1:
                if (obj == null) {
                    z3 = true;
                } else {
                    z3 = obj instanceof io.sentry.android.replay.g;
                }
                if (!z3) {
                    return -1;
                }
                return super.lastIndexOf((io.sentry.android.replay.g) obj);
            default:
                return super.lastIndexOf(obj);
        }
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
    public /* bridge */ boolean remove(Object obj) {
        boolean z3;
        switch (this.f8921H) {
            case 1:
                if (obj == null) {
                    z3 = true;
                } else {
                    z3 = obj instanceof io.sentry.android.replay.g;
                }
                if (!z3) {
                    return false;
                }
                return super.remove((io.sentry.android.replay.g) obj);
            default:
                return super.remove(obj);
        }
    }
}
