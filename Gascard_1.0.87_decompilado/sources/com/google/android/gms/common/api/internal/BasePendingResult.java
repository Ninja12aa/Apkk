package com.google.android.gms.common.api.internal;

import G2.j;
import I2.e;
import O2.P7;
import android.os.Looper;
import com.google.android.gms.common.api.Status;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import t2.AbstractC1714j;
import t2.InterfaceC1716l;
import t2.InterfaceC1718n;
import u2.w;
import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends InterfaceC1718n> extends P7 {
    public static final j j = new j(11);

    /* renamed from: e, reason: collision with root package name */
    public InterfaceC1718n f6544e;

    /* renamed from: f, reason: collision with root package name */
    public Status f6545f;

    /* renamed from: g, reason: collision with root package name */
    public volatile boolean f6546g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f6547h;

    /* renamed from: a, reason: collision with root package name */
    public final Object f6540a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final CountDownLatch f6541b = new CountDownLatch(1);

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f6542c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final AtomicReference f6543d = new AtomicReference();

    /* renamed from: i, reason: collision with root package name */
    public boolean f6548i = false;

    public BasePendingResult(AbstractC1714j abstractC1714j) {
        Looper mainLooper;
        if (abstractC1714j != null) {
            mainLooper = ((w) abstractC1714j).f13575b.f13029f;
        } else {
            mainLooper = Looper.getMainLooper();
        }
        new e(mainLooper, 0);
        new WeakReference(abstractC1714j);
    }

    @Override // O2.P7
    public final InterfaceC1718n a() {
        InterfaceC1718n interfaceC1718n;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        v.i("Result has already been consumed.", !this.f6546g);
        try {
            if (!this.f6541b.await(0L, timeUnit)) {
                d(Status.f6534a0);
            }
        } catch (InterruptedException unused) {
            d(Status.f6532Y);
        }
        v.i("Result is not ready.", e());
        synchronized (this.f6540a) {
            v.i("Result has already been consumed.", !this.f6546g);
            v.i("Result is not ready.", e());
            interfaceC1718n = this.f6544e;
            this.f6544e = null;
            this.f6546g = true;
        }
        if (this.f6543d.getAndSet(null) == null) {
            v.g(interfaceC1718n);
            return interfaceC1718n;
        }
        throw new ClassCastException();
    }

    public final void b(InterfaceC1716l interfaceC1716l) {
        synchronized (this.f6540a) {
            try {
                if (e()) {
                    interfaceC1716l.a(this.f6545f);
                } else {
                    this.f6542c.add(interfaceC1716l);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract InterfaceC1718n c(Status status);

    public final void d(Status status) {
        synchronized (this.f6540a) {
            try {
                if (!e()) {
                    f(c(status));
                    this.f6547h = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean e() {
        if (this.f6541b.getCount() == 0) {
            return true;
        }
        return false;
    }

    public final void f(InterfaceC1718n interfaceC1718n) {
        synchronized (this.f6540a) {
            try {
                if (!this.f6547h) {
                    e();
                    v.i("Results have already been set", !e());
                    v.i("Result has already been consumed", !this.f6546g);
                    this.f6544e = interfaceC1718n;
                    this.f6545f = interfaceC1718n.a();
                    this.f6541b.countDown();
                    ArrayList arrayList = this.f6542c;
                    int size = arrayList.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        ((InterfaceC1716l) arrayList.get(i6)).a(this.f6545f);
                    }
                    arrayList.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
