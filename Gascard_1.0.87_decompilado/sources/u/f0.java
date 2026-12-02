package u;

import B.AbstractC0025m0;
import B.E0;
import B0.RunnableC0053p;
import H.B0;
import H.C0;
import H.G0;
import O2.O0;
import android.graphics.SurfaceTexture;
import android.util.Size;
import android.view.Surface;
import d3.InterfaceFutureC0908a;
import io.sentry.IAppStartExtender;
import io.sentry.ISpan;
import io.sentry.ITransaction;
import io.sentry.N0;
import io.sentry.P0;
import io.sentry.Sentry;
import io.sentry.SentryLevel;
import io.sentry.SentryMetricsEvent;
import io.sentry.SentryOptions;
import io.sentry.Y0;
import io.sentry.android.core.C1108d;
import io.sentry.m1;
import io.sentry.util.AutoClosableReentrantLock;
import io.sentry.y1;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class f0 implements IAppStartExtender, io.sentry.metrics.a {

    /* renamed from: H, reason: collision with root package name */
    public Object f13239H;

    /* renamed from: L, reason: collision with root package name */
    public Object f13240L;

    /* renamed from: M, reason: collision with root package name */
    public Object f13241M;

    /* renamed from: Q, reason: collision with root package name */
    public Object f13242Q;

    /* renamed from: X, reason: collision with root package name */
    public Object f13243X;

    /* renamed from: Y, reason: collision with root package name */
    public Object f13244Y;

    public f0(Set set, String str, String str2) {
        Set unmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.f13239H = unmodifiableSet;
        Map map = Collections.EMPTY_MAP;
        this.f13241M = str;
        this.f13242Q = str2;
        this.f13243X = Y2.a.f5282H;
        HashSet hashSet = new HashSet(unmodifiableSet);
        Iterator it = map.values().iterator();
        if (!it.hasNext()) {
            this.f13240L = Collections.unmodifiableSet(hashSet);
        } else {
            it.next().getClass();
            throw new ClassCastException();
        }
    }

    public void a(String str, String str2) {
        HashMap hashMap = (HashMap) this.f13244Y;
        if (hashMap != null) {
            hashMap.put(str, str2);
            return;
        }
        throw new IllegalStateException("Property \"autoMetadata\" has not been set");
    }

    @Override // io.sentry.IAppStartExtender
    public void c() {
        V0.a a6;
        AutoClosableReentrantLock autoClosableReentrantLock = (AutoClosableReentrantLock) this.f13240L;
        autoClosableReentrantLock.a();
        try {
            if (((ISpan) this.f13243X) != null) {
                Sentry.getCurrentScopes().getOptions().getLogger().r(SentryLevel.WARNING, "App start is already being extended.", new Object[0]);
                autoClosableReentrantLock.close();
                return;
            }
            io.sentry.android.core.performance.g gVar = (io.sentry.android.core.performance.g) this.f13239H;
            if (gVar.g(true) && gVar.f9383g0.get() == 0 && !gVar.h0.get()) {
                C1108d c1108d = (C1108d) this.f13242Q;
                if (c1108d != null && (a6 = c1108d.a()) != null) {
                    this.f13244Y = (ITransaction) a6.f4558L;
                    this.f13243X = (ISpan) a6.f4559M;
                }
                autoClosableReentrantLock.close();
                return;
            }
            Sentry.getCurrentScopes().getOptions().getLogger().r(SentryLevel.WARNING, "Cannot extend app start: the app start window has already passed.", new Object[0]);
            autoClosableReentrantLock.close();
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public void close(boolean z3) {
        Y0 y02 = (Y0) this.f13242Q;
        if (z3) {
            m(true);
            y02.submit(new androidx.lifecycle.G(23, this));
        } else {
            y02.a(((SentryOptions) this.f13239H).getShutdownTimeoutMillis());
            while (!((ConcurrentLinkedQueue) this.f13241M).isEmpty()) {
                i();
            }
        }
    }

    public b2.h d() {
        String str;
        if (((String) this.f13239H) == null) {
            str = " transportName";
        } else {
            str = "";
        }
        if (((b2.l) this.f13241M) == null) {
            str = str.concat(" encodedPayload");
        }
        if (((Long) this.f13242Q) == null) {
            str = AbstractC0025m0.l(str, " eventMillis");
        }
        if (((Long) this.f13243X) == null) {
            str = AbstractC0025m0.l(str, " uptimeMillis");
        }
        if (((HashMap) this.f13244Y) == null) {
            str = AbstractC0025m0.l(str, " autoMetadata");
        }
        if (str.isEmpty()) {
            return new b2.h((String) this.f13239H, (Integer) this.f13240L, (b2.l) this.f13241M, ((Long) this.f13242Q).longValue(), ((Long) this.f13243X).longValue(), (HashMap) this.f13244Y);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    @Override // io.sentry.IAppStartExtender
    public void e() {
        AutoClosableReentrantLock autoClosableReentrantLock = (AutoClosableReentrantLock) this.f13241M;
        autoClosableReentrantLock.a();
        try {
            AutoClosableReentrantLock autoClosableReentrantLock2 = (AutoClosableReentrantLock) this.f13240L;
            autoClosableReentrantLock2.a();
            try {
                ISpan iSpan = (ISpan) this.f13243X;
                autoClosableReentrantLock2.close();
                if (iSpan != null && !iSpan.i()) {
                    iSpan.p(y1.OK);
                }
                autoClosableReentrantLock.close();
            } finally {
            }
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public G0 f() {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        Size size = (Size) this.f13242Q;
        surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
        Surface surface = new Surface(surfaceTexture);
        B0 d6 = B0.d((e0) this.f13241M, size);
        d6.f1134b.f325H = 1;
        E0 e02 = new E0(surface);
        this.f13239H = e02;
        InterfaceFutureC0908a d7 = K.i.d(e02.f1260e);
        io.sentry.util.q qVar = new io.sentry.util.q(surface, 13, surfaceTexture);
        d7.a(new K.h(d7, 0, qVar), O0.a());
        d6.b((E0) this.f13239H, B.E.f107d, -1);
        C0 c02 = (C0) this.f13244Y;
        if (c02 != null) {
            c02.b();
        }
        C0 c03 = new C0(new B.Y(3, this));
        this.f13244Y = c03;
        d6.f1138f = c03;
        return d6.c();
    }

    @Override // io.sentry.metrics.a
    public void flush(long j) {
        m(true);
        try {
            io.flutter.plugin.editing.a aVar = (io.flutter.plugin.editing.a) this.f13244Y;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            aVar.getClass();
            ((io.sentry.transport.n) aVar.f7823L).tryAcquireSharedNanos(1, timeUnit.toNanos(j));
        } catch (InterruptedException e5) {
            ((SentryOptions) this.f13239H).getLogger().E(SentryLevel.ERROR, "Failed to flush metrics events", e5);
            Thread.currentThread().interrupt();
        }
    }

    @Override // io.sentry.IAppStartExtender
    public ISpan g() {
        AutoClosableReentrantLock autoClosableReentrantLock = (AutoClosableReentrantLock) this.f13240L;
        autoClosableReentrantLock.a();
        try {
            ISpan iSpan = (ISpan) this.f13243X;
            if (iSpan != null) {
                if (iSpan.r() == null) {
                    autoClosableReentrantLock.close();
                    return iSpan;
                }
            }
            autoClosableReentrantLock.close();
            return null;
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public void h(P0 p02) {
        P0 r6;
        AutoClosableReentrantLock autoClosableReentrantLock = (AutoClosableReentrantLock) this.f13241M;
        autoClosableReentrantLock.a();
        try {
            AutoClosableReentrantLock autoClosableReentrantLock2 = (AutoClosableReentrantLock) this.f13240L;
            autoClosableReentrantLock2.a();
            try {
                ITransaction iTransaction = (ITransaction) this.f13244Y;
                ISpan iSpan = (ISpan) this.f13243X;
                autoClosableReentrantLock2.close();
                if (iTransaction != null && !iTransaction.i()) {
                    if (iSpan == null) {
                        r6 = null;
                    } else {
                        r6 = iSpan.r();
                    }
                    if (r6 != null && r6.c(p02)) {
                        p02 = r6;
                    }
                    iTransaction.t(y1.OK, p02);
                }
                autoClosableReentrantLock.close();
            } finally {
            }
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public void i() {
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) this.f13241M;
        ArrayList arrayList = new ArrayList(1000);
        do {
            SentryMetricsEvent sentryMetricsEvent = (SentryMetricsEvent) concurrentLinkedQueue.poll();
            if (sentryMetricsEvent != null) {
                arrayList.add(sentryMetricsEvent);
            }
            if (concurrentLinkedQueue.isEmpty()) {
                break;
            }
        } while (arrayList.size() < 1000);
        if (!arrayList.isEmpty()) {
            N0 n02 = (N0) this.f13240L;
            m1 m1Var = new m1(arrayList);
            n02.getClass();
            try {
                n02.u(n02.m(m1Var), null);
            } catch (IOException e5) {
                n02.f8593b.getLogger().C(SentryLevel.WARNING, e5, "Capturing metrics failed.", new Object[0]);
            }
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                io.sentry.transport.n nVar = (io.sentry.transport.n) ((io.flutter.plugin.editing.a) this.f13244Y).f7823L;
                int i7 = io.sentry.transport.n.f10376H;
                nVar.releaseShared(1);
            }
        }
    }

    public ArrayList j() {
        ArrayList arrayList;
        synchronized (this.f13240L) {
            arrayList = new ArrayList((LinkedHashSet) this.f13241M);
        }
        return arrayList;
    }

    public ArrayList k() {
        ArrayList arrayList;
        ArrayList arrayList2;
        synchronized (this.f13240L) {
            arrayList = new ArrayList();
            arrayList.addAll(j());
            synchronized (this.f13240L) {
                arrayList2 = new ArrayList((LinkedHashSet) this.f13243X);
            }
            arrayList.addAll(arrayList2);
        }
        return arrayList;
    }

    public boolean l() {
        boolean z3;
        AutoClosableReentrantLock autoClosableReentrantLock = (AutoClosableReentrantLock) this.f13240L;
        autoClosableReentrantLock.a();
        try {
            ITransaction iTransaction = (ITransaction) this.f13244Y;
            if (iTransaction != null) {
                if (!iTransaction.i()) {
                    z3 = true;
                    autoClosableReentrantLock.close();
                    return z3;
                }
            }
            z3 = false;
            autoClosableReentrantLock.close();
            return z3;
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public void m(boolean z3) {
        int i6;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.f13243X;
        if (z3) {
            atomicBoolean.set(true);
        } else if (!atomicBoolean.compareAndSet(false, true)) {
            return;
        }
        if (z3) {
            i6 = 0;
        } else {
            i6 = 5000;
        }
        try {
            ((Y0) this.f13242Q).b(new RunnableC0053p(24, this), i6);
        } catch (RejectedExecutionException e5) {
            atomicBoolean.set(false);
            ((SentryOptions) this.f13239H).getLogger().E(SentryLevel.WARNING, "Metrics batch processor flush task rejected", e5);
        }
    }

    public f0(SentryOptions sentryOptions, N0 n02) {
        this.f13243X = new AtomicBoolean(false);
        this.f13244Y = new io.flutter.plugin.editing.a(6);
        this.f13239H = sentryOptions;
        this.f13240L = n02;
        this.f13241M = new ConcurrentLinkedQueue();
        this.f13242Q = new Y0(sentryOptions);
    }
}
